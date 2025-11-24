public class homeworkFour {
    public static void main(String[] args) {
        int n = 15;
        int[] f = new int[n + 1];
        f[0] = 1;
        for (int i = 1; i <= n; i++) {
            f[i] = (i >= 1 ? f[i - 1] : 0)
                 + (i >= 3 ? f[i - 3] : 0);
        }
        System.out.println("共 " + f[n] + " 种走法");
    }
}
