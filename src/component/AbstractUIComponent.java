package component;

public abstract class AbstractUIComponent implements UIComponent {
    protected String name;
    protected int x, y, width, height;
    protected boolean visible = true;

    public AbstractUIComponent(String name, int x, int y, int width, int height) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public String getName() { return name; }

    @Override
    public void setName(String name) { this .name = name; }

    @Override
    public int getX() { return x; }

    @Override
    public int getY() { return y; }

    @Override
    public int getWidth() { return width; }

    @Override
    public int getHeight() { return height; }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public boolean isVisible() { return visible; }

    @Override
    public void setVisible(boolean visible) { this.visible = visible; }

    protected String getIndent(int depth) {
        return "  ".repeat(depth);
    }

    protected  String getBoundsString() {
        return String.format("(%d,%d,%dx%d", x, y, width, height);
    }
}
