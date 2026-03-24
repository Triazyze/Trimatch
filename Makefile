SHELL := /bin/bash

.PHONY: run-trimatch-back run-trimatch-front

run-trimatch-back:
	set -a; source .env; set +a; \
	cd backend; \
	./mvnw spring-boot:run

run-trimatch-front:
	set -a; source .env; set +a; \
	cd frontend/trimatch; \
	npm run dev
