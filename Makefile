SHELL := /bin/bash

.PHONY: run-trimatch-back run-trimatch-front db-seed

run-trimatch-back:
	set -a; source .env; set +a; \
	cd backend; \
	./mvnw spring-boot:run

run-trimatch-front:
	set -a; source .env; set +a; \
	cd frontend/trimatch; \
	npm run dev

db-seed:
	set -a; source .env; set +a; \
	mysql -h "$$SPRING_DATASOURCE_HOST" -P "$$SPRING_DATASOURCE_PORT" -u "$$SPRING_DATASOURCE_USERNAME" -p"$$SPRING_DATASOURCE_PASSWORD" "$$SPRING_DATASOURCE_NAME" < backend/src/main/resources/data.sql
