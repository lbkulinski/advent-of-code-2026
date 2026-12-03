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
        String reorderedProgram = reorderProgram(program, colors);

        int distanceTraveled = calculateDistanceTraveled(reorderedProgram, colors);

        System.out.printf("Answer: %d%n", distanceTraveled);
    }
}

String reorderProgram(String program, List<Character> colors) {
    if (program.isBlank()) {
        return "";
    }

    var colorsToIndices = new HashMap<Character, Set<Integer>>();

    char[] programColors = program.toCharArray();

    for (int i = 0; i < programColors.length; i++) {
        char color = programColors[i];

        var indices = colorsToIndices.computeIfAbsent(color, _ -> new HashSet<>());

        indices.add(i);
    }

    StringBuilder stringBuilder = new StringBuilder();

    int currentIndex = 0;

    do {
        char color = colors.get(currentIndex);

        Set<Integer> indices = colorsToIndices.get(color);

        if (indices != null) {
            stringBuilder.repeat(String.valueOf(color), indices.size());
        }

        currentIndex = Math.floorMod(currentIndex - 1, colors.size());
    } while (currentIndex != 0);

    return stringBuilder.toString();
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
