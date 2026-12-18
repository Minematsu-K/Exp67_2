import java.util.Scanner;

public class Exp67_2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String[] items = { "回復薬", "魔法薬", "爆弾" };
		int[] stocks = { 5, 3, 2 };

		System.out.print("アイテム番号（0～2）：");
		String input = sc.nextLine();

		System.out.print("使用個数：");
		String countInput = sc.nextLine();
		System.out.println();

		try {
			int selectItem = Integer.parseInt(input);
			int selectUseCount = Integer.parseInt(countInput);

			if (selectUseCount <= 0) {
				throw new IllegalArgumentException("使用個数は1以上にしてください");
			}
			if (selectUseCount > stocks[selectItem]) {
				throw new IllegalArgumentException("アイテムの在庫が不足しています");
			}
			stocks[selectItem] -= selectUseCount;
			System.out.println(items[selectItem] + "を" + selectUseCount + "個使用しました");
			System.out.println("残り個数：" + stocks[selectItem] + "個");

		} catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
			System.out.println("入力内容を確認してください");
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("アイテム使用処理を終了します");
		}
	}

}
