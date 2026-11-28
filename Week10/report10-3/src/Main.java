//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main(String[] args) {
    java.util.Scanner keyboard = new java.util.Scanner(System.in);
    int[] num = new int[13];
    int[] weight = {2, 3, 4, 5, 6, 7, 8, 9, 2, 3, 4, 5};
    String jumin;
    String gender;
    int sum = 0;
    int check;
    int k = 0;

    System.out.print("주민등록번호 입력 (예: 660510-1321611) : ");
    jumin = keyboard.nextLine();

    if (jumin.length() != 14 || jumin.charAt(6) != '-') {
        System.out.println("ERROR : 주민등록번호 형식이 올바르지 않습니다.");
        return;
    }

    for (int i = 0; i < jumin.length(); i++) {
        char ch = jumin.charAt(i);
        if (ch >= '0' && ch <= '9') {
            num[k] = ch - '0';
            k++;
        } else if (ch != '-') {
            System.out.println("ERROR : 숫자만 입력하세요.");
            return;
        }
    }

    for (int i = 0; i < weight.length; i++)
        sum += num[i] * weight[i];

    check = 11 - (sum % 11);
    if (check >= 10)
        check -= 10;

    switch (num[6]) {
        case 9: gender = "1800 ~ 1899년에 태어난 남성"; break;
        case 0: gender = "1800 ~ 1899년에 태어난 여성"; break;
        case 1: gender = "1900 ~ 1999년에 태어난 남성"; break;
        case 2: gender = "1900 ~ 1999년에 태어난 여성"; break;
        case 3: gender = "2000 ~ 2099년에 태어난 남성"; break;
        case 4: gender = "2000 ~ 2099년에 태어난 여성"; break;
        case 5: gender = "1900 ~ 1999년에 태어난 외국인 남성"; break;
        case 6: gender = "1900 ~ 1999년에 태어난 외국인 여성"; break;
        case 7: gender = "2000 ~ 2099년에 태어난 외국인 남성"; break;
        default: gender = "2000 ~ 2099년에 태어난 외국인 여성"; break;
    }

    System.out.println("가중치 합계 : " + sum);
    System.out.println("나머지 : " + (sum % 11));
    System.out.println("계산한 검증 코드 : " + check);
    System.out.println("입력한 검증 코드 : " + num[12]);
    System.out.println("성별 : " + gender);

    if (check == num[12])
        System.out.println("결과 : 올바른 주민등록번호입니다.");
    else
        System.out.println("결과 : 잘못된 주민등록번호입니다.");
}
