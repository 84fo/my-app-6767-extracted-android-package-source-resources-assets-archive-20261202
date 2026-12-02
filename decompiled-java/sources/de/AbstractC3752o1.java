package de;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p558xd.InterfaceC12833a;

/* JADX INFO: renamed from: de.o1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3752o1 {

    /* JADX INFO: renamed from: a */
    public final C3758q1 f15867a;

    /* JADX INFO: renamed from: b */
    public final IntentFilter f15868b;

    /* JADX INFO: renamed from: c */
    public final Context f15869c;

    /* JADX INFO: renamed from: d */
    public final Set f15870d = new HashSet();

    /* JADX INFO: renamed from: e */
    public C3749n1 f15871e = null;

    /* JADX INFO: renamed from: f */
    public volatile boolean f15872f = false;

    public AbstractC3752o1(C3758q1 c3758q1, IntentFilter intentFilter, Context context) {
        this.f15867a = c3758q1;
        this.f15868b = intentFilter;
        this.f15869c = C3748n0.m19351a(context);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo8268a(Context context, Intent intent);

    /* JADX INFO: renamed from: b */
    public final synchronized void m19354b(InterfaceC12833a interfaceC12833a) {
        this.f15867a.m19369d("registerListener", new Object[0]);
        C3760r0.m19372a(interfaceC12833a, "Registered Play Core listener should not be null.");
        this.f15870d.add(interfaceC12833a);
        m19358f();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m19355c(boolean z10) {
        this.f15872f = true;
        m19358f();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m19356d(InterfaceC12833a interfaceC12833a) {
        this.f15867a.m19369d("unregisterListener", new Object[0]);
        C3760r0.m19372a(interfaceC12833a, "Unregistered Play Core listener should not be null.");
        this.f15870d.remove(interfaceC12833a);
        m19358f();
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m19357e(Object obj) {
        Iterator it = new HashSet(this.f15870d).iterator();
        while (it.hasNext()) {
            ((InterfaceC12833a) it.next()).mo636a(obj);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m19358f() {
        C3749n1 c3749n1;
        if ((this.f15872f || !this.f15870d.isEmpty()) && this.f15871e == null) {
            C3749n1 c3749n2 = new C3749n1(this, null);
            this.f15871e = c3749n2;
            if (Build.VERSION.SDK_INT >= 33) {
                this.f15869c.registerReceiver(c3749n2, this.f15868b, 2);
            } else {
                this.f15869c.registerReceiver(c3749n2, this.f15868b);
            }
        }
        if (this.f15872f || !this.f15870d.isEmpty() || (c3749n1 = this.f15871e) == null) {
            return;
        }
        this.f15869c.unregisterReceiver(c3749n1);
        this.f15871e = null;
    }
}
