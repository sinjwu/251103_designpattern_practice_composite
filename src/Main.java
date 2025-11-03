import composite.Panel;
import composite.Window;
import leaf.Button;
import leaf.Label;
import leaf.TextBox;
import renderer.UIRenderer;

public class Main {
    public static void main(String[] args) {
        System.out.println("\uD83D\uDDBC\uFE0F  Composite 패턴 GUI 시스템 실습\n");

        // demonstrateBasicComponents();

        // demonstrateComplexGUI();

        demonstrateDynamicManipulation();
    }

    private static void demonstrateBasicComponents() {
        System.out.println("=== 1. 기본 컴포넌트 생성 및 렌더링 ===");

        Button button = new Button("btnSave", "저장", 10, 10, 80, 30);
        Label label = new Label("lblTitle", "제목", 10, 50, 100, 200);
        TextBox textBox = new TextBox("txtName", "이름을 입력하세요", 10, 80, 200, 25);

        System.out.println("개별 컴포넌트 렌더링:");
        button.render(0);
        label.render(0);
        textBox.render(0);
        System.out.println();

        Panel simplePanel = new Panel("pnlSimple", 0, 0, 300, 150);
        simplePanel.add(button);
        simplePanel.add(label);
        simplePanel.add(textBox);

        System.out.println("패널로 묶은 후 렌더링:");
        UIRenderer.renderComponent(simplePanel);
    }

    private static void demonstrateComplexGUI() {
        System.out.println("=== 2. 복잡한 GUI 구조 생성 ===");

        Window mainWindow = new Window("wndMain", "사용자 관리 시스템", 100, 100, 800, 600);

        Panel headerPanel = new Panel("pnlHeader", 10, 40, 780, 60);
        headerPanel.setBackgroundColor("lightblue");

        Label titleLabel = new Label("lblMainTitle", "사용자 관리 시스템", 20, 20, 200, 25);
        Button logoutBtn = new Button("btnLogout", "로그아웃", 680, 15, 80, 30);

        headerPanel.add(titleLabel);
        headerPanel.add(logoutBtn);

        Panel leftPanel = new Panel("pnlLeft", 10, 110, 200, 480);
        leftPanel.setBackgroundColor("lightgray");

        Button usersBtn = new Button("btnUsers", "사용자 목록", 10, 10, 180, 35);
        Button groupsBtn = new Button("btnGroups", "그룹 관리", 10, 55, 180, 35);
        Button settingsBtn = new Button("btnSettings", "설정", 10, 100, 180, 35);

        leftPanel.add(usersBtn);
        leftPanel.add(groupsBtn);
        leftPanel.add(settingsBtn);

        Panel rightPanel = new Panel("pnlRight", 220, 110, 570, 480);
        rightPanel.setBackgroundColor("white");

        Panel formPanel = new Panel("pnlForm", 20, 20, 530, 200);

        Label nameLabel = new Label("lblName", "이름:", 10, 10, 50, 20);
        TextBox nameText = new TextBox("txtName", "이름 입력", 70, 10, 200, 25);

        Label emailLabel = new Label("lblEmail", "이메일:", 10, 45, 50, 20);
        TextBox emailText = new TextBox("txtEmail", "이메일 입력", 70, 45, 200, 25);

        Button saveBtn = new Button("btnSave", "저장", 70, 80, 80, 30);
        Button cancelBtn = new Button("btnCancel", "취소", 160, 80, 80, 30);

        formPanel.add(nameLabel);
        formPanel.add(nameText);
        formPanel.add(emailLabel);
        formPanel.add(emailText);
        formPanel.add(saveBtn);
        formPanel.add(cancelBtn);

        rightPanel.add(formPanel);

        mainWindow.add(headerPanel);
        mainWindow.add(leftPanel);
        mainWindow.add(rightPanel);

        UIRenderer.renderComponent(mainWindow);
        UIRenderer.showComponentTree(mainWindow);
        // UIRenderer.printComponentStats(mainWindow);
    }

    private static void demonstrateDynamicManipulation() {
        System.out.println("=== 3. 동적 컴포넌트 조작 ===");

        Panel dynamicPanel = new Panel("pnlDynamic", 0, 0, 400, 300);

        Button btn1 = new Button("btn1", "버튼 1", 10, 10, 80, 30);
        Button btn2 = new Button("btn2", "버튼 2", 100, 10, 80, 30);

        dynamicPanel.add(btn1);
        dynamicPanel.add(btn2);

        System.out.println("초기 상태:");
        UIRenderer.renderComponent(dynamicPanel);

        Button btn3 = new Button("btn3", "새 버튼", 190, 10, 80, 30);
        TextBox textBox = new TextBox("txt1", "동적 텍스트박스", 10, 50, 200, 25);

        dynamicPanel.add(btn3);
        dynamicPanel.add(textBox);

        System.out.println("컴포넌트 추가 후:");
        UIRenderer.renderComponent(dynamicPanel);

        dynamicPanel.remove(btn2);

        System.out.println("btn2 제거 후:");
        UIRenderer.renderComponent(dynamicPanel);

        Panel nestedPanel = new Panel("pnlNested", 10, 90, 380, 100);
        nestedPanel.setBackgroundColor("yellow");

        Label nestedLabel = new Label("lblNested", "중첩된 패널", 10, 10, 100, 20);
        Button nestedBtn = new Button("btnNested", "중첩 버튼", 10, 40, 100, 30);

        nestedPanel.add(nestedLabel);
        nestedPanel.add(nestedBtn);

        dynamicPanel.add(nestedPanel);

        System.out.println("중첩 패널 추가 후:");
        UIRenderer.renderComponent(dynamicPanel);
    }
}