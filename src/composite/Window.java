package composite;

import component.AbstractUIComponent;
import component.UIComponent;

import java.util.ArrayList;
import java.util.List;

public class Window extends AbstractUIComponent {
    private List<UIComponent> children;
    private String title;
    private boolean resizable;
    private boolean minimized;

    public Window(String name, String title, int x, int y, int width, int height) {
        super(name, x, y, width, height);
        this.children = new ArrayList<>();
        this.title = title;
        this.resizable = true;
        this.minimized = false;
    }

    @Override
    public void render(int depth) {
        if (!visible) return;

        String indent = getIndent(depth);
        String status = minimized ? "최소화됨" : "정상";

        System.out.println(indent + "🪟 Window: " + name + " \"" + title + "\" " +
                getBoundsString() + " " + status);

        if (!minimized) {
            // 최소화되지 않았을 때만 자식들을 렌더링
            for (UIComponent child : children) {
                child.render(depth + 1);
            }
        }
    }

    @Override
    public void handleClick(int x, int y) {
        if (!visible || !contains(x, y)) return;

        // 타이틀바 클릭 체크 (상단 30px)
        if (y >= this.y && y <= this.y + 30) {
            System.out.println("\uD83E\uDE9F 윈도우 타이틀바 클릭: " + title);
            return;
        }

        if (!minimized) {
            // 자식 컴포넌트들에게 이벤트를 전파
            for (int i = children.size() - 1; i >= 0; i--) {
                UIComponent child = children.get(i);
                if (child.contains(x, y)) {
                    child.handleClick(x, y);
                    break;
                }
            }
        }
    }

    @Override
    public void add(UIComponent component) {
        children.add(component);
        System.out.println("🪟 윈도우 " + title + "에 " + component.getName() + " 추가됨");
    }

    @Override
    public void remove(UIComponent component) {
        if (children.remove(component)) {
            System.out.println("🪟 윈도우 " + title + "에서 " + component.getName() + " 제거됨");
        }
    }

    @Override
    public List<UIComponent> getChildren() {
        return new ArrayList<>(children);
    }

    @Override
    public boolean isComposite() {
        return true;
    }

    // 윈도우 특화 기능들
    public void minimize() {
        minimized = true;
        System.out.println("⬇️  윈도우 최소화: " + title);
    }

    public void restore() {
        minimized = false;
        System.out.println("⬆️  윈도우 복원: " + title);
    }

    public void close() {
        setVisible(false);
        System.out.println("❌ 윈도우 닫힘: " + title);
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public boolean isMinimized() { return minimized; }
}
