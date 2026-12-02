import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.Test;

/**
 * 課題 11-2 (改訂版) Hero クラス カプセル化（sword 関連追加）単体テスト
 * 
 * @version (20220608)
 * @version (20261202) revised for bitmask modifier check, independent getter test, and message fixes
 */
public class HeroTest {

    /**
     * name, hp, sword の全フィールドが private 宣言されているかの検証
     */
    @Test
    public void testPrivate() {
        try {
            Field name = Hero.class.getDeclaredField("name");
            Field hp = Hero.class.getDeclaredField("hp");
            Field sword = Hero.class.getDeclaredField("sword");

            assertTrue(Modifier.isPrivate(name.getModifiers()),
                "Heroクラスのフィールド name が private 宣言されていません!");
            assertTrue(Modifier.isPrivate(hp.getModifiers()),
                "Heroクラスのフィールド hp が private 宣言されていません!");
            assertTrue(Modifier.isPrivate(sword.getModifiers()),
                "Heroクラスのフィールド sword が private 宣言されていません!");
            assertEquals(Sword.class, sword.getType(),
                "Heroクラスのフィールド sword の型は Sword にしてください!");
        } catch (NoSuchFieldException e) {
            fail("Heroクラスのフィールドとして name, hp, sword のいずれかが定義されていません!");
        }
    }

    /**
     * public void setSword(Sword) の定義・戻り値型および動作検証
     */
    @Test
    public void testSetter() {
        try {
            Hero h = new Hero();
            Sword s = new Sword("はがねの剣");
            Method setSword = Hero.class.getMethod("setSword", Sword.class);
            assertEquals(void.class, setSword.getReturnType(),
                "Heroクラスの setSword() の戻り値型は void にしてください!");

            setSword.invoke(h, s);

            Field sword = Hero.class.getDeclaredField("sword");
            sword.setAccessible(true);
            assertSame(s, sword.get(h), "Heroクラスの setSword() でのフィールド sword への代入処理が不正です!");
        } catch (NoSuchMethodException nsme) {
            fail("Heroクラスに setSword(Sword 変数名) が定義されていない、もしくは public 宣言されていません!");
        } catch (IllegalAccessException iae) {
            fail("Heroクラスの setSword() が public 宣言されていません!");
        } catch (InvocationTargetException ite) {
            fail("setSword() の実行中に例外が発生しました: " + ite.getCause());
        } catch (NoSuchFieldException nsfe) {
            fail("Heroクラスにフィールド sword が定義されていません!");
        }
    }

    /**
     * public Sword getSword() の定義・戻り値型および動作検証（setSword に依存しない独立検証）
     */
    @Test
    public void testGetter() {
        try {
            Hero h = new Hero();
            Method getSword = Hero.class.getMethod("getSword");
            assertEquals(Sword.class, getSword.getReturnType(),
                "Heroクラスの getSword() の戻り値型は Sword にしてください!");

            // 初期状態（未装備時は null）の検証
            assertNull(getSword.invoke(h), "初期状態での Hero.getSword() の戻り値が null ではありません!");

            // リフレクションで直接フィールドにセットして取得検証
            Sword s = new Sword("はがねの剣");
            Field sword = Hero.class.getDeclaredField("sword");
            sword.setAccessible(true);
            sword.set(h, s);

            assertSame(s, getSword.invoke(h), "Hero.getSword() の戻り値が不正です!");
        } catch (NoSuchMethodException nsme) {
            fail("Heroクラスに getSword() が定義されていない、もしくは public 宣言されていません!");
        } catch (IllegalAccessException iae) {
            fail("Heroクラスの getSword() が public 宣言されていません!");
        } catch (InvocationTargetException ite) {
            fail("getSword() の実行中に例外が発生しました: " + ite.getCause());
        } catch (NoSuchFieldException nsfe) {
            fail("Heroクラスにフィールド sword が定義されていません!");
        }
    }

    /**
     * 課題 11-1 の name / hp 用 getter・setter が維持されているかの検証
     */
    @Test
    public void testBasicAccessors() {
        try {
            Hero h = new Hero();
            Method setName = Hero.class.getMethod("setName", String.class);
            Method getName = Hero.class.getMethod("getName");
            Method setHp = Hero.class.getMethod("setHp", int.class);
            Method getHp = Hero.class.getMethod("getHp");

            setName.invoke(h, "ソウタ");
            setHp.invoke(h, 120);

            assertEquals("ソウタ", getName.invoke(h), "Heroクラスの getName() / setName() が正しく動作していません!");
            assertEquals(120, getHp.invoke(h), "Heroクラスの getHp() / setHp() が正しく動作していません!");
        } catch (NoSuchMethodException nsme) {
            fail("課題 11-1 で作成した getName / setName / getHp / setHp のいずれかが定義されていません!");
        } catch (IllegalAccessException iae) {
            fail("Heroクラスの getter / setter が public 宣言されていません!");
        } catch (InvocationTargetException ite) {
            fail("Heroクラスの getter / setter 実行中に例外が発生しました: " + ite.getCause());
        }
    }
}