# AlumniBridge Backend API and Testing Documentation

Generated for the Spring Boot backend in `F:\Project 2.0\AlumniBridge\AlumniBridge`.

## 1. Scope

This document covers API endpoints, role-based access, seeded users, role-flow testing, endpoint testing, expected notification/audit behavior, and remaining backend risks.

## 2. Runtime and Seeder

Base URL: `http://localhost:8080`

Seeder command:

```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.arguments="--seed-roles"
```

All seeded users use password `Check@rolenow26`.

| Role | Email |
|---|---|
| ADMIN | `admin@cognizant.com` |
| HRBP | `hrbp@cognizant.com` |
| IT_OPS | `itops@cognizant.com` |
| ALUMNI_RELATIONS | `alumnirelations@cognizant.com` |
| TALENT_ACQUISITION | `talentacquisition@cognizant.com` |
| EMPLOYEE | `employee@cognizant.com` |

## 3. Authentication Pattern

1. Login using `POST /api/auth/login`.
2. Copy the `token` from the response.
3. Send protected requests with header `Authorization: Bearer <token>`.

Example login:

```bash
curl -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d '{ "email": "admin@cognizant.com", "password": "Check@rolenow26" }'
```

## 4. Role Access Matrix
| Role | Expected access |
|---|---|
| ADMIN | All modules, audit logs, admin config, delete/admin operations. |
| HRBP | Offboarding, users read/conversion, interviews, surveys, handovers, clearance, rehire support. |
| IT_OPS | Assigned offboarding tasks and case task board. |
| ALUMNI_RELATIONS | Alumni profiles, events, communications, notifications, reports. |
| TALENT_ACQUISITION | Alumni profiles, rehire eligibility, boomerang pipeline, referrals, reports. |
| EMPLOYEE | Own tasks, own profile/referrals/notifications, survey submission, public events. |

Modules covered: Admin Config, Alumni Communications, Alumni Events, Alumni Profiles, Alumni Referrals, Audit Logs, Auth, Boomerang Applications, Clearance, Exit Interviews, Exit Surveys, Handover Documents, Knowledge Handover, Notifications, Offboarding Cases, Offboarding Tasks, Rehire Eligibility, Reports, Users.

