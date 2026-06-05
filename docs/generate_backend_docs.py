from pathlib import Path
import textwrap


OUT_DIR = Path(__file__).resolve().parent
MD_PATH = OUT_DIR / "AlumniBridge_Backend_API_Testing_Documentation.md"
PDF_PATH = OUT_DIR / "AlumniBridge_Backend_API_Testing_Documentation.pdf"


BASE_URL = "http://localhost:8080"
COMMON_PASSWORD = "Check@rolenow26"


SEED_USERS = [
    ("ADMIN", "admin@cognizant.com"),
    ("HRBP", "hrbp@cognizant.com"),
    ("IT_OPS", "itops@cognizant.com"),
    ("ALUMNI_RELATIONS", "alumnirelations@cognizant.com"),
    ("TALENT_ACQUISITION", "talentacquisition@cognizant.com"),
    ("EMPLOYEE", "employee@cognizant.com"),
]


ENDPOINTS = [
    ("Auth", "POST", "/api/auth/register", "Public", "Register a self-service employee account. Role is forced to EMPLOYEE."),
    ("Auth", "POST", "/api/auth/login", "Public", "Authenticate and receive JWT token."),
    ("Auth", "GET", "/api/auth/me", "Authenticated", "Read current logged-in user profile."),

    ("Users", "POST", "/api/users", "ADMIN", "Create managed users with selected role."),
    ("Users", "GET", "/api/users", "ADMIN, HRBP", "List users."),
    ("Users", "GET", "/api/users/{userId}", "ADMIN, HRBP", "Get user by id."),
    ("Users", "GET", "/api/users/employee/{employeeId}", "ADMIN, HRBP", "Get user by employee id."),
    ("Users", "GET", "/api/users/role/{role}", "ADMIN, HRBP", "Filter users by role."),
    ("Users", "GET", "/api/users/status/{status}", "ADMIN, HRBP", "Filter users by status."),
    ("Users", "PUT", "/api/users/{userId}", "ADMIN", "Update user."),
    ("Users", "PATCH", "/api/users/{userId}/deactivate", "ADMIN, HRBP", "Deactivate user."),
    ("Users", "PATCH", "/api/users/{userId}/convert-to-alumni", "ADMIN, HRBP", "Convert active user to alumni account."),
    ("Users", "DELETE", "/api/users/{userId}", "ADMIN", "Delete user."),

    ("Offboarding Cases", "POST", "/api/offboarding-cases", "ADMIN, HRBP", "Create offboarding case and auto-generate default checklist tasks."),
    ("Offboarding Cases", "GET", "/api/offboarding-cases", "ADMIN, HRBP", "List all cases."),
    ("Offboarding Cases", "GET", "/api/offboarding-cases/{caseId}", "ADMIN, HRBP, EMPLOYEE", "Get case by id."),
    ("Offboarding Cases", "GET", "/api/offboarding-cases/employee/{employeeId}", "ADMIN, HRBP", "Cases by employee."),
    ("Offboarding Cases", "GET", "/api/offboarding-cases/hrbp/{hrbpOwnerId}", "ADMIN, HRBP", "Cases by HRBP owner."),
    ("Offboarding Cases", "GET", "/api/offboarding-cases/status/{status}", "ADMIN, HRBP", "Cases by status."),
    ("Offboarding Cases", "PUT", "/api/offboarding-cases/{caseId}", "ADMIN, HRBP", "Update case."),
    ("Offboarding Cases", "PATCH", "/api/offboarding-cases/{caseId}/status/{status}", "ADMIN, HRBP", "Update case status."),
    ("Offboarding Cases", "DELETE", "/api/offboarding-cases/{caseId}", "ADMIN", "Delete case."),

    ("Offboarding Tasks", "POST", "/api/offboarding-tasks", "ADMIN, HRBP", "Create task with category."),
    ("Offboarding Tasks", "GET", "/api/offboarding-tasks/{taskId}", "Staff or assigned user", "Get task."),
    ("Offboarding Tasks", "GET", "/api/offboarding-tasks/case/{caseId}", "ADMIN, HRBP, IT_OPS", "Tasks by case."),
    ("Offboarding Tasks", "GET", "/api/offboarding-tasks/assignee/{userId}", "Staff or same user", "Tasks by assignee."),
    ("Offboarding Tasks", "PUT", "/api/offboarding-tasks/{taskId}", "ADMIN, HRBP, IT_OPS", "Update task."),
    ("Offboarding Tasks", "PATCH", "/api/offboarding-tasks/{taskId}/complete", "Staff or assigned user", "Complete task."),
    ("Offboarding Tasks", "DELETE", "/api/offboarding-tasks/{taskId}", "ADMIN", "Delete task."),

    ("Clearance", "POST", "/api/clearance-certificates", "ADMIN, HRBP", "Issue certificate; sets case COMPLETE or CLEARANCE_PENDING based on task state."),
    ("Clearance", "GET", "/api/clearance-certificates", "ADMIN, HRBP", "List certificates."),
    ("Clearance", "GET", "/api/clearance-certificates/{certId}", "ADMIN, HRBP", "Get certificate."),
    ("Clearance", "GET", "/api/clearance-certificates/case/{caseId}", "ADMIN, HRBP, EMPLOYEE", "Certificate by case."),
    ("Clearance", "GET", "/api/clearance-certificates/status/{status}", "ADMIN, HRBP", "Certificates by status."),
    ("Clearance", "DELETE", "/api/clearance-certificates/{certId}", "ADMIN", "Delete certificate."),

    ("Exit Interviews", "POST", "/api/exit-interviews", "ADMIN, HRBP", "Schedule interview."),
    ("Exit Interviews", "GET", "/api/exit-interviews", "ADMIN, HRBP", "List interviews."),
    ("Exit Interviews", "GET", "/api/exit-interviews/{interviewId}", "ADMIN, HRBP, EMPLOYEE", "Get interview."),
    ("Exit Interviews", "GET", "/api/exit-interviews/case/{caseId}", "ADMIN, HRBP, EMPLOYEE", "Interview by case."),
    ("Exit Interviews", "GET", "/api/exit-interviews/employee/{employeeId}", "ADMIN, HRBP", "Interviews by employee."),
    ("Exit Interviews", "GET", "/api/exit-interviews/interviewer/{interviewerId}", "ADMIN, HRBP", "Interviews by interviewer."),
    ("Exit Interviews", "GET", "/api/exit-interviews/status/{status}", "ADMIN, HRBP", "Interviews by status."),
    ("Exit Interviews", "PUT", "/api/exit-interviews/{interviewId}", "ADMIN, HRBP", "Update interview."),
    ("Exit Interviews", "PATCH", "/api/exit-interviews/{interviewId}/complete", "ADMIN, HRBP", "Complete interview with reason and feedback."),
    ("Exit Interviews", "DELETE", "/api/exit-interviews/{interviewId}", "ADMIN", "Delete interview."),

    ("Exit Surveys", "POST", "/api/exit-surveys", "ADMIN, HRBP, EMPLOYEE", "Submit survey once per case."),
    ("Exit Surveys", "GET", "/api/exit-surveys", "ADMIN, HRBP", "List surveys."),
    ("Exit Surveys", "GET", "/api/exit-surveys/{responseId}", "ADMIN, HRBP", "Get survey."),
    ("Exit Surveys", "GET", "/api/exit-surveys/case/{caseId}", "ADMIN, HRBP", "Survey by case."),
    ("Exit Surveys", "GET", "/api/exit-surveys/employee/{employeeId}", "ADMIN, HRBP", "Surveys by employee."),
    ("Exit Surveys", "GET", "/api/exit-surveys/anonymous", "ADMIN, HRBP", "Anonymous surveys."),
    ("Exit Surveys", "PUT", "/api/exit-surveys/{responseId}", "ADMIN, HRBP", "Update survey."),
    ("Exit Surveys", "DELETE", "/api/exit-surveys/{responseId}", "ADMIN", "Delete survey."),

    ("Knowledge Handover", "POST", "/api/knowledge-handovers", "ADMIN, HRBP, EMPLOYEE", "Create handover record."),
    ("Knowledge Handover", "GET", "/api/knowledge-handovers", "ADMIN, HRBP", "List handovers."),
    ("Knowledge Handover", "GET", "/api/knowledge-handovers/{handoverId}", "ADMIN, HRBP, EMPLOYEE", "Get handover."),
    ("Knowledge Handover", "GET", "/api/knowledge-handovers/case/{caseId}", "ADMIN, HRBP, EMPLOYEE", "Handover by case."),
    ("Knowledge Handover", "GET", "/api/knowledge-handovers/employee/{employeeId}", "ADMIN, HRBP", "Handovers by employee."),
    ("Knowledge Handover", "GET", "/api/knowledge-handovers/successor/{successorId}", "ADMIN, HRBP, EMPLOYEE", "Handovers by successor."),
    ("Knowledge Handover", "GET", "/api/knowledge-handovers/status/{status}", "ADMIN, HRBP", "Handovers by status."),
    ("Knowledge Handover", "PUT", "/api/knowledge-handovers/{handoverId}", "ADMIN, HRBP, EMPLOYEE", "Update handover."),
    ("Knowledge Handover", "PATCH", "/api/knowledge-handovers/{handoverId}/complete", "ADMIN, HRBP, EMPLOYEE", "Mark completed."),
    ("Knowledge Handover", "PATCH", "/api/knowledge-handovers/{handoverId}/manager-signoff", "ADMIN, HRBP", "Manager signoff."),
    ("Knowledge Handover", "DELETE", "/api/knowledge-handovers/{handoverId}", "ADMIN", "Delete handover."),

    ("Handover Documents", "POST", "/api/handover-documents", "ADMIN, HRBP, EMPLOYEE", "Create document metadata with filePath."),
    ("Handover Documents", "GET", "/api/handover-documents/{docId}", "ADMIN, HRBP, EMPLOYEE", "Get document."),
    ("Handover Documents", "GET", "/api/handover-documents/handover/{handoverId}", "ADMIN, HRBP, EMPLOYEE", "Documents by handover."),
    ("Handover Documents", "GET", "/api/handover-documents/type/{documentType}", "ADMIN, HRBP", "Documents by type."),
    ("Handover Documents", "GET", "/api/handover-documents/status/{status}", "ADMIN, HRBP", "Documents by status."),
    ("Handover Documents", "PUT", "/api/handover-documents/{docId}", "ADMIN, HRBP, EMPLOYEE", "Update document metadata."),
    ("Handover Documents", "PATCH", "/api/handover-documents/{docId}/review", "ADMIN, HRBP, EMPLOYEE", "Mark reviewed by successor."),
    ("Handover Documents", "DELETE", "/api/handover-documents/{docId}", "ADMIN", "Delete document."),

    ("Alumni Profiles", "POST", "/api/alumni-profiles", "ADMIN, HRBP", "Create alumni profile and convert user account to ALUMNI."),
    ("Alumni Profiles", "GET", "/api/alumni-profiles", "ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION", "List profiles."),
    ("Alumni Profiles", "GET", "/api/alumni-profiles/{alumniId}", "Staff or profile owner", "Get profile."),
    ("Alumni Profiles", "GET", "/api/alumni-profiles/user/{userId}", "Staff or same user", "Get profile by user."),
    ("Alumni Profiles", "GET", "/api/alumni-profiles/former-employee/{formerEmployeeId}", "Staff", "Get by former employee id."),
    ("Alumni Profiles", "GET", "/api/alumni-profiles/engagement/{engagementTier}", "ADMIN, HRBP, ALUMNI_RELATIONS", "Filter engagement tier."),
    ("Alumni Profiles", "GET", "/api/alumni-profiles/status/{status}", "ADMIN, HRBP, ALUMNI_RELATIONS", "Filter status."),
    ("Alumni Profiles", "GET", "/api/alumni-profiles/community-opt-in", "ADMIN, HRBP, ALUMNI_RELATIONS", "Opt-in profiles."),
    ("Alumni Profiles", "PUT", "/api/alumni-profiles/{alumniId}", "Staff or profile owner", "Update profile."),
    ("Alumni Profiles", "PATCH", "/api/alumni-profiles/{alumniId}/deactivate", "ADMIN, HRBP, ALUMNI_RELATIONS", "Deactivate profile."),
    ("Alumni Profiles", "DELETE", "/api/alumni-profiles/{alumniId}", "ADMIN", "Delete profile."),

    ("Alumni Events", "POST", "/api/alumni-events", "ADMIN, ALUMNI_RELATIONS", "Create event."),
    ("Alumni Events", "GET", "/api/alumni-events", "ADMIN, ALUMNI_RELATIONS, EMPLOYEE, TALENT_ACQUISITION", "List events."),
    ("Alumni Events", "GET", "/api/alumni-events/{eventId}", "ADMIN, ALUMNI_RELATIONS, EMPLOYEE, TALENT_ACQUISITION", "Get event."),
    ("Alumni Events", "GET", "/api/alumni-events/type/{eventType}", "ADMIN, ALUMNI_RELATIONS", "Filter type."),
    ("Alumni Events", "GET", "/api/alumni-events/status/{status}", "ADMIN, ALUMNI_RELATIONS", "Filter status."),
    ("Alumni Events", "GET", "/api/alumni-events/cohort/{targetCohort}", "ADMIN, ALUMNI_RELATIONS", "Filter cohort."),
    ("Alumni Events", "PUT", "/api/alumni-events/{eventId}", "ADMIN, ALUMNI_RELATIONS", "Update event."),
    ("Alumni Events", "PATCH", "/api/alumni-events/{eventId}/publish", "ADMIN, ALUMNI_RELATIONS", "Publish event and notify alumni."),
    ("Alumni Events", "PATCH", "/api/alumni-events/{eventId}/complete", "ADMIN, ALUMNI_RELATIONS", "Complete event."),
    ("Alumni Events", "PATCH", "/api/alumni-events/{eventId}/cancel", "ADMIN, ALUMNI_RELATIONS", "Cancel event."),
    ("Alumni Events", "PATCH", "/api/alumni-events/{eventId}/rsvp", "ADMIN, ALUMNI_RELATIONS, EMPLOYEE", "Increment RSVP for published event."),
    ("Alumni Events", "DELETE", "/api/alumni-events/{eventId}", "ADMIN", "Delete event."),

    ("Alumni Communications", "POST", "/api/alumni-communications", "ADMIN, ALUMNI_RELATIONS", "Create communication."),
    ("Alumni Communications", "GET", "/api/alumni-communications", "ADMIN, ALUMNI_RELATIONS", "List communications."),
    ("Alumni Communications", "GET", "/api/alumni-communications/{communicationId}", "ADMIN, ALUMNI_RELATIONS", "Get communication."),
    ("Alumni Communications", "PUT", "/api/alumni-communications/{communicationId}", "ADMIN, ALUMNI_RELATIONS", "Update draft/scheduled communication."),
    ("Alumni Communications", "PATCH", "/api/alumni-communications/{communicationId}/schedule", "ADMIN, ALUMNI_RELATIONS", "Schedule communication."),
    ("Alumni Communications", "PATCH", "/api/alumni-communications/{communicationId}/send", "ADMIN, ALUMNI_RELATIONS", "Send communication and notify alumni community."),
    ("Alumni Communications", "PATCH", "/api/alumni-communications/{communicationId}/cancel", "ADMIN, ALUMNI_RELATIONS", "Cancel communication."),
    ("Alumni Communications", "DELETE", "/api/alumni-communications/{communicationId}", "ADMIN", "Delete communication."),
    ("Alumni Communications", "GET", "/api/alumni-communications/status/{status}", "ADMIN, ALUMNI_RELATIONS", "Filter status."),
    ("Alumni Communications", "GET", "/api/alumni-communications/type/{type}", "ADMIN, ALUMNI_RELATIONS", "Filter type."),
    ("Alumni Communications", "GET", "/api/alumni-communications/channel/{channel}", "ADMIN, ALUMNI_RELATIONS", "Filter channel."),
    ("Alumni Communications", "GET", "/api/alumni-communications/sent-by/{sentById}", "ADMIN, ALUMNI_RELATIONS", "Filter sender."),

    ("Rehire Eligibility", "POST", "/api/rehire-eligibilities", "ADMIN, HRBP, TALENT_ACQUISITION", "Create eligibility review."),
    ("Rehire Eligibility", "GET", "/api/rehire-eligibilities", "ADMIN, HRBP, TALENT_ACQUISITION", "List eligibility records."),
    ("Rehire Eligibility", "GET", "/api/rehire-eligibilities/{eligibilityId}", "ADMIN, HRBP, TALENT_ACQUISITION", "Get eligibility."),
    ("Rehire Eligibility", "GET", "/api/rehire-eligibilities/alumni/{alumniId}", "ADMIN, HRBP, TALENT_ACQUISITION", "Eligibility by alumni."),
    ("Rehire Eligibility", "GET", "/api/rehire-eligibilities/eligible-for-rehire/{eligibleForRehire}", "ADMIN, HRBP, TALENT_ACQUISITION", "Filter rehire flag."),
    ("Rehire Eligibility", "GET", "/api/rehire-eligibilities/status/{status}", "ADMIN, HRBP, TALENT_ACQUISITION", "Filter status."),
    ("Rehire Eligibility", "GET", "/api/rehire-eligibilities/reviewer/{reviewedById}", "ADMIN, HRBP, TALENT_ACQUISITION", "Filter reviewer."),
    ("Rehire Eligibility", "PUT", "/api/rehire-eligibilities/{eligibilityId}", "ADMIN, HRBP, TALENT_ACQUISITION", "Update eligibility."),
    ("Rehire Eligibility", "PATCH", "/api/rehire-eligibilities/{eligibilityId}/mark-eligible", "ADMIN, HRBP, TALENT_ACQUISITION", "Mark eligible and notify alumni."),
    ("Rehire Eligibility", "PATCH", "/api/rehire-eligibilities/{eligibilityId}/mark-ineligible", "ADMIN, HRBP, TALENT_ACQUISITION", "Mark ineligible and notify alumni."),
    ("Rehire Eligibility", "PATCH", "/api/rehire-eligibilities/{eligibilityId}/under-review", "ADMIN, HRBP, TALENT_ACQUISITION", "Mark under review and notify alumni."),
    ("Rehire Eligibility", "DELETE", "/api/rehire-eligibilities/{eligibilityId}", "ADMIN", "Delete eligibility."),

    ("Boomerang Applications", "POST", "/api/boomerang-applications", "ADMIN, HRBP, TALENT_ACQUISITION", "Create boomerang application for eligible alumni."),
    ("Boomerang Applications", "GET", "/api/boomerang-applications", "ADMIN, HRBP, TALENT_ACQUISITION", "List applications."),
    ("Boomerang Applications", "GET", "/api/boomerang-applications/{applicationId}", "ADMIN, HRBP, TALENT_ACQUISITION", "Get application."),
    ("Boomerang Applications", "GET", "/api/boomerang-applications/alumni/{alumniId}", "ADMIN, HRBP, TALENT_ACQUISITION", "Applications by alumni."),
    ("Boomerang Applications", "GET", "/api/boomerang-applications/recruiter/{recruiterId}", "ADMIN, HRBP, TALENT_ACQUISITION", "Applications by recruiter."),
    ("Boomerang Applications", "GET", "/api/boomerang-applications/job/{jobRequisitionId}", "ADMIN, HRBP, TALENT_ACQUISITION", "Applications by job."),
    ("Boomerang Applications", "GET", "/api/boomerang-applications/status/{status}", "ADMIN, HRBP, TALENT_ACQUISITION", "Applications by status."),
    ("Boomerang Applications", "PUT", "/api/boomerang-applications/{applicationId}", "ADMIN, HRBP, TALENT_ACQUISITION", "Update application."),
    ("Boomerang Applications", "PATCH", "/api/boomerang-applications/{applicationId}/status/{status}", "ADMIN, HRBP, TALENT_ACQUISITION", "Update pipeline status and notify alumni."),
    ("Boomerang Applications", "DELETE", "/api/boomerang-applications/{applicationId}", "ADMIN", "Delete application."),

    ("Alumni Referrals", "POST", "/api/alumni-referrals", "Staff or referral alumni owner", "Create referral."),
    ("Alumni Referrals", "GET", "/api/alumni-referrals", "ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS", "List referrals."),
    ("Alumni Referrals", "GET", "/api/alumni-referrals/{referralId}", "Staff or referral alumni owner", "Get referral."),
    ("Alumni Referrals", "GET", "/api/alumni-referrals/alumni/{alumniId}", "Staff or referral alumni owner", "Referrals by alumni."),
    ("Alumni Referrals", "GET", "/api/alumni-referrals/candidate/{candidateEmail}", "ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS", "Referrals by candidate."),
    ("Alumni Referrals", "GET", "/api/alumni-referrals/job/{jobRequisitionId}", "ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS", "Referrals by job."),
    ("Alumni Referrals", "GET", "/api/alumni-referrals/status/{status}", "ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS", "Referrals by status."),
    ("Alumni Referrals", "PUT", "/api/alumni-referrals/{referralId}", "ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS", "Update referral."),
    ("Alumni Referrals", "PATCH", "/api/alumni-referrals/{referralId}/status/{status}", "ADMIN, TALENT_ACQUISITION, ALUMNI_RELATIONS", "Update referral status and notify alumni."),
    ("Alumni Referrals", "DELETE", "/api/alumni-referrals/{referralId}", "ADMIN", "Delete referral."),

    ("Reports", "POST", "/api/alumni-reports", "ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION", "Create analytics report; calculates metric if value omitted."),
    ("Reports", "GET", "/api/alumni-reports", "ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION", "List reports."),
    ("Reports", "GET", "/api/alumni-reports/{reportId}", "ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION", "Get report."),
    ("Reports", "GET", "/api/alumni-reports/scope/{scope}", "ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION", "Reports by scope."),
    ("Reports", "GET", "/api/alumni-reports/metric/{metric}", "ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION", "Reports by metric."),
    ("Reports", "DELETE", "/api/alumni-reports/{reportId}", "ADMIN", "Delete report."),

    ("Notifications", "POST", "/api/notifications", "ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION", "Create manual in-app notification."),
    ("Notifications", "GET", "/api/notifications", "ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION", "List notifications."),
    ("Notifications", "GET", "/api/notifications/{notificationId}", "Staff or owner", "Get notification."),
    ("Notifications", "GET", "/api/notifications/user/{userId}", "Staff or same user", "Notifications by user."),
    ("Notifications", "GET", "/api/notifications/user/{userId}/unread", "Staff or same user", "Unread notifications."),
    ("Notifications", "GET", "/api/notifications/category/{category}", "ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION", "Filter category."),
    ("Notifications", "PUT", "/api/notifications/{notificationId}", "ADMIN, HRBP, ALUMNI_RELATIONS, TALENT_ACQUISITION", "Update notification."),
    ("Notifications", "PATCH", "/api/notifications/{notificationId}/read", "Staff or owner", "Mark read."),
    ("Notifications", "PATCH", "/api/notifications/{notificationId}/dismiss", "Staff or owner", "Dismiss."),
    ("Notifications", "DELETE", "/api/notifications/{notificationId}", "ADMIN", "Delete notification."),

    ("Audit Logs", "GET", "/api/audit-logs", "ADMIN", "List audit logs."),
    ("Audit Logs", "GET", "/api/audit-logs/user/{userId}", "ADMIN", "Audit logs by user."),
    ("Audit Logs", "GET", "/api/audit-logs/module/{module}", "ADMIN", "Audit logs by module."),

    ("Admin Config", "POST", "/api/admin-configs", "ADMIN", "Create config/template/rule."),
    ("Admin Config", "GET", "/api/admin-configs", "ADMIN", "List configs."),
    ("Admin Config", "GET", "/api/admin-configs/{configId}", "ADMIN", "Get config."),
    ("Admin Config", "GET", "/api/admin-configs/type/{type}", "ADMIN", "Configs by type."),
    ("Admin Config", "GET", "/api/admin-configs/active", "ADMIN", "Active configs."),
    ("Admin Config", "PUT", "/api/admin-configs/{configId}", "ADMIN", "Update config."),
    ("Admin Config", "DELETE", "/api/admin-configs/{configId}", "ADMIN", "Delete config."),
]


