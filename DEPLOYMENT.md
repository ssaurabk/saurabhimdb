# WAR Deployment Guide

This guide explains how to deploy the saurabhimdb application as a WAR file in different environments.

## Environment Configuration

The application supports multiple environments through Spring profiles and external configuration files.

### Available Profiles

1. **dev** - Development environment (H2 in-memory database)
2. **test** - Test environment (H2 in-memory database)
3. **prod** - Production environment (PostgreSQL database)

### Configuration Files

#### Internal Configuration (packaged with WAR)
- `src/main/resources/application.properties` - Default configuration
- `src/main/resources/application-{profile}.properties` - Profile-specific defaults

#### External Configuration (deployed separately)
- `config/application.properties` - Main external configuration
- `config/application-{profile}.properties` - Environment-specific external configuration

## Deployment Steps

### 1. Build the WAR File

```bash
mvn clean package
```

This creates `target/saurabhimdb.war`

### 2. Prepare Configuration

Create a `config` directory alongside your WAR file and place the appropriate configuration files:

```
deployment/
├── saurabhimdb.war
└── config/
    ├── application.properties
    ├── application-dev.properties
    ├── application-prod.properties
    └── application-test.properties
```

### 3. Environment-Specific Deployment

#### Development Environment

1. Copy `config/application-dev.properties` to your deployment directory
2. Set the active profile:
   ```bash
   export SPRING_PROFILES_ACTIVE=dev
   ```
3. Deploy the WAR to your application server

#### Production Environment

1. Copy `config/application-prod.properties` to your deployment directory
2. Set environment variables:
   ```bash
   export SPRING_PROFILES_ACTIVE=prod
   export DB_HOST=your-postgres-host
   export DB_PORT=5432
   export DB_NAME=moviesdb
   export DB_USERNAME=your-username
   export DB_PASSWORD=your-password
   export ADMIN_USERNAME=admin
   export ADMIN_PASSWORD=secure-password
   ```
3. Deploy the WAR to your application server

### 4. Application Server Configuration

#### Tomcat Deployment

1. Copy the WAR file to `$TOMCAT_HOME/webapps/`
2. Copy the config directory to `$TOMCAT_HOME/conf/` or set `spring.config.location`
3. Start Tomcat

#### Setting External Configuration Location

You can specify the external configuration location using:

1. **System Property:**
   ```bash
   -Dspring.config.location=file:./config/
   ```

2. **Environment Variable:**
   ```bash
   export SPRING_CONFIG_LOCATION=file:./config/
   ```

3. **JVM Arguments:**
   ```bash
   -Dspring.config.location=classpath:/,file:./config/
   ```

## Database Setup

### Development (H2)
- No setup required - uses in-memory database
- Access H2 console at: `http://localhost:8080/h2-console`

### Production (PostgreSQL)
1. Install PostgreSQL
2. Create database:
   ```sql
   CREATE DATABASE moviesdb;
   CREATE USER your_username WITH PASSWORD 'your_password';
   GRANT ALL PRIVILEGES ON DATABASE moviesdb TO your_username;
   ```

## Environment Variables

### Database Configuration
- `DB_HOST` - Database host (default: localhost)
- `DB_PORT` - Database port (default: 5432)
- `DB_NAME` - Database name (default: moviesdb)
- `DB_USERNAME` - Database username
- `DB_PASSWORD` - Database password

### Application Configuration
- `SPRING_PROFILES_ACTIVE` - Active Spring profile (dev/test/prod)
- `ADMIN_USERNAME` - Admin username (default: admin)
- `ADMIN_PASSWORD` - Admin password (default: admin123)

## Troubleshooting

### Configuration Not Loading
- Ensure the config directory is in the correct location
- Check that `spring.config.location` is set correctly
- Verify file permissions

### Database Connection Issues
- Check database credentials and connection string
- Ensure database server is running
- Verify network connectivity

### Profile Not Active
- Check `SPRING_PROFILES_ACTIVE` environment variable
- Verify profile-specific properties files exist
- Check application logs for profile activation messages
