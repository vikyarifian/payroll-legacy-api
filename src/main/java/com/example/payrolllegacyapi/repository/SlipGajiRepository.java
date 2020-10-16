package com.example.payrolllegacyapi.repository;

import com.example.payrolllegacyapi.model.SlipGaji;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SlipGajiRepository extends JpaRepository<SlipGaji, String> {

    @Query(value = "SELECT * FROM tb_slip_gaji WHERE employee_id = :employeeId", nativeQuery = true)
    List<SlipGaji> findByEmployeeId(@Param("employeeId") String employeeId);

    @Query(value = "SELECT s.* FROM tb_slip_gaji s INNER JOIN tb_payroll_period p ON s.period_id = p.id WHERE s.employee_id = :employeeId AND p.tahun = :tahun", nativeQuery = true)
    List<SlipGaji> findByEmployeeIdAndYear(@Param("employeeId") String employeeId, @Param("tahun") Integer tahun);

    @Query(value = "SELECT * FROM tb_slip_gaji WHERE period_id = :periodId", nativeQuery = true)
    List<SlipGaji> findByPeriodId(@Param("periodId") Integer periodId);

    @Modifying
    @Query(value = "DELETE FROM tb_slip_gaji WHERE period_id = :periodId", nativeQuery = true)
    void deleteByPeriodId(@Param("periodId") Integer periodId);
}
