package leaf;

import component.AbstractUIComponent;

public class Label extends AbstractUIComponent {
    private String text;
    private String fontSize;

    public Label(String name, String text, int x, int y, int width, int height) {
        super(name, x, y, width, height);
        this.text = text;
        this.fontSize = "12px";
    }

    @Override
    public void render(int depth) {
        if (!visible) return;

        String indent = getIndent(depth);
        System.out.println(indent + "\uD83C\uDFF7\uFE0F  Label: " + name +
                " [" + text + "] " + getBoundsString() +
                " font=" + fontSize);
    }

    @Override
    public void handleClick(int x, int y) {
        if (!visible || !contains(x, y)) return;
        System.out.println("\uD83D\uDCDD 레이블 선택됨: " + name + " (\"" + text + "\")");
    }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
}
