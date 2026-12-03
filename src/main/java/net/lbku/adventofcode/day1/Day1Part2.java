void main() {
    var path = Path.of("src/main/resources/day1/input.txt");

    List<String> lines;

    try {
        lines = Files.readAllLines(path);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }

    var idsToCounts = new HashMap<Long, Long>();

    for (var line : lines) {
        long id = Long.parseUnsignedLong(line);

        idsToCounts.compute(id, (_, v) -> v == null ? 1 : v + 1);
    }

    var queue = new PriorityQueue<Map.Entry<Long, Long>>(idsToCounts.size(), Map.Entry.comparingByValue());

    queue.addAll(idsToCounts.entrySet());

    long answer = 1L;

    for (int i = 0; i != 3; i++) {
        var element = queue.poll();

        if (element == null) {
            throw new IllegalStateException("null element found in queue");
        }

        answer *= element.getKey();
    }

    System.out.printf("Answer: %d%n", answer);
}
