package gb;

import android.app.Application;
import java.util.concurrent.atomic.AtomicReference;
import p329o9.C9177s;
import p354p1.C9880t;

/* JADX INFO: renamed from: gb.k */
/* JADX INFO: loaded from: classes.dex */
public final class C5821k {

    /* JADX INFO: renamed from: c */
    public static final AtomicReference f22884c = new AtomicReference();

    /* JADX INFO: renamed from: a */
    public final C5817j f22885a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5833n f22886b;

    public C5821k(Application application, InterfaceC5833n interfaceC5833n) {
        this.f22885a = new C5817j(this, application, null);
        this.f22886b = interfaceC5833n;
    }

    /* JADX INFO: renamed from: a */
    public static C5821k m26029a(Application application) {
        AtomicReference atomicReference = f22884c;
        C5821k c5821k = (C5821k) atomicReference.get();
        if (c5821k != null) {
            return c5821k;
        }
        C9880t.m39450a(atomicReference, null, new C5821k(application, C5839p.m26049a(application)));
        return (C5821k) C9177s.m37507l((C5821k) atomicReference.get());
    }

    /* JADX INFO: renamed from: b */
    public final void m26030b() {
        C5852t0.m26052a("AutomaticGamesAuthenticator", "startWatching()");
        this.f22885a.m26023a();
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC5833n m26031c() {
        return this.f22886b;
    }
}
