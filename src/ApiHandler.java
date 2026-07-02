import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.*;
import java.util.List;

public class ApiHandler implements HttpHandler {

    private StudentService service;

    public ApiHandler(StudentService service) {
        this.service = service;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {

        // Allow browser to talk to our server
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, DELETE, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");

        String method = exchange.getRequestMethod();
        String path   = exchange.getRequestURI().getPath();

        // Route requests to correct method
        if (method.equals("OPTIONS")) {
            sendResponse(exchange, 200, "OK");

        } else if (path.equals("/api/students") && method.equals("GET")) {
            handleGetAllStudents(exchange);

        } else if (path.equals("/api/students") && method.equals("POST")) {
            handleAddStudent(exchange);

        } else if (path.startsWith("/api/students/") && method.equals("DELETE")) {
            handleDeleteStudent(exchange, path);

        } else if (path.startsWith("/api/grades") && method.equals("POST")) {
            handleAddGrade(exchange);

        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    // ── GET ALL STUDENTS ──
    private void handleGetAllStudents(HttpExchange exchange) throws IOException {
        List<Student> students = service.getAllStudents();
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            json.append(studentToJson(s));
            if (i < students.size() - 1) json.append(",");
        }
        json.append("]");
        sendResponse(exchange, 200, json.toString());
    }

    // ── ADD STUDENT ──
    private void handleAddStudent(HttpExchange exchange) throws IOException {
        String body = readBody(exchange);
        String name = extractJson(body, "name");
        if (name == null || name.isEmpty()) {
            sendResponse(exchange, 400, "{\"error\":\"Name required\"}");
            return;
        }
        Student student = service.addStudent(name);
        sendResponse(exchange, 201, studentToJson(student));
    }

    // ── DELETE STUDENT ──
    private void handleDeleteStudent(HttpExchange exchange, String path) throws IOException {
        int id = Integer.parseInt(path.replace("/api/students/", ""));
        boolean deleted = service.deleteStudent(id);
        if (deleted) {
            sendResponse(exchange, 200, "{\"message\":\"Deleted\"}");
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Student not found\"}");
        }
    }

    // ── ADD GRADE ──
    private void handleAddGrade(HttpExchange exchange) throws IOException {
        String body = readBody(exchange);
        int studentId = Integer.parseInt(extractJson(body, "studentId"));
        double grade  = Double.parseDouble(extractJson(body, "grade"));
        boolean added = service.addGrade(studentId, grade);
        if (added) {
            Student s = service.getStudent(studentId);
            sendResponse(exchange, 200, studentToJson(s));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Student not found\"}");
        }
    }

    // ── HELPER: Convert Student to JSON ──
    private String studentToJson(Student s) {
        StringBuilder gradesArr = new StringBuilder("[");
        List<Double> grades = s.getGrades();
        for (int i = 0; i < grades.size(); i++) {
            gradesArr.append(grades.get(i));
            if (i < grades.size() - 1) gradesArr.append(",");
        }
        gradesArr.append("]");

        return "{" +
            "\"id\":"       + s.getId()          + "," +
            "\"name\":\""   + s.getName()         + "\"," +
            "\"grades\":"   + gradesArr            + "," +
            "\"average\":"  + s.getAverage()      + "," +
            "\"passed\":"   + s.isPassed()         +
        "}";
    }

    // ── HELPER: Read request body ──
    private String readBody(HttpExchange exchange) throws IOException {
        InputStream is = exchange.getRequestBody();
        return new String(is.readAllBytes());
    }

    // ── HELPER: Extract value from simple JSON ──
    private String extractJson(String json, String key) {
        String search = "\"" + key + "\"";
        int idx = json.indexOf(search);
        if (idx == -1) return null;
        int colon = json.indexOf(":", idx);
        int start = colon + 1;
        while (start < json.length() &&
              (json.charAt(start) == ' ' || json.charAt(start) == '"')) {
            start++;
        }
        int end = start;
        while (end < json.length() &&
               json.charAt(end) != '"' &&
               json.charAt(end) != ',' &&
               json.charAt(end) != '}') {
            end++;
        }
        return json.substring(start, end).trim();
    }

    // ── HELPER: Send HTTP Response ──
    private void sendResponse(HttpExchange exchange,
                               int statusCode,
                               String response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        byte[] bytes = response.getBytes();
        exchange.sendResponseHeaders(statusCode, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }
}