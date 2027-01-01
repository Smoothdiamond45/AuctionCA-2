package org.example.auctionca2;

import org.example.auctionca2.Bidder;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * One CSV file, one record type per row (first column):
 *   CAMPSITE,name,address,phone,stars,facilities(separated by ;)
 *   AREA,campsiteName,identifier,description
 *   GUEST,id,name,dob,address,phone,email
 * Rows are written parents-first, so a CAMPSITE always appears before its AREAs.
 */
public class CsvStorage {

    // ---------------- SAVE ----------------
    public static void save(File file) throws IOException {
        DataStore store = DataStore.get();
        try (BufferedWriter w = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {

            for (Bidder g : store.getBidders()) {
                writeRow(w, "Bidders", String.valueOf(g.getBidderId()),g.getAddress(), g.getPhone(), g.getEmail());
            }
        }
    }

    private static void writeRow(Writer w, String... fields) throws IOException {
        for (int i = 0; i < fields.length; i++) {
            if (i > 0) w.write(',');
            String f = fields[i] == null ? "" : fields[i];
            w.write('"' + f.replace("\"", "\"\"") + '"');   // always quote, double any inner quotes
        }
        w.write('\n');
    }

    // ---------------- LOAD ----------------
    /** Replaces everything currently in the DataStore with the file's contents. */
    public static void load(File file) throws IOException {
        String text = new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
        List<List<String>> rows = parse(text);

        DataStore store = DataStore.get();
        store.clearAll();

        for (List<String> r : rows) {
            switch (r.get(0)) {
                case "Bidder" -> {
                    store.addBidderWithId(new Bidder(Integer.parseInt(r.get(1)), r.get(2),
                            r.get(4), r.get(5), r.get(6)));
                }



                default -> { /* unknown record type: ignore */ }
            }
        }
    }
    private static String join(AuctionLinkedList<String> list) {
        StringBuilder sb = new StringBuilder();
        for (String s : list) {
            if (sb.length() > 0) sb.append(';');
            sb.append(s);
        }
        return sb.toString();
    }

    /** Small CSV parser: handles quoted fields, "" escapes and newlines inside quotes. */
    private static List<List<String>> parse(String text) {
        List<List<String>> rows = new ArrayList<>();
        List<String> row = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    if (i + 1 < text.length() && text.charAt(i + 1) == '"') {
                        sb.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    sb.append(c);
                }
            } else if (c == '"') {
                inQuotes = true;
            } else if (c == ',') {
                row.add(sb.toString());
                sb.setLength(0);
            } else if (c == '\n') {
                row.add(sb.toString());
                sb.setLength(0);
                if (!(row.size() == 1 && row.get(0).isEmpty())) rows.add(row);
                row = new ArrayList<>();
            } else if (c != '\r') {
                sb.append(c);
            }
        }
        if (sb.length() > 0 || !row.isEmpty()) {
            row.add(sb.toString());
            rows.add(row);
        }
        return rows;
    }
}
