package com.aluminibackend.api.module.alumnicommunication.service;

import com.aluminibackend.api.module.alumnicommunication.dto.request.CreateCommunicationRequest;
import com.aluminibackend.api.module.alumnicommunication.dto.request.SendCommunicationRequest;
import com.aluminibackend.api.module.alumnicommunication.dto.request.UpdateCommunicationRequest;
import com.aluminibackend.api.module.alumnicommunication.dto.response.AlumniCommunicationResponse;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationChannel;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationStatus;
import com.aluminibackend.api.module.alumnicommunication.enums.CommunicationType;

import java.util.List;

public interface AlumniCommunicationService {

    AlumniCommunicationResponse createCommunication(CreateCommunicationRequest request);

    AlumniCommunicationResponse getCommunication(Long communicationId);

    List<AlumniCommunicationResponse> getAllCommunications();

    AlumniCommunicationResponse updateCommunication(
            Long communicationId,
            UpdateCommunicationRequest request
    );

    AlumniCommunicationResponse scheduleCommunication(Long communicationId);

    AlumniCommunicationResponse sendCommunication(
            Long communicationId,
            SendCommunicationRequest request
    );

    AlumniCommunicationResponse cancelCommunication(Long communicationId);

    void deleteCommunication(Long communicationId);

    List<AlumniCommunicationResponse> getByStatus(CommunicationStatus status);

    List<AlumniCommunicationResponse> getByType(CommunicationType type);

    List<AlumniCommunicationResponse> getByChannel(CommunicationChannel channel);

    List<AlumniCommunicationResponse> getBySentBy(Long sentById);
}