package com.discount;
import java.util.Scanner;


public class App
{
    public static void main( String[] args )
    {
        System.out.println("=== 割引アプリ (Lv2) ===");

        try( Scanner scanner = new Scanner(System.in)){

            System.out.print("商品価格を入力してください。");
            String priceInput = scanner.nextLine().trim();
            int price = Integer.parseInt(priceInput);

            System.out.print("プレミアム会員ですか？ yes / no / q(終了) > ");
            String input = scanner.nextLine().trim();

            if("q".equalsIgnoreCase(input)){
                System.out.println("終了します。ありがとうございました");
                return;
            }

            if("yes".equalsIgnoreCase(input)){
                double finalPrice = price * 0.9;
                System.out.println("割引が適応されました"+ finalPrice + "円です");
            }else if("no".equalsIgnoreCase(input)){
                System.out.println("通常価格" + price + "円です");
            }else{
                System.out.println("⚠️ yes / no / q を入力してください");
            }
        }
    }
}
