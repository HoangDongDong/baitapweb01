package dong;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(urlPatterns = {"/showsession"})
public class ShowSession extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        // lấy session hiện có, không tạo mới
        HttpSession s = req.getSession(false);

        if (s == null) {
            // chưa có session → quay lại trang tạo
            resp.sendRedirect(req.getContextPath() + "/createsession");
            return;
        }

        // lấy dữ liệu từ session
        String ten = (String) s.getAttribute("ten");
        Integer tuoi = (Integer) s.getAttribute("tuoi");

        if (ten == null || tuoi == null) {
            resp.sendRedirect(req.getContextPath() + "/createsession");
            return;
        }

        // hiển thị ra web
        out.println("<h1>Xin chào bạn: " + ten + ", tuổi: " + tuoi + "</h1>");
        out.close();
    }
}
