package sdams.service;

import java.util.ArrayList;
import sdams.model.Equipment;
import sdams.util.FileManager;
import java.util.LinkedHashMap;
import sdams.model.FacilityProblem;

public class FacilitiesService {

    public ArrayList<Equipment> viewEquipment() {
        ArrayList<Equipment> equipmentList = new ArrayList<>();

        for (String line : FileManager.readLines("equipment.txt")) {
            String[] fields = line.split("\\|", -1);

            Equipment item = new Equipment(
                    fields[0], fields[1], fields[2],
                    Integer.parseInt(fields[3]), fields[4], fields[5]);

            equipmentList.add(item);
        }

        return equipmentList;
    }
    public ArrayList<Equipment> searchEquipment(String keyword) {
        String searchText = keyword.trim().toLowerCase(java.util.Locale.ROOT);
        ArrayList<Equipment> matches = new ArrayList<>();

        for (Equipment item : viewEquipment()) {
            String id = item.getEquipmentId().toLowerCase(java.util.Locale.ROOT);
            String name = item.getName().toLowerCase(java.util.Locale.ROOT);

            if (id.contains(searchText) || name.contains(searchText)) {
                matches.add(item);
            }
        }

        return matches;
    }    public Equipment addEquipment(String name, String category, int quantity,
                                  String condition, String location) {
        String[] textFields = {name, category, condition, location};

        for (String field : textFields) {
            if (field == null || field.trim().isEmpty()
                    || field.contains("|") || field.contains("\n")
                    || field.contains("\r")) {
                throw new IllegalArgumentException(
                        "Fill in all equipment fields. Use one line without | characters.");
            }
        }

        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must be zero or more.");
        }

        String id = FileManager.generateId("equipment.txt", "E");
        Equipment item = new Equipment(id, name.trim(), category.trim(),
                quantity, condition.trim(), location.trim());

        FileManager.appendLine("equipment.txt", item.toFileLine());
        return item;
    }      public boolean updateEquipment(String equipmentId, String name,
                                   String category, int quantity,
                                   String condition, String location) {
        if (equipmentId == null || equipmentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter an equipment ID.");
        }

        validateEquipment(name, category, quantity, condition, location);

        String id = equipmentId.trim();
        ArrayList<String> lines = FileManager.readLines("equipment.txt");

        for (int i = 0; i < lines.size(); i++) {
            String[] fields = lines.get(i).split("\\|", -1);

            if (fields.length == 6 && fields[0].equalsIgnoreCase(id)) {
                Equipment updated = new Equipment(fields[0], name.trim(),
                        category.trim(), quantity, condition.trim(), location.trim());

                lines.set(i, updated.toFileLine());
                FileManager.writeLines("equipment.txt", lines);
                return true;
            }
        }

        return false;
    }
        public boolean deleteEquipment(String equipmentId) {
        if (equipmentId == null || equipmentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter an equipment ID.");
        }

        String id = equipmentId.trim();
        ArrayList<String> lines = FileManager.readLines("equipment.txt");

        for (int i = 0; i < lines.size(); i++) {
            String[] fields = lines.get(i).split("\\|", -1);

            if (fields.length == 6 && fields[0].equalsIgnoreCase(id)) {
                lines.remove(i);
                FileManager.writeLines("equipment.txt", lines);
                return true;
            }
        }

          return false;
    }

    private void validateEquipment(String name, String category, int quantity,
                                   String condition, String location) {
        String[] textFields = {name, category, condition, location};

        for (String field : textFields) {
            if (field == null || field.trim().isEmpty()
                    || field.contains("|") || field.contains("\n")
                    || field.contains("\r")) {
                throw new IllegalArgumentException(
                        "Fill in all equipment fields. Use one line without | characters.");
            }
        }

        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must be zero or more.");
        }
    }    public ArrayList<Equipment> viewLowStock(String keyword, int stockLimit) {
        if (stockLimit < 0) {
            throw new IllegalArgumentException("Stock limit must be zero or more.");
        }

        ArrayList<Equipment> lowStockItems = new ArrayList<>();

        for (Equipment item : searchEquipment(keyword)) {
            if (item.getQuantity() <= stockLimit) {
                lowStockItems.add(item);
            }
        }

        return lowStockItems;
    }    public LinkedHashMap<String, Integer> stockTotalsByCategory(String keyword) {
        LinkedHashMap<String, Integer> totals = new LinkedHashMap<>();

        for (Equipment item : searchEquipment(keyword)) {
            String category = item.getCategory();

            if (!totals.containsKey(category)) {
                totals.put(category, 0);
            }

            totals.put(category, totals.get(category) + item.getQuantity());
        }

        return totals;
    }    public ArrayList<FacilityProblem> viewProblems() {
        ArrayList<FacilityProblem> problems = new ArrayList<>();

        for (String line : FileManager.readLines("problems.txt")) {
            String[] fields = line.split("\\|", -1);

            if (fields.length != 8) {
                throw new IllegalArgumentException(
                        "Each problem record must have 8 fields: " + fields[0]);
            }

            FacilityProblem.Status status = FacilityProblem.Status.valueOf(fields[6]);

            problems.add(new FacilityProblem(
                    fields[0], fields[1], fields[2], fields[3],
                    fields[4], fields[5], status, fields[7]));
        }

        return problems;
    }    public ArrayList<FacilityProblem> searchProblems(String keyword) {
        String searchText = keyword.trim().toLowerCase(java.util.Locale.ROOT);
        ArrayList<FacilityProblem> matches = new ArrayList<>();

        for (FacilityProblem problem : viewProblems()) {
            String id = problem.getProblemId().toLowerCase(java.util.Locale.ROOT);
            String title = problem.getTitle().toLowerCase(java.util.Locale.ROOT);

            if (id.contains(searchText) || title.contains(searchText)) {
                matches.add(problem);
            }
        }

        return matches;
    }    public boolean updateProblem(String problemId, FacilityProblem.Status newStatus,
                                 String remarks) {
        if (problemId == null || problemId.trim().isEmpty() || newStatus == null) {
            throw new IllegalArgumentException("Enter a problem ID and select a status.");
        }

        if (remarks == null || remarks.contains("|")
                || remarks.contains("\n") || remarks.contains("\r")) {
            throw new IllegalArgumentException("Remarks must be one line without | characters.");
        }

        String id = problemId.trim();
        ArrayList<String> lines = FileManager.readLines("problems.txt");

        for (int i = 0; i < lines.size(); i++) {
            String[] fields = lines.get(i).split("\\|", -1);

            if (fields.length == 8 && fields[0].equalsIgnoreCase(id)) {
                FacilityProblem.Status current = FacilityProblem.Status.valueOf(fields[6]);

                boolean canAdvance =
                        (current == FacilityProblem.Status.OPEN
                                && newStatus == FacilityProblem.Status.IN_PROGRESS)
                        || (current == FacilityProblem.Status.IN_PROGRESS
                                && newStatus == FacilityProblem.Status.RESOLVED);

                if (!canAdvance) {
                    throw new IllegalArgumentException(
                            "Move the status from OPEN to IN_PROGRESS, then to RESOLVED.");
                }

                fields[6] = newStatus.name();
                fields[7] = remarks.trim();
                lines.set(i, String.join("|", fields));
                FileManager.writeLines("problems.txt", lines);
                return true;
            }
        }

        return false;
    }
}