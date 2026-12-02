package p340ok;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: renamed from: ok.s */
/* JADX INFO: loaded from: classes2.dex */
public class C9723s {
    /* JADX INFO: renamed from: a */
    public static boolean m38968a(Context context) {
        Network activeNetwork;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null) {
            return false;
        }
        return m38969b(connectivityManager.getNetworkCapabilities(activeNetwork));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38969b(NetworkCapabilities networkCapabilities) {
        return networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
    }
}
