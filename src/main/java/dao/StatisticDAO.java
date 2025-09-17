package dao;

import org.hibernate.Session;
import org.hibernate.query.NativeQuery; // Sử dụng NativeQuery
import util.HibernateUtil;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StatisticDAO {

    public Map<String, Double> getRevenueByDay() {
        Map<String, Double> revenueMap = new LinkedHashMap<>();
        String sql = "SELECT DATE(b.checkOutDate) AS ngay, SUM(p.amount) AS doanhThu " +
                     "FROM booking b " +
                     "JOIN payment p ON b.bID = p.bID " + // Giả sử p.bID là khóa ngoại trỏ tới booking
                     "WHERE p.paymentStatus = 'Đã thanh toán' " + // Thêm điều kiện chỉ tính doanh thu đã thanh toán
                     "GROUP BY DATE(b.checkOutDate) " +
                     "ORDER BY DATE(b.checkOutDate)";
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            NativeQuery<Object[]> query = session.createNativeQuery(sql);
            List<Object[]> results = query.list();
            for (Object[] result : results) {
                revenueMap.put(result[0].toString(), ((Number) result[1]).doubleValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return revenueMap;
    }

    public Map<String, Double> getRevenueByMonth() {
        Map<String, Double> revenueMap = new LinkedHashMap<>();
        String sql = "SELECT DATE_FORMAT(b.checkOutDate, '%m-%Y') AS thangNam, SUM(p.amount) AS doanhThu " +
                     "FROM booking b " +
                     "JOIN payment p ON b.bID = p.bID " +
                     "WHERE p.paymentStatus = 'Đã thanh toán' " +
                     "GROUP BY DATE_FORMAT(b.checkOutDate, '%m-%Y') " +
                     "ORDER BY MIN(b.checkOutDate)"; // Hoặc ORDER BY YEAR(b.checkOutDate), MONTH(b.checkOutDate)
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            NativeQuery<Object[]> query = session.createNativeQuery(sql);
            List<Object[]> results = query.list();
            for (Object[] result : results) {
                revenueMap.put(result[0].toString(), ((Number) result[1]).doubleValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return revenueMap;
    }

    public Map<String, Double> getRevenueByYear() {
        Map<String, Double> revenueMap = new LinkedHashMap<>();
        String sql = "SELECT YEAR(b.checkOutDate) AS nam, SUM(p.amount) AS doanhThu " +
                     "FROM booking b " +
                     "JOIN payment p ON b.bID = p.bID " +
                     "WHERE p.paymentStatus = 'Đã thanh toán' " +
                     "GROUP BY YEAR(b.checkOutDate) " +
                     "ORDER BY nam";
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            NativeQuery<Object[]> query = session.createNativeQuery(sql);
            List<Object[]> results = query.list();
            for (Object[] result : results) {
                revenueMap.put(result[0].toString(), ((Number) result[1]).doubleValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return revenueMap;
    }
}