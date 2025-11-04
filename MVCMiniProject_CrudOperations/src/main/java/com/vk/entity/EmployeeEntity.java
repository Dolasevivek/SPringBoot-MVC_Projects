// -------------------   Employee Entity class  ------------------
package com.vk.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Table(name="TBL_Employee")
@AllArgsConstructor
@RequiredArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class EmployeeEntity {
	
// ----------------  Data Properties  ------------------
   @Id
   @SequenceGenerator(name="gen1",initialValue = 100,allocationSize = 1,sequenceName = "EMP_ID_SEQ")
   @GeneratedValue(generator = "gen1" ,strategy = GenerationType.SEQUENCE)
	private Integer empId;
   @Column(length = 30)
   @NonNull
    private String empName;
   @Column(length = 30)
   @NonNull
    private String empAddress;
   @NonNull
    private String empDesg;
   @NonNull
   private double salary;
       
   // ------------------ Meta Data Properties ---------------------
    @Version
    private Integer updateCount;
    @CreationTimestamp
    @Column(insertable = true,updatable = false)
    private LocalDateTime creationTime;
    @UpdateTimestamp
    @Column(insertable = false,updatable = true)
    private  LocalDateTime updationTime;
    @Column(length=30)
    private String createdBy;
    @Column(length=30)
    private String updatedBy;
    @Column(length=30)
    private String active_SW="active";
    
    
    
}
