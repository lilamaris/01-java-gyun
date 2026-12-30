package ch09;

import java.util.List;
import java.util.Scanner;

// 국어, 영어, 수학 점수를 이용해서 총점과 평균을 계산하시오.
public class ScoreTest {
    public static void main(String[] args) {
        int haruKor = 100, haruEng = 90, haruMath = 85;
        int namuKor = 90, namuEng = 80, namuMath = 75;

        int haruSum = haruKor + haruEng + haruMath;
        double haruAvg = haruSum / 3.;
        haruAvg = Math.round(haruAvg * 10) / 10.;
        System.out.println("하루 총점: " + haruSum);
        System.out.println("하루 평균: " + haruAvg);

        int namuSum = namuKor + namuEng + namuMath;
        double namuAvg = Math.round(namuSum / 3.);
        System.out.println("나무 총점: " + namuSum);
        System.out.println("나무 평균: " + namuAvg);

        int totalSum = haruSum + namuSum;
        double totalAvg = Math.round(totalSum / (3 * 2.));
        System.out.println("전체 총점: " + totalSum);
        System.out.println("전체 평균: " + totalAvg);
    }
}
