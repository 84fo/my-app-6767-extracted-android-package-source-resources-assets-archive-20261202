package p291m9;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: renamed from: m9.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7955q0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    Context f29998a;

    /* JADX INFO: renamed from: b */
    private final AbstractC7952p0 f29999b;

    public C7955q0(AbstractC7952p0 abstractC7952p0) {
        this.f29999b = abstractC7952p0;
    }

    /* JADX INFO: renamed from: a */
    public final void m32580a(Context context) {
        this.f29998a = context;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m32581b() {
        try {
            Context context = this.f29998a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f29998a = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f29999b.mo32576a();
            m32581b();
        }
    }
}
