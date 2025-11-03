package leaf;

import component.AbstractUIComponent;

public class TextBox extends AbstractUIComponent {
    private String placeholder;
    private String value;
    private boolean editable;

    public TextBox(String name, String placeholder, int x, int y, int width, int height) {
        super(name, x, y, width, height);
        this.placeholder = placeholder;
        this.value = "";
        this.editable = true;
    }

    @Override
    public void render(int depth) {
        if (!visible) return;

        String indent = getIndent(depth);
        String displayText = value.isEmpty() ? "[" + placeholder + "]" : value;
        System.out.println(indent + "\uD83D\uDCDD TextBox: " + name +
                " " + displayText + " " + getBoundsString() +
                " editable=" + editable);
    }

    @Override
    public void handleClick(int x, int y) {
        if (!visible || !contains(x, y)) return;

        if (editable) {
            System.out.println("⌨️  텍스트박스 포커스: " + name);

            // 실제로는 입력 모드로 전환
        } else {
            System.out.println("🔒 읽기 전용 텍스트박스: " + name);
        }
    }

    public void setValue(String value) { this.value = value; }
    public String getValue() { return value; }
    public void setEditable(boolean editable) { this.editable = editable; }
}
