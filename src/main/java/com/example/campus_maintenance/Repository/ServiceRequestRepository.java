package com.example.campus_maintenance.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.campus_maintenance.Model.ServiceRequestEntity;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequestEntity, Integer>
{
    
}
