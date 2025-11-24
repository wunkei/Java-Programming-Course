public class BugTester {
    public static void main(String[] args) {
        Bug bug = new Bug(10); // 从位置10开始
        System.out.println("初始位置：" + bug.getPosition());

        bug.move();
        System.out.println("移动后位置：" + bug.getPosition());

        bug.turn();
        bug.move();
        System.out.println("转身并移动后位置：" + bug.getPosition());

        bug.move();
        System.out.println("再次移动后位置：" + bug.getPosition());

        bug.turn();
        bug.move();
        System.out.println("再次转身并移动后位置：" + bug.getPosition());
    }
}
