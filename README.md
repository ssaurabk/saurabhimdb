# 🎬 Movie Management System

A comprehensive Spring Boot application for managing movies and actors with a beautiful web interface.

## ✨ Features

### Backend Features
- **Movie Management**: CRUD operations for movies
- **Actor Management**: CRUD operations for actors
- **Many-to-Many Relationship**: Movies can have multiple actors, actors can be in multiple movies
- **Advanced Search**: Search movies by title, year, actor name, or multiple actors
- **RESTful API**: Complete REST API with proper HTTP status codes
- **Database**: H2 in-memory database with JPA/Hibernate
- **Exception Handling**: Global exception handling with proper error responses

### Frontend Features
- **Modern UI**: Beautiful, responsive design with gradient backgrounds
- **Real-time Statistics**: Live stats showing total movies, actors, and average actors per movie
- **Movie Management**: Add, view, and delete movies
- **Actor Management**: Add and manage actors
- **Actor Assignment**: Assign and remove actors from movies
- **Advanced Filtering**: Filter movies by title, year, actor name, or multiple actors
- **Modal Interface**: User-friendly modal for managing movie actors
- **Responsive Design**: Works on desktop, tablet, and mobile devices

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. **Clone the repository** (if not already done)
2. **Navigate to the project directory**:
   ```bash
   cd saurabhimdb
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Open your browser** and navigate to:
   ```
   http://localhost:9090
   ```

### Running Tests

```bash
mvn test
```

## 📚 API Endpoints

### Movies
- `GET /api/movies/v1` - Get all movies
- `GET /api/movies/v1/{id}` - Get movie by ID
- `POST /api/movies/v1` - Create new movie
- `PUT /api/movies/v1/{id}` - Update movie
- `DELETE /api/movies/v1/{id}` - Delete movie
- `GET /api/movies/v1/search` - Search movies by title and/or year

### Actor Management for Movies
- `POST /api/movies/v1/{movieId}/actors/{actorId}` - Add actor to movie
- `DELETE /api/movies/v1/{movieId}/actors/{actorId}` - Remove actor from movie
- `POST /api/movies/v1/{movieId}/actors/by-name/{actorName}` - Add actor to movie by name
- `DELETE /api/movies/v1/{movieId}/actors/by-name/{actorName}` - Remove actor from movie by name

### Movie Search by Actors
- `GET /api/movies/v1/search/by-actor?actorName={name}` - Find movies by actor name
- `GET /api/movies/v1/search/by-all-actors?actorIds={id1,id2}` - Find movies containing all specified actors
- `GET /api/movies/v1/search/by-all-actors-by-name?actorNames={name1,name2}` - Find movies by actor names

### Actors
- `GET /api/actors/v1` - Get all actors
- `POST /api/actors/v1` - Create new actor

## 🎨 Frontend Usage

### Adding Movies
1. Fill in the "Add New Movie" form with title and release year
2. Click "Add Movie" button
3. The movie will appear in the movies grid

### Adding Actors
1. Fill in the "Add New Actor" form with name and birth year
2. Click "Add Actor" button
3. The actor will be available for assignment to movies

### Assigning Actors to Movies
1. Select a movie from the "Select Movie" dropdown
2. Select an actor from the "Select Actor" dropdown
3. Click "Assign Actor to Movie" button
4. The actor will be added to the movie

### Managing Movie Actors
1. Click "Manage Actors" button on any movie card
2. In the modal, you can:
   - Add new actors to the movie
   - Remove existing actors from the movie
3. Close the modal when done

### Filtering Movies
Use the filter section to find specific movies:
- **Search by Title**: Enter part of the movie title
- **Filter by Year**: Enter the release year
- **Filter by Actor**: Enter an actor's name
- **Filter by All Actors**: Enter multiple actor names (comma-separated) to find movies containing all of them

### Real-time Statistics
The dashboard shows:
- Total number of movies
- Total number of unique actors
- Average number of actors per movie

## 🗄️ Database Schema

### Movie Table
- `id` (Primary Key)
- `title` (VARCHAR, NOT NULL)
- `release_year` (INTEGER)

### Actor Table
- `id` (Primary Key)
- `name` (VARCHAR, NOT NULL)
- `birth_year` (INTEGER)

### Movie_Actor Table (Join Table)
- `movie_id` (Foreign Key to Movie)
- `actor_id` (Foreign Key to Actor)

## 🧪 Testing

The application includes comprehensive test coverage:
- **Unit Tests**: 171 tests covering all functionality
- **Integration Tests**: Testing the complete application stack
- **Controller Tests**: Testing all REST endpoints
- **Service Tests**: Testing business logic
- **Repository Tests**: Testing database operations
- **Entity Tests**: Testing data models

## 🛠️ Technology Stack

### Backend
- **Spring Boot 3.3.2**
- **Spring Data JPA**
- **Hibernate 6.5.2**
- **H2 Database**
- **Maven**
- **JUnit 5**
- **Mockito**

### Frontend
- **HTML5**
- **CSS3** (with modern features like Grid and Flexbox)
- **Vanilla JavaScript**
- **Responsive Design**

## 📱 Responsive Design

The frontend is fully responsive and works on:
- Desktop computers
- Tablets
- Mobile phones

The layout automatically adjusts based on screen size, with:
- Grid layouts that stack on smaller screens
- Touch-friendly buttons and inputs
- Readable text sizes on all devices

## 🎯 Key Features Highlights

1. **Modern UI/UX**: Beautiful gradient design with smooth animations
2. **Real-time Updates**: Statistics and movie lists update automatically
3. **Advanced Search**: Multiple filtering options for finding movies
4. **Actor Management**: Easy assignment and removal of actors from movies
5. **Error Handling**: User-friendly error messages and success notifications
6. **Data Validation**: Client-side and server-side validation
7. **RESTful Design**: Clean, consistent API design
8. **Comprehensive Testing**: High test coverage ensuring reliability

## 🔧 Configuration

The application uses H2 in-memory database by default. To use a different database, update the `application.properties` file:

```properties
# Database configuration
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
```

## 📄 License

This project is open source and available under the MIT License.

---

**Enjoy managing your movie collection! 🎬✨**
