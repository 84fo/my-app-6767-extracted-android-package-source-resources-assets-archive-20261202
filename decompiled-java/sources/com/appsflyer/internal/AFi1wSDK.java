package com.appsflyer.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.appsflyer.AFLogger;
import com.appsflyer.sdk_base.logger.AFLoggerBase;
import com.appsflyer.sdk_base.logger.LogTag;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p605yu.C13422p;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes.dex */
public final class AFi1wSDK extends AFi1ySDK {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFi1wSDK(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J_ */
    public static final NetworkInfo m9638J_(AFi1wSDK aFi1wSDK, Network network) {
        ConnectivityManager unregisterClient = aFi1wSDK.getUnregisterClient();
        Intrinsics.checkNotNull(unregisterClient);
        return unregisterClient.getNetworkInfo(network);
    }

    @Override // com.appsflyer.internal.AFi1ySDK
    @NotNull
    public final String AFLogger() {
        Network[] allNetworks;
        Sequence sequenceM30156B;
        Sequence sequenceM51131y;
        Object next;
        NetworkInfo networkInfo;
        ConnectivityManager unregisterClient = getUnregisterClient();
        if (unregisterClient != null && (allNetworks = unregisterClient.getAllNetworks()) != null && (sequenceM30156B = C7214m.m30156B(allNetworks)) != null && (sequenceM51131y = C13422p.m51131y(sequenceM30156B, new Function1() { // from class: com.appsflyer.internal.f1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AFi1wSDK.m9638J_(this.f7842a, (Network) obj);
            }
        })) != null) {
            Iterator it = sequenceM51131y.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                networkInfo = (NetworkInfo) next;
            } while (!(networkInfo != null ? networkInfo.isConnectedOrConnecting() : false));
            NetworkInfo networkInfo2 = (NetworkInfo) next;
            if (networkInfo2 != null) {
                int type = networkInfo2.getType();
                if (type != 0) {
                    return type != 1 ? "unknown" : "WIFI";
                }
                return "MOBILE";
            }
        }
        return "unknown";
    }

    @Override // com.appsflyer.internal.AFi1ySDK
    @Nullable
    /* JADX INFO: renamed from: K_ */
    public final Network mo9636K_() {
        Network[] allNetworks;
        Sequence sequenceM30156B;
        ConnectivityManager unregisterClient = getUnregisterClient();
        Object obj = null;
        if (unregisterClient == null || (allNetworks = unregisterClient.getAllNetworks()) == null || (sequenceM30156B = C7214m.m30156B(allNetworks)) == null) {
            return null;
        }
        for (Object obj2 : sequenceM30156B) {
            ConnectivityManager unregisterClient2 = getUnregisterClient();
            Intrinsics.checkNotNull(unregisterClient2);
            NetworkInfo networkInfo = unregisterClient2.getNetworkInfo((Network) obj2);
            if (networkInfo != null && networkInfo.isConnectedOrConnecting()) {
                obj = obj2;
                break;
            }
        }
        return (Network) obj;
    }

    @Override // com.appsflyer.internal.AFi1ySDK
    @Nullable
    /* JADX INFO: renamed from: L_ */
    public final NetworkCapabilities mo9637L_() {
        Network networkMo9636K_ = mo9636K_();
        if (networkMo9636K_ == null) {
            return null;
        }
        ConnectivityManager unregisterClient = getUnregisterClient();
        Intrinsics.checkNotNull(unregisterClient);
        return unregisterClient.getNetworkCapabilities(networkMo9636K_);
    }

    @Override // com.appsflyer.internal.AFi1ySDK
    public final boolean registerClient() {
        Network[] allNetworks;
        try {
            ConnectivityManager unregisterClient = getUnregisterClient();
            if (unregisterClient != null && (allNetworks = unregisterClient.getAllNetworks()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Network network : allNetworks) {
                    ConnectivityManager unregisterClient2 = getUnregisterClient();
                    Intrinsics.checkNotNull(unregisterClient2);
                    NetworkCapabilities networkCapabilities = unregisterClient2.getNetworkCapabilities(network);
                    if (networkCapabilities != null) {
                        arrayList.add(networkCapabilities);
                    }
                }
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        NetworkCapabilities networkCapabilities2 = (NetworkCapabilities) obj;
                        if (networkCapabilities2 != null && networkCapabilities2.hasTransport(4) && !networkCapabilities2.hasCapability(15)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (Exception e10) {
            AFLoggerBase.e$default(AFLogger.INSTANCE, LogTag.DEVICE_DATA, "Failed collecting VPN capability data", e10, false, false, false, false, 120, null);
            return false;
        }
    }
}
