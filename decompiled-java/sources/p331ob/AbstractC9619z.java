package p331ob;

import android.os.Handler;
import com.google.android.gms.internal.measurement.HandlerC2125q1;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9619z {

    /* JADX INFO: renamed from: d */
    public static volatile Handler f36207d;

    /* JADX INFO: renamed from: a */
    public final InterfaceC9483q8 f36208a;

    /* JADX INFO: renamed from: b */
    public final Runnable f36209b;

    /* JADX INFO: renamed from: c */
    public volatile long f36210c;

    public AbstractC9619z(InterfaceC9483q8 interfaceC9483q8) {
        C9177s.m37507l(interfaceC9483q8);
        this.f36208a = interfaceC9483q8;
        this.f36209b = new RunnableC9603y(this, interfaceC9483q8);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo37684a();

    /* JADX INFO: renamed from: b */
    public final void m38556b(long j10) {
        m38558d();
        if (j10 >= 0) {
            InterfaceC9483q8 interfaceC9483q8 = this.f36208a;
            this.f36210c = interfaceC9483q8.mo38005e().mo46534a();
            if (m38560f().postDelayed(this.f36209b, j10)) {
                return;
            }
            interfaceC9483q8.mo38001a().m37621o().m38562b("Failed to schedule delayed post. time", Long.valueOf(j10));
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m38557c() {
        return this.f36210c != 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m38558d() {
        this.f36210c = 0L;
        m38560f().removeCallbacks(this.f36209b);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m38559e(long j10) {
        this.f36210c = 0L;
    }

    /* JADX INFO: renamed from: f */
    public final Handler m38560f() {
        Handler handler;
        if (f36207d != null) {
            return f36207d;
        }
        synchronized (AbstractC9619z.class) {
            try {
                if (f36207d == null) {
                    f36207d = new HandlerC2125q1(this.f36208a.mo38004d().getMainLooper());
                }
                handler = f36207d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }
}
