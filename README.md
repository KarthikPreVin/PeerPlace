## 📊 Database Schema

```

Admin{
    admin_id: string(ObjectID),  
    name: string,
    password: string,
    email: string,
    created_at: date
}

Company{
    company_id: string(ObjectID),
    name: string,
    password: string,
    email: string,
    address: string,
    contact: string,
    description: string,
    logo: string(logo_image_url),
    created_at: date
}

Student{
    student_id: string(ObjectID),
    name: string,
    password: string,
    email: string,
    admission_year: int,
    department: string,
    cgpa: float,
    gpa: list[float],
    arrears: list[strings],
    active_arrears: list[strings],
    created_at: date
}

Drive{
    drive_id: string(ObjectID),
    company_id: foreign key,
    approval_status: boolean (admin approval status),
    drive_active: boolean,
    job_description: string,
    skills: list[string],
    salary: string,
    type: Enum(Intern/FullTime),
    end_date: date,
    requirements: {
        min_cgpa: float,
        year: list[int],
        departments: list[string],
        no_history_arrear: boolean,
        no_standing_arrear: boolean
    }
    created_at: date
}

Application{
    application_id: string(ObjectID),
    student_id: foreign_key,
    drive_id: foreign_key,
    resume_url: string,
    status: Enum(Accept/Reject/Pending),
    created_at: date
}

```
