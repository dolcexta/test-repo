package ru.courses.geometry;

class ClosedPolyLine extends PolyLine {
    public ClosedPolyLine(Point... points) {
        super(points);
    }

    @Override
    public double getLength() {
        if (points.length < 2) return 0.0;
        double openLength = super.getLength();
        double dx = points[0].x - points[points.length - 1].x;
        double dy = points[0].y - points[points.length - 1].y;
        double closingSegment = Math.sqrt(dx * dx + dy * dy);
        return openLength + closingSegment;
    }

    @Override
    public String toString() {
        return "Замкнутая ломаная" + java.util.Arrays.toString(points);
    }
}
