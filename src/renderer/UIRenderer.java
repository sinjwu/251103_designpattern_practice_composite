package renderer;

import component.UIComponent;

import java.util.List;

public class UIRenderer {
    public static void renderComponent(UIComponent component) {
        System.out.println("=== UI 렌더링 시작 ===");
        component.render(0);
        System.out.println("=== UI 렌더링 완료 ===\n");
    }

    public static void simulateClick(UIComponent component, int x, int y) {
        System.out.println("\uD83D\uDDB1\uFE0F  클릭 시뮬레이션: (\" + x + \",\" + y + \")");
        component.handleClick(x, y);
        System.out.println();
    }

    public static void showComponentTree(UIComponent component) {
        System.out.println("=== 컴포넌트 트리 구조 ===");
        showComponentTree(component, 0);
        System.out.println();
    }

    private static void showComponentTree(UIComponent component, int depth) {
        String indent = "  ".repeat(depth);
        String type = component.isComposite() ? "📁" : "📄";

        System.out.println(indent + type + " " + component.getName() +
                " (" + component.getClass().getSimpleName() + ")");

        if (component.isComposite()) {
            try {
                List<UIComponent> children = component.getChildren();
                for (UIComponent child : children) {
                    showComponentTree(child, depth + 1);
                }
            } catch (UnsupportedOperationException e) {
                // 자식이 없는 경우 무시
            }
        }
    }

    public static void printComponentStatus(UIComponent component) {
        ComponentStats stats = calculateStats(component);
        System.out.println("=== 컴포넌트 통계 ===");
        System.out.println("총 컴포넌트 수: " + stats.totalComponents);
        System.out.println("단일 컴포넌트: " + stats.leafComponents);
        System.out.println("복합 컴포넌트: " + stats.compositeComponents);
        System.out.println("최대 깊이: " + stats.maxDepth);
        System.out.println();
    }

    private static ComponentStats calculateStats(UIComponent component) {
        return calculateStats(component, 0, new ComponentStats());
    }

    private static ComponentStats calculateStats(UIComponent component, int depth, ComponentStats stats) {
        stats.totalComponents++;
        stats.maxDepth = Math.max(stats.maxDepth, depth);

        if (component.isComposite()) {
            stats.compositeComponents++;
            try {
                List<UIComponent> children = component.getChildren();
                for (UIComponent child : children) {
                    calculateStats(child, depth + 1, stats);
                }
            } catch (UnsupportedOperationException e) {
                // 자식이 없는 경우 무시
            }
        } else {
            stats.leafComponents++;
        }

        return stats;
    }

    private static class ComponentStats {
        int totalComponents = 0;
        int leafComponents = 0;
        int compositeComponents = 0;
        int maxDepth = 0;
    }
}
