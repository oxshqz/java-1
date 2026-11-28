//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main(String[] args) {
    int well = 300;   // 우물 깊이 (cm)
    int up = 55;      // 낮에 올라가는 거리
    int down = 13;    // 밤에 미끄러지는 거리
    int height = 0;   // 현재 높이
    int day = 0;

    while (true) {
        day++;
        height += up;                                   // 낮: 올라감
        System.out.printf("%d일째 낮: %dcm%n", day, height);
        if (height >= well) {                           // 다 올라왔는가?
            break;
        }
        height -= down;                                 // 밤: 미끄러짐
        System.out.printf("%d일째 밤: %dcm%n", day, height);
    }

    System.out.println("달팽이는 " + day + "일째에 우물을 탈출합니다.");
    if (day <= 7) {
        System.out.println("방울꽃이 시들기 전에 곁을 지킬 수 있습니다!");
    } else {
        System.out.println("안타깝게도 방울꽃이 먼저 시들어 버립니다...");
    }
}