## 5. API Endpoint Reference
| Module | Method | Endpoint | Access | Purpose |
|---|---:|---|---|---|
| Auth | POST | `/api/auth/register` | Public | Register a self-service employee account. Role is forced to EMPLOYEE. |
| Auth | POST | `/api/auth/login` | Public | Authenticate and receive JWT token. |
| Auth | GET | `/api/auth/me` | Authenticated | Read current logged-in user profile. |
| Users | POST | `/api/users` | ADMIN | Create managed users with selected role. |
| Users | GET | `/api/users` | ADMIN, HRBP | List users. |
| Users | GET | `/api/users/{userId}` | ADMIN, HRBP | Get user by id. |
| Users | GET | `/api/users/employee/{employeeId}` | ADMIN, HRBP | Get user by employee id. |
| Users | GET | `/api/users/role/{role}` | ADMIN, HRBP | Filter users by role. |
| Users | GET | `/api/users/status/{status}` | ADMIN, HRBP | Filter users by status. |
| Users | PUT | `/api/users/{userId}` | ADMIN | Update user. |
| Users | PATCH | `/api/users/{userId}/deactivate` | ADMIN, HRBP | Deactivate user. |
| Users | PATCH | `/api/users/{userId}/convert-to-alumni` | ADMIN, HRBP | Convert active user to alumni account. |
| Users | DELETE | `/api/users/{userId}` | ADMIN | Delete user. |
| Offboarding Cases | POST | `/api/offboarding-cases` | ADMIN, HRBP | Create offboarding case and auto-generate default checklist tasks. |
| Offboarding Cases | GET | `/api/offboarding-cases` | ADMIN, HRBP | List all cases. |
| Offboarding Cases | GET | `/api/offboarding-cases/{caseId}` | ADMIN, HRBP, EMPLOYEE | Get case by id. |
| Offboarding Cases | GET | `/api/offboarding-cases/employee/{employeeId}` | ADMIN, HRBP | Cases by employee. |
| Offboarding Cases | GET | `/api/offboarding-cases/hrbp/{hrbpOwnerId}` | ADMIN, HRBP | Cases by HRBP owner. |
| Offboarding Cases | GET | `/api/offboarding-cases/status/{status}` | ADMIN, HRBP | Cases by status. |
| Offboarding Cases | PUT | `/api/offboarding-cases/{caseId}` | ADMIN, HRBP | Update case. |
| Offboarding Cases | PATCH | `/api/offboarding-cases/{caseId}/status/{status}` | ADMIN, HRBP | Update case status. |
| Offboarding Cases | DELETE | `/api/offboarding-cases/{caseId}` | ADMIN | Delete case. |
| Offboarding Tasks | POST | `/api/offboarding-tasks` | ADMIN, HRBP | Create task with category. |
| Offboarding Tasks | GET | `/api/offboarding-tasks/{taskId}` | Staff or assigned user | Get task. |
| Offboarding Tasks | GET | `/api/offboarding-tasks/case/{caseId}` | ADMIN, HRBP, IT_OPS | Tasks by case. |
| Offboarding Tasks | GET | `/api/offboarding-tasks/assignee/{userId}` | Staff or same user | Tasks by assignee. |
| Offboarding Tasks | PUT | `/api/offboarding-tasks/{taskId}` | ADMIN, HRBP, IT_OPS | Update task. |
| Offboarding Tasks | PATCH | `/api/offboarding-tasks/{taskId}/complete` | Staff or assigned user | Complete task. |
| Offboarding Tasks | DELETE | `/api/offboarding-tasks/{taskId}` | ADMIN | Delete task. |
| Clearance | POST | `/api/clearance-certificates` | ADMIN, HRBP | Issue certificate; sets case COMPLETE or CLEARANCE_PENDING based on task state. |
| Clearance | GET | `/api/clearance-certificates` | ADMIN, HRBP | List certificates. |
| Clearance | GET | `/api/clearance-certificates/{certId}` | ADMIN, HRBP | Get certificate. |
| Clearance | GET | `/api/clearance-certificates/case/{caseId}` | ADMIN, HRBP, EMPLOYEE | Certificate by case. |
| Clearance | GET | `/api/clearance-certificates/status/{status}` | ADMIN, HRBP | Certificates by status. |
| Clearance | DELETE | `/api/clearance-certificates/{certId}` | ADMIN | Delete certificate. |
| Exit Interviews | POST | `/api/exit-interviews` | ADMIN, HRBP | Schedule interview. |
| Exit Interviews | GET | `/api/exit-interviews` | ADMIN, HRBP | List interviews. |
| Exit Interviews | GET | `/api/exit-interviews/{interviewId}` | ADMIN, HRBP, EMPLOYEE | Get interview. |
| Exit Interviews | GET | `/api/exit-interviews/case/{caseId}` | ADMIN, HRBP, EMPLOYEE | Interview by case. |
| Exit Interviews | GET | `/api/exit-interviews/employee/{employeeId}` | ADMIN, HRBP | Interviews by employee. |
| Exit Interviews | GET | `/api/exit-interviews/interviewer/{interviewerId}` | ADMIN, HRBP | Interviews by interviewer. |
| Exit Interviews | GET | `/api/exit-interviews/status/{status}` | ADMIN, HRBP | Interviews by status. |
| Exit Interviews | PUT | `/api/exit-interviews/{interviewId}` | ADMIN, HRBP | Update interview. |
| Exit Interviews | PATCH | `/api/exit-interviews/{interviewId}/complete` | ADMIN, HRBP | Complete interview with reason and feedback. |
| Exit Interviews | DELETE | `/api/exit-interviews/{interviewId}` | ADMIN | Delete interview. |
| Exit Surveys | POST | `/api/exit-surveys` | ADMIN, HRBP, EMPLOYEE | Submit survey once per case. |
| Exit Surveys | GET | `/api/exit-surveys` | ADMIN, HRBP | List surveys. |
| Exit Surveys | GET | `/api/exit-surveys/{responseId}` | ADMIN, HRBP | Get survey. |
| Exit Surveys | GET | `/api/exit-surveys/case/{caseId}` | ADMIN, HRBP | Survey by case. |
| Exit Surveys | GET | `/api/exit-surveys/employee/{employeeId}` | ADMIN, HRBP | Surveys by employee. |
| Exit Surveys | GET | `/api/exit-surveys/anonymous` | ADMIN, HRBP | Anonymous surveys. |
| Exit Surveys | PUT | `/api/exit-surveys/{responseId}` | ADMIN, HRBP | Update survey. |
| Exit Surveys | DELETE | `/api/exit-surveys/{responseId}` | ADMIN | Delete survey. |
| Knowledge Handover | POST | `/api/knowledge-handovers` | ADMIN, HRBP, EMPLOYEE | Create handover record. |
| Knowledge Handover | GET | `/api/knowledge-handovers` | ADMIN, HRBP | List handovers. |
| Knowledge Handover | GET | `/api/knowledge-handovers/{handoverId}` | ADMIN, HRBP, EMPLOYEE | Get handover. |
| Knowledge Handover | GET | `/api/knowledge-handovers/case/{caseId}` | ADMIN, HRBP, EMPLOYEE | Handover by case. |
| Knowledge Handover | GET | `/api/knowledge-handovers/employee/{employeeId}` | ADMIN, HRBP | Handovers by employee. |
| Knowledge Handover | GET | `/api/knowledge-handovers/successor/{successorId}` | ADMIN, HRBP, EMPLOYEE | Handovers by successor. |
| Knowledge Handover | GET | `/api/knowledge-handovers/status/{status}` | ADMIN, HRBP | Handovers by status. |
| Knowledge Handover | PUT | `/api/knowledge-handovers/{handoverId}` | ADMIN, HRBP, EMPLOYEE | Update handover. |
| Knowledge Handover | PATCH | `/api/knowledge-handovers/{handoverId}/complete` | ADMIN, HRBP, EMPLOYEE | Mark completed. |
| Knowledge Handover | PATCH | `/api/knowledge-handovers/{handoverId}/manager-signoff` | ADMIN, HRBP | Manager signoff. |
| Knowledge Handover | DELETE | `/api/knowledge-handovers/{handoverId}` | ADMIN | Delete handover. |
| Handover Documents | POST | `/api/handover-documents` | ADMIN, HRBP, EMPLOYEE | Create document metadata with filePath. |
| Handover Documents | GET | `/api/handover-documents/{docId}` | ADMIN, HRBP, EMPLOYEE | Get document. |
| Handover Documents | GET | `/api/handover-documents/handover/{handoverId}` | ADMIN, HRBP, EMPLOYEE | Documents by handover. |
| Handover Documents | GET | `/api/handover-documents/type/{documentType}` | ADMIN, HRBP | Documents by type. |
| Handover Documents | GET | `/api/handover-documents/status/{status}` | ADMIN, HRBP | Documents by status. |
| Handover Documents | PUT | `/api/handover-documents/{docId}` | ADMIN, HRBP, EMPLOYEE | Update document metadata. |
| Handover Documents | PATCH | `/api/handover-documents/{docId}/review` | ADMIN, HRBP, EMPLOYEE | Mark reviewed by successor. |
| Handover Documents | DELETE | `/api/handover-documents/{docId}` | ADMIN | Delete document. |
| Alumni Profiles | POST | `/api/alumni-profiles` | ADMIN, HRBP | Create alumni profile and convert user account to ALUMNI. |
| Alumni Profiles | GET | `/api/alumni-profiles` | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | List profiles. |
| Alumni Profiles | GET | `/api/alumni-profiles/{alumniId}` | Staff or profile owner | Get profile. |
| Alumni Profiles | GET | `/api/alumni-profiles/user/{userId}` | Staff or same user | Get profile by user. |
| Alumni Profiles | GET | `/api/alumni-profiles/former-employee/{formerEmployeeId}` | Staff | Get by former employee id. |
| Alumni Profiles | GET | `/api/alumni-profiles/engagement/{engagementTier}` | ADMIN, HRBP, ALUMNI_RELATIONS | Filter engagement tier. |
| Alumni Profiles | GET | `/api/alumni-profiles/status/{status}` | ADMIN, HRBP, ALUMNI_RELATIONS | Filter status. |
| Alumni Profiles | GET | `/api/alumni-profiles/community-opt-in` | ADMIN, HRBP, ALUMNI_RELATIONS | Opt-in profiles. |
| Alumni Profiles | PUT | `/api/alumni-profiles/{alumniId}` | Staff or profile owner | Update profile. |
| Alumni Profiles | PATCH | `/api/alumni-profiles/{alumniId}/deactivate` | ADMIN, HRBP, ALUMNI_RELATIONS | Deactivate profile. |
| Alumni Profiles | DELETE | `/api/alumni-profiles/{alumniId}` | ADMIN | Delete profile. |
| Alumni Events | POST | `/api/alumni-events` | ADMIN, ALUMNI_RELATIONS | Create event. |
| Alumni Events | GET | `/api/alumni-events` | ADMIN, ALUMNI_RELATIONS, EMPLOYEE, TALENT_ACQUISITION | List events. |
| Alumni Events | GET | `/api/alumni-events/{eventId}` | ADMIN, ALUMNI_RELATIONS, EMPLOYEE, TALENT_ACQUISITION | Get event. |
| Alumni Events | GET | `/api/alumni-events/type/{eventType}` | ADMIN, ALUMNI_RELATIONS | Filter type. |
| Alumni Events | GET | `/api/alumni-events/status/{status}` | ADMIN, ALUMNI_RELATIONS | Filter status. |
| Alumni Events | GET | `/api/alumni-events/cohort/{targetCohort}` | ADMIN, ALUMNI_RELATIONS | Filter cohort. |
| Alumni Events | PUT | `/api/alumni-events/{eventId}` | ADMIN, ALUMNI_RELATIONS | Update event. |
| Alumni Events | PATCH | `/api/alumni-events/{eventId}/publish` | ADMIN, ALUMNI_RELATIONS | Publish event and notify alumni. |
| Alumni Events | PATCH | `/api/alumni-events/{eventId}/complete` | ADMIN, ALUMNI_RELATIONS | Complete event. |
| Alumni Events | PATCH | `/api/alumni-events/{eventId}/cancel` | ADMIN, ALUMNI_RELATIONS | Cancel event. |
| Alumni Events | PATCH | `/api/alumni-events/{eventId}/rsvp` | ADMIN, ALUMNI_RELATIONS, EMPLOYEE | Increment RSVP for published event. |
| Alumni Events | DELETE | `/api/alumni-events/{eventId}` | ADMIN | Delete event. |
| Alumni Communications | POST | `/api/alumni-communications` | ADMIN, ALUMNI_RELATIONS | Create communication. |
| Alumni Communications | GET | `/api/alumni-communications` | ADMIN, ALUMNI_RELATIONS | List communications. |
| Alumni Communications | GET | `/api/alumni-communications/{communicationId}` | ADMIN, ALUMNI_RELATIONS | Get communication. |
| Alumni Communications | PUT | `/api/alumni-communications/{communicationId}` | ADMIN, ALUMNI_RELATIONS | Update draft/scheduled communication. |
| Alumni Communications | PATCH | `/api/alumni-communications/{communicationId}/schedule` | ADMIN, ALUMNI_RELATIONS | Schedule communication. |
| Alumni Communications | PATCH | `/api/alumni-communications/{communicationId}/send` | ADMIN, ALUMNI_RELATIONS | Send communication and notify alumni community. |
| Alumni Communications | PATCH | `/api/alumni-communications/{communicationId}/cancel` | ADMIN, ALUMNI_RELATIONS | Cancel communication. |
| Alumni Communications | DELETE | `/api/alumni-communications/{communicationId}` | ADMIN | Delete communication. |
| Alumni Communications | GET | `/api/alumni-communications/status/{status}` | ADMIN, ALUMNI_RELATIONS | Filter status. |
| Alumni Communications | GET | `/api/alumni-communications/type/{type}` | ADMIN, ALUMNI_RELATIONS | Filter type. |
| Alumni Communications | GET | `/api/alumni-communications/channel/{channel}` | ADMIN, ALUMNI_RELATIONS | Filter channel. |
| Alumni Communications | GET | `/api/alumni-communications/sent-by/{sentById}` | ADMIN, ALUMNI_RELATIONS | Filter sender. |
| Rehire Eligibility | POST | `/api/rehire-eligibilities` | ADMIN, HRBP, TALENT_ACQUISITION | Create eligibility review. |
| Rehire Eligibility | GET | `/api/rehire-eligibilities` | ADMIN, HRBP, TALENT_ACQUISITION | List eligibility records. |
| Rehire Eligibility | GET | `/api/rehire-eligibilities/{eligibilityId}` | ADMIN, HRBP, TALENT_ACQUISITION | Get eligibility. |
| Rehire Eligibility | GET | `/api/rehire-eligibilities/alumni/{alumniId}` | ADMIN, HRBP, TALENT_ACQUISITION | Eligibility by alumni. |
| Rehire Eligibility | GET | `/api/rehire-eligibilities/eligible-for-rehire/{eligibleForRehire}` | ADMIN, HRBP, TALENT_ACQUISITION | Filter rehire flag. |
| Rehire Eligibility | GET | `/api/rehire-eligibilities/status/{status}` | ADMIN, HRBP, TALENT_ACQUISITION | Filter status. |
| Rehire Eligibility | GET | `/api/rehire-eligibilities/reviewer/{reviewedById}` | ADMIN, HRBP, TALENT_ACQUISITION | Filter reviewer. |
| Rehire Eligibility | PUT | `/api/rehire-eligibilities/{eligibilityId}` | ADMIN, HRBP, TALENT_ACQUISITION | Update eligibility. |
| Rehire Eligibility | PATCH | `/api/rehire-eligibilities/{eligibilityId}/mark-eligible` | ADMIN, HRBP, TALENT_ACQUISITION | Mark eligible and notify alumni. |
| Rehire Eligibility | PATCH | `/api/rehire-eligibilities/{eligibilityId}/mark-ineligible` | ADMIN, HRBP, TALENT_ACQUISITION | Mark ineligible and notify alumni. |
| Rehire Eligibility | PATCH | `/api/rehire-eligibilities/{eligibilityId}/under-review` | ADMIN, HRBP, TALENT_ACQUISITION | Mark under review and notify alumni. |
| Rehire Eligibility | DELETE | `/api/rehire-eligibilities/{eligibilityId}` | ADMIN | Delete eligibility. |
| Boomerang Applications | POST | `/api/boomerang-applications` | ADMIN, HRBP, TALENT_ACQUISITION | Create boomerang application for eligible alumni. |
| Boomerang Applications | GET | `/api/boomerang-applications` | ADMIN, HRBP, TALENT_ACQUISITION | List applications. |
| Boomerang Applications | GET | `/api/boomerang-applications/{applicationId}` | ADMIN, HRBP, TALENT_ACQUISITION | Get application. |
| Boomerang Applications | GET | `/api/boomerang-applications/alumni/{alumniId}` | ADMIN, HRBP, TALENT_ACQUISITION | Applications by alumni. |
| Boomerang Applications | GET | `/api/boomerang-applications/recruiter/{recruiterId}` | ADMIN, HRBP, TALENT_ACQUISITION | Applications by recruiter. |
| Boomerang Applications | GET | `/api/boomerang-applications/job/{jobRequisitionId}` | ADMIN, HRBP, TALENT_ACQUISITION | Applications by job. |
| Boomerang Applications | GET | `/api/boomerang-applications/status/{status}` | ADMIN, HRBP, TALENT_ACQUISITION | Applications by status. |
| Boomerang Applications | PUT | `/api/boomerang-applications/{applicationId}` | ADMIN, HRBP, TALENT_ACQUISITION | Update application. |
| Boomerang Applications | PATCH | `/api/boomerang-applications/{applicationId}/status/{status}` | ADMIN, HRBP, TALENT_ACQUISITION | Update pipeline status and notify alumni. |
| Boomerang Applications | DELETE | `/api/boomerang-applications/{applicationId}` | ADMIN | Delete application. |
| Alumni Referrals | POST | `/api/alumni-referrals` | Staff or referral alumni owner | Create referral. |
| Alumni Referrals | GET | `/api/alumni-referrals` | ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS | List referrals. |
| Alumni Referrals | GET | `/api/alumni-referrals/{referralId}` | Staff or referral alumni owner | Get referral. |
| Alumni Referrals | GET | `/api/alumni-referrals/alumni/{alumniId}` | Staff or referral alumni owner | Referrals by alumni. |
| Alumni Referrals | GET | `/api/alumni-referrals/candidate/{candidateEmail}` | ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS | Referrals by candidate. |
| Alumni Referrals | GET | `/api/alumni-referrals/job/{jobRequisitionId}` | ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS | Referrals by job. |
| Alumni Referrals | GET | `/api/alumni-referrals/status/{status}` | ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS | Referrals by status. |
| Alumni Referrals | PUT | `/api/alumni-referrals/{referralId}` | ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS | Update referral. |
| Alumni Referrals | PATCH | `/api/alumni-referrals/{referralId}/status/{status}` | ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS | Update referral status and notify alumni. |
| Alumni Referrals | DELETE | `/api/alumni-referrals/{referralId}` | ADMIN | Delete referral. |
| Reports | POST | `/api/alumni-reports` | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Create analytics report; calculates metric if value omitted. |
| Reports | GET | `/api/alumni-reports` | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | List reports. |
| Reports | GET | `/api/alumni-reports/{reportId}` | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Get report. |
| Reports | GET | `/api/alumni-reports/scope/{scope}` | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Reports by scope. |
| Reports | GET | `/api/alumni-reports/metric/{metric}` | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Reports by metric. |
| Reports | DELETE | `/api/alumni-reports/{reportId}` | ADMIN | Delete report. |
| Notifications | POST | `/api/notifications` | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Create manual in-app notification. |
| Notifications | GET | `/api/notifications` | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | List notifications. |
| Notifications | GET | `/api/notifications/{notificationId}` | Staff or owner | Get notification. |
| Notifications | GET | `/api/notifications/user/{userId}` | Staff or same user | Notifications by user. |
| Notifications | GET | `/api/notifications/user/{userId}/unread` | Staff or same user | Unread notifications. |
| Notifications | GET | `/api/notifications/category/{category}` | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Filter category. |
| Notifications | PUT | `/api/notifications/{notificationId}` | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Update notification. |
| Notifications | PATCH | `/api/notifications/{notificationId}/read` | Staff or owner | Mark read. |
| Notifications | PATCH | `/api/notifications/{notificationId}/dismiss` | Staff or owner | Dismiss. |
| Notifications | DELETE | `/api/notifications/{notificationId}` | ADMIN | Delete notification. |
| Audit Logs | GET | `/api/audit-logs` | ADMIN | List audit logs. |
| Audit Logs | GET | `/api/audit-logs/user/{userId}` | ADMIN | Audit logs by user. |
| Audit Logs | GET | `/api/audit-logs/module/{module}` | ADMIN | Audit logs by module. |
| Admin Config | POST | `/api/admin-configs` | ADMIN | Create config/template/rule. |
| Admin Config | GET | `/api/admin-configs` | ADMIN | List configs. |
| Admin Config | GET | `/api/admin-configs/{configId}` | ADMIN | Get config. |
| Admin Config | GET | `/api/admin-configs/type/{type}` | ADMIN | Configs by type. |
| Admin Config | GET | `/api/admin-configs/active` | ADMIN | Active configs. |
| Admin Config | PUT | `/api/admin-configs/{configId}` | ADMIN | Update config. |
| Admin Config | DELETE | `/api/admin-configs/{configId}` | ADMIN | Delete config. |

