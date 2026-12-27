# Smart Parking Multi-Barrières & Exception 2ème Position

Projet Java Avancé — **4IIR EMSI Tanger (2026/2027)** • 100 % Java Standard (JDK 17+ / 21), mode console, zéro dépendance externe.

## Compilation & Exécution (ligne de commande)

### Linux / macOS
```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out com.emsi.smartparking.Main
```

### Windows (PowerShell)
```powershell
chcp 65001
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
java -cp out com.emsi.smartparking.Main
```

## Workflow GitHub & ClickUp (Tickets `T01` → `T16`)
1. Toujours repartir de `main` à jour : `git checkout main && git pull origin main`
2. Créer une branche dédiée au ticket : `git checkout -b T03-exceptions-metier`
3. Implémenter uniquement les fichiers listés dans le ticket ClickUp et tester en local.
4. Pousser et ouvrir une **Pull Request** vers `main` (**1 approval** requis par un autre coéquipier).
