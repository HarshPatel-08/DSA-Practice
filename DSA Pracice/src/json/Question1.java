package json;

import java.util.*;


public class Question1 {

    public static void main(String[] args) {

        String json =
                "{ \"name\":\"Harsh\", \"Age\":21, \"Contact\":\"9321819521\", " +
                        "\"Marks\":[{\"sub\":\"Maths\",\"M\":20}," +
                        "{\"sub\":\"java\",\"M\":30}," +
                        "{\"sub\":\"c\",\"M\":40}]}";

        Student student = parseStudent(json);

        System.out.println("Name: " + student.name);
        System.out.println("Age: " + student.Age);
        System.out.println("Contact: " + student.Contact);

        System.out.println("Marks:");
        for (Mark m : student.Marks) {
            System.out.println(m.sub + " -> " + m.M);
        }
    }

    static class Student {
        String name;
        int Age;
        String Contact;
        Mark[] Marks;
    }

    static class Mark {
        String sub;
        int M;
    }

    // ===== SINGLE FUNCTION =====
    static Student parseStudent(String json) {

        Map<String, Object> map = new HashMap<>();

        json = json.trim();
        json = json.substring(1, json.length() - 1); // remove {}

        int index = 0;

        while (index < json.length()) {

            while (Character.isWhitespace(json.charAt(index))) index++;

            // Parse key
            index++; // skip "
            StringBuilder keyBuilder = new StringBuilder();
            while (json.charAt(index) != '"') {
                keyBuilder.append(json.charAt(index++));
            }
            index++; // skip closing "

            while (json.charAt(index) != ':') index++;
            index++;

            while (Character.isWhitespace(json.charAt(index))) index++;

            String key = keyBuilder.toString();

            // String value
            if (json.charAt(index) == '"') {
                index++;
                StringBuilder valueBuilder = new StringBuilder();
                while (json.charAt(index) != '"') {
                    valueBuilder.append(json.charAt(index++));
                }
                index++;
                map.put(key, valueBuilder.toString());
            }
            // Array value
            else if (json.charAt(index) == '[') {

                index++;
                List<Object> list = new ArrayList<>();

                while (json.charAt(index) != ']') {

                    if (json.charAt(index) == '{') {
                        index++;
                        Map<String, Object> innerMap = new HashMap<>();

                        while (json.charAt(index) != '}') {

                            while (json.charAt(index) != '"') index++;
                            index++;

                            StringBuilder innerKey = new StringBuilder();
                            while (json.charAt(index) != '"') {
                                innerKey.append(json.charAt(index++));
                            }
                            index++;

                            while (json.charAt(index) != ':') index++;
                            index++;

                            if (json.charAt(index) == '"') {
                                index++;
                                StringBuilder innerValue = new StringBuilder();
                                while (json.charAt(index) != '"') {
                                    innerValue.append(json.charAt(index++));
                                }
                                index++;
                                innerMap.put(innerKey.toString(), innerValue.toString());
                            } else {
                                StringBuilder num = new StringBuilder();
                                while (Character.isDigit(json.charAt(index))) {
                                    num.append(json.charAt(index++));
                                }
                                innerMap.put(innerKey.toString(), Integer.parseInt(num.toString()));
                            }

                            if (json.charAt(index) == ',') index++;
                        }

                        index++; // skip }
                        list.add(innerMap);
                    }

                    if (json.charAt(index) == ',') index++;
                }

                index++; // skip ]
                map.put(key, list);
            }
            // Number value
            else {
                StringBuilder num = new StringBuilder();
                while (Character.isDigit(json.charAt(index))) {
                    num.append(json.charAt(index++));
                }
                map.put(key, Integer.parseInt(num.toString()));
            }

            if (index < json.length() && json.charAt(index) == ',') index++;
        }

        // ===== Convert Map -> Student =====

        Student student = new Student();
        student.name = (String) map.get("name");
        student.Age = (Integer) map.get("Age");
        student.Contact = (String) map.get("Contact");

        List<Object> marksList = (List<Object>) map.get("Marks");
        student.Marks = new Mark[marksList.size()];

        for (int i = 0; i < marksList.size(); i++) {

            Map<String, Object> markMap =
                    (Map<String, Object>) marksList.get(i);

            Mark mark = new Mark();
            mark.sub = (String) markMap.get("sub");
            mark.M = (Integer) markMap.get("M");

            student.Marks[i] = mark;
        }

        return student;
    }
}