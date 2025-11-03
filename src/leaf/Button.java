package leaf;

import component.AbstractUIComponent;

public class Button extends AbstractUIComponent {
    private String text;
    private String color;

    public Button(String name, String text, int x, int y, int width, int height) {
        super(name, x, y, width, height);
        this.text = text;
        this.color = "blue";
    }

    @Override
    public void render(int depth) {
        if (!visible) return;

        String indent = getIndent(depth);
        System.out.println(indent + "\uD83D\uDD18 Button: " + name +
                " [" + text + "] " + getBoundsString() + " color=" + color);
    }

    @Override
    public void handleClick(int x, int y) {
        if (!visible || !contains(x, y)) return;

        System.out.println("🖱️  버튼 클릭됨: " + name + " (\"" + text + "\")");

        executeAction();
    }

    private void executeAction() {
        System.out.println("   ⚡ " + name + " 액션 실행!");
    }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public String getColor() { return color; }
    public void setColor() { this.color = color; }
}