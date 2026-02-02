package ru.courses.geometry;

class PolyLine implements Measurable {
    protected Point[] points; // protected для доступа в наследнике

    public PolyLine(Point... points) {
        this.points = points;
    }

    @Override
    public double getLength() {
        if (points.length < 2) return 0.0;
        double sum = 0;
        for (int i = 0; i < points.length - 1; i++) {
            double dx = points[i + 1].x - points[i].x;
            double dy = points[i + 1].y - points[i].y;
            sum += Math.sqrt(dx * dx + dy * dy);
        }
        return sum;
    }

    @Override
    public String toString() {
        return "Ломаная" + java.util.Arrays.toString(points);
    }
}