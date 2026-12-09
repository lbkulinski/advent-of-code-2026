void main() {
    Path path = Path.of("src/main/resources/day4/sample.txt");

    int totalInstructions = 0;

    try (BufferedReader reader = Files.newBufferedReader(path)) {
        String barcode = reader.readLine();

        while (barcode != null) {
            int minInstructions = calcMinInstructions(barcode);

            totalInstructions += minInstructions;

            barcode = reader.readLine();
        }
    } catch (IOException e) {
        throw new RuntimeException(e);
    }

    System.out.printf("Answer: %d%n", totalInstructions);
}

int calcMinInstructions(String barcode) {
    if (barcode.isBlank()) {
        return 0;
    }

    String trimmedBarcode = trimWildcards(barcode);

    var colors = new HashSet<String>();

    for (int i = 0; i < trimmedBarcode.length(); i++) {
        char color = trimmedBarcode.charAt(i);

        String colorString = color == '?'
            ? "?%d".formatted(i)
            : String.valueOf(color);

        colors.add(colorString);
    }

    System.out.printf("Barcode: %s, trimmed: %s, colors: %s%n", barcode, trimmedBarcode, colors);

    return colors.size();
}

String trimWildcards(String barcode) {
    int startIndex = 0;

    while (startIndex < barcode.length() && barcode.charAt(startIndex) == '?') {
        startIndex++;
    }

    int endIndex = barcode.length() - 1;

    while (endIndex >= 0 && barcode.charAt(endIndex) == '?') {
        endIndex--;
    }

    if (endIndex < startIndex) {
        return "?";
    }

    String trimmedBarcode = barcode.substring(startIndex, endIndex + 1);

    return collapseWildcards(trimmedBarcode);
}

String collapseWildcards(String barcode) {
    StringBuilder stringBuilder = new StringBuilder();

    char previousColor = ' ';

    for (int i = 0; i < barcode.length(); i++) {
        char color = barcode.charAt(i);

        if (color == '?' && previousColor == '?') {
            continue;
        }

        stringBuilder.append(color);

        previousColor = color;
    }

    return stringBuilder.toString();
}
