# ExerciciosRadioButton

Aplicativo Android nativo em Kotlin com XML layouts demonstrando o uso de **RadioButton** para seleção de variável a calcular.

## Telas

### Splash Screen
Exibe o nome do app por 2 segundos e navega automaticamente para o menu.

### Menu de Exercícios
Dois botões de navegação para as telas de cálculo.

### Geometria de Áreas
Selecione a forma geométrica via RadioButton e informe as medidas:
- **Círculo** → requer Raio → `Área = π × r²`
- **Retângulo** → requer Base e Altura → `Área = base × altura`
- **Triângulo** → requer Base e Altura → `Área = (base × altura) / 2`

### Lei de Ohm
Selecione a variável a calcular via RadioButton e informe as demais:
- **Tensão (V)** → requer I e R → `V = R × I`
- **Corrente (I)** → requer V e R → `I = V / R`
- **Resistência (R)** → requer V e I → `R = V / I`

## Tecnologias

- **Linguagem:** Kotlin
- **UI:** XML Layouts (sem Jetpack Compose)
- **Views:** LinearLayout, ScrollView, RadioGroup, EditText, Button, TextView
- **Sem ViewBinding** — navegação por `findViewById`
- **Tema:** Material3 (`Theme.Material3.DayNight.NoActionBar`)

## Configurações

| Item | Valor |
|------|-------|
| Package | `com.example.exerciciosradiobutton` |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 34 (Android 14) |
| Gradle | 8.7 |
| AGP | 8.5.2 |
| Kotlin | 1.9.24 |

## Estrutura do Projeto

```
app/src/main/
├── java/com/example/exerciciosradiobutton/
│   ├── SplashActivity.kt
│   ├── MenuActivity.kt
│   ├── GeometriaActivity.kt
│   └── OhmActivity.kt
└── res/
    ├── layout/
    │   ├── activity_splash.xml
    │   ├── activity_menu.xml
    │   ├── activity_geometria.xml
    │   └── activity_ohm.xml
    └── values/
        ├── strings.xml
        ├── colors.xml
        └── themes.xml
```

## Como executar

1. Clone o repositório
2. Abra no **Android Studio** (`File → Open`)
3. Aguarde o Gradle sincronizar
4. Execute em um emulador ou dispositivo com Android 7.0+