## 6. Example Request Bodies

### login
```json
{ "email": "admin@cognizant.com", "password": "Check@rolenow26" }
```

### create_user
```json
{ "employeeId": "EMP1001", "name": "Departing Employee", "role": "EMPLOYEE", "email": "departing.employee@cognizant.com", "phone": "9999999999", "password": "Check@rolenow26", "accountType": "ACTIVE", "status": "ACTIVE" }
```

### create_case
```json
{ "employeeId": 1, "departureType": "RESIGNATION", "lastWorkingDate": "2026-07-31", "hrbpOwnerId": 2 }
```

### create_task
```json
{ "caseId": 1, "category": "IT", "taskDescription": "Revoke VPN access", "assignedToId": 3, "dueDate": "2026-07-20" }
```

### submit_survey
```json
{ "caseId": 1, "employeeId": 1, "managerSatisfactionScore": 4, "teamCultureScore": 4, "careerGrowthScore": 3, "compensationScore": 3, "overallScore": 4, "openTextFeedback": "Good team, growth concern.", "anonymised": true }
```

### admin_config
```json
{ "type": "OFFBOARDING_CHECKLIST_TEMPLATE", "name": "Default Enterprise Checklist", "configJson": "{\"tasks\":[\"Exit Survey\",\"Knowledge Handover\",\"IT Clearance\"]}", "updatedById": 1, "active": true }
```

