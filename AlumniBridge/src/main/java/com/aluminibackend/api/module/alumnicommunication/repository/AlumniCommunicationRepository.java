package com.aluminibackend.api.module.alumnicommunication.repository;

import com.aluminibackend.api.module.alumnicommunication.entity.AlumniCommunication;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationChannel;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationStatus;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlumniCommunicationRepository
        extends JpaRepository<AlumniCommunication, Long> {

    List<AlumniCommunication> findByStatus(CommunicationStatus status);

    List<AlumniCommunication> findByCommunicationType(CommunicationType communicationType);

    List<AlumniCommunication> findByChannel(CommunicationChannel channel);

    List<AlumniCommunication> findBySentBy_UserId(Long userId);
}