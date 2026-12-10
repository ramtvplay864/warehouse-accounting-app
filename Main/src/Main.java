void main() {
    Scanner sc = new Scanner(System.in);
    while (sc.hasNextLine()) {
        String line = sc.nextLine().trim();
        if (line.isEmpty()) {
            continue;
        }
        String[] parts = line.split("\\s+");
        String command = parts[0];
        switch (command) {
            case "CREATE" -> {
                try {
                    Storage.create(parts[1], parts[2], Double.parseDouble(parts[3]), Integer.parseInt(parts[4]));
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
            case "DELETE" -> {
                try {
                    Storage.delete(Long.parseLong(parts[1]));
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
            case "ADD" -> {
                try {
                    Storage.add(Long.parseLong(parts[1]), Integer.parseInt(parts[2]));
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
            case "REMOVE" -> {
                try {
                    Storage.remove(Long.parseLong(parts[1]), Integer.parseInt(parts[2]));
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
            case "EXIT" -> {
                System.out.println("* Программа завершена.");
                System.exit(0);
            }
            default -> System.out.println("*! Введите правильную команду.");
        }
    }
}

/*
case "BOOK" -> {
                try {
                    Seat.book(parts[1], Integer.parseInt(parts[2]), Integer.parseInt(parts[3]));
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
 */