## 7. Role Flow Test Plan
| Test ID | Role | Flow | Steps | Expected Result |
|---|---|---|---|---|
| RF-001 | ADMIN | Role use-case flow | 1. Seed users and login as admin.<br>2. Create managed HRBP, IT_OPS, ALUMNI_RELATIONS, TALENT_ACQUISITION, and EMPLOYEE users if needed.<br>3. Create admin configs for checklist template, exit survey template, rehire policy, alumni portal setting, and alumni segment template.<br>4. Create/read/update/delete records across modules as superuser.<br>5. Review audit logs and notifications. | Allowed actions return 2xx; forbidden actions return 403; owner-only checks block unrelated records. |
| RF-002 | HRBP | Role use-case flow | 1. Login as hrbp@cognizant.com.<br>2. Create offboarding case for an employee.<br>3. Verify default checklist tasks were generated.<br>4. Schedule exit interview and later complete it.<br>5. Review exit survey, knowledge handover, handover documents, and clearance.<br>6. Convert user to alumni and create alumni profile. | Allowed actions return 2xx; forbidden actions return 403; owner-only checks block unrelated records. |
| RF-003 | IT_OPS | Role use-case flow | 1. Login as itops@cognizant.com.<br>2. Fetch assigned offboarding tasks.<br>3. Complete IT/device/access revocation tasks.<br>4. Verify HRBP receives task completion notification.<br>5. Confirm IT_OPS cannot create users, delete cases, or access admin configs. | Allowed actions return 2xx; forbidden actions return 403; owner-only checks block unrelated records. |
| RF-004 | ALUMNI_RELATIONS | Role use-case flow | 1. Login as alumnirelations@cognizant.com.<br>2. Review alumni profiles.<br>3. Create, publish, complete, and cancel alumni events.<br>4. Create and send alumni communications.<br>5. Verify event/communication notifications are created for community opt-in alumni. | Allowed actions return 2xx; forbidden actions return 403; owner-only checks block unrelated records. |
| RF-005 | TALENT_ACQUISITION | Role use-case flow | 1. Login as talentacquisition@cognizant.com.<br>2. Review alumni profiles and rehire eligibility.<br>3. Create/advance boomerang application for eligible alumni.<br>4. Review and update alumni referrals.<br>5. Generate rehire/referral analytics reports. | Allowed actions return 2xx; forbidden actions return 403; owner-only checks block unrelated records. |
| RF-006 | EMPLOYEE | Role use-case flow | 1. Login as employee@cognizant.com.<br>2. View own tasks/notifications/profile only.<br>3. Submit exit survey for own offboarding case.<br>4. Update own alumni profile after conversion.<br>5. Create referral only for own alumni profile.<br>6. Confirm employee cannot access admin configs, user management, full reports, or unrelated profiles/referrals. | Allowed actions return 2xx; forbidden actions return 403; owner-only checks block unrelated records. |

