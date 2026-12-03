void main() {
    Path path = Path.of("src/main/resources/day2/input.txt");

    List<String> programs;

    try {
        programs = Files.readAllLines(path);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }

    List<Character> colors = List.of('r', 'o', 'y', 'g', 'b', 'v');

    for (var program : programs) {
        int distanceTraveled = calculateDistanceTraveled(program, colors);

        System.out.printf("Answer: %d%n", distanceTraveled);
    }
}

int calculateDistanceTraveled(String program, List<Character> colors) {
    int totalDistance = 0;
    int currentIndex = 0;

    for (char color : program.toCharArray()) {
        char currentColor;

        do {
            totalDistance++;

            currentIndex = (currentIndex + 1) % colors.size();

            currentColor = colors.get(currentIndex);
        } while (currentColor != color);
    }

    return totalDistance;
}
