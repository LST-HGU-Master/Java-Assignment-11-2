# 課題11-2: カプセル化

### 課題の説明
次の手順に従って `Sword` クラスと `Hero` クラスをカプセル化し、`ProgB2.main` メソッドを修正しなさい。

1. **`Sword` クラスのカプセル化とバリデーションの実装**
   * フィールド `name` を **`private`** に変更する。
   * `public` な getter（`getName`）と setter（`setName`）を追加する。
   * コンストラクタ `Sword(String name)` および `setName(String name)` から剣の名前を設定する際、**文字列の長さが 2 文字以下（または `null`）であれば、代わりに `"名無し剣"` を代入する**ようにしなさい（コンストラクタ内から `setName` を呼び出すと処理を共通化できる）。
2. **`Hero` クラスへの `sword` フィールド追加とカプセル化**
   * 課題 11-1 で作成した `Hero` クラスに `private Sword sword;` フィールドを追加し、`public` な getter（`getSword`）と setter（`setSword`）を追加しなさい。
3. **`ProgB2.main` メソッドの修正**
   * カプセル化後も実行例と同じ結果が得られるように、フィールドへの直接アクセスをすべてメソッド呼び出しに書き換えなさい。

> **【重要】コンパイルに関する注意**
> この課題では、`Sword` クラスと `Hero` クラスのフィールドを `private` に変更したあと、`ProgB2.main()` 内の直接アクセス（`h.name`, `h.hp`, `h.sword`, `h.sword.name`）をすべてメソッド呼び出しに書き換えないと、プロジェクト全体がコンパイルエラーとなり**全ての自動テストが失敗**します。

---

#### 【追加・変更するメソッドの仕様】

**`Sword` クラス（すべて `public`）**

| メソッド / コンストラクタ | 引数のリスト | 戻り値 | 処理内容 |
| :--- | :--- | :--- | :--- |
| `Sword`（コンストラクタ） | `String name` | - | `name` が `null` または 2文字以下なら `"名無し剣"`、それ以外は引数の値をフィールド `name` に設定する |
| `getName` | なし | `String` | フィールド `name` の値を返す |
| `setName` | `String name` | `void` | `name` が `null` または 2文字以下なら `"名無し剣"`、それ以外は引数の値をフィールド `name` に代入する |

**`Hero` クラスに追加するメソッド（課題 11-1 のメソッドに加えて実装・すべて `public`）**

| メソッド名 | 引数のリスト | 戻り値 | 処理内容 |
| :--- | :--- | :--- | :--- |
| `getSword` | なし | `Sword` | フィールド `sword` の参照を返す |
| `setSword` | `Sword sword` | `void` | 引数で受け取った `Sword` オブジェクトをフィールド `sword` に代入する |

---

### 提出・編集対象ファイル

| ファイル名 | 扱い | 内容 |
| :--- | :--- | :--- |
| `Sword.java` | **編集・提出対象** | `name` の `private` 化、長さチェック付きコンストラクタ・`setName` および `getName` の実装。 |
| `Hero.java` | **編集・提出対象** | 課題 11-1 の内容に加え、`private Sword sword;` と `getSword` / `setSword` を追加する。 |
| `ProgB2.java` | **編集・提出対象** | フィールドへの直接代入・参照を setter / getter の呼び出しに変更する。 |

---

### Swordクラス（変更前）
```java
public class Sword
{
    String name; // 剣の名前

    public Sword(String name)
    {
        this.name = name;
    }
}
```
### Heroクラス（参考：カプセル化前の`Hero`クラスに`Sword`型変数`sword`を追加した状態）
```java
public class Hero
{
    String name = "??";
    int hp = 0;
    Sword sword;

    public void run()
    {
        System.out.println(this.name + "は逃げ出した！");
    }
}
```

### ProgB2クラス（指示にあるカプセル化やフィールドの追加後も同様の結果が得られるように変更する）
```java
public class ProgB2 {
    public static void main(String[] args) {
        Hero h = new Hero();
        h.name = "ソウタ";
        h.hp = 120;

        System.out.println("勇者" + h.name + " (HP:" + h.hp + ") が誕生した！");

        Sword sword = new Sword("はがねの剣");
        h.sword = sword;

        System.out.println("勇者は" + h.sword.name + "を装備した！");
    }
}

```

### 実行例
```
勇者ソウタ (HP:120) が誕生した！
勇者ははがねの剣を装備した！
```