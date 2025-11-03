package composite;

import component.AbstractUIComponent;
import component.UIComponent;

import java.util.ArrayList;
import java.util.List;

public class Panel extends AbstractUIComponent {
    private List<UIComponent> children;
    private String backgroundColor;
    private String borderStyle;

    public Panel(String name, int x, int y, int width, int height) {
        super(name, x, y, width, height);
        this.children = new ArrayList<>();
        this.backgroundColor = "white";
        this.borderStyle = "solid";
    }

    @Override
    public void render(int depth) {
        if (!visible) return;

        String indent = getIndent(depth);
        System.out.println(indent + "📦 Panel: " + name + " " + getBoundsString() +
                " bg=" + backgroundColor + " border=" + borderStyle +
                " children=" + children.size());

        for (UIComponent child: children) {
            child.render(depth + 1);
        }
    }

    @Override
    public void handleClick(int x, int y) {
        if (!visible || !contains(x, y)) return;

        System.out.println("📦 패널 클릭: " + name + " at (" + x + "," + y + ")");

        for (int i = children.size() - 1; i >= 0; i--) {
            UIComponent child = children.get(i);
            if (child.contains(x, y)) {
                child.handleClick(x, y);
                break;
            }
        }
    }

    @Override
    public void add(UIComponent component) {
        children.add(component);
        System.out.println("➕ " + name + "에 " + component.getName() + " 추가됨");
    }

    @Override
    public void remove(UIComponent component) {
        if (children.remove(component)) {
            System.out.println("➖ " + name + "에서 " + component.getName() + " 제거됨");
        }
    }

    @Override
    public List<UIComponent> getChildren() {
        return new ArrayList<>(children);
    }

    @Override
    public boolean isComposite() { return true; }

    public void clear() {
        children.clear();
        System.out.println("🗑️  " + name + "의 모든 자식 컴포넌트 제거됨");
    }

    public int getChildCount() { return children.size(); }
    public UIComponent findChild(String name) {
        for (UIComponent child : children) {
            if (child.getName().equals(name)) {
                return child;
            }

            if (child.isComposite()) {
                try {
                    List<UIComponent> grandChildren = child.getChildren();
                    for (UIComponent grandChild : grandChildren) {
                        if (grandChild.getName().equals(name)) {
                            return grandChild;
                        }
                    }
                } catch (UnsupportedOperationException e) {
                    // 자식이 없는 경우 무시
                }
            }
        }
        return null;
    }

    public String getBackgroundColor() { return backgroundColor; }
    public void setBackgroundColor(String backgroundColor) { this.backgroundColor = backgroundColor; }
}

