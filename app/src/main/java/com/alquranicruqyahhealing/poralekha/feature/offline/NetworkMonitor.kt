package com.alquranicruqyahhealing.poralekha.feature.offline

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

internal data class NetworkState(
    /** A network with working internet access is connected. */
    val online: Boolean,
    /** That network is not metered (Wi-Fi, usually). */
    val unmetered: Boolean,
)

/** Connectivity as a value that can be read from any thread without asking the system. */
internal interface NetworkMonitor {
    val state: StateFlow<NetworkState>
}

/**
 * Follows the default network with a callback, so reading [state] costs nothing on the WebView
 * thread. Registered once for the life of the process (the offline manager is a singleton).
 * If the system refuses the callback the state stays "online", which only means saved pages
 * ask the server first and fall back to the saved copy when that fails.
 */
internal class AndroidNetworkMonitor(context: Context) : NetworkMonitor {
    private val manager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
    private val _state = MutableStateFlow(current())
    override val state: StateFlow<NetworkState> = _state.asStateFlow()

    init {
        val registered = runCatching {
            manager?.registerDefaultNetworkCallback(object : ConnectivityManager.NetworkCallback() {
                override fun onCapabilitiesChanged(network: Network, capabilities: NetworkCapabilities) {
                    _state.value = capabilities.toState()
                }

                override fun onLost(network: Network) {
                    _state.value = NetworkState(online = false, unmetered = false)
                }
            })
        }
        if (manager == null || registered.isFailure) _state.value = NetworkState(online = true, unmetered = false)
    }

    private fun current(): NetworkState = runCatching {
        val manager = manager ?: return@runCatching null
        manager.getNetworkCapabilities(manager.activeNetwork)?.toState()
    }.getOrNull() ?: NetworkState(online = false, unmetered = false)

    private fun NetworkCapabilities.toState() = NetworkState(
        online = hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
            hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED),
        unmetered = hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED),
    )
}
