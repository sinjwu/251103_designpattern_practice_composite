package component;

import java.util.List;

public interface UIComponent {
    String getName();
    void setName(String name);

    int getX();
    int getY();
    int getWidth();
    int getHeight();
    void setBounds(int x, int y, int width, int height);

    boolean isVisible();
    void setVisible(boolean visible);

    void render(int depth);

    void handleClick(int x, int y);

    default void add(UIComponent component) {
        throw new UnsupportedOperationException(getName() + "은(는) 자식 컴포넌트를 가질 수 없습니다.");
    }

    default void remove(UIComponent component) {
        throw new UnsupportedOperationException(getName() + "은(는) 자식 컴포넌트를 가질 수 없습니다.");
    }

    default List<UIComponent> getChildren() {
        throw new UnsupportedOperationException(getName() + "은(는) 자식 컴포넌트를 가질 수 없습니다.");
    }

    default boolean isComposite() { return false; }

    default boolean contains(int x, int y) {
        return x>= getX() && x <= getX() + getWidth() && y >= getY() && y <= getY() + getHeight();
    }
}