import java.util.ArrayList;
import java.util.List;

void main() {

    List<Person> register = new ArrayList<>();

    register.add(new Person("Anna", 1990));
    register.add(new Person("Berit", 1955));
    register.add(new Person("Carl", 2005));
    register.add(new Person("David", 1982));

    Boolean on = true;
    while (on) {
        int val = -1;

        IO.println("""
                    1.Lägg till
                    2.Söka
                    3.Ta bort
                    4.Avsluta
                """);
        try {
            val = Integer.parseInt(IO.readln("Välj ett Alt (1-4): ").trim());
        } catch (Exception e) {
            IO.println("FEL: " + e.getMessage());
        }

        switch (val) {
            case 1:
                IO.println("Lägg Till");
                String namn;
                int år;
                while (true) {
                    try {
                        namn = IO.readln("Ange Namn: ").trim();
                        if (namn == null || namn.isBlank())
                            throw new IllegalArgumentException("Ogiligt namn");
                        break;
                    } catch (Exception e) {
                        IO.println("FEL: " + e.getMessage());
                    }
                }
                while (true) {
                    try {
                        år = Integer.parseInt(IO.readln("Ange Födelsår: ").trim());
                        break;
                    } catch (Exception e) {
                        IO.println("FEL: " + e.getMessage());
                    }
                }

                register.add(new Person(namn, år));
                break;

            case 2:
                IO.println("söka");
                namn = IO.readln("Ange sökta namnet: ");
                for (Person p : register) {
                    if (p.getNamn().equalsIgnoreCase(namn)) {
                        IO.println(p);
                        break;
                    }
                }

                break;

            case 3:
                IO.println("Ta bort");
                namn = IO.readln("Ange namnet som raderas: ");
                for (Person p : register) {
                    if (p.getNamn().equalsIgnoreCase(namn)) {
                        register.remove(p);
                        IO.println(p + " raderas");
                        break;
                    }
                }

                break;

            case 4:
                IO.println("Avslutar");
                on = false;
                break;

            default:
                IO.println("Ogiltigt alt");
                break;
        }
    }
}
