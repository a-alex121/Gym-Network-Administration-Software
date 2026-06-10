import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InterfataConsola {
    private final Scanner scanner;
    private final SaliFitnessService salaService;

    public InterfataConsola(SaliFitnessService salaService) {
        this.scanner = new Scanner(System.in);
        this.salaService = salaService;
    }

    public void pornesteAplicatia() {
        while (true) {
            System.out.println("\n=== SELECTARE PLATFORMA ===");
            System.out.println("1. Aplicatie Client (Web/Mobile)");
            System.out.println("2. Terminal Receptie");
            System.out.println("3. Panou Administrare (Manager)");
            System.out.println("4. Opreste Sistemul");
            System.out.print("Unde vrei sa intri? (1/2/3/4): ");

            String optiune = scanner.nextLine();

            switch (optiune) {
                case "1":
                    mockLogin("Client");
                    meniuClient();
                    break;
                case "2":
                    mockLogin("Receptioner");
                    meniuReceptioner();
                    break;
                case "3":
                    mockLogin("Manager");
                    meniuManager();
                    break;
                case "4":
                    System.out.println("Sistem oprit!");
                    scanner.close();
                    return; //
                default:
                    System.out.println("Optiune invalida!");
            }
        }
    }

    private void mockLogin(String rol) {
        System.out.println("\n[Sistem de Autentificare - " + rol + "]");
        System.out.print("Apasa ENTER pentru a te loga automat (urmeaza sa fac si logarea) ");
        scanner.nextLine();
        System.out.println("Autentificare reusita ca " + rol + "!\n");
    }

    private void meniuClient() {

        Client clientLogat = new Client(
                "System",
                "Default",
                "0000000000000",
                "0700000000",
                "system@salut.com",
                "01-05-2026",
                null,
                "testare",
                true
        );

        while (true) {
            System.out.println("\n--- APLICATIE CLIENT ---");
            System.out.println("Salut, " + clientLogat.getNume() + " " + clientLogat.getPrenume() + "!");

            if (clientLogat.getAbonament() != null) {
                System.out.println("Status: Esti membru activ!");
            } else {
                System.out.println("Status: Nu ai niciun abonament activ.");
            }

            System.out.println("--------------------------------");
            System.out.println("1. Cumpara Abonament Online");
            System.out.println("2. Vezi Programul Claselor");
            System.out.println("3. Fa o rezervare (Clasa/PT)");
            System.out.println("4. Delogare");
            System.out.print("Alege optiunea: ");

            String opt = scanner.nextLine();
            if (opt.equals("4")) break;

            if (opt.equals("1")) {
                try {
                    System.out.println("Procesam comanda pentru abonament PREMIUM...");

                    salaService.vindeAbonamentDigital(
                            clientLogat,
                            TipAbonament.PREMIUM,
                            PerioadaAbonament.O_LUNA,
                            "CARD_APP",
                            MetodaVanzare.APLICATIE
                    );

                    System.out.println("[Succes] Tranzactie aprobata! Ai primit abonamentul.");
                } catch (Exception e) {
                    System.out.println("[Eroare] Plata online respinsa: " + e.getMessage());
                }
            }
            else if (opt.equals("2")) {
                System.out.print("Alege locatia (ex: Centru, Nord): ");
                String locatie = scanner.nextLine();
                System.out.println("Afisam programul pentru locatia: " + locatie + " (urmeaza sa fie implementat)");
            }
        }
    }

    private void meniuReceptioner() {
        List<String> limbi = new ArrayList<>();
        limbi.add("Engleza");
        limbi.add("Spaniola");

        Receptioner operatorLogat = new Receptioner(
                "Cimpanu",
                "Mihnea",
                "50000000000",
                "0763271813",
                "salut@salut.salut",
                5000f,
                TipContract.PART_TIME,
                Locatie.DRUMUL_TABEREI,
                true, // inProbe
                limbi
        );
        while (true) {
            System.out.println("\n--- TERMINAL RECEPTIE ---");
            System.out.println("Operator: " + operatorLogat.getNume());
            System.out.println("1. Vinde Abonament (Client Fizic)");
            System.out.println("2. Inregistreaza programare client");
            System.out.println("3. Check-in client (Turnichet)");
            System.out.println("4. Delogare");
            System.out.print("Alege optiunea: ");

            String opt = scanner.nextLine();
            if (opt.equals("4")) break;

            if (opt.equals("1")) {
                System.out.println("Introduceti datele clientului de la desk:");
                System.out.print("Nume: ");
                String nume = scanner.nextLine();
                System.out.print("Prenume: ");
                String prenume = scanner.nextLine();

                Client clientFizic = new Client(nume, prenume, "N/A", "N/A", "N/A", "07-05-2026", null, "N/A", true
                );

                System.out.print("Metoda plata (CASH/CARD_POS): ");
                String metoda = scanner.nextLine();

                try {
                    salaService.vindeAbonamentLaReceptie(clientFizic, TipAbonament.BASIC, PerioadaAbonament.O_LUNA, metoda, operatorLogat);
                    System.out.println("[Succes] Abonament vandut si chitanta emisa pentru " + nume + "!");
                } catch (Exception e) {
                    System.out.println("[Eroare] Vanzare esuata: " + e.getMessage());
                }
            }
        }
    }

    private void meniuManager() {
        while (true) {
            System.out.println("\n--- PANOU MANAGER ---");
            System.out.println("1. Adauga o clasa noua de grup in program");
            System.out.println("2. Seteaza disponibilitate Personal Trainer");
            System.out.println("3. Vezi Raport Financiar (Toate Vanzarile)");
            System.out.println("4. Delogare");
            System.out.print("Alege optiunea: ");

            String opt = scanner.nextLine();
            if (opt.equals("4")) break;

            if (opt.equals("3")) {
                salaService.afiseazaRaportVanzari();
            } else {
                System.out.println("Modul in lucru...");
            }
        }
    }
}