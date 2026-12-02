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
