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