ROLE_FLOWS = {
    "ADMIN": [
        "Seed users and login as admin.",
        "Create managed HRBP, IT_OPS, ALUMNI_RELATIONS, TALENT_ACQUISITION, and EMPLOYEE users if needed.",
        "Create admin configs for checklist template, exit survey template, rehire policy, alumni portal setting, and alumni segment template.",
        "Create/read/update/delete records across modules as superuser.",
        "Review audit logs and notifications.",
    ],
    "HRBP": [
        "Login as hrbp@cognizant.com.",
        "Create offboarding case for an employee.",
        "Verify default checklist tasks were generated.",
        "Schedule exit interview and later complete it.",
        "Review exit survey, knowledge handover, handover documents, and clearance.",
        "Convert user to alumni and create alumni profile.",
    ],
    "IT_OPS": [
        "Login as itops@cognizant.com.",
        "Fetch assigned offboarding tasks.",
        "Complete IT/device/access revocation tasks.",
        "Verify HRBP receives task completion notification.",
        "Confirm IT_OPS cannot create users, delete cases, or access admin configs.",
    ],
    "ALUMNI_RELATIONS": [
        "Login as alumnirelations@cognizant.com.",
        "Review alumni profiles.",
        "Create, publish, complete, and cancel alumni events.",
        "Create and send alumni communications.",
        "Verify event/communication notifications are created for community opt-in alumni.",
    ],
    "TALENT_ACQUISITION": [
        "Login as talentacquisition@cognizant.com.",
        "Review alumni profiles and rehire eligibility.",
        "Create/advance boomerang application for eligible alumni.",
        "Review and update alumni referrals.",
        "Generate rehire/referral analytics reports.",
    ],
    "EMPLOYEE": [
        "Login as employee@cognizant.com.",
        "View own tasks/notifications/profile only.",
        "Submit exit survey for own offboarding case.",
        "Update own alumni profile after conversion.",
        "Create referral only for own alumni profile.",
        "Confirm employee cannot access admin configs, user management, full reports, or unrelated profiles/referrals.",
    ],
}


