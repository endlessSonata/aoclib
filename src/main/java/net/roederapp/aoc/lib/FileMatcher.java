package net.roederapp.aoc.lib;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FileMatcher {
	public static Pattern ANY_MATCHER = Pattern.compile("[\\s\\S]+");

	public static List<String> readInput(final String file) {
		ArrayList<String> lines = new ArrayList<>();

		try {
			String line;
			try (BufferedReader br = new BufferedReader(new FileReader(file))) {
				while((line = br.readLine()) != null) {
					lines.add(line);
				}
			}

			return lines;
		} catch (IOException e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	public static List<Matcher> readInput(final Pattern p, final String file){
		ArrayList<Matcher> ms = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(new File(file)))){
			String line; 
			while ((line = br.readLine()) != null) {
				Matcher m = p.matcher(line);
				if(m.matches())
					ms.add(m);
			}
		} 
		catch (IOException e) {
			e.printStackTrace();
		}
		return ms;
	}

	public static char[][] read2dInput(String file) {
		return ArrayUtil.charArrayFromLines(readInput(file));
	}

	public static int[][] read2dIntGridInput(String file) {
		List<String> lines = readInput(file);
		int[][] o = new int[lines.size()][];

		for(int i = 0; i < lines.size(); ++i) {
			char[] line = ((String)lines.get(i)).toCharArray();
			o[i] = new int[line.length];

			for(int j = 0; j < line.length; ++j) {
				o[i][j] = line[j] - 48;
			}
		}

		return o;
	}

	public static List<List<String>> readCsvInput(final String file){
		return readCsvInput(file, ',');
	}

	public static List<List<String>> readCsvInput(final String file, final Character... seperator){
		List<List<String>> o = new ArrayList<List<String>>();
		try (BufferedReader br = new BufferedReader(new FileReader(file))){
			String line;
			while ((line = br.readLine()) != null) {
				List<String> sepLine = new ArrayList<String>();
				StringBuilder sb = new StringBuilder();
				for(Character c : line.toCharArray()) {
					if(GeneralUtil.arrContains(c, seperator)) {
						sepLine.add(sb.toString());
						sb = new StringBuilder();
					}
					else sb.append(c);
				}
				sepLine.add(sb.toString());
				o.add(sepLine);
			}
			return o;
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
}
