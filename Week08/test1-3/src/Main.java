void main() {
    Scanner keyboard = new Scanner(System.in);
    int age, license;
    boolean drunk, rent;

    System.out.println("**** 차량 렌트 가능 검사 ****");
    System.out.print("\t\t나이 : ");
    age = keyboard.nextInt();
    System.out.print("\t\t운전면허 취득 후 경과 년수 : ");
    license = keyboard.nextInt();
    System.out.print("\t\t음주운전 전력 (있음 = Y, 없음 = N) : ");
    drunk = (keyboard.next().charAt(0) == 'Y');

    rent = age >= 21 && license >= 1 && !drunk;

    System.out.printf("\t\t차량 렌트 가능 : %b\n", rent); //
}