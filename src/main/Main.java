package main;

import java.util.Scanner;

import game.Subclass;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String name = scanner.nextLine();
		scanner.close();

		Subclass subclass = new Subclass(name);

		subclass.status();
	}
}