SAMPLE_BODIES = {
    "login": '{ "email": "admin@cognizant.com", "password": "Check@rolenow26" }',
    "create_user": '{ "employeeId": "EMP1001", "name": "Departing Employee", "role": "EMPLOYEE", "email": "departing.employee@cognizant.com", "phone": "9999999999", "password": "Check@rolenow26", "accountType": "ACTIVE", "status": "ACTIVE" }',
    "create_case": '{ "employeeId": 1, "departureType": "RESIGNATION", "lastWorkingDate": "2026-07-31", "hrbpOwnerId": 2 }',
    "create_task": '{ "caseId": 1, "category": "IT", "taskDescription": "Revoke VPN access", "assignedToId": 3, "dueDate": "2026-07-20" }',
    "submit_survey": '{ "caseId": 1, "employeeId": 1, "managerSatisfactionScore": 4, "teamCultureScore": 4, "careerGrowthScore": 3, "compensationScore": 3, "overallScore": 4, "openTextFeedback": "Good team, growth concern.", "anonymised": true }',
    "admin_config": '{ "type": "OFFBOARDING_CHECKLIST_TEMPLATE", "name": "Default Enterprise Checklist", "configJson": "{\\"tasks\\":[\\"Exit Survey\\",\\"Knowledge Handover\\",\\"IT Clearance\\"]}", "updatedById": 1, "active": true }',
}


