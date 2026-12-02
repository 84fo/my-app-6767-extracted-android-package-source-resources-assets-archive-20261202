package p047ce;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import de.AbstractC3752o1;
import de.C3758q1;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: ce.a1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1535a1 extends AbstractC3752o1 {

    /* JADX INFO: renamed from: j */
    public static C1535a1 f6424j;

    /* JADX INFO: renamed from: g */
    public final Handler f6425g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC1554j0 f6426h;

    /* JADX INFO: renamed from: i */
    public final Set f6427i;

    public C1535a1(Context context, InterfaceC1554j0 interfaceC1554j0) {
        super(new C3758q1("SplitInstallListenerRegistry"), new IntentFilter("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService"), context);
        this.f6425g = new Handler(Looper.getMainLooper());
        this.f6427i = new LinkedHashSet();
        this.f6426h = interfaceC1554j0;
    }

    /* JADX INFO: renamed from: h */
    public static synchronized C1535a1 m8266h(Context context) {
        try {
            if (f6424j == null) {
                f6424j = new C1535a1(context, EnumC1570r0.INSTANCE);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f6424j;
    }

    @Override // de.AbstractC3752o1
    /* JADX INFO: renamed from: a */
    public final void mo8268a(Context context, Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra("session_state");
        if (bundleExtra == null) {
            return;
        }
        AbstractC1543e abstractC1543eM8290n = AbstractC1543e.m8290n(bundleExtra);
        this.f15867a.m19366a("ListenerRegistryBroadcastReceiver.onReceive: %s", abstractC1543eM8290n);
        InterfaceC1556k0 interfaceC1556k0Zza = this.f6426h.zza();
        if (abstractC1543eM8290n.mo8298i() != 3 || interfaceC1556k0Zza == null) {
            m8269j(abstractC1543eM8290n);
        } else {
            interfaceC1556k0Zza.mo8315a(abstractC1543eM8290n.mo8302m(), new C1584y0(this, abstractC1543eM8290n, intent, context));
        }
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m8269j(AbstractC1543e abstractC1543e) {
        try {
            Iterator it = new LinkedHashSet(this.f6427i).iterator();
            while (it.hasNext()) {
                ((InterfaceC1545f) it.next()).mo636a(abstractC1543e);
            }
            super.m19357e(abstractC1543e);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
