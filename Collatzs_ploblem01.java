package sandbox;

public class Collatzs_ploblem01 {
	void main() {
	    IO.println("正の整数を入力してください。");
	    IO.println("値が偶数の時は2で割ります。");
	    IO.println("値が奇数の時は3をかけて1を足して2で割ります。");
	    IO.println("これを値が1になるまで繰り返します。");
        //最初にnを用意する
	    int n = 0;
        //入力数のチェックのループ
	    while (true) {
	        String inputn = IO.readln();
	        try {
	            n = Integer.parseInt(inputn);
	            if (n > 0) {
	                break; 
	        }
	          //正の整数ならループ終了
	          //
	            IO.println("エラー：正の整数を入力し直してください。");
	        } catch (NumberFormatException e) {
	            IO.println("エラー：数値（整数）ではありません。入力し直してください。");
	        }
	    }

	    // 計算部分
	    while(true) {
	        if(n == 1) {
	            IO.println("1に到達しました。");
	            break;
	        }
	        if (n % 2 == 0) {
	            IO.println(n + "は偶数です。");
	            n = n / 2;
	            IO.println(n);
	        } else {
	            IO.println(n + "は奇数です。");
	            n = (n * 3 + 1) / 2; 
	            IO.println(n);
	        }
	    }
	}


}