def endpoint_table():
    lines = ["| Module | Method | Endpoint | Access | Purpose |", "|---|---:|---|---|---|"]
    for module, method, path, access, purpose in ENDPOINTS:
        lines.append(f"| {module} | {method} | `{path}` | {access} | {purpose} |")
    return lines


def role_matrix():
    modules = sorted(set(row[0] for row in ENDPOINTS))
    roles = ["ADMIN", "HRBP", "IT_OPS", "ALUMNI_RELATIONS", "TALENT_ACQUISITION", "EMPLOYEE"]
    rules = {
        "ADMIN": "All modules, audit logs, admin config, delete/admin operations.",
        "HRBP": "Offboarding, users read/conversion, interviews, surveys, handovers, clearance, rehire support.",
        "IT_OPS": "Assigned offboarding tasks and case task board.",
        "ALUMNI_RELATIONS": "Alumni profiles, events, communications, notifications, reports.",
        "TALENT_ACQUISITION": "Alumni profiles, rehire eligibility, boomerang pipeline, referrals, reports.",
        "EMPLOYEE": "Own tasks, own profile/referrals/notifications, survey submission, public events.",
    }
    lines = ["| Role | Expected access |", "|---|---|"]
    for role in roles:
        lines.append(f"| {role} | {rules[role]} |")
    lines.append("")
    lines.append("Modules covered: " + ", ".join(modules) + ".")
    return lines


