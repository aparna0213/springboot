package com.tejait.batch16.file;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface Employee1Repository  extends JpaRepository<Employee1Model, Integer>{

}