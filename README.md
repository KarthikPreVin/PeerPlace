## 📊 Database Schema

```

Admin{
    adminId: string(ObjectID),  
    name: string,
    password: string,
    email: string,
    createdAt: date
}

Company{
    companyId: string(ObjectID),
    name: string,
    password: string,
    email: string,
    address: string,
    phone: string,
    description: string,
    logoUrl: string(logoImageUrl),
    createdAt: date
}

Student{
    studentId: string(ObjectID),
    name: string,
    password: string,
    email: string,
    admissionYear: int,
    department: string,
    cgpa: float,
    gpa: list[float],
    arrears: list[strings],
    activeArrears: list[strings],
    createdAt: date
}

Drive{
    driveId: string(ObjectID),
    companyId: foreignKey,
    approvalStatus: boolean (admin approval status),
    driveActive: boolean,
    jobDescription: string,
    skills: list[string],
    salary: string,
    jobType: Enum(Intern/FullTime),
    endDate: date,
    requirements: {
        minCgpa: float,
        years: list[int],
        departments: list[string],
        noHistoryArrears: boolean,
        noStandingArrears: boolean
    }
    createdAt: date
}

Application{
    applicationId: string(ObjectID),
    studentId: foreignKey,
    driveId: foreignKey,
    resumeUrl: string,
    status: Enum(Accept/Reject/Pending),
    createdAt: date
}

```
ENDPOINTS

```
/api/admin/login
/api/admin/get-drive-by-approval-status (true/false)
/api/admin/approve-drive
/api/admin/reject-drive
/api/admin/get-company-by-approval-status (true/false)
/api/admin/approve-company
/api/admin/reject-company
/api/admin/get-student-by-id

/api/company/login
/api/company/register
/api/company/post-drive
/api/company/view-drive-status
/api/company/accept-student
/api/company/reject-student
/api/company/get-applicants-by-drive
/api/company/get-active-drives


/api/student/login
/api/student/register
/api/student/get-valid-drives
/api/student/apply-to-drive
/api/student/view-application-status
```