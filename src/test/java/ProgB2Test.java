import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * 課題 11-2 (改訂版) ProgB2 メイン処理統合テストコード
 * 
 * @version (20261202)
 **/
public class ProgB2Test {
    private PrintStream originalOut;
    private ByteArrayOutputStream bos;

    @BeforeEach
    void before() {
        originalOut = System.out;
        bos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(bos));
    }

    @AfterEach
    void after() {
        System.setOut(originalOut);
    }

    /**
     * ProgB2.main() の実行結果・出力行数・各行メッセージ（全2行）の検証
     */
    @Test
    public void testMain() {
        ProgB2.main(new String[]{});

        String rawOutput = bos.toString().replace("\r\n", "\n");

        // 1. 末尾改行のチェック
        assertTrue(rawOutput.endsWith("\n"),
            "ProgB2.main() の出力末尾に改行がありません! print ではなく println を使用しているか確認してください。"
        );

        // 2. 行数・余分な改行のチェック (全2行出力 + 末尾改行1個 = 要素数3)
        String[] prints = rawOutput.split("\n", -1);
        assertEquals(3, prints.length,
            "ProgB2.main() の出力行数が不正です!（全2行の出力になっているか、不要な改行が入っていないか確認してください）"
        );

        // 3. 各行のメッセージ検証
        assertEquals("勇者ソウタ (HP:120) が誕生した！", prints[0],
            "1行目の出力メッセージが正しくありません!（半角スペースや括弧の位置を確認してください）"
        );
        assertEquals("勇者ははがねの剣を装備した！", prints[1],
            "2行目の出力メッセージが正しくありません!"
        );
    }
}