def test_matrix():
    lines = [
        "| Test ID | Role | Flow | Steps | Expected Result |",
        "|---|---|---|---|---|",
    ]
    idx = 1
    for role, steps in ROLE_FLOWS.items():
        lines.append(
            f"| RF-{idx:03d} | {role} | Role use-case flow | "
            + "<br>".join(f"{i + 1}. {step}" for i, step in enumerate(steps))
            + " | Allowed actions return 2xx; forbidden actions return 403; owner-only checks block unrelated records. |"
        )
        idx += 1

    for i, (module, method, path, access, purpose) in enumerate(ENDPOINTS, start=1):
        negative = "Use EMPLOYEE token when endpoint is staff/admin-only; expect 403."
        if "Public" in access:
            negative = "Invalid body or credentials should return 400/401."
        elif "owner" in access.lower() or "same user" in access.lower() or "assigned" in access.lower():
            negative = "Use another employee token for unrelated record; expect 403."
        lines.append(
            f"| EP-{i:03d} | {access} | {module}: {method} {path} | "
            f"Call `{method} {path}` with valid token and payload for: {purpose} | Success returns 2xx; negative test: {negative} |"
        )
    return lines


def build_markdown():
    lines = []
    lines.append("# AlumniBridge Backend API and Testing Documentation")
    lines.append("")
    lines.append("Generated for the Spring Boot backend in `F:\\Project 2.0\\AlumniBridge\\AlumniBridge`.")
    lines.append("")
    lines.append("## 1. Scope")
    lines.append("")
    lines.append("This document covers API endpoints, role-based access, seeded users, role-flow testing, endpoint testing, expected notification/audit behavior, and remaining backend risks.")
    lines.append("")
    lines.append("## 2. Runtime and Seeder")
    lines.append("")
    lines.append("Base URL: `" + BASE_URL + "`")
    lines.append("")
    lines.append("Seeder command:")
    lines.append("")
    lines.append("```powershell")
    lines.append('.\\mvnw.cmd spring-boot:run -Dspring-boot.run.arguments="--seed-roles"')
    lines.append("```")
    lines.append("")
    lines.append("All seeded users use password `" + COMMON_PASSWORD + "`.")
    lines.append("")
    lines.append("| Role | Email |")
    lines.append("|---|---|")
    for role, email in SEED_USERS:
        lines.append(f"| {role} | `{email}` |")
    lines.append("")
    lines.append("## 3. Authentication Pattern")
    lines.append("")
    lines.append("1. Login using `POST /api/auth/login`.")
    lines.append("2. Copy the `token` from the response.")
    lines.append("3. Send protected requests with header `Authorization: Bearer <token>`.")
    lines.append("")
    lines.append("Example login:")
    lines.append("")
    lines.append("```bash")
    lines.append(f"curl -X POST {BASE_URL}/api/auth/login -H \"Content-Type: application/json\" -d '{SAMPLE_BODIES['login']}'")
    lines.append("```")
    lines.append("")
    lines.append("## 4. Role Access Matrix")
    lines.extend(role_matrix())
    lines.append("")
    lines.append("## 5. API Endpoint Reference")
    lines.extend(endpoint_table())
    lines.append("")
    lines.append("## 6. Example Request Bodies")
    lines.append("")
    for name, body in SAMPLE_BODIES.items():
        lines.append(f"### {name}")
        lines.append("```json")
        lines.append(body)
        lines.append("```")
        lines.append("")
    lines.append("## 7. Role Flow Test Plan")
    lines.extend(test_matrix()[:8])
    lines.append("")
    lines.append("## 8. Endpoint Test Matrix")
    lines.extend(test_matrix()[8:])
    lines.append("")
    lines.append("## 9. Notification Integrity Tests")
    lines.append("")
    lines.extend([
        "- Login creates a sign-in notification for the user.",
        "- Offboarding case creation notifies employee and HRBP.",
        "- Task creation notifies assignee; task completion notifies HRBP owner.",
        "- Exit interview schedule/complete notifies employee.",
        "- Alumni event publish notifies opted-in alumni.",
        "- Alumni communication send notifies opted-in alumni.",
        "- Rehire eligibility changes notify alumni.",
        "- Boomerang application changes notify alumni.",
        "- Referral create/update/status changes notify alumni.",
    ])
    lines.append("")
    lines.append("## 10. Audit Integrity Tests")
    lines.append("")
    lines.extend([
        "- Auth register/login create audit logs.",
        "- Offboarding case create/update/status creates audit logs.",
        "- Exit interview schedule/update/complete creates audit logs.",
        "- Exit survey submit/update creates audit logs.",
        "- Knowledge handover create/update/complete/signoff creates audit logs.",
        "- Clearance certificate issue creates audit logs.",
        "- Admin config create/update/delete creates audit logs.",
        "- Talent pipeline actions create audit logs.",
        "- Verify with `GET /api/audit-logs` using ADMIN token.",
    ])
    lines.append("")
    lines.append("## 11. Backend Coverage Status")
    lines.append("")
    lines.extend([
        "- Auth, RBAC, seeded roles: covered.",
        "- Offboarding cases/tasks/clearance: covered.",
        "- Exit interview/survey: covered.",
        "- Knowledge handover/doc metadata: covered.",
        "- Alumni profiles/events/communications: covered.",
        "- Rehire eligibility/boomerang/referrals: covered.",
        "- Reports/basic analytics: covered.",
        "- Notifications for major in-app events: covered.",
        "- Audit logs: covered.",
        "- Admin configuration templates/rules/settings: covered.",
    ])
    lines.append("")
    lines.append("## 12. Remaining Technical Notes")
    lines.append("")
    lines.extend([
        "- Maven test execution is currently blocked on this machine because `mvnw.cmd` cannot find `powershell`.",
        "- Java 21 is configured in `pom.xml`; local `javac` detected in this shell is Java 8, so compilation requires a Java 21 environment.",
        "- The backend still stores handover documents as `filePath` metadata, not multipart file storage.",
        "- Flyway is enabled, but migration scripts are not yet present.",
        "- No frontend is included in this repository.",
    ])
    lines.append("")
    return "\n".join(lines) + "\n"


