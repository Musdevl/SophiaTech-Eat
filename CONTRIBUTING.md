
Ce document décrit la méthode à suivre pour que toute l'équipe puisse coder en parallèle sans casser `main` ni `prod`.

## Objectif
- Chaque développeur créé une **branche par User Story (US)**.
- Quand la fonctionnalité est prête, on ouvre une **PR vers `main`**.
- `main` et `prod` sont protégées et ne doivent pas recevoir de commits directs.

## Règles de base
1. **Toujours partir de `main`**
   ```bash
   git switch main
   git pull origin main
   ```
2. **Créer une branche nommée clairement**
    - Format recommandé : `feature/US<id>`
    - Exemples : `feature/US1`, `bugfix/US1`
3. **Commit fréquents et messages clairs**
    - Pensez à lier votre commit à une US donc en rajoutant le # de l'US dans le commit.
4. **Push de la branche**
   ```bash
   git push origin feature/us1
   ```

## Quand ouvrir une PR (et vers quelle branche)
1. **PR vers `main`**
    - Ouvrir une PR depuis ta branche feature → `main` quand la story est terminée et testée localement.
2. **Contenu de la PR**
    - Lier l'issue (ex : `Closes #123` ou `Fixes US1`)
 
## Déploiement en prod
- `main` est la branche d'intégration.
- Quand plusieurs features sont validées et testées, on effectue **PR `main` → `prod`** pour déployer.


## Exemples de commandes utiles
```bash
# créer une branche feature
git switch main
git pull origin main
git switch -c feature/US1-login-page

# push
git push origin feature/US1-login-page
```

## Final
Merci de suivre ces règles pour garder le repo lisible et les déploiements sûrs. Si l'équipe souhaite modifier la convention (ex : préfixe, stratégie de merge, nombre d'approbations), on mettra à jour ce fichier.
