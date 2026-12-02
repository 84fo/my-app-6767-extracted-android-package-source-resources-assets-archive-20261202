package p524w7;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.android.billingclient.api.C1695g;
import com.google.android.gms.internal.play_billing.AbstractBinderC2416k;
import com.google.android.gms.internal.play_billing.C2439m0;
import java.util.Objects;

/* JADX INFO: renamed from: w7.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC12442e1 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1695g f45727a;

    public /* synthetic */ ServiceConnectionC12442e1(C1695g c1695g, C12446f1 c12446f1) {
        Objects.requireNonNull(c1695g);
        this.f45727a = c1695g;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C2439m0.m11943l("BillingClientTesting", "Billing Override Service connected.");
        C1695g c1695g = this.f45727a;
        c1695g.f7466P = AbstractBinderC2416k.m11895u2(iBinder);
        c1695g.f7465O = 2;
        c1695g.m9393h1(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C2439m0.m11944m("BillingClientTesting", "Billing Override Service disconnected.");
        C1695g c1695g = this.f45727a;
        c1695g.f7466P = null;
        c1695g.f7465O = 0;
    }
}
