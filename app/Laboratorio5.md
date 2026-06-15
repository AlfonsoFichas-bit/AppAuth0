## Page 1

&lt;img&gt;UMSA CARRERA DE INFORMATICA logo&lt;/img&gt;
UNIVERSIDAD MAYOR DE SAN ANDRES
FACULTAD DE CIENCIAS PURAS Y NATURALES
CARRERA INFORÁTICA
SISTEMAS MÓVILES II
Dr. JUAN MARCOS MIRANDA NINA Ph.D.

<table>
  <thead>
    <tr>
      <th>FECHA INICIO</th>
      <th>FECHA ENTREGA</th>
      <th>DOCENTE</th>
      <th>CODIGO</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td></td>
      <td></td>
      <td>Dr. Juan Marcos Miranda Nina Ph.D.</td>
      <td>001</td>
    </tr>
    <tr>
      <th>LABORTORIO NRO.</th>
      <th>LABORATORIO DE</th>
      <th>NOMBRE DEL LABORATORIO</th>
      <th>DURACION</th>
    </tr>
    <tr>
      <td>4</td>
      <td>MOVIL II</td>
      <td>Consumo Api Auth0</td>
      <td>2 horas</td>
    </tr>
  </tbody>
</table>

Creación de un Nuevo Proyecto

1. Inicie Android Studio y diríjase a la ruta File > New > New Project
2. Escoja la opción de Empty Views Activity como base de la aplicación.
3. Proceda con el llenado de los parámetros requeridos:

&lt;img&gt;Android Studio New Project window showing Empty Views Activity configuration with fields: Name (apiAuth0), Package name (com.movil.apiauth0), Save location (/Users/amilcaryujra/AndroidStudioProjects/auxiliatura/apiAuth0), Language (Java), Minimum SDK (API 24 ("Nougat"; Android 7.0)), Build configuration language (Kotlin DSL (build.gradle.kts) [Recommended]).&lt;/img&gt;

Ajustes en la Consola de Auth0

1.- Generación de Perfil y Aplicativo

1. Acceda al sitio oficial de Auth0 para registrar una suscripción sin costo.

&lt;page_number&gt;8&lt;/page_number&gt;

---


## Page 2

&lt;img&gt;UMSA CARRERA DE INFORMATICA logo&lt;/img&gt;
UNIVERSIDAD MAYOR DE SAN ANDRES
FACULTAD DE CIENCIAS PURAS Y NATURALES
CARRERA INFORÁTICA
SISTEMAS MÓVILES II
Dr. JUAN MARCOS MIRANDA NINA Ph.D.

2. Dentro del **Dashboard**, navegue por la secuencia **Applications > Applications > + Create Application**.
3. Establezca los siguientes campos:
    *   Nombre: apiAuth0
    *   Tipo de App: Native
4. Presione el botón **Create** para confirmar.

## 2.- Recuperación de Datos de Acceso

Localice el apartado **Settings** del proyecto y resguarde la siguiente información:

<table>
  <thead>
    <tr>
      <th>Atributo</th>
      <th>Valor de Referencia</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td>Domain</td>
      <td>dev-xxxxx.us.auth0.com</td>
    </tr>
    <tr>
      <td>Client ID</td>
      <td>r2oHMB5RxVzNpAAxxxxxxxxxxxxxxx</td>
    </tr>
  </tbody>
</table>

*Nota: Estas llaves son particulares para su entorno de desarrollo.*

&lt;img&gt;Screenshot of Auth0 dashboard showing Application Settings with Name, Domain, Client ID, and Client Secret fields filled.&lt;/img&gt;

## 3.- Definición de Endpoints de Retorno

Bajo el panel de **Settings**, ubique **Application URIs** y registre:

<table>
  <thead>
    <tr>
      <th>Configuración</th>
      <th>Cadena de Texto</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td>Allowed Callback URLs</td>
      <td>demo://tu-dominio/android/com.movil.apiauth0/callback</td>
    </tr>
    <tr>
      <td>Allowed Logout URLs</td>
      <td>demo://tu-dominio/android/com.movil.apiauth0/callback</td>
    </tr>
  </tbody>
</table>

&lt;page_number&gt;8&lt;/page_number&gt;

---


## Page 3

&lt;img&gt;UMSA CARRERA DE INFORMATICA logo&lt;/img&gt;
UNIVERSIDAD MAYOR DE SAN ANDRES
FACULTAD DE CIENCIAS PURAS Y NATURALES
CARRERA INFORÁTICA
SISTEMAS MÓVILES II
Dr. JUAN MARCOS MIRANDA NINA Ph.D.

Es imperativo sustituir la base del dominio por la suya. El protocolo demo debe ser idéntico al del archivo build.gradle.kts. Finalice guardando con Save Changes.

