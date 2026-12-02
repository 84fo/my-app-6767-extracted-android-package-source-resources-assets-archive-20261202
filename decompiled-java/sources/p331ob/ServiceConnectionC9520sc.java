package p331ob;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import java.util.Objects;
import p242k9.C7038b;
import p329o9.AbstractC9132d;
import p329o9.C9177s;
import p473u9.C11675a;

/* JADX INFO: renamed from: ob.sc */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC9520sc implements ServiceConnection, AbstractC9132d.a, AbstractC9132d.b {

    /* JADX INFO: renamed from: a */
    public volatile boolean f35932a;

    /* JADX INFO: renamed from: b */
    public volatile C9561v5 f35933b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9616yc f35934c;

    public ServiceConnectionC9520sc(C9616yc c9616yc) {
        Objects.requireNonNull(c9616yc);
        this.f35934c = c9616yc;
    }

    /* JADX INFO: renamed from: a */
    public final void m38185a(Intent intent) {
        C9616yc c9616yc = this.f35934c;
        c9616yc.mo37719h();
        Context contextMo38004d = c9616yc.f35744a.mo38004d();
        C11675a c11675aM45254b = C11675a.m45254b();
        synchronized (this) {
            try {
                if (this.f35932a) {
                    this.f35934c.f35744a.mo38001a().m37629w().m38561a("Connection attempt already in progress");
                    return;
                }
                C9616yc c9616yc2 = this.f35934c;
                c9616yc2.f35744a.mo38001a().m37629w().m38561a("Using local app measurement service");
                this.f35932a = true;
                c11675aM45254b.m45258a(contextMo38004d, intent, c9616yc2.m38504M(), 129);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m38186b() {
        if (this.f35933b != null && (this.f35933b.isConnected() || this.f35933b.isConnecting())) {
            this.f35933b.disconnect();
        }
        this.f35933b = null;
    }

    /* JADX INFO: renamed from: c */
    public final void m38187c() {
        C9616yc c9616yc = this.f35934c;
        c9616yc.mo37719h();
        Context contextMo38004d = c9616yc.f35744a.mo38004d();
        synchronized (this) {
            try {
                if (this.f35932a) {
                    this.f35934c.f35744a.mo38001a().m37629w().m38561a("Connection attempt already in progress");
                    return;
                }
                if (this.f35933b != null && (this.f35933b.isConnecting() || this.f35933b.isConnected())) {
                    this.f35934c.f35744a.mo38001a().m37629w().m38561a("Already awaiting connection attempt");
                    return;
                }
                this.f35933b = new C9561v5(contextMo38004d, Looper.getMainLooper(), this, this);
                this.f35934c.f35744a.mo38001a().m37629w().m38561a("Connecting to remote service");
                this.f35932a = true;
                C9177s.m37507l(this.f35933b);
                this.f35933b.checkAvailabilityAndConnect();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m38188d(boolean z10) {
        this.f35932a = false;
    }

    @Override // p329o9.AbstractC9132d.a
    public final void onConnected(Bundle bundle) {
        this.f35934c.f35744a.mo38002b().m37946o();
        synchronized (this) {
            try {
                C9177s.m37507l(this.f35933b);
                this.f35934c.f35744a.mo38002b().m37951t(new RunnableC9436nc(this, (InterfaceC9345i5) this.f35933b.getService()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f35933b = null;
                this.f35932a = false;
            }
        }
    }

    @Override // p329o9.AbstractC9132d.b
    public final void onConnectionFailed(@NonNull C7038b c7038b) {
        C9616yc c9616yc = this.f35934c;
        c9616yc.f35744a.mo38002b().m37946o();
        C9227b6 c9227b6M38020y = c9616yc.f35744a.m38020y();
        if (c9227b6M38020y != null) {
            c9227b6M38020y.m37629w().m38562b("Service connection failed", c7038b);
        }
        synchronized (this) {
            this.f35932a = false;
            this.f35933b = null;
        }
        this.f35934c.f35744a.mo38002b().m37951t(new RunnableC9504rc(this, c7038b));
    }

    @Override // p329o9.AbstractC9132d.a
    public final void onConnectionSuspended(int i10) {
        C9397l7 c9397l7 = this.f35934c.f35744a;
        c9397l7.mo38002b().m37946o();
        c9397l7.mo38001a().m37628v().m38561a("Service connection suspended");
        c9397l7.mo38002b().m37951t(new RunnableC9453oc(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f35934c.f35744a.mo38002b().m37946o();
        synchronized (this) {
            if (iBinder == null) {
                this.f35932a = false;
                this.f35934c.f35744a.mo38001a().m37621o().m38561a("Service connected with null binder");
                return;
            }
            InterfaceC9345i5 c9294f5 = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    c9294f5 = iInterfaceQueryLocalInterface instanceof InterfaceC9345i5 ? (InterfaceC9345i5) iInterfaceQueryLocalInterface : new C9294f5(iBinder);
                    this.f35934c.f35744a.mo38001a().m37629w().m38561a("Bound to IMeasurementService interface");
                } else {
                    this.f35934c.f35744a.mo38001a().m37621o().m38562b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f35934c.f35744a.mo38001a().m37621o().m38561a("Service connect failed to get IMeasurementService");
            }
            if (c9294f5 == null) {
                this.f35932a = false;
                try {
                    C11675a c11675aM45254b = C11675a.m45254b();
                    C9616yc c9616yc = this.f35934c;
                    c11675aM45254b.m45259c(c9616yc.f35744a.mo38004d(), c9616yc.m38504M());
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f35934c.f35744a.mo38002b().m37951t(new RunnableC9385kc(this, c9294f5));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C9397l7 c9397l7 = this.f35934c.f35744a;
        c9397l7.mo38002b().m37946o();
        c9397l7.mo38001a().m37628v().m38561a("Service disconnected");
        c9397l7.mo38002b().m37951t(new RunnableC9402lc(this, componentName));
    }
}
