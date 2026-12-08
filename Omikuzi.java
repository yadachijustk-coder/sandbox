package sandbox;

public class Omikuzi {
	void main() {
		 int[] numbers ={3,4,9};
		 while(true) {
		 IO.println("1桁の数字を入力してください");
		
		 String inputn = IO.readln();
		 int n =Integer.parseInt(inputn);
		//2桁の数を入力した場合
		 if(n>=10){
		 IO.println("1桁にしてください"); 
		 
		//負の数を入力した場合
		 }
		 if(n<=0){
		 IO.println("正の整数にしてください"); 
		 
		 
		}
		 for (int i=0; i<numbers.length; i++){
		 if(n==numbers[i]){
		 IO.println("atari"); 
          return;
		 }
		 } 
		 }
		}


}
