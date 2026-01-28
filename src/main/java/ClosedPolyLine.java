class ClosedPolyLine extends PolyLine {
    public ClosedPolyLine(Point... points) {
        super(points); // Передаём точки без дублирования первой в конце
    }

    @Override
    public double length() {
        // Если точек нет или одна — длина 0 (замыкание не добавляет длины)
        if (points.length < 2) {
            return 0.0;
        }
        // Переиспользуем расчёт длины открытой ломаной из суперкласса
        double openLength = super.length();
        // Добавляем длину сегмента от последней точки к первой
        Point first = points[0];
        Point last = points[points.length - 1];
        double len1 = last.x - first.x;
        double len2 = last.y - first.y;
        double closingSegment = Math.sqrt(len1 * len1 + len2 * len2);
        return openLength + closingSegment;
    }
}