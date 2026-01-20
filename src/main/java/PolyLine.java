import java.util.ArrayList;
import java.util.List;

public class PolyLine {
    private List<Point> points;

    // Конструктор без параметров
    public PolyLine() {
        this.points = new ArrayList<>();
    }

    // Конструктор с начальным набором точек
    public PolyLine(Point... initialPoints) {
        this.points = new ArrayList<>();
        for (Point p : initialPoints) {
            if (p != null) {
                this.points.add(p);
            }
        }
    }

    // Добавление точки
    public void addPoint(Point point) {
        if (point != null) {
            points.add(point);
        }
    }

    // Получение массива линий
    public Line[] getLines() {
        if (points.size() < 2) {
            return new Line[0];
        }
        Line[] lines = new Line[points.size() - 1];
        for (int i = 0; i < points.size() - 1; i++) {
            lines[i] = new Line(points.get(i), points.get(i + 1));
        }
        return lines;
    }

    // Получение длины ломаной
    public double getLength() {
        double total = 0.0;
        for (int i = 0; i < points.size() - 1; i++) {
            double dx = points.get(i + 1).x - points.get(i).x;
            double dy = points.get(i + 1).y - points.get(i).y;
            total += Math.sqrt(dx * dx + dy * dy);
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Линия [");
        for (int i = 0; i < points.size(); i++) {
            if (i > 0) sb.append(",");
            sb.append(points.get(i));
        }
        sb.append("]");
        return sb.toString();
    }
}