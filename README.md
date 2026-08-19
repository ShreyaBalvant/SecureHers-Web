# SecureHers

SecureHers is a women’s safety navigation web application. Its routing core is a weighted road graph: every road segment has streetlight, CCTV, and crowd-density values. Dijkstra selects the lowest-risk route; A* style best-first traversal finds the nearest safe spot.

## Architecture

- `src/main/java/com/securehers/core`: pure `Graph`, `Edge`, `Location`, and `KDTree`. These classes never call a map, geocoder, web controller, or database.
- `data`: PostgreSQL/JPA entities for imported road nodes, segments, users, and feedback.
- `api`: REST endpoints. Typed coordinates are snapped to graph nodes before routing.
- `frontend`: React + Leaflet interface. It geocodes addresses separately, then sends only coordinates to the backend.

## Local run

Install Java 21+ and Maven, then run `mvn spring-boot:run`. Swagger is at `http://localhost:8080/swagger-ui.html`. In `frontend`, run `npm install` then `npm run dev`.

## Importing a real area

Download an Overpass JSON response containing `node` and `way` elements, then invoke `OsmImportService#importOverpass`. It converts OSM nodes to persistent locations and connected way nodes to graph edges. OSM `lit=yes` seeds the streetlight value; CCTV and crowd density use explicit neutral defaults until verified data/feedback is available.

## Deployment

Deploy the backend Docker image to Render or Railway with `DATABASE_URL`, `DATABASE_USERNAME`, `DATABASE_PASSWORD`, and a long `APP_JWT_SECRET`. Create a PostgreSQL database there. Deploy `frontend` to Vercel/Netlify with `VITE_API_URL` set to the backend URL.

## API

- `POST /api/route/safest` — `{ "origin": { "latitude": 0, "longitude": 0 }, "destination": { ... } }`
- `POST /api/route/nearest-safe` — `{ "origin": { ... }, "minimumSafety": 0.7 }`
- `POST /api/auth/register`, `POST /api/auth/login`
- `POST /api/feedback`
