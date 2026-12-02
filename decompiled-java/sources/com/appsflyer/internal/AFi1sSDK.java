package com.appsflyer.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.appsflyer.AFLogger;
import com.appsflyer.sdk_base.logger.AFLoggerBase;
import com.appsflyer.sdk_base.logger.LogTag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFi1sSDK extends AFi1ySDK {

    @Nullable
    private Network AFKeystoreWrapper;

    @NotNull
    private String AFLogger;

    public static final class AFa1ySDK extends ConnectivityManager.NetworkCallback {
        public AFa1ySDK() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            Intrinsics.checkNotNullParameter(network, "");
            AFi1sSDK.this.AFKeystoreWrapper = network;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            Intrinsics.checkNotNullParameter(network, "");
            AFi1sSDK.this.AFKeystoreWrapper = network;
            AFi1sSDK.this.AFLogger = "NetworkLost";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFi1sSDK(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.AFLogger = "unknown";
        AFa1ySDK aFa1ySDK = new AFa1ySDK();
        try {
            ConnectivityManager unregisterClient = getUnregisterClient();
            if (unregisterClient != null) {
                unregisterClient.registerNetworkCallback(new NetworkRequest.Builder().build(), aFa1ySDK);
                Unit unit = Unit.f28062a;
            }
        } catch (Throwable th2) {
            AFLoggerBase.e$default(AFLogger.INSTANCE, LogTag.DEVICE_DATA, "Error at attempt to register network callback with ConnectivityManager", th2, true, false, false, false, 96, null);
            Unit unit2 = Unit.f28062a;
        }
    }

    @Override // com.appsflyer.internal.AFi1ySDK
    @NotNull
    public final String AFLogger() {
        Network networkMo9636K_ = mo9636K_();
        if (networkMo9636K_ != null) {
            ConnectivityManager unregisterClient = getUnregisterClient();
            NetworkCapabilities networkCapabilities = unregisterClient != null ? unregisterClient.getNetworkCapabilities(networkMo9636K_) : null;
            if (networkCapabilities != null) {
                if (networkCapabilities.hasTransport(1)) {
                    return "WIFI";
                }
                if (networkCapabilities.hasTransport(0)) {
                    return "MOBILE";
                }
            }
        }
        return "unknown";
    }

    @Override // com.appsflyer.internal.AFi1ySDK
    @Nullable
    /* JADX INFO: renamed from: K_ */
    public final Network mo9636K_() {
        Network activeNetwork;
        ConnectivityManager unregisterClient = getUnregisterClient();
        if (unregisterClient != null && (activeNetwork = unregisterClient.getActiveNetwork()) != null) {
            return activeNetwork;
        }
        Network network = this.AFKeystoreWrapper;
        if (network == null || Intrinsics.m30301c(this.AFLogger, "NetworkLost")) {
            return null;
        }
        return network;
    }

    @Override // com.appsflyer.internal.AFi1ySDK
    @Nullable
    /* JADX INFO: renamed from: L_ */
    public final NetworkCapabilities mo9637L_() {
        ConnectivityManager unregisterClient;
        Network networkMo9636K_ = mo9636K_();
        if (networkMo9636K_ == null || (unregisterClient = getUnregisterClient()) == null) {
            return null;
        }
        return unregisterClient.getNetworkCapabilities(networkMo9636K_);
    }

    @Override // com.appsflyer.internal.AFi1ySDK
    public final boolean registerClient() {
        Network networkMo9636K_ = mo9636K_();
        if (networkMo9636K_ != null) {
            ConnectivityManager unregisterClient = getUnregisterClient();
            NetworkCapabilities networkCapabilities = unregisterClient != null ? unregisterClient.getNetworkCapabilities(networkMo9636K_) : null;
            if (networkCapabilities != null && networkCapabilities.hasTransport(4) && !networkCapabilities.hasCapability(15)) {
                return true;
            }
        }
        return false;
    }
}
