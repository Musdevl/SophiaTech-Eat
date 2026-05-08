import requests

# Codes couleur ANSI
class Colors:
    GREEN = '\033[92m'
    RED = '\033[91m'
    YELLOW = '\033[93m'
    RESET = '\033[0m'

def test_api(url, method="GET", payload=None, expected_status=200):
    """Teste un endpoint API de manière simple"""
    try:
        # Envoyer la requête
        if method == "GET":
            response = requests.get(url)
        elif method == "POST":
            response = requests.post(url, json=payload)
        elif method == "PUT":
            response = requests.put(url, json=payload)
        elif method == "DELETE":
            response = requests.delete(url)

        # Vérifier le statut
        if response.status_code == expected_status:
            print(f"{Colors.GREEN}[SUCCESS]{Colors.RESET} {method} {url} - OK (Status: {response.status_code})")
            print(f"  Réponse: {response.text}\n")
            return True
        else:
            print(f"{Colors.RED}[ERROR]{Colors.RESET} {method} {url} - Erreur {response.status_code}")
            print(f"  Réponse: {response.text}\n")
            return False
    except Exception as e:
        print(f"{Colors.RED}[Python ERROR]{Colors.RESET} {method} {url} - Erreur: {e}")
        return False