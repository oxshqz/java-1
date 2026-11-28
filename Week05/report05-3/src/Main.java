//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    int totalSeconds = 54321;

    int hours = totalSeconds / 3600;        // 몇 시간인지
    int remain = totalSeconds % 3600;       // 시간을 빼고 남은 초
    int minutes = remain / 60;              // 몇 분인지
    int seconds = remain % 60;              // 최종 남은 초

    System.out.println(totalSeconds + " 초 = " + hours + " 시간 " + minutes + " 분 " + seconds + " 초");
}