import java.util.Scanner;

class Exp67_1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("A・C・N のどれかを入力してください：");
		String str = scanner.nextLine();

		try {
			if (str.equals("A")) {
				throw new ArrayIndexOutOfBoundsException();
			} else if (str.equals("C")) {
				throw new ClassCastException();
			} else if (str.equals("N")) {
				throw new NullPointerException();
			}
			System.out.println("選択肢以外の入力です、例外は発生しませんでした");
		} catch (ArrayIndexOutOfBoundsException |ClassCastException e) {
			System.out.println("実行時例外が発生しました。");
		} catch (NullPointerException e) {
			System.out.println("Nullの参照による実行時例外です");
		} catch (RuntimeException e) {
			System.out.println("想定外の実行時例外が発生しました");
		}

		scanner.close();

	}

}