## 8. Endpoint Test Matrix
| EP-001 | Public | Auth: POST /api/auth/register | Call `POST /api/auth/register` with valid token and payload for: Register a self-service employee account. Role is forced to EMPLOYEE. | Success returns 2xx; negative test: Invalid body or credentials should return 400/401. |
| EP-002 | Public | Auth: POST /api/auth/login | Call `POST /api/auth/login` with valid token and payload for: Authenticate and receive JWT token. | Success returns 2xx; negative test: Invalid body or credentials should return 400/401. |
| EP-003 | Authenticated | Auth: GET /api/auth/me | Call `GET /api/auth/me` with valid token and payload for: Read current logged-in user profile. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-004 | ADMIN | Users: POST /api/users | Call `POST /api/users` with valid token and payload for: Create managed users with selected role. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-005 | ADMIN, HRBP | Users: GET /api/users | Call `GET /api/users` with valid token and payload for: List users. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-006 | ADMIN, HRBP | Users: GET /api/users/{userId} | Call `GET /api/users/{userId}` with valid token and payload for: Get user by id. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-007 | ADMIN, HRBP | Users: GET /api/users/employee/{employeeId} | Call `GET /api/users/employee/{employeeId}` with valid token and payload for: Get user by employee id. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-008 | ADMIN, HRBP | Users: GET /api/users/role/{role} | Call `GET /api/users/role/{role}` with valid token and payload for: Filter users by role. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-009 | ADMIN, HRBP | Users: GET /api/users/status/{status} | Call `GET /api/users/status/{status}` with valid token and payload for: Filter users by status. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-010 | ADMIN | Users: PUT /api/users/{userId} | Call `PUT /api/users/{userId}` with valid token and payload for: Update user. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-011 | ADMIN, HRBP | Users: PATCH /api/users/{userId}/deactivate | Call `PATCH /api/users/{userId}/deactivate` with valid token and payload for: Deactivate user. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-012 | ADMIN, HRBP | Users: PATCH /api/users/{userId}/convert-to-alumni | Call `PATCH /api/users/{userId}/convert-to-alumni` with valid token and payload for: Convert active user to alumni account. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-013 | ADMIN | Users: DELETE /api/users/{userId} | Call `DELETE /api/users/{userId}` with valid token and payload for: Delete user. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-014 | ADMIN, HRBP | Offboarding Cases: POST /api/offboarding-cases | Call `POST /api/offboarding-cases` with valid token and payload for: Create offboarding case and auto-generate default checklist tasks. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-015 | ADMIN, HRBP | Offboarding Cases: GET /api/offboarding-cases | Call `GET /api/offboarding-cases` with valid token and payload for: List all cases. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-016 | ADMIN, HRBP, EMPLOYEE | Offboarding Cases: GET /api/offboarding-cases/{caseId} | Call `GET /api/offboarding-cases/{caseId}` with valid token and payload for: Get case by id. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-017 | ADMIN, HRBP | Offboarding Cases: GET /api/offboarding-cases/employee/{employeeId} | Call `GET /api/offboarding-cases/employee/{employeeId}` with valid token and payload for: Cases by employee. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-018 | ADMIN, HRBP | Offboarding Cases: GET /api/offboarding-cases/hrbp/{hrbpOwnerId} | Call `GET /api/offboarding-cases/hrbp/{hrbpOwnerId}` with valid token and payload for: Cases by HRBP owner. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-019 | ADMIN, HRBP | Offboarding Cases: GET /api/offboarding-cases/status/{status} | Call `GET /api/offboarding-cases/status/{status}` with valid token and payload for: Cases by status. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-020 | ADMIN, HRBP | Offboarding Cases: PUT /api/offboarding-cases/{caseId} | Call `PUT /api/offboarding-cases/{caseId}` with valid token and payload for: Update case. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-021 | ADMIN, HRBP | Offboarding Cases: PATCH /api/offboarding-cases/{caseId}/status/{status} | Call `PATCH /api/offboarding-cases/{caseId}/status/{status}` with valid token and payload for: Update case status. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-022 | ADMIN | Offboarding Cases: DELETE /api/offboarding-cases/{caseId} | Call `DELETE /api/offboarding-cases/{caseId}` with valid token and payload for: Delete case. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-023 | ADMIN, HRBP | Offboarding Tasks: POST /api/offboarding-tasks | Call `POST /api/offboarding-tasks` with valid token and payload for: Create task with category. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-024 | Staff or assigned user | Offboarding Tasks: GET /api/offboarding-tasks/{taskId} | Call `GET /api/offboarding-tasks/{taskId}` with valid token and payload for: Get task. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-025 | ADMIN, HRBP, IT_OPS | Offboarding Tasks: GET /api/offboarding-tasks/case/{caseId} | Call `GET /api/offboarding-tasks/case/{caseId}` with valid token and payload for: Tasks by case. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-026 | Staff or same user | Offboarding Tasks: GET /api/offboarding-tasks/assignee/{userId} | Call `GET /api/offboarding-tasks/assignee/{userId}` with valid token and payload for: Tasks by assignee. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-027 | ADMIN, HRBP, IT_OPS | Offboarding Tasks: PUT /api/offboarding-tasks/{taskId} | Call `PUT /api/offboarding-tasks/{taskId}` with valid token and payload for: Update task. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-028 | Staff or assigned user | Offboarding Tasks: PATCH /api/offboarding-tasks/{taskId}/complete | Call `PATCH /api/offboarding-tasks/{taskId}/complete` with valid token and payload for: Complete task. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-029 | ADMIN | Offboarding Tasks: DELETE /api/offboarding-tasks/{taskId} | Call `DELETE /api/offboarding-tasks/{taskId}` with valid token and payload for: Delete task. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-030 | ADMIN, HRBP | Clearance: POST /api/clearance-certificates | Call `POST /api/clearance-certificates` with valid token and payload for: Issue certificate; sets case COMPLETE or CLEARANCE_PENDING based on task state. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-031 | ADMIN, HRBP | Clearance: GET /api/clearance-certificates | Call `GET /api/clearance-certificates` with valid token and payload for: List certificates. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-032 | ADMIN, HRBP | Clearance: GET /api/clearance-certificates/{certId} | Call `GET /api/clearance-certificates/{certId}` with valid token and payload for: Get certificate. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-033 | ADMIN, HRBP, EMPLOYEE | Clearance: GET /api/clearance-certificates/case/{caseId} | Call `GET /api/clearance-certificates/case/{caseId}` with valid token and payload for: Certificate by case. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-034 | ADMIN, HRBP | Clearance: GET /api/clearance-certificates/status/{status} | Call `GET /api/clearance-certificates/status/{status}` with valid token and payload for: Certificates by status. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-035 | ADMIN | Clearance: DELETE /api/clearance-certificates/{certId} | Call `DELETE /api/clearance-certificates/{certId}` with valid token and payload for: Delete certificate. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-036 | ADMIN, HRBP | Exit Interviews: POST /api/exit-interviews | Call `POST /api/exit-interviews` with valid token and payload for: Schedule interview. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-037 | ADMIN, HRBP | Exit Interviews: GET /api/exit-interviews | Call `GET /api/exit-interviews` with valid token and payload for: List interviews. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-038 | ADMIN, HRBP, EMPLOYEE | Exit Interviews: GET /api/exit-interviews/{interviewId} | Call `GET /api/exit-interviews/{interviewId}` with valid token and payload for: Get interview. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-039 | ADMIN, HRBP, EMPLOYEE | Exit Interviews: GET /api/exit-interviews/case/{caseId} | Call `GET /api/exit-interviews/case/{caseId}` with valid token and payload for: Interview by case. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-040 | ADMIN, HRBP | Exit Interviews: GET /api/exit-interviews/employee/{employeeId} | Call `GET /api/exit-interviews/employee/{employeeId}` with valid token and payload for: Interviews by employee. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-041 | ADMIN, HRBP | Exit Interviews: GET /api/exit-interviews/interviewer/{interviewerId} | Call `GET /api/exit-interviews/interviewer/{interviewerId}` with valid token and payload for: Interviews by interviewer. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-042 | ADMIN, HRBP | Exit Interviews: GET /api/exit-interviews/status/{status} | Call `GET /api/exit-interviews/status/{status}` with valid token and payload for: Interviews by status. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-043 | ADMIN, HRBP | Exit Interviews: PUT /api/exit-interviews/{interviewId} | Call `PUT /api/exit-interviews/{interviewId}` with valid token and payload for: Update interview. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-044 | ADMIN, HRBP | Exit Interviews: PATCH /api/exit-interviews/{interviewId}/complete | Call `PATCH /api/exit-interviews/{interviewId}/complete` with valid token and payload for: Complete interview with reason and feedback. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-045 | ADMIN | Exit Interviews: DELETE /api/exit-interviews/{interviewId} | Call `DELETE /api/exit-interviews/{interviewId}` with valid token and payload for: Delete interview. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-046 | ADMIN, HRBP, EMPLOYEE | Exit Surveys: POST /api/exit-surveys | Call `POST /api/exit-surveys` with valid token and payload for: Submit survey once per case. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-047 | ADMIN, HRBP | Exit Surveys: GET /api/exit-surveys | Call `GET /api/exit-surveys` with valid token and payload for: List surveys. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-048 | ADMIN, HRBP | Exit Surveys: GET /api/exit-surveys/{responseId} | Call `GET /api/exit-surveys/{responseId}` with valid token and payload for: Get survey. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-049 | ADMIN, HRBP | Exit Surveys: GET /api/exit-surveys/case/{caseId} | Call `GET /api/exit-surveys/case/{caseId}` with valid token and payload for: Survey by case. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-050 | ADMIN, HRBP | Exit Surveys: GET /api/exit-surveys/employee/{employeeId} | Call `GET /api/exit-surveys/employee/{employeeId}` with valid token and payload for: Surveys by employee. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-051 | ADMIN, HRBP | Exit Surveys: GET /api/exit-surveys/anonymous | Call `GET /api/exit-surveys/anonymous` with valid token and payload for: Anonymous surveys. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-052 | ADMIN, HRBP | Exit Surveys: PUT /api/exit-surveys/{responseId} | Call `PUT /api/exit-surveys/{responseId}` with valid token and payload for: Update survey. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-053 | ADMIN | Exit Surveys: DELETE /api/exit-surveys/{responseId} | Call `DELETE /api/exit-surveys/{responseId}` with valid token and payload for: Delete survey. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-054 | ADMIN, HRBP, EMPLOYEE | Knowledge Handover: POST /api/knowledge-handovers | Call `POST /api/knowledge-handovers` with valid token and payload for: Create handover record. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-055 | ADMIN, HRBP | Knowledge Handover: GET /api/knowledge-handovers | Call `GET /api/knowledge-handovers` with valid token and payload for: List handovers. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-056 | ADMIN, HRBP, EMPLOYEE | Knowledge Handover: GET /api/knowledge-handovers/{handoverId} | Call `GET /api/knowledge-handovers/{handoverId}` with valid token and payload for: Get handover. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-057 | ADMIN, HRBP, EMPLOYEE | Knowledge Handover: GET /api/knowledge-handovers/case/{caseId} | Call `GET /api/knowledge-handovers/case/{caseId}` with valid token and payload for: Handover by case. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-058 | ADMIN, HRBP | Knowledge Handover: GET /api/knowledge-handovers/employee/{employeeId} | Call `GET /api/knowledge-handovers/employee/{employeeId}` with valid token and payload for: Handovers by employee. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-059 | ADMIN, HRBP, EMPLOYEE | Knowledge Handover: GET /api/knowledge-handovers/successor/{successorId} | Call `GET /api/knowledge-handovers/successor/{successorId}` with valid token and payload for: Handovers by successor. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-060 | ADMIN, HRBP | Knowledge Handover: GET /api/knowledge-handovers/status/{status} | Call `GET /api/knowledge-handovers/status/{status}` with valid token and payload for: Handovers by status. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-061 | ADMIN, HRBP, EMPLOYEE | Knowledge Handover: PUT /api/knowledge-handovers/{handoverId} | Call `PUT /api/knowledge-handovers/{handoverId}` with valid token and payload for: Update handover. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-062 | ADMIN, HRBP, EMPLOYEE | Knowledge Handover: PATCH /api/knowledge-handovers/{handoverId}/complete | Call `PATCH /api/knowledge-handovers/{handoverId}/complete` with valid token and payload for: Mark completed. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-063 | ADMIN, HRBP | Knowledge Handover: PATCH /api/knowledge-handovers/{handoverId}/manager-signoff | Call `PATCH /api/knowledge-handovers/{handoverId}/manager-signoff` with valid token and payload for: Manager signoff. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-064 | ADMIN | Knowledge Handover: DELETE /api/knowledge-handovers/{handoverId} | Call `DELETE /api/knowledge-handovers/{handoverId}` with valid token and payload for: Delete handover. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-065 | ADMIN, HRBP, EMPLOYEE | Handover Documents: POST /api/handover-documents | Call `POST /api/handover-documents` with valid token and payload for: Create document metadata with filePath. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-066 | ADMIN, HRBP, EMPLOYEE | Handover Documents: GET /api/handover-documents/{docId} | Call `GET /api/handover-documents/{docId}` with valid token and payload for: Get document. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-067 | ADMIN, HRBP, EMPLOYEE | Handover Documents: GET /api/handover-documents/handover/{handoverId} | Call `GET /api/handover-documents/handover/{handoverId}` with valid token and payload for: Documents by handover. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-068 | ADMIN, HRBP | Handover Documents: GET /api/handover-documents/type/{documentType} | Call `GET /api/handover-documents/type/{documentType}` with valid token and payload for: Documents by type. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-069 | ADMIN, HRBP | Handover Documents: GET /api/handover-documents/status/{status} | Call `GET /api/handover-documents/status/{status}` with valid token and payload for: Documents by status. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-070 | ADMIN, HRBP, EMPLOYEE | Handover Documents: PUT /api/handover-documents/{docId} | Call `PUT /api/handover-documents/{docId}` with valid token and payload for: Update document metadata. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-071 | ADMIN, HRBP, EMPLOYEE | Handover Documents: PATCH /api/handover-documents/{docId}/review | Call `PATCH /api/handover-documents/{docId}/review` with valid token and payload for: Mark reviewed by successor. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-072 | ADMIN | Handover Documents: DELETE /api/handover-documents/{docId} | Call `DELETE /api/handover-documents/{docId}` with valid token and payload for: Delete document. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-073 | ADMIN, HRBP | Alumni Profiles: POST /api/alumni-profiles | Call `POST /api/alumni-profiles` with valid token and payload for: Create alumni profile and convert user account to ALUMNI. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-074 | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Alumni Profiles: GET /api/alumni-profiles | Call `GET /api/alumni-profiles` with valid token and payload for: List profiles. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-075 | Staff or profile owner | Alumni Profiles: GET /api/alumni-profiles/{alumniId} | Call `GET /api/alumni-profiles/{alumniId}` with valid token and payload for: Get profile. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-076 | Staff or same user | Alumni Profiles: GET /api/alumni-profiles/user/{userId} | Call `GET /api/alumni-profiles/user/{userId}` with valid token and payload for: Get profile by user. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-077 | Staff | Alumni Profiles: GET /api/alumni-profiles/former-employee/{formerEmployeeId} | Call `GET /api/alumni-profiles/former-employee/{formerEmployeeId}` with valid token and payload for: Get by former employee id. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-078 | ADMIN, HRBP, ALUMNI_RELATIONS | Alumni Profiles: GET /api/alumni-profiles/engagement/{engagementTier} | Call `GET /api/alumni-profiles/engagement/{engagementTier}` with valid token and payload for: Filter engagement tier. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-079 | ADMIN, HRBP, ALUMNI_RELATIONS | Alumni Profiles: GET /api/alumni-profiles/status/{status} | Call `GET /api/alumni-profiles/status/{status}` with valid token and payload for: Filter status. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-080 | ADMIN, HRBP, ALUMNI_RELATIONS | Alumni Profiles: GET /api/alumni-profiles/community-opt-in | Call `GET /api/alumni-profiles/community-opt-in` with valid token and payload for: Opt-in profiles. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-081 | Staff or profile owner | Alumni Profiles: PUT /api/alumni-profiles/{alumniId} | Call `PUT /api/alumni-profiles/{alumniId}` with valid token and payload for: Update profile. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-082 | ADMIN, HRBP, ALUMNI_RELATIONS | Alumni Profiles: PATCH /api/alumni-profiles/{alumniId}/deactivate | Call `PATCH /api/alumni-profiles/{alumniId}/deactivate` with valid token and payload for: Deactivate profile. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-083 | ADMIN | Alumni Profiles: DELETE /api/alumni-profiles/{alumniId} | Call `DELETE /api/alumni-profiles/{alumniId}` with valid token and payload for: Delete profile. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-084 | ADMIN, ALUMNI_RELATIONS | Alumni Events: POST /api/alumni-events | Call `POST /api/alumni-events` with valid token and payload for: Create event. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-085 | ADMIN, ALUMNI_RELATIONS, EMPLOYEE, TALENT_ACQUISITION | Alumni Events: GET /api/alumni-events | Call `GET /api/alumni-events` with valid token and payload for: List events. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-086 | ADMIN, ALUMNI_RELATIONS, EMPLOYEE, TALENT_ACQUISITION | Alumni Events: GET /api/alumni-events/{eventId} | Call `GET /api/alumni-events/{eventId}` with valid token and payload for: Get event. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-087 | ADMIN, ALUMNI_RELATIONS | Alumni Events: GET /api/alumni-events/type/{eventType} | Call `GET /api/alumni-events/type/{eventType}` with valid token and payload for: Filter type. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-088 | ADMIN, ALUMNI_RELATIONS | Alumni Events: GET /api/alumni-events/status/{status} | Call `GET /api/alumni-events/status/{status}` with valid token and payload for: Filter status. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-089 | ADMIN, ALUMNI_RELATIONS | Alumni Events: GET /api/alumni-events/cohort/{targetCohort} | Call `GET /api/alumni-events/cohort/{targetCohort}` with valid token and payload for: Filter cohort. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-090 | ADMIN, ALUMNI_RELATIONS | Alumni Events: PUT /api/alumni-events/{eventId} | Call `PUT /api/alumni-events/{eventId}` with valid token and payload for: Update event. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-091 | ADMIN, ALUMNI_RELATIONS | Alumni Events: PATCH /api/alumni-events/{eventId}/publish | Call `PATCH /api/alumni-events/{eventId}/publish` with valid token and payload for: Publish event and notify alumni. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-092 | ADMIN, ALUMNI_RELATIONS | Alumni Events: PATCH /api/alumni-events/{eventId}/complete | Call `PATCH /api/alumni-events/{eventId}/complete` with valid token and payload for: Complete event. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-093 | ADMIN, ALUMNI_RELATIONS | Alumni Events: PATCH /api/alumni-events/{eventId}/cancel | Call `PATCH /api/alumni-events/{eventId}/cancel` with valid token and payload for: Cancel event. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-094 | ADMIN, ALUMNI_RELATIONS, EMPLOYEE | Alumni Events: PATCH /api/alumni-events/{eventId}/rsvp | Call `PATCH /api/alumni-events/{eventId}/rsvp` with valid token and payload for: Increment RSVP for published event. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-095 | ADMIN | Alumni Events: DELETE /api/alumni-events/{eventId} | Call `DELETE /api/alumni-events/{eventId}` with valid token and payload for: Delete event. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-096 | ADMIN, ALUMNI_RELATIONS | Alumni Communications: POST /api/alumni-communications | Call `POST /api/alumni-communications` with valid token and payload for: Create communication. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-097 | ADMIN, ALUMNI_RELATIONS | Alumni Communications: GET /api/alumni-communications | Call `GET /api/alumni-communications` with valid token and payload for: List communications. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-098 | ADMIN, ALUMNI_RELATIONS | Alumni Communications: GET /api/alumni-communications/{communicationId} | Call `GET /api/alumni-communications/{communicationId}` with valid token and payload for: Get communication. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-099 | ADMIN, ALUMNI_RELATIONS | Alumni Communications: PUT /api/alumni-communications/{communicationId} | Call `PUT /api/alumni-communications/{communicationId}` with valid token and payload for: Update draft/scheduled communication. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-100 | ADMIN, ALUMNI_RELATIONS | Alumni Communications: PATCH /api/alumni-communications/{communicationId}/schedule | Call `PATCH /api/alumni-communications/{communicationId}/schedule` with valid token and payload for: Schedule communication. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-101 | ADMIN, ALUMNI_RELATIONS | Alumni Communications: PATCH /api/alumni-communications/{communicationId}/send | Call `PATCH /api/alumni-communications/{communicationId}/send` with valid token and payload for: Send communication and notify alumni community. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-102 | ADMIN, ALUMNI_RELATIONS | Alumni Communications: PATCH /api/alumni-communications/{communicationId}/cancel | Call `PATCH /api/alumni-communications/{communicationId}/cancel` with valid token and payload for: Cancel communication. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-103 | ADMIN | Alumni Communications: DELETE /api/alumni-communications/{communicationId} | Call `DELETE /api/alumni-communications/{communicationId}` with valid token and payload for: Delete communication. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-104 | ADMIN, ALUMNI_RELATIONS | Alumni Communications: GET /api/alumni-communications/status/{status} | Call `GET /api/alumni-communications/status/{status}` with valid token and payload for: Filter status. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-105 | ADMIN, ALUMNI_RELATIONS | Alumni Communications: GET /api/alumni-communications/type/{type} | Call `GET /api/alumni-communications/type/{type}` with valid token and payload for: Filter type. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-106 | ADMIN, ALUMNI_RELATIONS | Alumni Communications: GET /api/alumni-communications/channel/{channel} | Call `GET /api/alumni-communications/channel/{channel}` with valid token and payload for: Filter channel. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-107 | ADMIN, ALUMNI_RELATIONS | Alumni Communications: GET /api/alumni-communications/sent-by/{sentById} | Call `GET /api/alumni-communications/sent-by/{sentById}` with valid token and payload for: Filter sender. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-108 | ADMIN, HRBP, TALENT_ACQUISITION | Rehire Eligibility: POST /api/rehire-eligibilities | Call `POST /api/rehire-eligibilities` with valid token and payload for: Create eligibility review. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-109 | ADMIN, HRBP, TALENT_ACQUISITION | Rehire Eligibility: GET /api/rehire-eligibilities | Call `GET /api/rehire-eligibilities` with valid token and payload for: List eligibility records. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-110 | ADMIN, HRBP, TALENT_ACQUISITION | Rehire Eligibility: GET /api/rehire-eligibilities/{eligibilityId} | Call `GET /api/rehire-eligibilities/{eligibilityId}` with valid token and payload for: Get eligibility. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-111 | ADMIN, HRBP, TALENT_ACQUISITION | Rehire Eligibility: GET /api/rehire-eligibilities/alumni/{alumniId} | Call `GET /api/rehire-eligibilities/alumni/{alumniId}` with valid token and payload for: Eligibility by alumni. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-112 | ADMIN, HRBP, TALENT_ACQUISITION | Rehire Eligibility: GET /api/rehire-eligibilities/eligible-for-rehire/{eligibleForRehire} | Call `GET /api/rehire-eligibilities/eligible-for-rehire/{eligibleForRehire}` with valid token and payload for: Filter rehire flag. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-113 | ADMIN, HRBP, TALENT_ACQUISITION | Rehire Eligibility: GET /api/rehire-eligibilities/status/{status} | Call `GET /api/rehire-eligibilities/status/{status}` with valid token and payload for: Filter status. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-114 | ADMIN, HRBP, TALENT_ACQUISITION | Rehire Eligibility: GET /api/rehire-eligibilities/reviewer/{reviewedById} | Call `GET /api/rehire-eligibilities/reviewer/{reviewedById}` with valid token and payload for: Filter reviewer. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-115 | ADMIN, HRBP, TALENT_ACQUISITION | Rehire Eligibility: PUT /api/rehire-eligibilities/{eligibilityId} | Call `PUT /api/rehire-eligibilities/{eligibilityId}` with valid token and payload for: Update eligibility. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-116 | ADMIN, HRBP, TALENT_ACQUISITION | Rehire Eligibility: PATCH /api/rehire-eligibilities/{eligibilityId}/mark-eligible | Call `PATCH /api/rehire-eligibilities/{eligibilityId}/mark-eligible` with valid token and payload for: Mark eligible and notify alumni. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-117 | ADMIN, HRBP, TALENT_ACQUISITION | Rehire Eligibility: PATCH /api/rehire-eligibilities/{eligibilityId}/mark-ineligible | Call `PATCH /api/rehire-eligibilities/{eligibilityId}/mark-ineligible` with valid token and payload for: Mark ineligible and notify alumni. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-118 | ADMIN, HRBP, TALENT_ACQUISITION | Rehire Eligibility: PATCH /api/rehire-eligibilities/{eligibilityId}/under-review | Call `PATCH /api/rehire-eligibilities/{eligibilityId}/under-review` with valid token and payload for: Mark under review and notify alumni. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-119 | ADMIN | Rehire Eligibility: DELETE /api/rehire-eligibilities/{eligibilityId} | Call `DELETE /api/rehire-eligibilities/{eligibilityId}` with valid token and payload for: Delete eligibility. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-120 | ADMIN, HRBP, TALENT_ACQUISITION | Boomerang Applications: POST /api/boomerang-applications | Call `POST /api/boomerang-applications` with valid token and payload for: Create boomerang application for eligible alumni. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-121 | ADMIN, HRBP, TALENT_ACQUISITION | Boomerang Applications: GET /api/boomerang-applications | Call `GET /api/boomerang-applications` with valid token and payload for: List applications. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-122 | ADMIN, HRBP, TALENT_ACQUISITION | Boomerang Applications: GET /api/boomerang-applications/{applicationId} | Call `GET /api/boomerang-applications/{applicationId}` with valid token and payload for: Get application. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-123 | ADMIN, HRBP, TALENT_ACQUISITION | Boomerang Applications: GET /api/boomerang-applications/alumni/{alumniId} | Call `GET /api/boomerang-applications/alumni/{alumniId}` with valid token and payload for: Applications by alumni. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-124 | ADMIN, HRBP, TALENT_ACQUISITION | Boomerang Applications: GET /api/boomerang-applications/recruiter/{recruiterId} | Call `GET /api/boomerang-applications/recruiter/{recruiterId}` with valid token and payload for: Applications by recruiter. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-125 | ADMIN, HRBP, TALENT_ACQUISITION | Boomerang Applications: GET /api/boomerang-applications/job/{jobRequisitionId} | Call `GET /api/boomerang-applications/job/{jobRequisitionId}` with valid token and payload for: Applications by job. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-126 | ADMIN, HRBP, TALENT_ACQUISITION | Boomerang Applications: GET /api/boomerang-applications/status/{status} | Call `GET /api/boomerang-applications/status/{status}` with valid token and payload for: Applications by status. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-127 | ADMIN, HRBP, TALENT_ACQUISITION | Boomerang Applications: PUT /api/boomerang-applications/{applicationId} | Call `PUT /api/boomerang-applications/{applicationId}` with valid token and payload for: Update application. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-128 | ADMIN, HRBP, TALENT_ACQUISITION | Boomerang Applications: PATCH /api/boomerang-applications/{applicationId}/status/{status} | Call `PATCH /api/boomerang-applications/{applicationId}/status/{status}` with valid token and payload for: Update pipeline status and notify alumni. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-129 | ADMIN | Boomerang Applications: DELETE /api/boomerang-applications/{applicationId} | Call `DELETE /api/boomerang-applications/{applicationId}` with valid token and payload for: Delete application. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-130 | Staff or referral alumni owner | Alumni Referrals: POST /api/alumni-referrals | Call `POST /api/alumni-referrals` with valid token and payload for: Create referral. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-131 | ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS | Alumni Referrals: GET /api/alumni-referrals | Call `GET /api/alumni-referrals` with valid token and payload for: List referrals. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-132 | Staff or referral alumni owner | Alumni Referrals: GET /api/alumni-referrals/{referralId} | Call `GET /api/alumni-referrals/{referralId}` with valid token and payload for: Get referral. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-133 | Staff or referral alumni owner | Alumni Referrals: GET /api/alumni-referrals/alumni/{alumniId} | Call `GET /api/alumni-referrals/alumni/{alumniId}` with valid token and payload for: Referrals by alumni. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-134 | ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS | Alumni Referrals: GET /api/alumni-referrals/candidate/{candidateEmail} | Call `GET /api/alumni-referrals/candidate/{candidateEmail}` with valid token and payload for: Referrals by candidate. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-135 | ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS | Alumni Referrals: GET /api/alumni-referrals/job/{jobRequisitionId} | Call `GET /api/alumni-referrals/job/{jobRequisitionId}` with valid token and payload for: Referrals by job. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-136 | ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS | Alumni Referrals: GET /api/alumni-referrals/status/{status} | Call `GET /api/alumni-referrals/status/{status}` with valid token and payload for: Referrals by status. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-137 | ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS | Alumni Referrals: PUT /api/alumni-referrals/{referralId} | Call `PUT /api/alumni-referrals/{referralId}` with valid token and payload for: Update referral. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-138 | ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS | Alumni Referrals: PATCH /api/alumni-referrals/{referralId}/status/{status} | Call `PATCH /api/alumni-referrals/{referralId}/status/{status}` with valid token and payload for: Update referral status and notify alumni. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-139 | ADMIN | Alumni Referrals: DELETE /api/alumni-referrals/{referralId} | Call `DELETE /api/alumni-referrals/{referralId}` with valid token and payload for: Delete referral. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-140 | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Reports: POST /api/alumni-reports | Call `POST /api/alumni-reports` with valid token and payload for: Create analytics report; calculates metric if value omitted. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-141 | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Reports: GET /api/alumni-reports | Call `GET /api/alumni-reports` with valid token and payload for: List reports. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-142 | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Reports: GET /api/alumni-reports/{reportId} | Call `GET /api/alumni-reports/{reportId}` with valid token and payload for: Get report. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-143 | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Reports: GET /api/alumni-reports/scope/{scope} | Call `GET /api/alumni-reports/scope/{scope}` with valid token and payload for: Reports by scope. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-144 | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Reports: GET /api/alumni-reports/metric/{metric} | Call `GET /api/alumni-reports/metric/{metric}` with valid token and payload for: Reports by metric. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-145 | ADMIN | Reports: DELETE /api/alumni-reports/{reportId} | Call `DELETE /api/alumni-reports/{reportId}` with valid token and payload for: Delete report. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-146 | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Notifications: POST /api/notifications | Call `POST /api/notifications` with valid token and payload for: Create manual in-app notification. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-147 | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Notifications: GET /api/notifications | Call `GET /api/notifications` with valid token and payload for: List notifications. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-148 | Staff or owner | Notifications: GET /api/notifications/{notificationId} | Call `GET /api/notifications/{notificationId}` with valid token and payload for: Get notification. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-149 | Staff or same user | Notifications: GET /api/notifications/user/{userId} | Call `GET /api/notifications/user/{userId}` with valid token and payload for: Notifications by user. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-150 | Staff or same user | Notifications: GET /api/notifications/user/{userId}/unread | Call `GET /api/notifications/user/{userId}/unread` with valid token and payload for: Unread notifications. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-151 | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Notifications: GET /api/notifications/category/{category} | Call `GET /api/notifications/category/{category}` with valid token and payload for: Filter category. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-152 | ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION | Notifications: PUT /api/notifications/{notificationId} | Call `PUT /api/notifications/{notificationId}` with valid token and payload for: Update notification. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-153 | Staff or owner | Notifications: PATCH /api/notifications/{notificationId}/read | Call `PATCH /api/notifications/{notificationId}/read` with valid token and payload for: Mark read. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-154 | Staff or owner | Notifications: PATCH /api/notifications/{notificationId}/dismiss | Call `PATCH /api/notifications/{notificationId}/dismiss` with valid token and payload for: Dismiss. | Success returns 2xx; negative test: Use another employee token for unrelated record; expect 403. |
| EP-155 | ADMIN | Notifications: DELETE /api/notifications/{notificationId} | Call `DELETE /api/notifications/{notificationId}` with valid token and payload for: Delete notification. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-156 | ADMIN | Audit Logs: GET /api/audit-logs | Call `GET /api/audit-logs` with valid token and payload for: List audit logs. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-157 | ADMIN | Audit Logs: GET /api/audit-logs/user/{userId} | Call `GET /api/audit-logs/user/{userId}` with valid token and payload for: Audit logs by user. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-158 | ADMIN | Audit Logs: GET /api/audit-logs/module/{module} | Call `GET /api/audit-logs/module/{module}` with valid token and payload for: Audit logs by module. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-159 | ADMIN | Admin Config: POST /api/admin-configs | Call `POST /api/admin-configs` with valid token and payload for: Create config/template/rule. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-160 | ADMIN | Admin Config: GET /api/admin-configs | Call `GET /api/admin-configs` with valid token and payload for: List configs. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-161 | ADMIN | Admin Config: GET /api/admin-configs/{configId} | Call `GET /api/admin-configs/{configId}` with valid token and payload for: Get config. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-162 | ADMIN | Admin Config: GET /api/admin-configs/type/{type} | Call `GET /api/admin-configs/type/{type}` with valid token and payload for: Configs by type. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-163 | ADMIN | Admin Config: GET /api/admin-configs/active | Call `GET /api/admin-configs/active` with valid token and payload for: Active configs. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-164 | ADMIN | Admin Config: PUT /api/admin-configs/{configId} | Call `PUT /api/admin-configs/{configId}` with valid token and payload for: Update config. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |
| EP-165 | ADMIN | Admin Config: DELETE /api/admin-configs/{configId} | Call `DELETE /api/admin-configs/{configId}` with valid token and payload for: Delete config. | Success returns 2xx; negative test: Use EMPLOYEE token when endpoint is staff/admin-only; expect 403. |

