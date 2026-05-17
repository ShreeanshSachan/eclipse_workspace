package com.repository;
import com.bean.ATMCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository

public interface ATMCardRepository extends JpaRepository<ATMCard, String>{

}
