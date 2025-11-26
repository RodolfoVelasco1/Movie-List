# 🎬 Movie & Series Tracker (Full-Stack)

A full-stack web application for tracking movies and TV series across different watch statuses. Built with Spring Boot and React + TypeScript.

## ✨ Features

- **Dual Tracking System**: Separate interfaces for movies and TV series
- **Status Management**: Organize content across three lists:
  - To Watch
  - In Progress
  - Completed
- **CRUD Operations**: Create, read, update, and delete entries
- **Genre Classification**: Multi-genre support with many-to-many relationships
- **Image Support**: Upload images via Cloudinary or provide image URLs
- **Responsive Modals**: Info modal, edit modal, and delete confirmation
- **Status Transitions**: Move items between lists with arrow buttons

## 🛠️ Tech Stack

### Backend
- **Spring Boot** - REST API framework
- **Spring Data JPA** - Database persistence
- **H2 Database** - File-based database
- **Gradle** - Dependency management

### Frontend
- **React 18** - UI library
- **TypeScript** - Type safety
- **React Router** - Navigation
- **Axios** - HTTP client
- **CSS Modules** - Styling
- **Vite** - Build tool

## 📋 Prerequisites

- Java 17 or higher
- Node.js 16+ and npm
- Gradle 7.0+
- Cloudinary account (optional, for image uploads)

## 🚀 Getting Started

### Backend Setup

1. Clone the repository:
```bash
git clone https://github.com/RodolfoVelasco1/Movie-List
cd Movie-List
```

2. Navigate to the backend directory:
```bash
cd Backend
```

3. Configure the database in `application.properties`:
```properties
spring.datasource.url=jdbc:h2:file:./movies_db
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
```

4. Run the Spring Boot application:
```bash
./gradlew bootRun
```

The API will start on `http://localhost:8080`

**Access H2 Console**: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:file:./movies_db`
- Username: `sa`
- Password: (leave empty)

### Frontend Setup

1. Navigate to the frontend directory:
```bash
cd Frontend
```

2. Install dependencies:
```bash
npm install
```

3. Create a `.env` file in the frontend root:
```env
VITE_CLOUDINARY_CLOUD_NAME=your_cloud_name
VITE_CLOUDINARY_UPLOAD_PRESET=your_upload_preset
```

4. Start the development server:
```bash
npm run dev
```

The app will be available at `http://localhost:5173`

## 📁 Project Structure

### Backend
```
src/main/java/com/yourpackage/
├── Controllers/      # REST controllers
├── Entities/          # Entity classes (Movie, Series, Genre), Status enum
├── Repositories/     # JPA repositories
├── Services/        # Business logic
└── Config/         # CORS configuration and DataInitializer
```

### Frontend
```
src/
├── components/
│   ├── pages/      # Main pages (Home, Movies, Series)
│   └── ui/         # Reusable components (Modals)
├── routes/         # Browser routes
├── types/          # TypeScript interfaces
└── App.tsx         # Main app component
```

## 🔌 API Endpoints

### Movies
- `GET /api/movies` - Get all movies
- `POST /api/movies` - Create a movie
- `PUT /api/movies/{id}` - Update a movie
- `DELETE /api/movies/{id}` - Delete a movie

### Series
- `GET /api/series` - Get all series
- `POST /api/series` - Create a series
- `PUT /api/series/{id}` - Update a series
- `DELETE /api/series/{id}` - Delete a series

### Genres
- `GET /api/genres` - Get all genres

## 🗄️ Database Schema

### Entities

**Movie**
- id (Long)
- title (String)
- summary (String)
- duration (Integer)
- imageUrl (String)
- status (Enum: TO_WATCH, IN_PROGRESS, COMPLETED)
- genres (Many-to-Many with Genre)

**Series**
- id (Long)
- title (String)
- summary (String)
- duration (Integer)
- episodes (Integer)
- imageUrl (String)
- status (Enum: TO_WATCH, IN_PROGRESS, COMPLETED)
- genres (Many-to-Many with Genre)

**Genre**
- id (Long)
- name (String)

## 🎨 Features in Detail

### Status Management
Items can be moved between three status categories using arrow buttons:
- **To Watch** → In Progress → Completed
- Bidirectional navigation available

### Genre System
- Pre-populated with common genres via DataInitializer
- Multiple genres can be assigned to each movie/series
- Managed through many-to-many relationships

### Image Handling
Two options for adding images:
1. **URL Input**: Paste direct image links
2. **File Upload**: Upload images to Cloudinary

## 🔧 Configuration

### CORS
The backend is configured to accept requests from `http://localhost:3000` (configured in `application.properties`). 

### Database
The app uses **H2 file-based database** (`./movies_db`), which persists data between restarts.

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

## 👤 Author

Rodolfo Velasco
- GitHub: [@RodolfoVelasco1](https://github.com/RodolfoVelasco1)