import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // 1. Ilk satir
        System.out.println("BPR215 Odev 3 | Ramazan Faruk Turkeli | 250053436");

        List<Contact> contacts = List.of(
                new Contact("Hande Yurt", "5376397250", "Alanya"),
                new Contact("Derya Polat", "5334234785", "Antalya"),
                new Contact("Murat Er", "5366496171", "Alanya"),
                new Contact("Berk Aslan", "5463383683", "Konya"),
                new Contact("Fatma Gezer", "5550951092", "Manavgat"),
                new Contact("Kerem Bal", "5312597620", "Alanya"),
                new Contact("Okan Tekin", "5403804733", "Antalya"),
                new Contact("Ahmet Kaya", "5458085012", "Alanya"),
                new Contact("Cansu Er", "5500282669", "Izmir"),
                new Contact("Emre Tan", "5559778857", "Alanya"),
                new Contact("Gokhan Uslu", "5496843463", "Konya"),
                new Contact("Irmak Sezer", "5379343270", "Antalya"),
                new Contact("Leyla Kurt", "5342604684", "Alanya"),
                new Contact("Nazli Koc", "5302996023", "Manavgat"),
                new Contact("Pelin Ates", "5387180606", "Alanya")
        );

        // 2. Agac olusturma, gezme, boyut ve yukseklik
        System.out.println("\n--- 2. ADIM: AGAC OLUSTURMA ---");
        ContactTree contactTree = new ContactTree();
        for (Contact person : contacts) {
            contactTree.insert(person);
        }

        System.out.println("Inorder:");
        contactTree.printInOrder();

        System.out.println("Preorder:");
        contactTree.printPreOrder();

        System.out.println("Agac boyutu (size): " + contactTree.size());
        System.out.println("Agac yuksekligi (height): " + contactTree.height());

        // 3. Arama, onek yazdirma ve ayni isimle tekrar ekleme denemesi
        System.out.println("\n--- 3. ADIM: ARAMA, ONEK VE TEKRAR EKLEME ---");
        Contact existingPerson = contactTree.find("Murat Er");
        System.out.println("Bulunan kisi: " + existingPerson);

        Contact missingPerson = contactTree.find("Zeynep Kara");
        System.out.println("Olmayan kisi sonucu: " + missingPerson);

        System.out.println("Prefix 'K' ile baslayanlar:");
        contactTree.printByPrefix("K");

        System.out.println("Prefix 'Le' ile baslayanlar:");
        contactTree.printByPrefix("Le");

        boolean duplicateInserted = contactTree.insert(new Contact("Murat Er", "5399999999", "Antalya"));
        System.out.println("Ayni isimle ikinci kisi eklendi mi? " + duplicateInserted);

        // 4. Sirayla uc kisi silme
        System.out.println("\n--- 4. ADIM: SILME ISLEMLERI ---");
        boolean deletedAhmet = contactTree.delete("Ahmet Kaya");
        System.out.println("Ahmet Kaya silindi mi? " + deletedAhmet);
        System.out.println("Ahmet Kaya sonrasi Preorder:");
        contactTree.printPreOrder();
        System.out.println("Ahmet Kaya sonrasi yukseklik: " + contactTree.height());

        boolean deletedBerk = contactTree.delete("Berk Aslan");
        System.out.println("Berk Aslan silindi mi? " + deletedBerk);
        System.out.println("Berk Aslan sonrasi Preorder:");
        contactTree.printPreOrder();
        System.out.println("Berk Aslan sonrasi yukseklik: " + contactTree.height());

        boolean deletedHande = contactTree.delete("Hande Yurt");
        System.out.println("Hande Yurt silindi mi? " + deletedHande);
        System.out.println("Hande Yurt sonrasi Preorder:");
        contactTree.printPreOrder();
        System.out.println("Hande Yurt sonrasi yukseklik: " + contactTree.height());

        // 5. Dengesiz agac deneyi (alfabetik sirayla ekleme)
        System.out.println("\n--- 5. ADIM: DENGESIZ AGAC DENEYI ---");
        List<Contact> sortedContacts = new ArrayList<>(contacts);
        sortedContacts.sort(Comparator.comparing(Contact::getName));

        ContactTree sortedTree = new ContactTree();
        for (Contact person : sortedContacts) {
            sortedTree.insert(person);
        }

        System.out.println("Alfabetik agac yuksekligi: " + sortedTree.height());
        System.out.println("Alfabetik agacta Pelin Ates aramasi:");
        sortedTree.find("Pelin Ates");

        System.out.println("Ilk agacta Pelin Ates aramasi:");
        contactTree.find("Pelin Ates");

        // 6. Hash tablosu (PhoneIndex)
        System.out.println("\n--- 6. ADIM: PHONE INDEX ---");
        PhoneIndex phoneIndex = new PhoneIndex();
        for (Contact person : contacts) {
            phoneIndex.put(person.getPhone(), person);
        }

        System.out.println("Toplam kayit: " + phoneIndex.size() + ", Kapasite: " + phoneIndex.capacity());
        phoneIndex.printBuckets();

        System.out.println("Var olan numara (5376397250): " + phoneIndex.get("5376397250"));
        System.out.println("Olmayan numara (5000000000): " + phoneIndex.get("5000000000"));

        boolean removedPhone = phoneIndex.remove("5312597620");
        System.out.println("5312597620 silindi mi? " + removedPhone);
        System.out.println("Silindikten sonra 5312597620 aramasi: " + phoneIndex.get("5312597620"));

        // 7. Java Collections (HashSet ve HashMap)
        System.out.println("\n--- 7. ADIM: JAVA COLLECTIONS ---");
        List<Contact> importedContacts = List.of(
                new Contact("Selin Ak", "5459990001", "Alanya"),
                new Contact("Tolga Yaman", "5459990002", "Konya"),
                new Contact("Selin Ak", "5459990001", "Alanya"),
                new Contact("Umut Ece", "5459990003", "Antalya"),
                new Contact("Veli Oral", "5459990004", "Izmir"),
                new Contact("Tolga Yaman", "5459990002", "Konya")
        );

        Set<Contact> uniqueImportedSet = new HashSet<>(importedContacts);
        System.out.println("HashSet boyutu: " + uniqueImportedSet.size());

        Map<String, Integer> cityCounts = new HashMap<>();
        for (Contact person : contacts) {
            String city = person.getCity();
            cityCounts.put(city, cityCounts.getOrDefault(city, 0) + 1);
        }

        System.out.println("Sehirlere gore kisi sayilari:");
        for (Map.Entry<String, Integer> entry : cityCounts.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}