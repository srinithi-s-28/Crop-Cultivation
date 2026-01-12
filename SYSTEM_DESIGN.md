# System Design Documentation

## UML Class Diagram

### Entity Classes

```
┌─────────────────────────────────────┐
│                User                 │
├─────────────────────────────────────┤
│ - id: Long                         │
│ - username: String                 │
│ - email: String                    │
│ - password: String                 │
│ - fullName: String                 │
│ - role: Role (FARMER/ADMIN)        │
│ - phone: String                    │
│ - address: String                  │
│ - createdAt: LocalDateTime         │
│ - updatedAt: LocalDateTime         │
├─────────────────────────────────────┤
│ + getters/setters                  │
└─────────────────────────────────────┘
                │
                │ 1:N
                ▼
┌─────────────────────────────────────┐
│               Field                 │
├─────────────────────────────────────┤
│ - id: Long                         │
│ - fieldName: String                │
│ - location: String                 │
│ - areaHectares: BigDecimal         │
│ - soilType: String                 │
│ - user: User                       │
│ - createdAt: LocalDateTime         │
├─────────────────────────────────────┤
│ + getters/setters                  │
└─────────────────────────────────────┘
                │
                │ 1:N
                ▼
┌─────────────────────────────────────┐
│           CropSchedule              │
├─────────────────────────────────────┤
│ - id: Long                         │
│ - field: Field                     │
│ - crop: Crop                       │
│ - plantingDate: LocalDate          │
│ - expectedHarvestDate: LocalDate   │
│ - actualHarvestDate: LocalDate     │
│ - status: Status                   │
│ - notes: String                    │
│ - createdAt: LocalDateTime         │
├─────────────────────────────────────┤
│ + getters/setters                  │
└─────────────────────────────────────┘
                │
                │ N:1
                ▼
┌─────────────────────────────────────┐
│                Crop                 │
├─────────────────────────────────────┤
│ - id: Long                         │
│ - cropName: String                 │
│ - variety: String                  │
│ - growthDurationDays: Integer      │
│ - plantingSeason: String           │
│ - description: String              │
│ - createdAt: LocalDateTime         │
├─────────────────────────────────────┤
│ + getters/setters                  │
└─────────────────────────────────────┘
```

## ER Diagram

```
┌─────────────┐       ┌─────────────┐       ┌─────────────┐
│    USERS    │ 1   N │   FIELDS    │ 1   N │CROP_SCHEDULES│
│             │───────│             │───────│             │
│ PK: id      │       │ PK: id      │       │ PK: id      │
│    username │       │    field_name│       │    planting_date│
│    email    │       │    location │       │    expected_harvest│
│    password │       │    area_hectares│    │    actual_harvest│
│    full_name│       │    soil_type│       │    status   │
│    role     │       │ FK: user_id │       │    notes    │
│    phone    │       │             │       │ FK: field_id│
│    address  │       │             │       │ FK: crop_id │
└─────────────┘       └─────────────┘       └─────────────┘
                                                    │
                                                    │ N:1
                                                    ▼
                                            ┌─────────────┐
                                            │    CROPS    │
                                            │             │
                                            │ PK: id      │
                                            │    crop_name│
                                            │    variety  │
                                            │    growth_duration│
                                            │    planting_season│
                                            │    description│
                                            └─────────────┘

┌─────────────┐       ┌─────────────────────┐
│ FERTILIZERS │ 1   N │FERTILIZER_APPLICATIONS│
│             │───────│                     │
│ PK: id      │       │ PK: id              │
│    fertilizer_name│  │    application_date │
│    type     │       │    quantity_kg      │
│    composition│     │    application_method│
│    application_rate││    notes            │
│    description│     │ FK: schedule_id     │
└─────────────┘       │ FK: fertilizer_id   │
                      └─────────────────────┘
                              │
                              │ N:1
                              ▼
                      ┌─────────────────────┐
                      │ FIELD_OBSERVATIONS  │
                      │                     │
                      │ PK: id              │
                      │    observation_date │
                      │    growth_stage     │
                      │    plant_height_cm  │
                      │    health_status    │
                      │    pest_issues      │
                      │    disease_issues   │
                      │    weather_conditions│
                      │    notes            │
                      │ FK: schedule_id     │
                      └─────────────────────┘
```

## System Architecture

### Layered Architecture

```
┌─────────────────────────────────────────────────────────┐
│                    Presentation Layer                    │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐     │
│  │   HTML/CSS  │  │ JavaScript  │  │  REST APIs  │     │
│  └─────────────┘  └─────────────┘  └─────────────┘     │
└─────────────────────────────────────────────────────────┘
                            │
┌─────────────────────────────────────────────────────────┐
│                    Controller Layer                      │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐     │
│  │AuthController│  │CropController│ │FieldController│   │
│  └─────────────┘  └─────────────┘  └─────────────┘     │
└─────────────────────────────────────────────────────────┘
                            │
┌─────────────────────────────────────────────────────────┐
│                     Service Layer                       │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐     │
│  │ UserService │  │ CropService │  │ FieldService│     │
│  └─────────────┘  └─────────────┘  └─────────────┘     │
└─────────────────────────────────────────────────────────┘
                            │
┌─────────────────────────────────────────────────────────┐
│                   Repository Layer                      │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐     │
│  │UserRepository│  │CropRepository│ │FieldRepository│   │
│  └─────────────┘  └─────────────┘  └─────────────┘     │
└─────────────────────────────────────────────────────────┘
                            │
┌─────────────────────────────────────────────────────────┐
│                     Data Layer                          │
│                   MySQL Database                        │
└─────────────────────────────────────────────────────────┘
```

## RESTful API Endpoints

### Authentication Module
- POST /api/auth/login - User authentication
- POST /api/auth/register - User registration

### Crop Planning Module
- GET /api/crops - List all crops
- POST /api/crops - Create crop (Admin only)
- PUT /api/crops/{id} - Update crop (Admin only)
- DELETE /api/crops/{id} - Delete crop (Admin only)

### Field Management Module
- GET /api/fields - List user fields
- POST /api/fields - Create field
- PUT /api/fields/{id} - Update field
- DELETE /api/fields/{id} - Delete field

### Crop Schedule Module
- GET /api/schedules - List user schedules
- POST /api/schedules - Create schedule
- PUT /api/schedules/{id} - Update schedule
- GET /api/schedules/upcoming-harvests - Get upcoming harvests

### Fertilizer Management Module
- GET /api/fertilizers - List fertilizers
- POST /api/fertilizer-applications - Record application
- GET /api/fertilizer-applications/schedule/{id} - Get applications by schedule

### Field Monitoring Module
- GET /api/observations - List observations
- POST /api/observations - Create observation
- PUT /api/observations/{id} - Update observation