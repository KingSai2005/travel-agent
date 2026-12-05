# Travel Agent AI

An AI-powered travel assistant backend built with **Spring Boot** and **Spring AI**. It answers travel questions, remembers the conversation, recommends destinations using RAG, and calls tools for real-time information such as weather and date/time.

## Features

- **Chat with memory** - remembers earlier messages in a conversation using Spring AI `ChatClient` and chat memory
- **Streaming responses** - token-by-token streaming endpoint for a faster chat experience
- **RAG (Retrieval-Augmented Generation)** - destination data (`destinations.json`) is stored in a SQL-backed vector store and retrieved to ground answers
- **Tool calling** - `@Tool` methods for live weather and current date/time
- **MCP integration** - exports the generated itinerary through a Model Context Protocol server
- **SafeGuard advisor** - blocks unsafe or sensitive prompts before they reach the model

## Tech Stack

| Area | Technology |
|---|---|
| Language | Java |
| Framework | Spring Boot, Spring AI |
| AI model | [FILL: Ollama model / OpenAI / Gemini] |
| Vector store and memory | SQL database (MariaDB) |
| Tools | Weather API, date/time tool |
| Protocol | MCP (Model Context Protocol) |
| Build | Maven |

## How It Works

```
User -> Controller -> ChatClient -> Advisors (Memory, RAG, SafeGuard)
                                  -> Tools (Weather, Date/Time)
                                  -> MCP (Itinerary export)
                                  -> LLM -> Response
```

1. The user sends a travel question to the chat endpoint.
2. Advisors add conversation memory, retrieve relevant destinations from the vector store, and check the prompt for safety.
3. The model can call tools (weather, date/time) when it needs live data.
4. The final answer is returned normally or as a stream. Itineraries can be exported through MCP.

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven (or use the included `mvnw`)
- A running SQL database (MariaDB)
- [FILL: Ollama installed with your model pulled, or your OpenAI/Gemini key]
- A free API key from [WeatherAPI](https://www.weatherapi.com/)

### Setup

1. Clone the repo

   ```bash
   git clone https://github.com/KingSai2005/travel-agent.git
   cd travel-agent
   ```

2. Create the database and set the connection in `src/main/resources/application.properties`.

3. Set your keys as environment variables (never commit them):

   ```bash
   # Windows PowerShell
   $env:WEATHER_API_KEY="your_key_here"
   ```

4. Run the app

   ```bash
   ./mvnw spring-boot:run
   ```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | [FILL: /chat] | Ask a travel question and get a full response |
| GET | [FILL: /stream] | Streamed response |

## Example Questions

- "Suggest a 3-day trip to Goa"
- "What is the weather in Manali right now?"
- "Plan an itinerary for Jaipur and export it"

## Project Status

Working: chat with memory, RAG, weather and date tools, MCP itinerary export, streaming, SafeGuard advisor.

Planned: image generation, audio input, monitoring with Prometheus and Grafana.

## Author

**Sai Gorakh Wagh** - Java and Spring Boot developer
GitHub: [KingSai2005](https://github.com/KingSai2005)
