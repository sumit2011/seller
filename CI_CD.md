# CI/CD Configuration

## Overview

This document describes the CI/CD pipeline configuration for the Product Catalogue SaaS Platform using GitHub Actions.

## Workflows

### 1. Backend CI (`backend-ci.yml`)

Triggers:
- Push to `main` or `develop` branches
- Pull requests to `main` or `develop` branches
- Changes in `catalog-backend/` directory

Jobs:
- **Build**: Compiles the backend with Maven, runs unit and integration tests
- **Security Scan**: Runs Trivy vulnerability scanner
- **Docker Build**: Builds and pushes Docker image to Docker Hub (main branch only)

### 2. Frontend CI (`frontend-ci.yml`)

Triggers:
- Push to `main` or `develop` branches
- Pull requests to `main` or `develop` branches
- Changes in `apps/web/` directory

Jobs:
- **Build**: Installs dependencies, runs type check, linter, tests, and builds the application
- **Security Scan**: Runs npm audit and Trivy vulnerability scanner
- **Docker Build**: Builds and pushes Docker image to Docker Hub (main branch only)

### 3. Deploy (`deploy.yml`)

Triggers:
- Push to `main` branch
- Manual workflow dispatch

Jobs:
- **Deploy to Staging**: Deploys to staging environment
- **Deploy to Production**: Deploys to production environment with smoke tests and notifications

### 4. Dependency Review (`dependency-review.yml`)

Triggers:
- Pull requests to `main` or `develop` branches

Jobs:
- **Dependency Review**: Reviews dependencies for security vulnerabilities and license compliance

### 5. CodeQL (`codeql.yml`)

Triggers:
- Push to `main` or `develop` branches
- Pull requests to `main` or `develop` branches
- Weekly schedule (Sundays at 1:30 AM UTC)

Jobs:
- **Analyze**: Runs CodeQL security analysis for Java and JavaScript

### 6. Pull Request Labeler (`labeler.yml`)

Triggers:
- Pull request opened, synchronized, or reopened

Jobs:
- **Labeler**: Automatically labels pull requests based on changed files

### 7. Stale Issues (`stale.yml`)

Triggers:
- Daily schedule (midnight UTC)

Jobs:
- **Stale**: Marks issues and pull requests as stale after 30 days of inactivity

## Required Secrets

Configure the following secrets in GitHub repository settings:

### Docker Hub
- `DOCKER_USERNAME`: Docker Hub username
- `DOCKER_PASSWORD`: Docker Hub password or access token

### Slack (Optional)
- `SLACK_WEBHOOK`: Slack webhook URL for deployment notifications

## Environment Configuration

### Staging Environment
- Name: `staging`
- URL: `https://staging.productcatalog.com`

### Production Environment
- Name: `production`
- URL: `https://productcatalog.com`

## Docker Images

### Backend Image
- Repository: `DOCKER_USERNAME/product-catalog-backend`
- Tags: `latest`, `<commit-sha>`

### Frontend Image
- Repository: `DOCKER_USERNAME/product-catalog-frontend`
- Tags: `latest`, `<commit-sha>`

## Security Features

1. **Dependency Scanning**: Automated dependency review for security vulnerabilities
2. **CodeQL Analysis**: Static code analysis for security issues
3. **Vulnerability Scanning**: Trivy scans for container vulnerabilities
4. **License Compliance**: Blocks GPL-3.0 licensed dependencies
5. **Secrets Management**: Uses GitHub secrets for sensitive data

## Testing Strategy

### Backend Tests
- Unit tests: `mvn test`
- Integration tests: `mvn verify`
- Test coverage: Reported to Codecov

### Frontend Tests
- Type checking: `npm run type-check`
- Linting: `npm run lint`
- Unit tests: `npm test -- --coverage`

## Deployment Process

### Staging Deployment
1. Triggered on push to `main` branch
2. Runs all CI checks
3. Deploys to staging environment
4. Manual approval required for production

### Production Deployment
1. Requires staging deployment to succeed
2. Manual approval via GitHub environment
3. Deploys to production environment
4. Runs smoke tests
5. Sends notification on success

## Monitoring

### GitHub Actions Artifacts
- Frontend build artifacts retained for 7 days
- Test reports available in GitHub Actions UI

### Code Coverage
- Backend coverage reported to Codecov
- Frontend coverage generated locally

## Best Practices

1. **Branch Protection**: Enable branch protection rules for `main` branch
2. **Required Checks**: Require CI checks to pass before merging
3. **Manual Approval**: Require manual approval for production deployments
4. **Secret Rotation**: Regularly rotate Docker Hub credentials
5. **Dependency Updates**: Regularly update dependencies for security patches

## Troubleshooting

### Common Issues

1. **Build fails**
   - Check build logs in GitHub Actions
   - Verify all dependencies are available
   - Check for syntax errors

2. **Tests fail**
   - Review test reports
   - Check for flaky tests
   - Verify test environment configuration

3. **Docker build fails**
   - Verify Docker Hub credentials
   - Check Dockerfile syntax
   - Ensure build context is correct

4. **Deployment fails**
   - Check deployment logs
   - Verify environment configuration
   - Ensure target environment is accessible

## Future Enhancements

1. **Advanced Testing**
   - E2E tests with Playwright
   - Performance testing
   - Load testing

2. **Monitoring**
   - Integrate with monitoring tools (Datadog, New Relic)
   - Set up alerting
   - Dashboard configuration

3. **Rollback**
   - Automated rollback on failure
   - Blue-green deployment
   - Canary releases

4. **Security**
   - SBOM generation
   - Container signing
   - Runtime security scanning