&lt;img&gt;Screenshot of Auth0 application settings page showing Application Login URI and Allowed Callback URLs&lt;/img&gt;

Desarrollo de App
1.- app/build.gradle.kts

```kotlin
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.movil.apiauth0"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.movil.apiauth0"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        // Placeholders para el SDK de Auth0
        manifestPlaceholders["auth0Domain"] = "@string/com_auth0_domain"
        manifestPlaceholders["auth0Scheme"] = "demo"
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
```

&lt;page_number&gt;8&lt;/page_number&gt;

---


## Page 4

<header>
&lt;img&gt;UMSA CARRERA DE INFORMATICA&lt;/img&gt;
UNIVERSIDAD MAYOR DE SAN ANDRES
FACULTAD DE CIENCIAS PURAS Y NATURALES
CARRERA INFORÁTICA
SISTEMAS MÓVILES II
Dr. JUAN MARCOS MIRANDA NINA Ph.D.
</header>

```gradle
dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    // Dependencia de Auth0
    implementation(libs.auth0)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
```

**2.- app/src/main/res/values/strings.xml**
```xml
<resources>
    <string name="app_name">apiAuth0</string>
    <string name="com_auth0_domain">dev-xxxxxxxxxxxx.us.auth0.com</string>
    <string name="com_auth0_client_id">xxxxxxxxxx</string>
</resources>
```

**3.- app/src/main/res/values/colors.xml**
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="black">#FF000000</color>
    <color name="white">#FFFFFFFF</color>
    <!-- Paleta de colores -->
    <color name="primary">#6200EE</color>
    <color name="primary_dark">#3700B3</color>
    <color name="accent">#03DAC6</color>
    <!-- Colores de gradiente de fondo -->
    <color name="gradient_start">#6A1B9A</color>
    <color name="gradient_end">#1A237E</color>
    <!-- Fondos de componentes -->
    <color name="card_bg">#FFFFFF</color>
    <color name="button_logout">#E53935</color>
    <color name="text_primary">#212121</color>
    <color name="text_secondary">#757575</color>
    <color name="light_gray">#F5F5F5</color>
</resources>
```

**4.- app/src/main/res/values/themes.xml**
```xml
<resources xmlns:tools="http://schemas.android.com/tools">
    <!-- Base application theme. -->
    <style name="Base.Theme.ApiAuth0" parent="Theme.Material3.DayNight.NoActionBar">
        <item name="colorPrimary">@color/primary</item>
        <item name="colorPrimaryDark">@color/primary_dark</item>
        <item name="colorAccent">@color/accent</item>
    </style>
    <style name="Theme.ApiAuth0" parent="Base.Theme.ApiAuth0" />
</resources>
```

**5.- app/src/main/res/values-night/themes.xml**
```xml
<resources xmlns:tools="http://schemas.android.com/tools">
    <!-- Base application theme. -->
</resources>
```

&lt;page_number&gt;8&lt;/page_number&gt;

---


## Page 5

&lt;img&gt;UMSA CARRERA DE INFORMATICA&lt;/img&gt;
UNIVERSIDAD MAYOR DE SAN ANDRES
FACULTAD DE CIENCIAS PURAS Y NATURALES
CARRERA INFORÁTICA
SISTEMAS MÓVILES II
Dr. JUAN MARCOS MIRANDA NINA Ph.D.

```xml
<style name="Base.Theme.ApiAuth0" parent="Theme.Material3.DayNight.NoActionBar">
</style>
</resources>
```

**6.- app/src/main/res/drawable/gradient_background.xml**
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <gradient
        android:startColor="@color/gradient_start"
        android:endColor="@color/gradient_end"
        android:angle="45"
        android:type="linear" />
</shape>
```

**7.- app/src/main/res/layout/activity_main.xml (Pantalla de Login)**
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:gravity="center"
    android:background="@drawable/gradient_background"
    android:padding="24dp">
    <!-- Card contenedor del login -->
    <com.google.android.material.card.MaterialCardView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        app:cardCornerRadius="24dp"
        app:cardElevation="8dp"
        app:strokeWidth="0dp"
        app:cardBackgroundColor="@color/card_bg"
        android:layout_gravity="center">
        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:gravity="center"
            android:padding="32dp">
            <!-- Icono de Seguridad o Cerradura -->
            <ImageView
                android:id="@+id/ivSecurityIcon"
                android:layout_width="80dp"
                android:layout_height="80dp"
                android:src="@android:drawable/ic_lock_idle_lock"
                android:contentDescription="Icono de Seguridad"
                android:layout_marginBottom="24dp"
                app:tint="@color/primary" />
            <!-- Título principal -->
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
```

&lt;page_number&gt;8&lt;/page_number&gt;

---


## Page 6

&lt;img&gt;UMSA CARRERA DE INFORMATICA logo&lt;/img&gt;
UNIVERSIDAD MAYOR DE SAN ANDRES
FACULTAD DE CIENCIAS PURAS Y NATURALES
CARRERA INFORÁTICA
SISTEMAS MÓVILES II
Dr. JUAN MARCOS MIRANDA NINA Ph.D.

```xml
android:text="Auth0 Universal Login"
android:textSize="24sp"
android:textStyle="bold"
android:textColor="@color/text_primary"
android:layout_marginBottom="8dp"
android:gravity="center" />
<!-- Botón de Iniciar Sesión -->
<com.google.android.material.button.MaterialButton
    android:id="@+id/btnLogin"
    android:layout_width="match_parent"
    android:layout_height="56dp"
    android:text="Iniciar Sesión"
    android:textSize="16sp"
    android:textColor="@color/white"
    android:textAllCaps="false"
    app:cornerRadius="16dp"
    app:backgroundTint="@color/primary"
    android:elevation="4dp" />
