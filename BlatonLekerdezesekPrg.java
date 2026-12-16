import java.sql.*;
import java.util.Scanner;

public class BlatonLekerdezesekPrg {

    private static final String CONNECTION_STRING = "jdbc:mysql://localhost:3333/suli_balaton?user=root&&password=pass";
    private static Connection db = null;

    static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            db = DriverManager.getConnection(CONNECTION_STRING);
        } catch (ClassNotFoundException e) {
            System.out.println("Hibás vagy hiányzó driver!");;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        //1.f. Kérdezze le az 5-ös azonosítójú település nevét!
        String sql = """
                     select telepules_nev from telepules
                     where id = ?
                     """;

        try {
            PreparedStatement pStmt = db.prepareStatement(sql);
            pStmt.setInt(1, 5);

            ResultSet rs = pStmt.executeQuery();

            rs.next();

            System.out.printf("Az 5-ös id-jű település: %s\n", rs.getString("telepules_nev"));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        /*2.f. Vegye fel Balatonlelle látnivalóihoz a Cseresznye-sétányt, amelyhez természetesen nem kell
        belépőt váltani! Jelezze a konzolon a sikeres vagy sikertelen felvételt!*/

        //Balatonlelle lekérdezése
        sql = """
              select * from telepules
              where telepules_nev = ?;
              """;
        Telepules balatonlelle = null;

        try {
            PreparedStatement balatonlelleLekerdezes = db.prepareStatement(sql);
            balatonlelleLekerdezes.setString(1, "Balatonlelle");

            ResultSet rs = balatonlelleLekerdezes.executeQuery();

            rs.next();

            balatonlelle = new Telepules(rs.getInt("id"), rs.getInt("irszam"), rs.getString("telepules_nev"), rs.getObject("part", String.class), rs.getObject("leiras", String.class));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        //Látnivaló felvátele
        sql = """
              insert into latnivalo (telepules_id, megnevezes, belepo)
              values (?, ?, ?)
              """;
        try {
            PreparedStatement latnivaloFelvetel = db.prepareStatement(sql);
            latnivaloFelvetel.setInt(1, balatonlelle.getId());
            latnivaloFelvetel.setString(2, "Cseresznye-sétány");
            latnivaloFelvetel.setInt(3, 0);

            int result = latnivaloFelvetel.executeUpdate();
            System.out.println("Az új látnivaló sikeresen felvevődött!");

        } catch (SQLException e) {
            System.out.println("A látnivalót nem sikerült felvenni!");
        }

        /*3.f. A szintén balatonlellei „Népi kovácsműhely” látogatása ingyenessé vált, nem kell belépőt venni.
        Végezze el a frissítést!*/
        sql = """
              update latnivalo
              set
                  belepo = 0
              where megnevezes = ?;
              """;

        try {
            PreparedStatement nepiKovacsmuhelyFrissites = db.prepareStatement(sql);
            nepiKovacsmuhelyFrissites.setString(1, "Népi kovácsműhely");

            int result = nepiKovacsmuhelyFrissites.executeUpdate();
            System.out.println(result == 1 ? "A látnivaló sikeresen frissült!" : "A látnivalót nem sikerült frissíteni!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        /*4.f.
        Készítsen keresőt, amelyben a felhasználó megadhatja a település nevét. Ha található ilyen
        nevű település az adatbázisban, akkor jelenítse meg az id-ját és az irányítószámot, továbbá a
        látnivalók nevét. Ha nem található ilyen nevű település, akkor jelezze ezt a felhasználónak. A
        program mindaddig kérje be az új keresendő településnevet, amíg a felhasználó x vagy X
        karaktert nem ad meg!*/

        Scanner inputScanner = new Scanner(System.in);
        do {
            System.out.print("Kérem a település nevét: ");
            String userInput = inputScanner.next();

            if (userInput.equalsIgnoreCase("x")){
                break;
            }

            Telepules keresettTelepules = null;
            sql = """
                  select * from telepules
                  where telepules_nev = ?
                  """;
            try {
                PreparedStatement telepulesKereses = db.prepareStatement(sql);
                telepulesKereses.setString(1, userInput);

                ResultSet rs = telepulesKereses.executeQuery();
                if (!rs.next()){
                    System.out.println("Nem található ilyen település!");
                }else{
                    keresettTelepules = new Telepules(rs.getInt("id"), rs.getInt("irszam"), rs.getString("telepules_nev"), rs.getObject("part", String.class), rs.getObject("leiras", String.class));
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

            if(keresettTelepules != null){
                System.out.printf("\nId = %d\nIrányítószám = %d\n\n", keresettTelepules.getId(), keresettTelepules.getIrszam());
                System.out.println(getTelepulesLatnivalok(keresettTelepules.getId()));
            }


        }while (true);
        inputScanner.close();
        //5.f. Adatbázis kapcsolat lezárása
        try {
            db.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static String getTelepulesLatnivalok(int telepulesId){
        String latnivalok = "Látnivalók: \n";

        String sql = """
                     select megnevezes from latnivalo
                     where telepules_id = ?;
                     """;
        try {
            PreparedStatement latnivalokLekerdezese = db.prepareStatement(sql);
            latnivalokLekerdezese.setInt(1, telepulesId);

            ResultSet rs = latnivalokLekerdezese.executeQuery();
            while(rs.next()){
                latnivalok += String.format("- %s\n", rs.getString("megnevezes"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return latnivalok;
    }
}
