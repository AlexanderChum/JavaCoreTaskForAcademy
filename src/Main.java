public class Main {
    public static void main(String[] args) {
        CustomStringBuilder csb = new CustomStringBuilder("yinegvE aynd ogehsoroH");
        System.out.println(csb.toLine());
        csb.reverse();
        System.out.println(csb.toLine());
        csb.append("test");
        System.out.println(csb.toLine());
        csb.undo();
        System.out.println(csb.toLine());
    }
}
