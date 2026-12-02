package p331ob;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.measurement.AbstractBinderC2160s0;
import com.google.android.gms.internal.measurement.InterfaceC2178t0;
import java.util.Objects;

/* JADX INFO: renamed from: ob.r6 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC9498r6 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final String f35881a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9514s6 f35882b;

    public ServiceConnectionC9498r6(C9514s6 c9514s6, String str) {
        Objects.requireNonNull(c9514s6);
        this.f35882b = c9514s6;
        this.f35881a = str;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String m38160a() {
        return this.f35881a;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f35882b.f35914a.mo38001a().m37624r().m38561a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            InterfaceC2178t0 interfaceC2178t0M11157s2 = AbstractBinderC2160s0.m11157s2(iBinder);
            if (interfaceC2178t0M11157s2 == null) {
                this.f35882b.f35914a.mo38001a().m37624r().m38561a("Install Referrer Service implementation was not found");
                return;
            }
            C9397l7 c9397l7 = this.f35882b.f35914a;
            c9397l7.mo38001a().m37629w().m38561a("Install Referrer Service connected");
            c9397l7.mo38002b().m37951t(new RunnableC9481q6(this, interfaceC2178t0M11157s2, this));
        } catch (RuntimeException e10) {
            this.f35882b.f35914a.mo38001a().m37624r().m38562b("Exception occurred while calling Install Referrer API", e10);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f35882b.f35914a.mo38001a().m37629w().m38561a("Install Referrer Service disconnected");
    }
}
