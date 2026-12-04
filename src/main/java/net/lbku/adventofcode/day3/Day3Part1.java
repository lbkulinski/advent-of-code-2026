void main() {
    var path = Path.of("src/main/resources/day3/input.txt");

    List<String> lines;

    try {
        lines = Files.readAllLines(path);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }

    var points = new LinkedHashSet<Point>();

    for (int i = 0; i < lines.size(); i++) {
        char[] characters = lines.get(i).toCharArray();

        for (int j = 0; j < characters.length; j++) {
            if (characters[j] != '#') {
                continue;
            }

            points.add(new Point(i, j));
        }
    }

    int totalSquares = 0;

    for (Point point : points) {
        for (int i = 1; i < lines.size(); i++) {
            var right = new Point(point.x + i, point.y);
            var down = new Point(point.x, point.y + i);
            var diagonal = new Point(point.x + i, point.y + i);

            var squarePoints = Set.of(right, down, diagonal);

            if (points.containsAll(squarePoints)) {
                totalSquares++;
            }
        }
    }

    System.out.printf("Answer: %d%n", totalSquares);
}

record Point(int x, int y) {}
