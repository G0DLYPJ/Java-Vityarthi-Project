# Campus Course & Records Manager (CCRM)

## Table of Contents
- [Overview](#overview)
- [Project Architecture](#project-architecture)
- [Technology Stack](#technology-stack)
- [Project Workflow](#project-workflow)
- [Getting Started](#getting-started)
- [Development](#development)
- [Testing](#testing)
- [Build and Run](#build-and-run)
- [Documentation](#documentation)

## Overview
CCRM is a console-based Java application designed for educational institutes to manage student records, course information, enrollments, and grades. It provides a CLI interface for operations with file-based data persistence.

## Project Architecture
```
edu.ccrm/
├── cli/           # Command Line Interface components
├── config/        # Application configuration
├── domain/        # Domain entities and models
├── io/           # Data import/export services
├── service/      # Business logic and services
└── util/         # Utility classes
```

### Key Components
- **Domain Layer**: Core business entities (Student, Course, etc.)
- **Service Layer**: Business logic implementation
- **CLI Layer**: User interface handling
- **IO Layer**: Data persistence and file operations

## Technology Stack
- Java SE 17
- Gradle 8.3
- JUnit 5
- SLF4J for logging

## Project Workflow

### Development Workflow
1. **Feature Branch Creation**
   ```bash
   git checkout -b feature/new-feature
   ```

2. **Development**
   - Write code following project standards
   - Add unit tests
   - Update documentation

3. **Code Review**
   - Create pull request
   - Address review comments
   - Merge after approval

### Build Workflow
```mermaid
graph LR
    A[Source Code] --> B[Compile]
    B --> C[Run Tests]
    C --> D[Package]
    D --> E[Deploy]
```

## Getting Started

### Prerequisites
- JDK 17 or higher
- Gradle 8.3+
- Git

### Installation
```bash
git clone https://github.com/yourusername/ccrm.git
cd ccrm
gradle build
```

## Development

### Code Structure
```
src/
└── edu/
    └── ccrm/
        ├── cli/                              # Command-line interface
        │   └── MainMenu.java                 # Main menu and user interaction
        ├── config/                           # Configuration management
        │   └── AppConfig.java               # Application configuration
        ├── domain/                           # Domain entities
        │   ├── Course.java                  # Course entity
        │   ├── Enrollment.java              # Enrollment entity
        │   ├── Grade.java                   # Grade enumeration
        │   ├── Instructor.java              # Instructor entity
        │   ├── Name.java                    # Name value object
        │   ├── Person.java                  # Base person class
        │   ├── Semester.java                # Semester enumeration
        │   └── Student.java                 # Student entity
        ├── io/                              # Input/Output operations
        │   ├── BackupService.java           # Data backup service
        │   └── ImportExportService.java     # Import/Export functionality
        ├── service/                          # Business logic services
        │   ├── CourseService.java           # Course management
        │   ├── DuplicateEnrollmentException.java
        │   ├── EnrollmentService.java       # Enrollment management
        │   ├── MaxCreditLimitExceededException.java
        │   ├── StudentService.java          # Student management
        │   └── TranscriptService.java       # Transcript generation
        └── util/                            # Utility classes
            └── RecursiveUtil.java           # Recursive operations
```

### Coding Standards
- Follow Google Java Style Guide
- Use meaningful variable names
- Document public APIs
- Write unit tests for new features

## Testing
Run tests using Gradle:
```bash
gradle test
```

## Build and Run

### Build
```bash
gradle clean build
```

### Run Application
```bash
gradle run
```

### Debug Mode
```bash
gradle run --debug-jvm
```

## Documentation

### Generate JavaDoc
```bash
gradle javadoc
```

### View Documentation
Documentation is available at `build/docs/javadoc/index.html`

## License
This project is licensed under the MIT License - see the LICENSE file for details.

## Contributing
1. Fork the repository
2. Create feature branch
3. Commit changes
4. Push to branch
5. Create Pull Request

## Authors
- Your Name - *Initial work*

## Acknowledgments
- List any references or inspirations
