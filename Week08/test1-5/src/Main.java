
void main() {
    Scanner keyboard = new Scanner(System.in);
    int purchase, count, member;
    boolean blacklist, vip;

    System.out.println("**** VIP 고객 검사 ****");
    System.out.print("\t\t총 구매 금액(원) : ");
    purchase = keyboard.nextInt();
    System.out.print("\t\t구매 횟수 : ");
    count = keyboard.nextInt();
    System.out.print("\t\t가입 기간(년) : ");
    member = keyboard.nextInt();
    System.out.print("\t\t블랙리스트 (예 = Y, 아니오 = N) : ");
    blacklist = (keyboard.next().charAt(0) == 'Y');

    vip = ((purchase >= 2000000 && count >= 20) || member >= 5) && !blacklist;

    System.out.printf("\t\tVIP 고객 : %b\n", vip);
}