## 9. Notification Integrity Tests

- Login creates a sign-in notification for the user.
- Offboarding case creation notifies employee and HRBP.
- Task creation notifies assignee; task completion notifies HRBP owner.
- Exit interview schedule/complete notifies employee.
- Alumni event publish notifies opted-in alumni.
- Alumni communication send notifies opted-in alumni.
- Rehire eligibility changes notify alumni.
- Boomerang application changes notify alumni.
- Referral create/update/status changes notify alumni.

## 10. Audit Integrity Tests

- Auth register/login create audit logs.
- Offboarding case create/update/status creates audit logs.
- Exit interview schedule/update/complete creates audit logs.
- Exit survey submit/update creates audit logs.
- Knowledge handover create/update/complete/signoff creates audit logs.
- Clearance certificate issue creates audit logs.
- Admin config create/update/delete creates audit logs.
- Talent pipeline actions create audit logs.
- Verify with `GET /api/audit-logs` using ADMIN token.

## 11. Backend Coverage Status

- Auth, RBAC, seeded roles: covered.
- Offboarding cases/tasks/clearance: covered.
- Exit interview/survey: covered.
- Knowledge handover/doc metadata: covered.
- Alumni profiles/events/communications: covered.
- Rehire eligibility/boomerang/referrals: covered.
- Reports/basic analytics: covered.
- Notifications for major in-app events: covered.
- Audit logs: covered.
- Admin configuration templates/rules/settings: covered.

## 12. Remaining Technical Notes

- Maven test execution is currently blocked on this machine because `mvnw.cmd` cannot find `powershell`.
- Java 21 is configured in `pom.xml`; local `javac` detected in this shell is Java 8, so compilation requires a Java 21 environment.
- The backend still stores handover documents as `filePath` metadata, not multipart file storage.
- Flyway is enabled, but migration scripts are not yet present.
- No frontend is included in this repository.

