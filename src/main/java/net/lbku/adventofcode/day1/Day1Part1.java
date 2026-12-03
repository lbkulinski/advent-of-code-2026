void main() {
    var path = Path.of("src/main/resources/day1/input.txt");

    long answer;

    try (Stream<String> lines = Files.lines(path)) {
        answer = lines.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                      .entrySet()
                      .stream()
                      .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                      .limit(3L)
                      .mapToLong(entry -> Long.parseLong(entry.getKey()))
                      .reduce(1, (a, b) -> a * b);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }

    System.out.printf("Answer: %d%n", answer);
}
