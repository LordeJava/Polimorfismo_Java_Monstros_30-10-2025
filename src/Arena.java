public class Arena{
    public static void main(String[] args) {
        Monstro Vampi = new Vampiro();
        Monstro Zumbão = new Zumbi();
        Monstro Fantasmatico = new Fantasma();

        System.out.println(Zumbão.ataque());
        System.out.println(Vampi.ataque());
        System.out.println(Fantasmatico.ataque());
    }
}