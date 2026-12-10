void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("""
            * Складской учёт товаров
            Доступные команды:
            > CREATE <имя> <категория> <цена> <количество> — добавить товар
            > DELETE <ID> — удалить товар
            > LIST FULL — показать все товары
            > LIST CATEGORY <категория> — показать все товары одной категории
            > TEST <n> — заполнить склад n-числом случайных товаров (для разработчиков)
            > EXIT — выход"""
    );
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
            case "INFO" -> {
                try {
                    Storage.info(Long.parseLong(parts[1]));
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
            case "TEST" -> {
                try {
                    Storage.test(Integer.parseInt(parts[1]));
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
            case "LIST" -> {
                try {
                    if (parts[1].equals("FULL")) {
                        Storage.listFull();
                    } else if (parts[1].equals("CATEGORY")) {
                        Storage.listCategory(parts[2]);
                    }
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