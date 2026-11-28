void main() {
    Scanner keyboard = new Scanner(System.in);
    boolean id, password, exemployee, enter;

    System.out.println("**** 회사 보안 시스템 출입 검사 ****");
    System.out.print("\t\t직원 ID 등록 (예 = Y, 아니오 = N) : ");
    id = (keyboard.next().charAt(0) == 'Y');
    System.out.print("\t\t비밀번호 인증 성공 (예 = Y, 아니오 = N) : ");
    password = (keyboard.next().charAt(0) == 'Y');
    System.out.print("\t\t퇴사자 (예 = Y, 아니오 = N) : ");
    exemployee = (keyboard.next().charAt(0) == 'Y');

    enter = id && password && !exemployee;

    System.out.printf("\t\t출입 허가 : %b\n", enter); //
}