</LinearLayout>
</com.google.android.material.card.MaterialCardView>
</LinearLayout>
```

&lt;img&gt;Auth0 Universal Login screen with a purple button labeled "Iniciar Sesión" and a lock icon.&lt;/img&gt;
&lt;img&gt;Wireframe of a login screen with an ImageView, two TextViews, a button labeled "btnLogin", and another TextView.&lt;/img&gt;

8.- app/src/main/res/layout/activity_home.xml (Pantalla de Home)

```xml
}
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:gravity="center"
```

&lt;page_number&gt;8&lt;/page_number&gt;

---


## Page 7

<header>
&lt;img&gt;UMSA CARRERA DE INFORMATICA&lt;/img&gt;
UNIVERSIDAD MAYOR DE SAN ANDRES
FACULTAD DE CIENCIAS PURAS Y NATURALES
CARRERA INFORÁTICA
SISTEMAS MÓVILES II
Dr. JUAN MARCOS MIRANDA NINA Ph.D.
</header>

```xml
android:background="@drawable/gradient_background"
android:padding="24dp">

<!-- Card de Éxito de Login -->
<com.google.android.material.card.MaterialCardView
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    app:cardCornerRadius="24dp"
    app:cardElevation="8dp"
    app:strokeWidth="0dp"
    app:cardBackgroundColor="@color/card_bg"
    android:layout_gravity="center">
    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:gravity="center"
        android:padding="32dp">
        <!-- Checkmark / Icono de Éxito -->
        <ImageView
            android:id="@+id/ivSuccessIcon"
            android:layout_width="72dp"
            android:layout_height="72dp"
            android:src="@android:drawable/checkbox_on_background"
            android:contentDescription="Icono de Éxito"
            android:layout_marginBottom="20dp"
            app:tint="@android:color/holo_green_dark" />
        <!-- Estado de Login -->
        <TextView
            android:id="@+id/tvStatus"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Login Exitoso"
            android:textSize="26sp"
            android:textStyle="bold"
            android:textColor="@android:color/holo_green_dark"
            android:layout_marginBottom="12dp"
            android:gravity="center" />
        <View
            android:layout_width="match_parent"
            android:layout_height="1dp"
            android:background="@color/light_gray"
            android:layout_marginBottom="24dp" />
        <!-- Botón de Cerrar Sesión -->
        <com.google.android.material.button.MaterialButton
            android:id="@+id/btnLogout"
            android:layout_width="match_parent"
            android:layout_height="56dp"
            android:text="Cerrar Sesión"
            android:textSize="16sp"
            android:textColor="@color/white"
            android:textAllCaps="false"
            app:cornerRadius="16dp"
            app:backgroundTint="@color/button_logout"
```

&lt;page_number&gt;8&lt;/page_number&gt;

---


## Page 8

&lt;img&gt;UMSA CARRERA DE INFORMATICA logo&lt;/img&gt;
UNIVERSIDAD MAYOR DE SAN ANDRES
FACULTAD DE CIENCIAS PURAS Y NATURALES
CARRERA INFORÁTICA
SISTEMAS MÓVILES II
Dr. JUAN MARCOS MIRANDA NINA Ph.D.

```xml
android:elevation="4dp" />
</LinearLayout>
</com.google.android.material.card.MaterialCardView>
</LinearLayout>
```

&lt;img&gt;Login Exitoso screen with green icon, message "¡Felicidades! Has completado el flujo de autenticación segura utilizando Auth0 Universal Login en el navegador.", red "Cerrar Sesión" button, and text "Sesión activa y protegida con tokens"&lt;/img&gt;
&lt;img&gt;Logout screen with ImageView, TextView, View, btnLogout, and TextView&lt;/img&gt;

9.- MainActivity.java
```java
package com.movil.apiauth0;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.auth0.android.Auth0;
import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.callback.Callback;
import com.auth0.android.provider.WebAuthProvider;
import com.auth0.android.result.Credentials;

