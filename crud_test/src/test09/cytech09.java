package test09;

public class cytech09 {

	public static void main(String[] args) {
		
        int[][] score = {
            {80, 75, 90, 6},
            {70, 4, 65, 72},
            {88, 92, 1, 77},
            {0, 90, 93, 89},
            {60, 13, 70, 7}
        };

        String[] curriculum = {"国語", "数学", "理科", "社会"};

        for (int i = 0; i < score.length; i++) {
            System.out.println("学生" + (i + 1) + "の点数");

            for (int j = 0; j < score[i].length; j++) {
                System.out.println(curriculum[j] + score[i][j] + "点");
            }
            System.out.println();
        }
    }
}