package p471u6;

import android.content.Context;
import android.net.ConnectivityManager;
import org.jetbrains.annotations.NotNull;
import p261l2.C7418b;
import p499v6.C11993f;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: u6.f */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Lu6/d;", "a", "(Landroid/content/Context;)Lu6/d;", "coil-network-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11656f {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC11654d m45167a(@NotNull Context context) {
        Context applicationContext = context.getApplicationContext();
        ConnectivityManager connectivityManager = (ConnectivityManager) C7418b.m30991k(applicationContext, ConnectivityManager.class);
        if (connectivityManager == null || !C11993f.m46525b(applicationContext, "android.permission.ACCESS_NETWORK_STATE")) {
            return InterfaceC11654d.f42705b;
        }
        try {
            return new C11655e(connectivityManager);
        } catch (Exception unused) {
            return InterfaceC11654d.f42705b;
        }
    }
}
