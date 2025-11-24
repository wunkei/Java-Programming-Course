public class homeworkThree {
    public static void main(String[] args) {
        for (int a1 = 0; a1 <= 16; a1++) { // 一等奖人数
            for (int b2 = 0; b2 <= 25; b2++) { // 二等奖人数
                int c3 = 30 - a1 - b2; // 三等奖人数
                if (c3 < 0)
                    continue;

                int total = 3 * a1 + 2 * b2 + c3;
                if (total == 50) {
                    System.out.println("一等奖人数: " + a1 +
                            ", 二等奖人数: " + b2 +
                            ", 三等奖人数: " + c3);
                }
            }
        }
    }
}
