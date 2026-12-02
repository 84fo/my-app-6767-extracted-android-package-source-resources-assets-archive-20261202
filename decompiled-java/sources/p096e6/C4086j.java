package p096e6;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p042c6.NetworkState;
import p190i6.InterfaceC6426b;
import p449t2.C11167a;
import p583y5.AbstractC13134w;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e6.j */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f\"\u0018\u0010\u0013\u001a\u00020\n*\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Landroid/content/Context;", "context", "Li6/b;", "taskExecutor", "Le6/h;", "Lc6/h;", "a", "(Landroid/content/Context;Li6/b;)Le6/h;", "Landroid/net/ConnectivityManager;", "connectivityManager", BuildConfig.FLAVOR, "isBlocked", "c", "(Landroid/net/ConnectivityManager;Z)Lc6/h;", BuildConfig.FLAVOR, "Ljava/lang/String;", "TAG", "d", "(Landroid/net/ConnectivityManager;)Z", "isActiveNetworkValidated", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4086j {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final String f17063a;

    static {
        String strM50185i = AbstractC13134w.m50185i("NetworkStateTracker");
        Intrinsics.checkNotNullExpressionValue(strM50185i, "tagWithPrefix(...)");
        f17063a = strM50185i;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final AbstractC4084h<NetworkState> m20439a(@NotNull Context context, @NotNull InterfaceC6426b taskExecutor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        return new C4087k(context, taskExecutor);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    @NotNull
    /* JADX INFO: renamed from: c */
    public static final NetworkState m20441c(@NotNull ConnectivityManager connectivityManager, boolean z10) {
        boolean z11;
        SecurityException securityException;
        boolean z12;
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            boolean z13 = false;
            if (activeNetworkInfo == null) {
                z12 = true;
                boolean zM20442d = m20442d(connectivityManager);
                boolean zM43961a = C11167a.m43961a(connectivityManager);
                if (activeNetworkInfo != null) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                z11 = z10;
                return new NetworkState(z13, zM20442d, zM43961a, z12, z11);
            }
            try {
                if (activeNetworkInfo.isConnected()) {
                    z13 = true;
                    z12 = true;
                } else {
                    z12 = true;
                }
                boolean zM20442d2 = m20442d(connectivityManager);
                boolean zM43961a2 = C11167a.m43961a(connectivityManager);
                if (activeNetworkInfo != null || activeNetworkInfo.isRoaming()) {
                    z12 = false;
                }
                z11 = z10;
                try {
                    return new NetworkState(z13, zM20442d2, zM43961a2, z12, z11);
                } catch (SecurityException e10) {
                    e = e10;
                    securityException = e;
                    AbstractC13134w.m50183e().mo50189d(f17063a, "Unable to get active network state", securityException);
                    return new NetworkState(false, false, false, true, z11);
                }
            } catch (SecurityException e11) {
                securityException = e11;
                z11 = z10;
            }
        } catch (SecurityException e12) {
            e = e12;
            z11 = z10;
        }
        AbstractC13134w.m50183e().mo50189d(f17063a, "Unable to get active network state", securityException);
        return new NetworkState(false, false, false, true, z11);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m20442d(@NotNull ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                return networkCapabilities.hasCapability(16);
            }
            return false;
        } catch (SecurityException e10) {
            AbstractC13134w.m50183e().mo50189d(f17063a, "Unable to validate active network", e10);
            return false;
        }
    }
}
