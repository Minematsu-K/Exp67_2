import java.util.Scanner;

class Exp67_3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("数値を入力してください：");
		String input = scanner.nextLine();
		try {
			int choice = Integer.parseInt(input);
			System.out.println("選んだ数値：" + choice);
		} catch (NumberFormatException | NullPointerException e) {
			System.out.println("入力エラー");
		}
	}
}