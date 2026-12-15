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

        // 1. 文字化け対策とパラメータの受け取り
        request.setCharacterEncoding("UTF-8");
        String[] rawWords = request.getParameterValues("word");

        // 空欄（未入力）を除外してリストに詰める
        List<String> validWords = new ArrayList<>();
        if (rawWords != null) {
            for (String w : rawWords) {
                if (w != null && !w.isBlank()) {
                    validWords.add(w.trim());
                }
            }
        }
        // 配列に変換
        String[] words = validWords.toArray(new String[0]);

        // 2. 探索の実行（※サーブレットではメソッド内にリストを作るのが重要！）
        List<String> bestRoute = new ArrayList<>();
        boolean[] used = new boolean[words.length];
        List<String> currentRoute = new ArrayList<>();

        search(words, used, currentRoute, bestRoute);

        // 3. 結果をブラウザに出力
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><meta charset='UTF-8'><title>探索結果</title></head><body>");
        out.println("<h2>しりとり探索結果</h2>");
        out.println("<p>一番長く続いた数：" + bestRoute.size() + "個</p>");
        out.println("<p>並び順：" + String.join(" → ", bestRoute) + "</p>");
        out.println("<br><a href='javascript:history.back()'>戻る</a>");
        out.println("</body></html>");
    }

    // 再帰探索メソッド（bestRoute を引数で受け取るように変更）
    private void search(String[] words, boolean[] used, List<String> currentRoute, List<String> bestRoute) {
        if (currentRoute.size() > bestRoute.size()) {
            bestRoute.clear();
            bestRoute.addAll(currentRoute);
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

    private boolean canConnect(String word1, String word2) {
        char lastChar = getLastChar(word1);
        if (lastChar == 'ん') return false;
        char firstChar = word2.charAt(0);
        return lastChar == firstChar;
    }

    private char getLastChar(String word) {
        int index = word.length() - 1;
        char last = word.charAt(index);
        if (last == 'ー' && index > 0) {
            last = word.charAt(index - 1);
        }
        return switch (last) {
            case 'ぁ' -> 'あ'; case 'ぃ' -> 'い'; case 'ぅ' -> 'う';
            case 'ぇ' -> 'え'; case 'ぉ' -> 'お'; case 'ゃ' -> 'や';
            case 'ゅ' -> 'ゆ'; case 'ょ' -> 'よ'; case 'っ' -> 'つ';
            default -> last;
        };
    }
}
