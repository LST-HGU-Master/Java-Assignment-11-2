import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.Test;

/**
 * 課題 11-2 (改訂版) Sword クラス カプセル化・バリデーション単体テスト
 * 
 * @version (20220610)
 * @version (20261202) revised for bitmask modifier check, 2-char/3-char boundary validation, and null safety
 */
public class SwordTest {

    /**
     * name フィールドが private 宣言されているかの検証
     */
    @Test
    public void testPrivate() {
        try {
            Field name = Sword.class.getDeclaredField("name");
            assertTrue(Modifier.isPrivate(name.getModifiers()),
                "Swordクラスのフィールド name が private 宣言されていません!");
        } catch (NoSuchFieldException e) {
            fail("Swordクラスのフィールドとして name が定義されていません!");
        }
    }

    /**
     * setName(String) の通常代入（3文字以上）の検証
     */
    @Test
    public void testSetter() {
        try {
            Sword s = new Sword("はがねの剣");
            Method setName = Sword.class.getMethod("setName", String.class);
            assertEquals(void.class, setName.getReturnType(),
                "Swordクラスの setName() の戻り値型は void にしてください!");

            // 境界値（3文字）と通常の代入
            setName.invoke(s, "銅の剣");

            Field name = Sword.class.getDeclaredField("name");
            name.setAccessible(true);
            assertEquals("銅の剣", name.get(s), "setName() での3文字以上の名前の代入処理が不正です!");
        } catch (NoSuchMethodException nsme) {
            fail("Swordクラスに setName(String 変数名) が定義されていない、もしくは public 宣言されていません!");
        } catch (IllegalAccessException iae) {
            fail("Swordクラスの setName() が public 宣言されていません!");
        } catch (InvocationTargetException ite) {
            fail("setName() の実行中に例外が発生しました: " + ite.getCause());
        } catch (NoSuchFieldException nsfe) {
            fail("Swordクラスにフィールド name が定義されていません!");
        }
    }

    /**
     * setName(String) のバリデーション検証（2文字以下・空文字・null で "名無し剣" になるか）
     */
    @Test
    public void testSetterValidation() {
        try {
            Sword s = new Sword("はがねの剣");
            Method setName = Sword.class.getMethod("setName", String.class);

            Field name = Sword.class.getDeclaredField("name");
            name.setAccessible(true);

            // 境界値：ちょうど2文字
            setName.invoke(s, "短剣");
            assertEquals("名無し剣", name.get(s), "2文字の名前のとき setName() で「名無し剣」になっていません!");

            // 1文字
            setName.invoke(s, "あ");
            assertEquals("名無し剣", name.get(s), "1文字の名前のとき setName() で「名無し剣」になっていません!");

            // 空文字（0文字）
            setName.invoke(s, "");
            assertEquals("名無し剣", name.get(s), "空文字のとき setName() で「名無し剣」になっていません!");

            // null 安全性の検証
            setName.invoke(s, (Object) null);
            assertEquals("名無し剣", name.get(s), "null が渡されたとき setName() で「名無し剣」になっていません（nullチェックを追加してください）!");
        } catch (NoSuchMethodException nsme) {
            fail("Swordクラスに setName(String 変数名) が定義されていない、もしくは public 宣言されていません!");
        } catch (IllegalAccessException iae) {
            fail("Swordクラスの setName() が public 宣言されていません!");
        } catch (InvocationTargetException ite) {
            fail("setName() の実行中に例外（NullPointerException等）が発生しました: " + ite.getCause());
        } catch (NoSuchFieldException nsfe) {
            fail("Swordクラスにフィールド name が定義されていません!");
        }
    }

    /**
     * コンストラクタ Sword(String) のバリデーション検証（3文字以上・2文字以下・null）
     */
    @Test
    public void testConstructorValidation() {
        try {
            Field name = Sword.class.getDeclaredField("name");
            name.setAccessible(true);

            // 3文字（正常代入）
            Sword s3 = new Sword("はがね");
            assertEquals("はがね", name.get(s3), "コンストラクタで3文字の名前が正しく設定されていません!");

            // 境界値：ちょうど2文字
            Sword s2 = new Sword("木刀");
            assertEquals("名無し剣", name.get(s2), "コンストラクタで2文字以下の名前のとき「名無し剣」になっていません!");

            // 1文字
            Sword s1 = new Sword("こ");
            assertEquals("名無し剣", name.get(s1), "コンストラクタで1文字の名前のとき「名無し剣」になっていません!");

            // null
            Sword sNull = new Sword(null);
            assertEquals("名無し剣", name.get(sNull), "コンストラクタで null が渡されたとき「名無し剣」になっていません!");
        } catch (NoSuchFieldException nsfe) {
            fail("Swordクラスにフィールド name が定義されていません!");
        } catch (IllegalAccessException iae) {
            fail("フィールド name へのアクセスに失敗しました!");
        }
    }

    /**
     * getName() の定義・戻り値型および動作検証
     */
    @Test
    public void testGetter() {
        try {
            Sword s = new Sword("壊れた剣");
            Method getName = Sword.class.getMethod("getName");
            assertEquals(String.class, getName.getReturnType(),
                "Swordクラスの getName() の戻り値型は String にしてください!");

            assertEquals("壊れた剣", getName.invoke(s), "getName() の戻り値が不正です!");

            // バリデーション後の値取得も確認
            Sword sShort = new Sword("剣");
            assertEquals("名無し剣", getName.invoke(sShort), "getName() がフィールド name の現在の値を返していません!");
        } catch (NoSuchMethodException nsme) {
            fail("Swordクラスに getName() が定義されていない、もしくは public 宣言されていません!");
        } catch (IllegalAccessException iae) {
            fail("Swordクラスの getName() が public 宣言されていません!");
        } catch (InvocationTargetException ite) {
            fail("getName() の実行中に例外が発生しました: " + ite.getCause());
        }
    }
}
