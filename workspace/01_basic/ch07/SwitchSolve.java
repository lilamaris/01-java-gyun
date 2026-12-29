package ch07;

public class SwitchSolve {
    public static void main(String[] args) {
        // ADMIN일 경우 "관리자 권한" 출력
        // USER일 경우 "일반 사용자" 출력
        // 둘 다 아닐 경우 "권한 없음" 출력
        String role = "ADMIN"; // "ADMIN" 또는 "USER"
        String roleAnswer;

        switch (role) {
            case "ADMIN":
                roleAnswer = "관리자 권한";
                break;
            case "USER":
                roleAnswer = "일반 사용자";
                break;
            default:
                roleAnswer = "권한 없음";
        }

        System.out.println(roleAnswer);

        // SUN, SAT 경우에는 "주말" 출력
        // MON ~ FRI 경우에는 "평일" 출력
        // 그 외에는 "알 수 없음" 출력
        String day = "SUN"; // SUN, MON, TUE, WED, THU, FRI, SAT
        String dayAnswer;

        switch (day) {
            case "SUN":
            case "SAT":
                dayAnswer = "주말";
                break;
            case "MON":
            case "TUE":
            case "WED":
            case "THU":
            case "FRI":
                dayAnswer = "평일";
                break;
            default:
                dayAnswer = "알 수 없음";
        }

        System.out.println(dayAnswer);

        // 1이면 "하나"
        // 2이면 "둘"
        // 나머지는 "기타"
        int number = 2; // 1 또는 2
        String result;

        switch (number) {
            case 1:
                result = "하나";
                break;
            case 2:
                result = "둘";
                break;
            default:
                result = "기타";
        }

        System.out.println(result);

        result = switch (number) {
            case 1 -> "하나";
            case 2 -> "둘";
            default -> "기타";
        };

        System.out.println(result);
    }
}