    package com.example.mentoriaconect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mentoriaconect.ui.theme.MentoriaConectTheme
import androidx.navigation.compose.rememberNavController
import com.example.mentoriaconect.ui.screens.TelaChat
import com.example.mentoriaconect.ui.screens.TelaDisciplinas
import com.example.mentoriaconect.ui.screens.TelaGestaoMonitor
import com.example.mentoriaconect.ui.screens.TelaLogin
import com.example.mentoriaconect.ui.screens.TelaMenuPrincipal

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MentoriaConectTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Login
                ) {
                    composable<Login> {
                        TelaLogin(
                            onLoginSuccess = {
                            navController.navigate(MenuPrincipal)
                        })
                    }

                    composable<MenuPrincipal> {
                        TelaMenuPrincipal(
                            onNavigateToDisciplinas = {
                            navController.navigate(Disciplinas)
                            },
                            onNavigateToGestaoMonitor = {
                                navController.navigate(GestaoMonitor)
                            },
                            onNavigateToChat = {
                                navController.navigate(Chat)
                            },
                            onLogout = {
                                navController.navigate(Login)
                            })
                    }

                    composable<Disciplinas> {
                        TelaDisciplinas(
                            onBackClick = {
                                navController.popBackStack()
                            })
                    }

                    composable<GestaoMonitor> {
                        TelaGestaoMonitor(
                            onBackClick = {
                            navController.popBackStack()
                        })
                    }

                    composable<Chat> {
                        TelaChat(onBackClick = {
                            navController.popBackStack()
                        })
                    }
                }
            }
        }
    }
}
