class ClosedPolyLine extends PolyLine {
    public ClosedPolyLine(Point... points) {
        super(points);
    }

    @Override
    public double length() {
        if (points.length < 2) {
            return 0.0;
        }
        double openLength = super.length();
        Point first = points[0];
        Point last = points[points.length - 1];
        double len1 = last.x - first.x;
        double len2 = last.y - first.y;
        double closingSegment = Math.sqrt(len1 * len1 + len2 * len2);
        return openLength + closingSegment;
    }
}