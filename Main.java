import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 3 | Mert Alibaş | 250053432");
        System.out.println();

        Contact[] initialContacts = {
            new Contact("Hande Yurt", "5376397250", "Alanya"),
            new Contact("Derya Polat", "5334234785", "Antalya"),
            new Contact("Murat Er", "5366496171", "Alanya"),
            new Contact("Berk Aslan", "5463383683", "Konya"),
            new Contact("Fatma Gezer", "5550951092", "Manavgat"),
            new Contact("Kerem Bal", "5312597620", "Alanya"),
            new Contact("Okan Tekin", "5403804733", "Antalya"),
            new Contact("Ahmet Kaya", "5458085012", "Alanya"),
            new Contact("Cansu Er", "5500282669", "İzmir"),
            new Contact("Emre Tan", "5559778857", "Alanya"),
            new Contact("Gökhan Uslu", "5496843463", "Konya"),
            new Contact("Irmak Sezer", "5379343270", "Antalya"),
            new Contact("Leyla Kurt", "5342604684", "Alanya"),
            new Contact("Nazlı Koç", "5302996023", "Manavgat"),
            new Contact("Pelin Ateş", "5387180606", "Alanya")
        };

        // 2. Ağaç oluşturma ve gezintiler
        ContactTree contactTree = new ContactTree();
        for (Contact contact : initialContacts) {
            contactTree.insert(contact);
        }
        System.out.println("-- 2. Adım: 15 Kişilik Ağaç --");
        System.out.print("Inorder:  ");
        contactTree.printInOrder();
        System.out.print("Preorder: ");
        contactTree.printPreOrder();
        System.out.println("Boyut (size): " + contactTree.size() + " | Yükseklik (height): " + contactTree.height());

        // 3. Arama, önek yazdırma ve aynı isimli ekleme
        System.out.println();
        System.out.println("-- 3. Adım: Arama ve Önek Testi --");
        Contact foundContact = contactTree.find("Pelin Ateş");
        System.out.println("Bulunan: " + foundContact);
        Contact missingContact = contactTree.find("Zeynep Yok");
        System.out.println("Bulunan: " + missingContact);
        System.out.print("Önek 'K': ");
        contactTree.printByPrefix("K");
        System.out.print("Önek 'Le': ");
        contactTree.printByPrefix("Le");
        boolean duplicateAdded = contactTree.insert(new Contact("Hande Yurt", "5390000000", "Ankara"));
        System.out.println("Aynı isim ('Hande Yurt') tekrar eklendi mi?: " + duplicateAdded);

        // 4. Üç silme durumu: yaprak, tek çocuklu, kök (iki çocuklu)
        System.out.println();
        System.out.println("-- 4. Adım: Silme Deneyleri --");
        String[] deleteNames = {"Ahmet Kaya", "Berk Aslan", "Hande Yurt"};
        for (String targetName : deleteNames) {
            boolean deleted = contactTree.delete(targetName);
            System.out.println("Silindi (" + targetName + "): " + deleted + " | Yeni height: " + contactTree.height());
            System.out.print("  Preorder: ");
            contactTree.printPreOrder();
        }

        // 5. Dengesiz ağaç deneyi (alfabetik ekleme)
        System.out.println();
        System.out.println("-- 5. Adım: Dengesiz Ağaç Deneyi --");
        Contact[] sortedContacts = initialContacts.clone();
        for (int i = 0; i < sortedContacts.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < sortedContacts.length; j++) {
                if (sortedContacts[j].getName().compareTo(sortedContacts[minIndex].getName()) < 0) {
                    minIndex = j;
                }
            }
            Contact swapHolder = sortedContacts[i];
            sortedContacts[i] = sortedContacts[minIndex];
            sortedContacts[minIndex] = swapHolder;
        }
        ContactTree skewedTree = new ContactTree();
        for (Contact contact : sortedContacts) {
            skewedTree.insert(contact);
        }
        System.out.println("Dengesiz ağaç yüksekliği: " + skewedTree.height());
        skewedTree.find("Pelin Ateş");

        // 6. PhoneIndex (kendi hash tablomuz)
        System.out.println();
        System.out.println("-- 6. Adım: PhoneIndex Hash Tablosu --");
        String samplePhone = "5376397250";
        System.out.println("Örnek hashCode ('" + samplePhone + "'): " + samplePhone.hashCode()
            + " | floorMod(h, 8) = " + Math.floorMod(samplePhone.hashCode(), 8));

        PhoneIndex phoneIndex = new PhoneIndex();
        for (Contact contact : initialContacts) {
            phoneIndex.put(contact.getPhone(), contact);
        }
        System.out.println("Son boyut: " + phoneIndex.size() + " | Son kapasite: " + phoneIndex.capacity());
        phoneIndex.printBuckets();

        System.out.println("get('5376397250'): " + phoneIndex.get("5376397250"));
        System.out.println("get('5999999999'): " + phoneIndex.get("5999999999"));
        System.out.println("remove('5376397250'): " + phoneIndex.remove("5376397250"));
        System.out.println("Silme sonrası get('5376397250'): " + phoneIndex.get("5376397250"));

        // 7. Java Collections: HashSet ve HashMap
        System.out.println();
        System.out.println("-- 7. Adım: Java Collections (HashSet ve HashMap) --");
        Set<Contact> importedSet = new HashSet<>();
        importedSet.add(new Contact("Selin Ak", "5459990001", "Alanya"));
        importedSet.add(new Contact("Tolga Yaman", "5459990002", "Konya"));
        importedSet.add(new Contact("Selin Ak", "5459990001", "Alanya"));
        importedSet.add(new Contact("Umut Ece", "5459990003", "Antalya"));
        importedSet.add(new Contact("Veli Oral", "5459990004", "İzmir"));
        importedSet.add(new Contact("Tolga Yaman", "5459990002", "Konya"));
        System.out.println("İçe aktarılan 6 kayıttan HashSet boyutu: " + importedSet.size());

        Map<String, Integer> cityCounts = new HashMap<>();
        for (Contact contact : initialContacts) {
            String city = contact.getCity();
            if (cityCounts.containsKey(city)) {
                cityCounts.put(city, cityCounts.get(city) + 1);
            } else {
                cityCounts.put(city, 1);
            }
        }
        System.out.println("Şehirlere göre kişi sayısı: " + cityCounts);
    }
}
