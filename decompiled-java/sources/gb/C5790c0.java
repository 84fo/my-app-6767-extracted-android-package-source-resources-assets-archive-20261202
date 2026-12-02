package gb;

import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.content.pm.PackageInfo;
import android.os.Looper;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import ma.C7985b;
import ma.C7986c;
import p100ea.C4129c;
import p100ea.C4154w;
import p100ea.C4155x;
import p169ha.C6163o;
import p169ha.C6165q;
import p169ha.C6166r;
import p268l9.AbstractC7486g;
import p268l9.C7481b;
import p329o9.C9177s;
import p354p1.C9880t;
import p457tb.C11292k;
import p457tb.C11294l;
import p457tb.C11296m;
import p501v9.C11998d;

/* JADX INFO: renamed from: gb.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5790c0 implements InterfaceC5833n {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f22835a = new AtomicReference(EnumC5848s.UNINITIALIZED);

    /* JADX INFO: renamed from: b */
    public final AtomicReference f22836b = new AtomicReference(EnumC5842q.AUTOMATIC);

    /* JADX INFO: renamed from: c */
    public final Queue f22837c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    public final AtomicReference f22838d = new AtomicReference();

    /* JADX INFO: renamed from: e */
    public final AtomicReference f22839e = new AtomicReference();

    /* JADX INFO: renamed from: f */
    public final Application f22840f;

    /* JADX INFO: renamed from: g */
    public final C6163o f22841g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC5794d0 f22842h;

    public C5790c0(Application application, C6163o c6163o, C7985b c7985b, InterfaceC5794d0 interfaceC5794d0) {
        this.f22840f = application;
        this.f22841g = c6163o;
        this.f22842h = interfaceC5794d0;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m25985i() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: j */
    public static Task m25986j(final InterfaceC5859v1 interfaceC5859v1) {
        if (m25985i()) {
            return (Task) interfaceC5859v1.zza();
        }
        final C11292k c11292k = new C11292k();
        C11294l.f41652a.execute(new Runnable() { // from class: gb.y
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                Task task = (Task) interfaceC5859v1.zza();
                final C11292k c11292k2 = c11292k;
                task.addOnCompleteListener(new OnCompleteListener() { // from class: gb.a0
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final /* synthetic */ void onComplete(Task task2) {
                        C11292k c11292k3 = c11292k2;
                        if (task2.isSuccessful()) {
                            c11292k3.m44266e(task2.getResult());
                            return;
                        }
                        Exception exception = task2.getException();
                        C5791c1.m25997a(exception);
                        c11292k3.m44265d(exception);
                    }
                });
            }
        });
        return c11292k.m44262a();
    }

    /* JADX INFO: renamed from: k */
    public static C7481b m25987k() {
        return new C7481b(new Status(4));
    }

    /* JADX INFO: renamed from: l */
    public static Task m25988l(AtomicReference atomicReference, C11292k c11292k) {
        int iOrdinal = ((EnumC5848s) atomicReference.get()).ordinal();
        if (iOrdinal == 0) {
            return C11296m.m44271e(new C7481b(new Status(10)));
        }
        if (iOrdinal == 2) {
            return C11296m.m44272f(C4129c.f17129b);
        }
        if (iOrdinal != 3 && c11292k != null) {
            Task taskM44262a = c11292k.m44262a();
            if (taskM44262a.isSuccessful()) {
                return ((Boolean) taskM44262a.getResult()).booleanValue() ? C11296m.m44272f(C4129c.f17129b) : C11296m.m44272f(C4129c.f17130c);
            }
            final C11292k c11292k2 = new C11292k();
            taskM44262a.mo12259c(C5856u1.m26063a(), new OnCompleteListener() { // from class: gb.z
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final /* synthetic */ void onComplete(Task task) {
                    C11292k c11292k3 = c11292k2;
                    if (task.isSuccessful() && ((Boolean) task.getResult()).booleanValue()) {
                        c11292k3.m44266e(C4129c.f17129b);
                    } else {
                        c11292k3.m44266e(C4129c.f17130c);
                    }
                }
            });
            return c11292k2.m44262a();
        }
        return C11296m.m44272f(C4129c.f17130c);
    }

    @Override // gb.InterfaceC5833n
    /* JADX INFO: renamed from: a */
    public final Task mo25989a(InterfaceC5829m interfaceC5829m) {
        EnumC5848s enumC5848s = (EnumC5848s) this.f22835a.get();
        C5852t0.m26054c("GamesApiManager", "Executing API call with authentication state: ".concat(String.valueOf(enumC5848s)));
        if (enumC5848s == EnumC5848s.AUTHENTICATED) {
            return interfaceC5829m.mo26003a((AbstractC7486g) this.f22839e.get());
        }
        if (enumC5848s == EnumC5848s.AUTHENTICATION_FAILED) {
            return C11296m.m44271e(m25987k());
        }
        if (enumC5848s == EnumC5848s.UNINITIALIZED) {
            return C11296m.m44271e(new C7481b(new Status(10)));
        }
        C11292k c11292k = new C11292k();
        final C5854u c5854u = new C5854u(interfaceC5829m, c11292k);
        Runnable runnable = new Runnable() { // from class: gb.b0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f22829a.m25990b(c5854u);
            }
        };
        if (m25985i()) {
            runnable.run();
        } else {
            C11294l.f41652a.execute(runnable);
        }
        return c11292k.m44262a();
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m25990b(C5854u c5854u) {
        C9177s.m37500e("Must be called on the main thread.");
        EnumC5848s enumC5848s = (EnumC5848s) this.f22835a.get();
        if (enumC5848s == EnumC5848s.AUTHENTICATED) {
            c5854u.m26060a((AbstractC7486g) this.f22839e.get());
        } else if (enumC5848s == EnumC5848s.AUTHENTICATION_FAILED) {
            c5854u.m26061b(m25987k());
        } else {
            this.f22837c.add(c5854u);
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Task m25991c() {
        m25994f(1);
        return m25988l(this.f22835a, (C11292k) this.f22838d.get());
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m25992d(C11292k c11292k, C5796d2 c5796d2, Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            C5791c1.m25997a(exception);
            C5852t0.m26053b("GamesApiManager", "Authentication task failed", exception);
            m25996h(c11292k, c5796d2.zzc(), null, false, !c5796d2.zzd());
            return;
        }
        C5810h0 c5810h0 = (C5810h0) task.getResult();
        if (!c5810h0.m26010c()) {
            C5852t0.m26052a("GamesApiManager", "Failed to authenticate: ".concat(String.valueOf(c5810h0)));
            m25996h(c11292k, c5796d2.zzc(), c5810h0.m26012e(), true, !c5796d2.zzd());
            return;
        }
        String strM26011d = c5810h0.m26011d();
        if (strM26011d == null) {
            C5852t0.m26055d("GamesApiManager", "Unexpected state: game run token absent");
            m25996h(c11292k, c5796d2.zzc(), null, false, !c5796d2.zzd());
            return;
        }
        C5852t0.m26052a("GamesApiManager", "Successfully authenticated");
        C9177s.m37500e("Must be called on the main thread.");
        C4154w c4154wM20539a = C4155x.m20539a();
        c4154wM20539a.m20535a(2101523);
        c4154wM20539a.m20536b(strM26011d);
        C6165q c6165qM26780d = C6166r.m26780d();
        c6165qM26780d.m26773a(true);
        c6165qM26780d.m26774b(true);
        c6165qM26780d.m26775c(true);
        c4154wM20539a.m20537c(c6165qM26780d.m26776d());
        C5849s0 c5849s0 = new C5849s0(this.f22840f, c4154wM20539a.m20538d());
        this.f22839e.set(c5849s0);
        this.f22835a.set(EnumC5848s.AUTHENTICATED);
        c11292k.m44266e(Boolean.TRUE);
        Iterator it = this.f22837c.iterator();
        while (it.hasNext()) {
            ((C5854u) it.next()).m26060a(c5849s0);
            it.remove();
        }
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m25993e(C11292k c11292k, int i10, Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            C5791c1.m25997a(exception);
            C5852t0.m26056e("GamesApiManager", "Resolution failed", exception);
            m25996h(c11292k, i10, null, false, true);
            return;
        }
        C7986c c7986c = (C7986c) task.getResult();
        if (c7986c.m32633c()) {
            C5852t0.m26052a("GamesApiManager", "Resolution successful");
            m25995g(c11292k, C5796d2.m26001B3(i10, C5824k2.m26034a(c7986c.m32634d())));
        } else {
            C5852t0.m26052a("GamesApiManager", "Resolution attempt was canceled");
            m25996h(c11292k, i10, null, false, true);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m25994f(int i10) {
        EnumC5842q enumC5842q;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 45);
        sb2.append("startAuthenticationIfNecessary() signInType: ");
        sb2.append(i10);
        C5852t0.m26052a("GamesApiManager", sb2.toString());
        C9177s.m37500e("Must be called on the main thread.");
        AtomicReference atomicReference = this.f22835a;
        EnumC5848s enumC5848s = EnumC5848s.UNINITIALIZED;
        EnumC5848s enumC5848s2 = EnumC5848s.AUTHENTICATING;
        int i11 = 0;
        if (!C9880t.m39450a(atomicReference, enumC5848s, enumC5848s2)) {
            if (i10 != 1) {
                if (C9880t.m39450a(atomicReference, EnumC5848s.AUTHENTICATION_FAILED, enumC5848s2)) {
                    i10 = 0;
                } else {
                    boolean zM39450a = C9880t.m39450a(this.f22836b, EnumC5842q.AUTOMATIC, EnumC5842q.AUTOMATIC_PENDING_EXPLICIT);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(zM39450a).length() + 83);
                    sb3.append("Explicit sign-in during existing authentication. Marking pending explicit sign-in: ");
                    sb3.append(zM39450a);
                    C5852t0.m26052a("GamesApiManager", sb3.toString());
                }
            }
            C5852t0.m26052a("GamesApiManager", "Authentication attempt skipped. Already authenticated or authenticating. State: ".concat(String.valueOf(atomicReference.get())));
            return;
        }
        AtomicReference atomicReference2 = this.f22838d;
        C11292k c11292k = (C11292k) atomicReference2.get();
        if (c11292k != null) {
            c11292k.m44265d(new IllegalStateException("New authentication attempt in progress"));
        }
        C11292k c11292k2 = new C11292k();
        atomicReference2.set(c11292k2);
        AtomicReference atomicReference3 = this.f22836b;
        if (i10 == 0) {
            enumC5842q = EnumC5842q.EXPLICIT;
        } else {
            enumC5842q = EnumC5842q.AUTOMATIC;
            i11 = 1;
        }
        atomicReference3.set(enumC5842q);
        m25995g(c11292k2, C5796d2.m26000A3(i11));
    }

    /* JADX INFO: renamed from: g */
    public final void m25995g(final C11292k c11292k, final C5796d2 c5796d2) {
        C5852t0.m26052a("GamesApiManager", "Attempting authentication: ".concat(c5796d2.toString()));
        this.f22842h.mo25999a(c5796d2).mo12259c(C11294l.f41652a, new OnCompleteListener() { // from class: gb.w
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task) {
                this.f22932a.m25992d(c11292k, c5796d2, task);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public final void m25996h(final C11292k c11292k, final int i10, PendingIntent pendingIntent, boolean z10, boolean z11) {
        Activity activityM26768d;
        C9177s.m37500e("Must be called on the main thread.");
        Application application = this.f22840f;
        int iM46532a = C11998d.m46532a(application, "com.google.android.gms");
        Locale locale = Locale.US;
        C5852t0.m26052a("GamesApiManager", String.format(locale, "GmsCore version is %d", Integer.valueOf(iM46532a)));
        if (iM46532a < 220812000) {
            PackageInfo packageInfoM46533b = C11998d.m46533b(application, "com.android.vending");
            if (packageInfoM46533b == null) {
                C5852t0.m26052a("GamesApiManager", "PlayStore is not installed");
            } else {
                int i11 = packageInfoM46533b.versionCode;
                if (i11 < 82470600) {
                    C5852t0.m26052a("GamesApiManager", String.format(locale, "PlayStore version is below resolution threshold: %s", Integer.valueOf(i11)));
                } else {
                    C5852t0.m26052a("GamesApiManager", "Installed PlayStore version can be used for resolution.");
                }
            }
            C5852t0.m26055d("GamesApiManager", "PlayStore is too old or not available and the version of GmsCore would attempt PGA installation on automatic sign-in. Skipping it.");
            c11292k.m44266e(Boolean.FALSE);
            this.f22835a.set(EnumC5848s.AUTHENTICATION_FAILED);
            return;
        }
        if (z10 && pendingIntent != null && (activityM26768d = this.f22841g.m26768d()) != null) {
            C7985b.m32630b(activityM26768d, pendingIntent).mo12259c(C11294l.f41652a, new OnCompleteListener() { // from class: gb.x
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final /* synthetic */ void onComplete(Task task) {
                    this.f22937a.m25993e(c11292k, i10, task);
                }
            });
            C5852t0.m26052a("GamesApiManager", "Resolution triggered");
            return;
        }
        boolean zM39450a = C9880t.m39450a(this.f22836b, EnumC5842q.AUTOMATIC_PENDING_EXPLICIT, EnumC5842q.EXPLICIT);
        if (!z11 && zM39450a) {
            C5852t0.m26052a("GamesApiManager", "Consumed pending explicit sign-in. Attempting explicit sign-in");
            m25995g(c11292k, C5796d2.m26000A3(0));
            return;
        }
        c11292k.m44266e(Boolean.FALSE);
        this.f22835a.set(EnumC5848s.AUTHENTICATION_FAILED);
        Iterator it = this.f22837c.iterator();
        while (it.hasNext()) {
            ((C5854u) it.next()).m26061b(m25987k());
            it.remove();
        }
    }

    @Override // gb.InterfaceC5833n
    public final Task zzc() {
        return m25988l(this.f22835a, (C11292k) this.f22838d.get());
    }

    @Override // gb.InterfaceC5833n
    public final Task zzd() {
        return m25986j(new InterfaceC5859v1() { // from class: gb.v
            @Override // gb.InterfaceC5859v1
            public final /* synthetic */ Object zza() {
                return this.f22931a.m25991c();
            }
        });
    }
}
