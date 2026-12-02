package com.google.firebase.messaging;

import ag.InterfaceC0177b;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import bg.InterfaceC1235h;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p173hf.C6184b;
import p173hf.C6187e;
import p214j9.C6776a;
import p220jg.InterfaceC6883i;
import p247kf.InterfaceC7162a;
import p329o9.C9177s;
import p457tb.C11292k;
import p457tb.C11296m;
import p457tb.InterfaceC11284g;
import p457tb.InterfaceC11290j;
import p526w9.ThreadFactoryC12519b;
import p560xf.C12839a;
import p560xf.InterfaceC12840b;
import p560xf.InterfaceC12842d;
import p591yf.InterfaceC13253j;
import p615z7.InterfaceC13751i;
import p621zf.InterfaceC13850a;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: n */
    public static C2895v0 f11251n;

    /* JADX INFO: renamed from: p */
    public static ScheduledExecutorService f11253p;

    /* JADX INFO: renamed from: a */
    public final C6187e f11254a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13850a f11255b;

    /* JADX INFO: renamed from: c */
    public final Context f11256c;

    /* JADX INFO: renamed from: d */
    public final C2847b0 f11257d;

    /* JADX INFO: renamed from: e */
    public final C2885q0 f11258e;

    /* JADX INFO: renamed from: f */
    public final C2842a f11259f;

    /* JADX INFO: renamed from: g */
    public final Executor f11260g;

    /* JADX INFO: renamed from: h */
    public final Executor f11261h;

    /* JADX INFO: renamed from: i */
    public final Task<C2845a1> f11262i;

    /* JADX INFO: renamed from: j */
    public final C2862g0 f11263j;

    /* JADX INFO: renamed from: k */
    public boolean f11264k;

    /* JADX INFO: renamed from: l */
    public final Application.ActivityLifecycleCallbacks f11265l;

    /* JADX INFO: renamed from: m */
    public static final long f11250m = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: o */
    public static InterfaceC0177b<InterfaceC13751i> f11252o = new InterfaceC0177b() { // from class: com.google.firebase.messaging.p
        @Override // ag.InterfaceC0177b
        public final Object get() {
            return FirebaseMessaging.m14771d();
        }
    };

    /* JADX INFO: renamed from: com.google.firebase.messaging.FirebaseMessaging$a */
    public class C2842a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC12842d f11266a;

        /* JADX INFO: renamed from: b */
        public boolean f11267b;

        /* JADX INFO: renamed from: c */
        public InterfaceC12840b<C6184b> f11268c;

        /* JADX INFO: renamed from: d */
        public Boolean f11269d;

        public C2842a(InterfaceC12842d interfaceC12842d) {
            this.f11266a = interfaceC12842d;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m14798a(C2842a c2842a, C12839a c12839a) {
            if (c2842a.m14800c()) {
                FirebaseMessaging.this.m14782B();
            }
        }

        /* JADX INFO: renamed from: b */
        public synchronized void m14799b() {
            try {
                if (this.f11267b) {
                    return;
                }
                Boolean boolM14801d = m14801d();
                this.f11269d = boolM14801d;
                if (boolM14801d == null) {
                    InterfaceC12840b<C6184b> interfaceC12840b = new InterfaceC12840b() { // from class: com.google.firebase.messaging.y
                        @Override // p560xf.InterfaceC12840b
                        /* JADX INFO: renamed from: a */
                        public final void mo15044a(C12839a c12839a) {
                            FirebaseMessaging.C2842a.m14798a(this.f11424a, c12839a);
                        }
                    };
                    this.f11268c = interfaceC12840b;
                    this.f11266a.mo38707a(C6184b.class, interfaceC12840b);
                }
                this.f11267b = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* JADX INFO: renamed from: c */
        public synchronized boolean m14800c() {
            Boolean bool;
            try {
                m14799b();
                bool = this.f11269d;
            } catch (Throwable th2) {
                throw th2;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f11254a.m26828t();
        }

        /* JADX INFO: renamed from: d */
        public final Boolean m14801d() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextM26823j = FirebaseMessaging.this.f11254a.m26823j();
            SharedPreferences sharedPreferences = contextM26823j.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextM26823j.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextM26823j.getPackageName(), Barcode.FORMAT_ITF)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
    }

    public FirebaseMessaging(C6187e c6187e, InterfaceC13850a interfaceC13850a, InterfaceC0177b<InterfaceC6883i> interfaceC0177b, InterfaceC0177b<InterfaceC13253j> interfaceC0177b2, InterfaceC1235h interfaceC1235h, InterfaceC0177b<InterfaceC13751i> interfaceC0177b3, InterfaceC12842d interfaceC12842d) {
        this(c6187e, interfaceC13850a, interfaceC0177b, interfaceC0177b2, interfaceC1235h, interfaceC0177b3, interfaceC12842d, new C2862g0(c6187e.m26823j()));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Task m14768a(FirebaseMessaging firebaseMessaging, String str, C2895v0.a aVar, String str2) {
        m14779o(firebaseMessaging.f11256c).m15029f(firebaseMessaging.m14788p(), str, str2, firebaseMessaging.f11263j.m14922a());
        if (aVar == null || !str2.equals(aVar.f11405a)) {
            firebaseMessaging.m14793v(str2);
        }
        return C11296m.m44272f(str2);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m14769b(FirebaseMessaging firebaseMessaging) {
        if (firebaseMessaging.m14794w()) {
            firebaseMessaging.m14782B();
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m14770c(FirebaseMessaging firebaseMessaging, C11292k c11292k) {
        firebaseMessaging.getClass();
        try {
            c11292k.m44264c(firebaseMessaging.m14785k());
        } catch (Exception e10) {
            c11292k.m44263b(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC13751i m14771d() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m14773f(FirebaseMessaging firebaseMessaging, C6776a c6776a) {
        firebaseMessaging.getClass();
        if (c6776a != null) {
            C2859f0.m14916y(c6776a.m28716A3());
            firebaseMessaging.m14791t();
        }
    }

    @NonNull
    @Keep
    public static synchronized FirebaseMessaging getInstance(@NonNull C6187e c6187e) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) c6187e.m26822i(FirebaseMessaging.class);
        C9177s.m37508m(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m14775h(FirebaseMessaging firebaseMessaging, C2845a1 c2845a1) {
        if (firebaseMessaging.m14794w()) {
            c2845a1.m14819n();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public static synchronized FirebaseMessaging m14778n() {
        return getInstance(C6187e.m26815l());
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public static synchronized C2895v0 m14779o(Context context) {
        try {
            if (f11251n == null) {
                f11251n = new C2895v0(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f11251n;
    }

    /* JADX INFO: renamed from: s */
    public static InterfaceC13751i m14780s() {
        return f11252o.get();
    }

    /* JADX INFO: renamed from: A */
    public final synchronized void m14781A() {
        if (!this.f11264k) {
            m14783C(0L);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m14782B() {
        InterfaceC13850a interfaceC13850a = this.f11255b;
        if (interfaceC13850a != null) {
            interfaceC13850a.m52424b();
        } else if (m14784D(m14790r())) {
            m14781A();
        }
    }

    /* JADX INFO: renamed from: C */
    public synchronized void m14783C(long j10) {
        m14786l(new RunnableC2897w0(this, Math.min(Math.max(30L, 2 * j10), f11250m)), j10);
        this.f11264k = true;
    }

    /* JADX INFO: renamed from: D */
    public boolean m14784D(C2895v0.a aVar) {
        return aVar == null || aVar.m15032b(this.f11263j.m14922a());
    }

    /* JADX INFO: renamed from: k */
    public String m14785k() throws IOException {
        InterfaceC13850a interfaceC13850a = this.f11255b;
        if (interfaceC13850a != null) {
            try {
                return (String) C11296m.m44267a(interfaceC13850a.m52425c());
            } catch (InterruptedException | ExecutionException e10) {
                throw new IOException(e10);
            }
        }
        final C2895v0.a aVarM14790r = m14790r();
        if (!m14784D(aVarM14790r)) {
            return aVarM14790r.f11405a;
        }
        final String strM14921c = C2862g0.m14921c(this.f11254a);
        try {
            return (String) C11296m.m44267a(this.f11258e.m15006b(strM14921c, new C2885q0.a() { // from class: com.google.firebase.messaging.w
                @Override // com.google.firebase.messaging.C2885q0.a
                public final Task start() {
                    FirebaseMessaging firebaseMessaging = this.f11408a;
                    return firebaseMessaging.f11257d.m14833f().mo12270n(firebaseMessaging.f11261h, new InterfaceC11290j() { // from class: com.google.firebase.messaging.x
                        @Override // p457tb.InterfaceC11290j
                        public final Task then(Object obj) {
                            return FirebaseMessaging.m14768a(firebaseMessaging, str, aVar, (String) obj);
                        }
                    });
                }
            }));
        } catch (InterruptedException | ExecutionException e11) {
            throw new IOException(e11);
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    /* JADX INFO: renamed from: l */
    public void m14786l(Runnable runnable, long j10) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f11253p == null) {
                    f11253p = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC12519b("TAG"));
                }
                f11253p.schedule(runnable, j10, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public Context m14787m() {
        return this.f11256c;
    }

    /* JADX INFO: renamed from: p */
    public final String m14788p() {
        return "[DEFAULT]".equals(this.f11254a.m26824m()) ? BuildConfig.FLAVOR : this.f11254a.m26826o();
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public Task<String> m14789q() {
        InterfaceC13850a interfaceC13850a = this.f11255b;
        if (interfaceC13850a != null) {
            return interfaceC13850a.m52425c();
        }
        final C11292k c11292k = new C11292k();
        this.f11260g.execute(new Runnable() { // from class: com.google.firebase.messaging.u
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.m14770c(this.f11394a, c11292k);
            }
        });
        return c11292k.m44262a();
    }

    /* JADX INFO: renamed from: r */
    public C2895v0.a m14790r() {
        return m14779o(this.f11256c).m15027d(m14788p(), C2862g0.m14921c(this.f11254a));
    }

    /* JADX INFO: renamed from: t */
    public final void m14791t() {
        this.f11257d.m14832e().mo12262f(this.f11260g, new InterfaceC11284g() { // from class: com.google.firebase.messaging.v
            @Override // p457tb.InterfaceC11284g
            public final void onSuccess(Object obj) {
                FirebaseMessaging.m14773f(this.f11402a, (C6776a) obj);
            }
        });
    }

    /* JADX INFO: renamed from: u */
    public final void m14792u() {
        C2873k0.m14971c(this.f11256c);
        C2877m0.m14988f(this.f11256c, this.f11257d, m14797z());
        if (m14797z()) {
            m14791t();
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m14793v(String str) {
        if ("[DEFAULT]".equals(this.f11254a.m26824m())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.f11254a.m26824m());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new C2876m(this.f11256c).m14981g(intent);
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m14794w() {
        return this.f11259f.m14800c();
    }

    /* JADX INFO: renamed from: x */
    public boolean m14795x() {
        return this.f11263j.m14927g();
    }

    /* JADX INFO: renamed from: y */
    public synchronized void m14796y(boolean z10) {
        this.f11264k = z10;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m14797z() {
        C2873k0.m14971c(this.f11256c);
        if (!C2873k0.m14972d(this.f11256c)) {
            return false;
        }
        if (this.f11254a.m26822i(InterfaceC7162a.class) != null) {
            return true;
        }
        return C2859f0.m14892a() && f11252o != null;
    }

    public FirebaseMessaging(C6187e c6187e, InterfaceC13850a interfaceC13850a, InterfaceC0177b<InterfaceC6883i> interfaceC0177b, InterfaceC0177b<InterfaceC13253j> interfaceC0177b2, InterfaceC1235h interfaceC1235h, InterfaceC0177b<InterfaceC13751i> interfaceC0177b3, InterfaceC12842d interfaceC12842d, C2862g0 c2862g0) {
        this(c6187e, interfaceC13850a, interfaceC0177b3, interfaceC12842d, c2862g0, new C2847b0(c6187e, c2862g0, interfaceC0177b, interfaceC0177b2, interfaceC1235h), C2878n.m14995f(), C2878n.m14992c(), C2878n.m14991b());
    }

    public FirebaseMessaging(C6187e c6187e, InterfaceC13850a interfaceC13850a, InterfaceC0177b<InterfaceC13751i> interfaceC0177b, InterfaceC12842d interfaceC12842d, C2862g0 c2862g0, C2847b0 c2847b0, Executor executor, Executor executor2, Executor executor3) {
        this.f11264k = false;
        f11252o = interfaceC0177b;
        this.f11254a = c6187e;
        this.f11255b = interfaceC13850a;
        this.f11259f = new C2842a(interfaceC12842d);
        Context contextM26823j = c6187e.m26823j();
        this.f11256c = contextM26823j;
        C2880o c2880o = new C2880o();
        this.f11265l = c2880o;
        this.f11263j = c2862g0;
        this.f11257d = c2847b0;
        this.f11258e = new C2885q0(executor);
        this.f11260g = executor2;
        this.f11261h = executor3;
        Context contextM26823j2 = c6187e.m26823j();
        if (contextM26823j2 instanceof Application) {
            ((Application) contextM26823j2).registerActivityLifecycleCallbacks(c2880o);
        } else {
            Log.w("FirebaseMessaging", "Context " + contextM26823j2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (interfaceC13850a != null) {
            interfaceC13850a.m52423a(new InterfaceC13850a.a() { // from class: com.google.firebase.messaging.q
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.r
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.m14769b(this.f11384a);
            }
        });
        Task<C2845a1> taskM14808e = C2845a1.m14808e(this, c2862g0, c2847b0, contextM26823j, C2878n.m14996g());
        this.f11262i = taskM14808e;
        taskM14808e.mo12262f(executor2, new InterfaceC11284g() { // from class: com.google.firebase.messaging.s
            @Override // p457tb.InterfaceC11284g
            public final void onSuccess(Object obj) {
                FirebaseMessaging.m14775h(this.f11386a, (C2845a1) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f11392a.m14792u();
            }
        });
    }
}
