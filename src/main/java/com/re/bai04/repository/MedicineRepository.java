package com.re.bai04.repository;


import com.re.bai04.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public class MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    /**
     * Tìm danh sách thuốc có ngày hết hạn trước ngày hiện tại
     * @param currentDate Ngày để so sánh (thường là ngày hiện tại)
     * @return Danh sách thuốc đã hết hạn
     */
    public List<Medicine> findExpiredMedicines(Date currentDate) {
        Session session = sessionFactory.getCurrentSession();

        // 1. Viết câu lệnh HQL (Truy vấn trên Entity 'Medicine' và thuộc tính 'expiryDate')
        // Sử dụng :today là Named Parameter để tránh SQL Injection
        String hql = "FROM Medicine m WHERE m.expiryDate < :today";

        // 2. Tạo đối tượng Query
        Query<Medicine> query = session.createQuery(hql, Medicine.class);

        // 3. Truyền tham số an toàn
        query.setParameter("today", currentDate);

        // 4. Trả về kết quả
        return query.getResultList();
    }
}