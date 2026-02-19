cd johannvalle-trimatch
# 1. Backend (Maven/Spring)
cd backend
mvn clean install   # Compile + télécharge les libraries (H2, Spring, etc...)

# 2. Frontend
cd ../frontend
npm install         # Regénère node_modules
npm start           # Lance sur :3000

# 3. Global (root)
cd ..               # Retour root
git status          # Vérifie .gitignore

