Write-Host "🚀 Lancement complet du Service de Géolocalisation des Bus"
Write-Host "============================================================`n"

# ---------------------------------------------------------------------
# 1. STOP & START DOCKER
# ---------------------------------------------------------------------

Write-Host "📦 Arrêt des anciens conteneurs..."
docker-compose down -v

Write-Host "`n🔨 Construction et démarrage des services..."
docker-compose up --build -d

Write-Host "`n⏳ Attente du démarrage de MySQL..."
Start-Sleep -Seconds 15

Write-Host "⏳ Attente du démarrage du service..."
Start-Sleep -Seconds 10

Write-Host "`n📊 Statut des services:"
docker-compose ps

# ---------------------------------------------------------------------
# 2. INITIALISATION DES DONNÉES
# ---------------------------------------------------------------------

$BASE_URL = "http://localhost:8082/api"

Write-Host "`n🚌 Initialisation des données"
Write-Host "=====================================`n"

# Attendre que le backend soit dispo
Write-Host "⏳ Vérification de la disponibilité du service..."
do {
    try {
        Invoke-WebRequest -Uri "$BASE_URL/buses" -UseBasicParsing -ErrorAction Stop
        $serviceReady = $true
    } catch {
        Write-Host "   Attente du service..."
        Start-Sleep -Seconds 2
        $serviceReady = $false
    }
} until ($serviceReady)

Write-Host "✅ Service disponible!`n"

# Création des bus
Write-Host "📝 Création des bus..."

$busData = @(
    @{busNumber="BUS001"; routeNumber="L1"; status="ACTIVE"; driverId=101},
    @{busNumber="BUS002"; routeNumber="L1"; status="ACTIVE"; driverId=102},
    @{busNumber="BUS003"; routeNumber="L2"; status="ACTIVE"; driverId=103},
    @{busNumber="BUS004"; routeNumber="L3"; status="ACTIVE"; driverId=104},
    @{busNumber="BUS005"; routeNumber="L2"; status="MAINTENANCE"; driverId=105}
)

foreach ($bus in $busData) {
    $json = $bus | ConvertTo-Json
    Invoke-RestMethod -Uri "$BASE_URL/buses" -Method Post -ContentType "application/json" -Body $json
    Write-Host "✅ Bus $($bus.busNumber) ($($bus.routeNumber)) créé"
}

Write-Host "`n📍 Mise à jour des positions GPS..."

$positions = @(
    @{busId=1; latitude=34.0209; longitude=-6.8416; speed=35.5; heading="Nord-Est"; accuracy=5.0},
    @{busId=2; latitude=33.9716; longitude=-6.8498; speed=42.0; heading="Sud"; accuracy=3.5},
    @{busId=3; latitude=34.0331; longitude=-6.8324; speed=28.0; heading="Ouest"; accuracy=4.0},
    @{busId=4; latitude=33.9823; longitude=-6.8705; speed=38.5; heading="Est"; accuracy=6.0}
)

foreach ($pos in $positions) {
    $json = $pos | ConvertTo-Json
    Invoke-RestMethod -Uri "$BASE_URL/geolocation/update" -Method Post -ContentType "application/json" -Body $json
    Write-Host "✅ Position Bus $($pos.busId) mise à jour"
}

Write-Host "`n📊 Récapitulatif des données:"
Invoke-RestMethod -Uri "$BASE_URL/geolocation/tracking/overview" -Method Get | ConvertTo-Json -Depth 10

Write-Host "`n✅ Initialisation terminée!"
Write-Host ""
Write-Host "🌐 Accès aux services :"
Write-Host "   - API REST: http://localhost:8082/api"
Write-Host "   - Swagger UI: http://localhost:8082/swagger-ui.html"
Write-Host "   - Liste des bus: http://localhost:8082/api/buses"
Write-Host "   - Positions: http://localhost:8082/api/geolocation/positions"
Write-Host "   - Positions: http://localhost:8082/api/geolocation/route"

Write-Host ""
Write-Host "🎉 Le projet est totalement lancé !"
