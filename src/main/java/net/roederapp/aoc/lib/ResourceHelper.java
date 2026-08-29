package net.roederapp.aoc.lib;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class ResourceHelper {

    public static Collection<String> getResources(Pattern pattern) {
        ArrayList<String> retval = new ArrayList<>();
        String classPath = System.getProperty("java.class.path", ".");
        String[] classPathElements = classPath.split(System.getProperty("path.separator"));

        for(String element : classPathElements) {
            retval.addAll(getResources(element, pattern));
        }

        return retval;
    }

    private static Collection<String> getResources(String element, Pattern pattern) {
        ArrayList<String> retval = new ArrayList<>();
        File file = new File(element);
        if (file.isDirectory()) {
            retval.addAll(getResourcesFromDirectory(file, pattern));
        } else {
            retval.addAll(getResourcesFromJarFile(file, pattern));
        }

        return retval;
    }

    private static Collection<String> getResourcesFromJarFile(File file, Pattern pattern) {
        ArrayList<String> retval = new ArrayList<>();

        ZipFile zf;
        try {
            zf = new ZipFile(file);
        } catch (IOException e) {
            throw new Error(e);
        }

        Enumeration<? extends ZipEntry> e = zf.entries();

        while(e.hasMoreElements()) {
            ZipEntry ze = e.nextElement();
            String fileName = ze.getName();
            boolean accept = pattern.matcher(fileName).matches();
            if (accept) {
                retval.add(fileName);
            }
        }

        try {
            zf.close();
            return retval;
        } catch (IOException e1) {
            throw new Error(e1);
        }
    }

    private static Collection<String> getResourcesFromDirectory(File directory, Pattern pattern) {
        ArrayList<String> retval = new ArrayList<>();
        File[] fileList = directory.listFiles();

        assert fileList != null;

        for(File file : fileList) {
            if (file.isDirectory()) {
                retval.addAll(getResourcesFromDirectory(file, pattern));
            } else {
                try {
                    String fileName = file.getCanonicalPath();
                    boolean accept = pattern.matcher(fileName).matches();
                    if (accept) {
                        retval.add(fileName);
                    }
                } catch (IOException e) {
                    throw new Error(e);
                }
            }
        }

        return retval;
    }

    public static Set<String> listFileResources() {
        return getResources(Pattern.compile(".*")).stream().filter((x) -> !x.endsWith(".class")).collect(Collectors.toSet());
    }
}
