package sandbox;
public class Subtractiongame_easy {
void main() {
	int i =15;
	
	while(true) {		
		IO.println("現在のマッチ棒"+i);
        IO.println("1～３本のマッチ棒の本数を入力してください");
	    String inputn = IO.readln();
	    
	    //空欄にゅうりょく禁止
	    if (inputn.isEmpty()) {
	        IO.println("何も入力されていません。数字を入力してください。\n");
	        continue; 
	    }
	  int n =Integer.parseInt(inputn);
	  
	  //入力が１～３の範囲か判定ｎが1以上4以下
	  if(1 <= n&&n<4){ 
		  i = i-n;
	 /*プレイヤーの状況毎の判定
	  プレイヤーが取った後に残り1なら*/

		  if(i== 1){ 
			  IO.println(i+n+"本から"+n+"本取ってあなたの勝利です"); 
			  
			  break;
			  }
		  //プレイヤーが全部とって自爆
		  if(i<=0){ 
			  IO.println("取りすぎてマッチ棒が無くなりました。"); 
			  IO.println("最後の1本をとったのであなたの負けです"); 
			  break;
		  }
      //CPUのターン処理
		  //残り4本以下の接待プレイ禁止
		   IO.println("CPUのターン");
		  int r=0;
		   if(i<=4) {
			   IO.println("lastturn");
			   r = i - 1; 
		
		   }
		   
		
		   else{
			 r = new java.util.Random().nextInt(3) +1; //←0,1,2に+1して「1本～3本」取る
		 }
		 IO.println("CPUは"+r+"本取りました。"); 
		 i=i-r;
		 
		 IO.println("残りのマッチは"+i+"本です"); 
		 //CPUの勝利判定
		 if(i== 1){ 
			  IO.println("you lose"); 
			  break;
			  }
		 
		  
		  continue; 
		  //4以上の数を入力した場合（取り過ぎ）
	} else {
		IO.println("取れる本数は1から３本です");
		continue; //6行目に戻る
	
	}
	
	  
	}  
	
}
}
