package com.example.adminnavigationdraw

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val drawer = findViewById<DrawerLayout>(R.id.drawer_layout)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        val navView = findViewById<NavigationView>(R.id.nav_view)
        val content = findViewById<View>(R.id.main_content)

        val host = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment

        val navController = host.navController

        val config = AppBarConfiguration(
            setOf(
                R.id.homeFragment,
                R.id.clientesFragment,
                R.id.productosFragment,
                R.id.noticiasFragment,
                R.id.revistasFragment,
                R.id.videosFragment,
                R.id.tiktokFragment
            ),
            drawer
        )

        NavigationUI.setupWithNavController(
            toolbar, navController, config
        )

        NavigationUI.setupWithNavController(
            navView, navController
        )

        // Mostrar la barra de estado con iconos oscuros
        val controller = WindowCompat.getInsetsController(
            window, window.decorView
        )

        controller.isAppearanceLightStatusBars = true
        controller.show(WindowInsetsCompat.Type.statusBars())

        // Evitar que la cámara tape el contenido
        ViewCompat.setOnApplyWindowInsetsListener(drawer) { _, insets ->

            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or
                        WindowInsetsCompat.Type.displayCutout()
            )

            content.setPadding(
                bars.left,
                bars.top,
                bars.right,
                bars.bottom
            )

            val params = navView.layoutParams as DrawerLayout.LayoutParams

            params.topMargin = bars.top
            params.bottomMargin = bars.bottom

            navView.layoutParams = params

            WindowInsetsCompat.CONSUMED
        }

        ViewCompat.requestApplyInsets(drawer)

        // Cerrar el menú al presionar Atrás
        val closeDrawer = object : OnBackPressedCallback(false) {

            override fun handleOnBackPressed() {
                drawer.closeDrawer(GravityCompat.START)
            }
        }

        onBackPressedDispatcher.addCallback(this, closeDrawer)

        drawer.addDrawerListener(
            object : DrawerLayout.SimpleDrawerListener() {

                override fun onDrawerSlide(
                    drawerView: View,
                    slideOffset: Float
                ) {
                    closeDrawer.isEnabled = slideOffset > 0f
                }

                override fun onDrawerClosed(drawerView: View) {
                    closeDrawer.isEnabled = false
                }
            }
        )

        closeDrawer.isEnabled =
            drawer.isDrawerVisible(GravityCompat.START)
    }
}