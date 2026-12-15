package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SritoriSeach")
public class SritoriSeach extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        //ブラウザから受け取り
        request.setCharacterEncoding("UTF-8");
        String[] rawWords = request.getParameterValues("word");
        //とりあえずrawWordsに入れる

        //空欄と空白消して詰めて使用可素材をvalidWordsに
        List<String> validWords = new ArrayList<>();
        if (rawWords != null) {
            for (String w : rawWords) {
                if (w != null && !w.isBlank()) {
                    validWords.add(w.trim());
                }
            }
        }
        //  ×(word) ○(words)
        String[] words = validWords.toArray(new String[0]);

        // 暫定1位格納用（可変）
        List<String> bestRoute = new ArrayList<>();
        //単語の未使用or使用済みチェック用        
        boolean[] used = new boolean[words.length];
        //進行中の並び順用        
        List<String> currentRoute = new ArrayList<>();
　　　　　//探索メソッドに渡す
        search(words, used, currentRoute, bestRoute);

        // 結果出力
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><meta charset='UTF-8'><title>探索結果</title></head><body>");
        out.println("<h2>しりとり探索結果</h2>");
        out.println("<p>つながり数：" + bestRoute.size() + "個</p>");
        out.println("<p>並び順：" + String.join(" → ", bestRoute) + "</p>");
                //何回もテストできるように。戻る。一応追加。
        out.println("<br><a href='javascript:history.back()'>戻る</a>");
        out.println("</body></html>");
    }

    // 探索メソッド（Siritori06から引数使用に変更）
    private void search(String[] words, boolean[] used, List<String> currentRoute, List<String> bestRoute) {
        if (currentRoute.size() > bestRoute.size()) {//暫定1位決定戦
            bestRoute.clear();//前1位消去
            bestRoute.addAll(currentRoute);//新1位格納
        }

        for (int i = 0; i < words.length; i++) {
            if (used[i]) continue;

            String nextWord = words[i];
            if (currentRoute.isEmpty() || canConnect(currentRoute.getLast(), nextWord)) {
                used[i] = true;
                currentRoute.add(nextWord);

                search(words, used, currentRoute, bestRoute);

                currentRoute.removeLast();
                used[i] = false;
            }
        }
    }

    private boolean canConnect(String word1, String word2) {//つながり判定
        char lastChar = getLastChar(word1);//末尾の1字を取る
        if (lastChar == 'ん') return false;
        char firstChar = word2.charAt(0);
        return lastChar == firstChar;
    }
//例外的文字パターンに対応
    private char getLastChar(String word) {
        int index = word.length() - 1;
        char last = word.charAt(index);
        if (last == 'ー' && index > 0) {
            last = word.charAt(index - 1);//ーが末尾の場合その1個前を最後として扱う（ー１）
        }
        //文字の拗音と促音を変換する
        return switch (last) {
            case 'ぁ' -> 'あ';
            case 'ぃ' -> 'い'; 
            case 'ぅ' -> 'う';
            case 'ぇ' -> 'え';
            case 'ぉ' -> 'お';
            case 'ゃ' -> 'や';
            case 'ゅ' -> 'ゆ'; 
            case 'ょ' -> 'よ'; 
            case 'っ' -> 'つ';
            default -> last;
        };
    }
}
