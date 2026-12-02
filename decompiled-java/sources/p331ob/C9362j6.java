package p331ob;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.j6 */
/* JADX INFO: loaded from: classes.dex */
public final class C9362j6 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final C9570ve f35542a;

    /* JADX INFO: renamed from: b */
    public boolean f35543b;

    /* JADX INFO: renamed from: c */
    public boolean f35544c;

    public C9362j6(C9570ve c9570ve) {
        C9177s.m37507l(c9570ve);
        this.f35542a = c9570ve;
    }

    /* JADX INFO: renamed from: a */
    public final void m37972a() {
        C9570ve c9570ve = this.f35542a;
        c9570ve.m38335O0();
        c9570ve.mo38002b().mo37719h();
        if (this.f35543b) {
            return;
        }
        c9570ve.mo38004d().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f35544c = c9570ve.m38318E0().m37823m();
        c9570ve.mo38001a().m37629w().m38562b("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f35544c));
        this.f35543b = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m37973b() {
        C9570ve c9570ve = this.f35542a;
        c9570ve.m38335O0();
        c9570ve.mo38002b().mo37719h();
        c9570ve.mo38002b().mo37719h();
        if (this.f35543b) {
            c9570ve.mo38001a().m37629w().m38561a("Unregistering connectivity change receiver");
            this.f35543b = false;
            this.f35544c = false;
            try {
                c9570ve.mo38004d().unregisterReceiver(this);
            } catch (IllegalArgumentException e10) {
                this.f35542a.mo38001a().m37621o().m38562b("Failed to unregister the network broadcast receiver", e10);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9570ve m37974c() {
        return this.f35542a;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C9570ve c9570ve = this.f35542a;
        c9570ve.m38335O0();
        String action = intent.getAction();
        c9570ve.mo38001a().m37629w().m38562b("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            c9570ve.mo38001a().m37624r().m38562b("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zM37823m = c9570ve.m38318E0().m37823m();
        if (this.f35544c != zM37823m) {
            this.f35544c = zM37823m;
            c9570ve.mo38002b().m37951t(new RunnableC9346i6(this, zM37823m));
        }
    }
}
