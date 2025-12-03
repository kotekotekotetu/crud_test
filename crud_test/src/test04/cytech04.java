package test04;

import java.time.Instant;

public class cytech04 {

	public static void main(String[] args) {
		
        long epochSeconds = Instant.now().getEpochSecond();

        System.out.println("現在のエポック秒: " + epochSeconds);

        int mod = (int)(epochSeconds % 2);

        switch (mod) {
            case 0:
                System.out.println("偶数です");
                break;

            case 1:
                System.out.println("奇数です");
                break;

        }
    }

}
