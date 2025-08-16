# OpenShift Spring Boot Prometheus Grafana Example

## Purpose
This project demonstrates how to deploy a Spring Boot application on OpenShift, monitor it with Prometheus, and visualize metrics using Grafana. It includes Docker integration and sample configuration for Prometheus scraping.

-   Prometheus is an open-source monitoring and alerting system. Its role in your project is to collect and store metrics from your Spring Boot application (such as performance, resource usage, and custom metrics) by scraping endpoints like `/actuator/prometheus`. Prometheus then makes this data available for querying, visualization (e.g., in Grafana), and alerting based on defined rules.

-   Grafana is an open-source visualization and analytics platform. Its role in your project is to connect to Prometheus, retrieve the collected metrics, and display them in interactive dashboards and graphs. This helps you monitor, analyze, and understand the performance and health of your Spring Boot application in real time.

## Project Structure
```
openshift_springboot_promgrafana_002/
├── Dockerfile
├── HELP.md
├── mvnw, mvnw.cmd
├── pom.xml
├── prometheus.yml
├── src/
│   ├── main/
│   │   ├── java/com/openshift_springboot_promgrafana/openshift_springboot_promgrafana_002/
│   │   │   ├── HelloController.java
│   │   │   └── OpenshiftSpringbootPromgrafana002Application.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/
│   │       └── templates/
│   └── test/
│       └── java/com/openshift_springboot_promgrafana/openshift_springboot_promgrafana_002/
│           └── OpenshiftSpringbootPromgrafana002ApplicationTests.java
└── target/
```

## Key Files
- `Dockerfile`: Containerizes the Spring Boot app for deployment.
- `prometheus.yml`: Prometheus configuration for scraping metrics.
- `HelloController.java`: Example REST controller.
- `OpenshiftSpringbootPromgrafana002Application.java`: Main Spring Boot application.
- `application.properties`: Spring Boot configuration.

## Example Code Snippets
### HelloController.java
```java
@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello, this is my app demonstrating the use of Prometheus and Grafana!
    }
}
```

### prometheus.yml
```yaml
global:
  scrape_interval: 15s
scrape_configs:
  - job_name: 'prometheus'
    static_configs:
      - targets: ['localhost:9090']
  - job_name: 'springboot'
    metrics_path: '/actuator/prometheus'
    static_configs:
      - targets: ['your-springboot-route-url']
```

## Steps to Build, Run, and Deploy
### 1. Build the Spring Boot Application
```powershell
./mvnw clean package
```

### 2. Build the Docker Image
```powershell
docker build -t rma010101/openshift_springboot_promgrafana_002:latest .
```

### 3. Run Locally
```powershell
docker run -p 8080:8080 rma010101/openshift_springboot_promgrafana_002:latest
```
Access the app at: http://localhost:8080

### 4. Push to Docker Hub
```powershell
docker login --username rma010101
docker push rma010101/openshift_springboot_promgrafana_002:latest
```

### 5. Prometheus & Grafana Setup
- Use `prometheus.yml` for Prometheus configuration.
- Add Grafana and connect it to Prometheus for dashboarding.

## OpenShift Developer Sandbox Workflow

This section describes how to deploy your Spring Boot application to the OpenShift Developer Sandbox and set up monitoring with Prometheus and Grafana.

### 1. Prerequisites
- Access to the OpenShift Developer Sandbox (https://developers.redhat.com/developer-sandbox)
- Docker Hub account and image pushed (see previous steps)
- Prometheus and Grafana configurations ready

### 2. Log in to OpenShift
Use the OpenShift Web Console or CLI:
```powershell
oc login --token=<your-token> --server=<your-openshift-api-url>
```

### 3. Create a New Project
```powershell
oc new-project springboot-demo
```

### 4. Deploy the Application
You can deploy using the Docker image from Docker Hub:
```powershell
oc new-app rma010101/openshift_springboot_promgrafana_002:latest
```
Or use the web console to deploy from Docker Hub.

### 5. Expose the Service
Expose your app to get a public route:
```powershell
oc expose svc/openshift-springboot-promgrafana-002
```
Find the route URL:
```powershell
oc get routes
```

### 6. Configure Prometheus
- Update `prometheus.yml` to use the OpenShift route URL for your Spring Boot app under `targets:`
- Deploy Prometheus in the sandbox (Operator or template)

### 7. Deploy Grafana
- Deploy Grafana using Operator or template
- Connect Grafana to Prometheus using the Prometheus service URL

### 8. Monitor and Visualize
- Access Grafana dashboards via the exposed route
- Visualize metrics from your Spring Boot app

### 9. Clean Up
To delete the project and resources:
```powershell
oc delete project springboot-demo
```

---
For more details, see the official OpenShift documentation and the Red Hat Developer Sandbox guides.

## Monitoring Endpoints
- Spring Boot exposes metrics at `/actuator/prometheus` (ensure `spring-boot-starter-actuator` and `micrometer-registry-prometheus` are included in `pom.xml`).

## License
rma010101
