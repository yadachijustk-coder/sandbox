package sandbox;

public class Collatzs_ploblem {
	void main() {
		IO.println("正の整数を入力してください。");
		IO.println("値が偶数の時は2で割ります。");
		IO.println("値が奇数の時は3をかけて1を足して2で割ります。");
		IO.println("これを値が1になるまで繰り返します。");
		
	
		String inputn = IO.readln();
		int n =Integer.parseInt(inputn);
		 
	
	while(true) {
		
	if(n== 1) {
	     IO.println("1に到達しました。");
	    break;
	}
	if (n%2 ==0) {
		IO.println(n+"は偶数です。");
		n=n/2;
		IO.println(n);
		continue; 
		        
	}else {
		IO.println(n+"は奇数です。");
		n=(n*3+1)/2;
		IO.println(n);
		continue; 
	}

	}
}
}