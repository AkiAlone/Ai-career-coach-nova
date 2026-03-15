## Setup

This project uses Amazon Bedrock (Amazon Nova model) via AWS SDK.

### Required Environment Variables

Set the following before running the application:

- AWS_ACCESS_KEY_ID
- AWS_SECRET_ACCESS_KEY
- AWS_SESSION_TOKEN (only if using temporary credentials)
- AWS_REGION=us-east-1

### Run the project

```bash
mvn spring-boot:run

http://localhost:8080