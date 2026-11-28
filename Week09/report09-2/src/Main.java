//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main(String[] args) {
    int total = 37;   // 전체 마리 수
    int legs = 102;   // 전체 다리 수

    // 1) for문
    System.out.println("[for문]");
    for (int chicken = 0; chicken <= total; chicken++) {
        int dog = total - chicken;
        if (chicken * 2 + dog * 4 == legs) {
            System.out.println("닭: " + chicken + "마리, 개: " + dog + "마리");
        }
    }

    // 2) while문
    System.out.println("[while문]");
    int chicken = 0;
    while (chicken <= total) {
        int dog = total - chicken;
        if (chicken * 2 + dog * 4 == legs) {
            System.out.println("닭: " + chicken + "마리, 개: " + dog + "마리");
        }
        chicken++;
    }

    // 3) do-while문
    System.out.println("[do-while문]");
    chicken = 0;
    do {
        int dog = total - chicken;
        if (chicken * 2 + dog * 4 == legs) {
            System.out.println("닭: " + chicken + "마리, 개: " + dog + "마리");
        }
        chicken++;
    } while (chicken <= total);
}