def pdf_escape(value):
    return value.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)")


def write_simple_pdf(text, path):
    page_width = 612
    page_height = 792
    margin_x = 42
    top_y = 750
    line_height = 11
    font_size = 8
    max_chars = 105

    raw_lines = []
    for paragraph in text.splitlines():
        if not paragraph:
            raw_lines.append("")
            continue
        wrapped = textwrap.wrap(
            paragraph,
            width=max_chars,
            break_long_words=False,
            replace_whitespace=False,
        )
        raw_lines.extend(wrapped or [""])

    pages = []
    current = []
    max_lines = int((top_y - 42) / line_height)
    for line in raw_lines:
        if len(current) >= max_lines:
            pages.append(current)
            current = []
        current.append(line)
    if current:
        pages.append(current)

    objects = []
    objects.append("<< /Type /Catalog /Pages 2 0 R >>")
    kids = " ".join(f"{3 + i * 2} 0 R" for i in range(len(pages)))
    objects.append(f"<< /Type /Pages /Kids [{kids}] /Count {len(pages)} >>")

    for i, page_lines in enumerate(pages):
        page_obj = 3 + i * 2
        content_obj = page_obj + 1
        objects.append(
            f"<< /Type /Page /Parent 2 0 R /MediaBox [0 0 {page_width} {page_height}] "
            f"/Resources << /Font << /F1 << /Type /Font /Subtype /Type1 /BaseFont /Helvetica >> >> >> "
            f"/Contents {content_obj} 0 R >>"
        )
        stream_lines = ["BT", f"/F1 {font_size} Tf", f"{margin_x} {top_y} Td"]
        for line_index, line in enumerate(page_lines):
            if line_index > 0:
                stream_lines.append(f"0 -{line_height} Td")
            stream_lines.append(f"({pdf_escape(line)}) Tj")
        stream_lines.append("ET")
        stream = "\n".join(stream_lines)
        objects.append(f"<< /Length {len(stream.encode('utf-8'))} >>\nstream\n{stream}\nendstream")

    pdf = ["%PDF-1.4"]
    offsets = []
    for idx, obj in enumerate(objects, start=1):
        offsets.append(sum(len(part.encode("utf-8")) + 1 for part in pdf))
        pdf.append(f"{idx} 0 obj\n{obj}\nendobj")
    xref_offset = sum(len(part.encode("utf-8")) + 1 for part in pdf)
    pdf.append(f"xref\n0 {len(objects) + 1}")
    pdf.append("0000000000 65535 f ")
    for offset in offsets:
        pdf.append(f"{offset:010d} 00000 n ")
    pdf.append(f"trailer\n<< /Size {len(objects) + 1} /Root 1 0 R >>")
    pdf.append(f"startxref\n{xref_offset}\n%%EOF")
    path.write_bytes(("\n".join(pdf)).encode("utf-8"))


def main():
    markdown = build_markdown()
    OUT_DIR.mkdir(parents=True, exist_ok=True)
    MD_PATH.write_text(markdown, encoding="utf-8")
    write_simple_pdf(markdown, PDF_PATH)
    print(MD_PATH)
    print(PDF_PATH)


if __name__ == "__main__":
    main()