public class MainActivity extends AppCompatActivity {
    private Auth0 auth0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        auth0 = new Auth0(this);
        Button btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(v -> iniciarSesionConAuth0());
    }
    private void iniciarSesionConAuth0() {
        WebAuthProvider.login(auth0)
                .withScheme("demo") // Debe coincidir con auth0Scheme definido en build.gradle.kts
                .start(this, new Callback<Credentials, AuthenticationException>() {
```

&lt;page_number&gt;8&lt;/page_number&gt;

---


## Page 9

<header>
&lt;img&gt;UMSA CARRERA DE INFORMATICA&lt;/img&gt;
UNIVERSIDAD MAYOR DE SAN ANDRES
FACULTAD DE CIENCIAS PURAS Y NATURALES
CARRERA INFORÁTICA
SISTEMAS MÓVILES II
Dr. JUAN MARCOS MIRANDA NINA Ph.D.
</header>

```java
@Override
public void onSuccess(Credentials credentials) {
    // Acción al autenticar con éxito
    Toast.makeText(
        MainActivity.this,
        "¡Login exitoso con Auth0!",
        Toast.LENGTH_SHORT
    ).show();
    // Redirección a HomeActivity
    Intent intent = new Intent(MainActivity.this, HomeActivity.class);
    // Opcionalmente pasamos el token de acceso obtenido
    intent.putExtra("access_token", credentials.getAccessToken());
    startActivity(intent);
    // Finalizamos MainActivity para evitar volver atrás al presionar "Back"
    finish();
}
@Override
public void onFailure(AuthenticationException error) {
    // Acción al fallar la autenticación (cancelado por usuario, error de red, etc.)
    Toast.makeText(
        MainActivity.this,
        "Error al iniciar sesión: " + error.getMessage(),
        Toast.LENGTH_LONG
    ).show();
}
});
}
```

10.- HomeActivity.java

```java
package com.movil.apiauth0;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.auth0.android.Auth0;
import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.callback.Callback;
import com.auth0.android.provider.WebAuthProvider;

public class HomeActivity extends AppCompatActivity {
    private Auth0 auth0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        auth0 = new Auth0(this);
        Button btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> cerrarSesionConAuth0());
    }
    private void cerrarSesionConAuth0() {
        WebAuthProvider.logout(auth0)
            .withScheme("demo") // Debe coincidir con auth0Scheme definido en build.gradle.kts
```

&lt;page_number&gt;8&lt;/page_number&gt;

---


## Page 10

&lt;img&gt;UMSA CARRERA DE INFORMATICA&lt;/img&gt;
UNIVERSIDAD MAYOR DE SAN ANDRES
FACULTAD DE CIENCIAS PURAS Y NATURALES
CARRERA INFORÁTICA
SISTEMAS MÓVILES II
Dr. JUAN MARCOS MIRANDA NINA Ph.D.

```java
.start(this, new Callback<Void, AuthenticationException>() {
    @Override
    public void onSuccess(Void unused) {
        Toast.makeText(
            HomeActivity.this,
            "Sesión cerrada correctamente",
            Toast.LENGTH_SHORT
        ).show();
        // Regresamos a MainActivity
        Intent intent = new Intent(HomeActivity.this, MainActivity.class);
        // Limpiamos la pila de actividades para evitar que el usuario vuelva atrás
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
    @Override
    public void onFailure(AuthenticationException error) {
        Toast.makeText(
            HomeActivity.this,
            "Error al cerrar sesión: " + error.getMessage(),
            Toast.LENGTH_LONG
        ).show();
    }
});
```

11.- AndroidManifest.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">
    <!-- Permiso de acceso a internet necesario para que Auth0 autentique -->
    <uses-permission android:name="android.permission.INTERNET" />
    <application
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.ApiAuth0">
        <activity
            android:name=".MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
        <!-- Pantalla Principal (HomeActivity) -->
        <activity
            android:name=".HomeActivity"
            android:exported="false" />
    </application>
</manifest>
```

&lt;page_number&gt;8&lt;/page_number&gt;

---


## Page 11

<table>
  <tr>
    <td>&lt;img&gt;UMSA CARRERA DE INFORMATICA logo&lt;/img&gt;</td>
    <td>
      UNIVERSIDAD MAYOR DE SAN ANDRES<br>
      FACULTAD DE CIENCIAS PURAS Y NATURALES<br>
      CARRERA INFORÁTICA<br>
      SISTEMAS MÓVILES II<br>
      Dr. JUAN MARCOS MIRANDA NINA Ph.D.
    </td>
  </tr>
</table>

</manifest>

&lt;page_number&gt;8&lt;/page_number&gt;