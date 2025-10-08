# smb-platform-core
Core SaaS Platform for SMB
Platform Introduction
SMB Platform, is building first-class rapid development platform base on another opensource platform.
It is completely open source and 100% free for individuals and enterprises to use.

Java backend: JDK 17/21 + Spring Boot 3.2
Management backend computer version: Vue3 provides element-plus and vben (ant-design-vue) versions
The backend uses Spring microservice architecture, registration center + configuration center Nacos, scheduled task XXL-Job, service guarantee Sentinel, service gateway Gateway, distributed transaction Seata
The database can use MySQL, Oracle, PostgreSQL, SQL Server, MariaDB, etc., based on MyBatis Plus, Redis + Redisson operation
Message queues can use Event, Redis, RabbitMQ, Kafka, RocketMQ, etc.
Authorization authentication uses Spring Security & Token & Redis, supports multi-terminal, multi-user authentication system, and supports SSO single sign-on
Supports loading dynamic permission menus, button-level permission control, and Redis cache to improve performance
Supports SaaS multi-tenancy, can customize the permissions of each tenant, and provide transparent multi-tenant underlying encapsulation
The workflow uses Flowable, which supports dynamic forms, online process design, joint/or signature, and various task allocation methods.
Highly efficient development, using the code generator to generate Java, Vue front-end and back-end code, SQL scripts, interface documents in one click, supporting single table, tree table, master-subtable
Real-time communication, implemented using Spring WebSocket, with built-in Token identity verification and support for WebSocket clustering

## Backend Project


## Front-end projects


🐼 Built-in features
Common modules (mandatory): system functions, infrastructure
General modules (optional): workflow, payment system, data report, member center
Business systems (on demand): ERP, CRM , Shopping mall, AI LLM

System Features
| System Features        | Function / Description |
|-------------------------|------------------------|
| **User Management** | The user is the system operator. This function mainly completes the system user configuration. |
| **Online users** | Active user status monitoring in the current system, supporting manual offline. |
| **Role Management** | Role menu permission allocation, set roles and divide data range permissions by organization. |
| **Menu Management** | Configure system menus, operation permissions, button permission identifiers, etc. Local cache provides performance. |
| **Department Management** | Configure system organization (company, department, group), and support data permissions through tree structure display. |
| **Job Management** | Configure the system user's position. |
| **Tenant Management** | Configure system tenants to support multi-tenancy in SaaS scenarios. |
| **Tenant Package** | Configure tenant packages and customize the menus, operations, and button permissions for each tenant. |
| **Dictionary Management** | Maintain some relatively fixed data that is frequently used in the system. |
| **SMS Management** | SMS channels, SMS templates, SMS logs, and integration with mainstream SMS platforms such as Alibaba Cloud and Tencent Cloud. |
| **Email Management** | Email account, email template, email sending log, support all email platforms. |
| **Internal Message** | Message notifications within the system, providing in-station message templates and in-station message messages. |
| **Operation log** | System normal operation log recording and query, integrated Swagger to generate log content. |
| **Login Log** | System login log record query, including login exceptions. |
| **Error code management** | Management of all system error codes, and online modification of error prompts without restarting the service. |
| **Notices and Announcements** | System notification announcement information release and maintenance. |
| **Sensitive words** | Configure system sen


🐨 Technology Stack
🧩 Microservices Modules
| Project | Illustration |
|----------|---------------|
| **smb-dependencies** | Maven dependency version management |
| **smb-framework** | Java framework extension |
| **smb-server** | Management backend + user APP server |
| **smb-module-system** | Module of system functions |
| **smb-module-member** | Module of the Member Center |
| **smb-module-infra** | Infrastructure Module |
| **smb-module-ai** | Module for large AI models |

⚙️ Framework Stack
| Framework | Illustration | Version | Study Guide |
|------------|---------------|----------|--------------|
| **Spring Cloud Alibaba** | Microservices framework | 2023.0.1 | document |
| **Nacos** | Configuration Center & Registration Center | 2.3.2 | document |
| **RocketMQ** | Message Queues | 5.2.0 | document |
| **Sentinel** | Service Guarantee | 1.8.6 | document |
| **XXL Job** | Scheduled tasks | 2.4.0 | document |
| **Spring Cloud Gateway** | Service Gateway | 4.1.0 | document |
| **Set** | Distributed Transactions | 1.6.1 | document |
| **MySQL** | Database server | 5.7 / 8.0+ |  |
| **Druid** | JDBC connection pool and monitoring components | 1.2.23 | document |
| **MyBatis Plus** | MyBatis Enhancement Toolkit | 3.5.7 | document |
| **Dynamic Datasource** | Dynamic data source | 4.3.1 | document |
| **Redis** | Key-value database | 5.0 / 6.0 |  |
| **Redisson** | Redis Client | 3.32.0 | document |
| **Spring MVC** | MVC framework | 6.1.10 | document |
| **Spring Security** | Spring Security Framework | 6.3.1 | document |
| **Hibernate Validator** | Parameter verification component | 8.0.1 | document |
| **Flowable** | Workflow Engine | 7.0.0 | document |
| **Knife4j** | Swagger enhanced UI implementation | 4.5.0 | document |
| **SkyWalking** | Distributed application tracing system | 9.0.0 | document |
| **Spring Boot Admin** | Spring Boot Monitoring Platform | 3.6.1 | document |
| **Jackson** | JSON Tool Library | 2.17.1 |  |
| **MapStruct** | Java Bean Conversion | 1.6.3 | document |
| **Lombok** | Eliminate verbose Java code | 1.18.34 | document |
| **JUnit** | Java unit testing framework | 5.10.1 | - |
| **Mockito** | Java Mock Framework | 5.7.0 | - |

