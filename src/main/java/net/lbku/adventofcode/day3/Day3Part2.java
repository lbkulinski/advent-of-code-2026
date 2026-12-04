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
            for (int j = 0; j < lines.size(); j++) {
                var rightDown = new Point(point.x + i, point.y + j);
                var downLeft = new Point(rightDown.x - j, rightDown.y + i);
                var leftUp = new Point(downLeft.x - i, downLeft.y - j);

                var squarePoints = Set.of(rightDown, leftUp, downLeft);

                if (points.containsAll(squarePoints)) {
                    totalSquares++;
                }
            }
        }
    }

    System.out.printf("Answer: %d%n", totalSquares);
}

record Point(int x, int y) {}
