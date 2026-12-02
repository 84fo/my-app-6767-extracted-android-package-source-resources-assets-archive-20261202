package p200ik;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import bh.C1250b1;
import com.roblox.client.startup.C3054a;
import com.roblox.client.startup.C3055b;
import com.roblox.universalapp.logging.LoggingProtocol;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.EnumMap;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import mv.C8397f0;
import mv.C8401h0;
import p294mi.C8067b;
import p294mi.C8079n;
import pe.C9987a0;
import pe.C9995e0;
import pe.C9997f0;

/* JADX INFO: renamed from: ik.x */
/* JADX INFO: loaded from: classes2.dex */
public class C6609x implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: h */
    public static final String[] f25422h = {"clientsettingscdn"};

    /* JADX INFO: renamed from: i */
    public static final String[] f25423i = {"apis", "friends", "locale", "users", "auth"};

    /* JADX INFO: renamed from: j */
    public static final C6609x f25424j = new C6609x();

    /* JADX INFO: renamed from: a */
    public final EnumMap<EnumC6586q2, C9995e0<Boolean>> f25425a = new EnumMap<>(EnumC6586q2.class);

    /* JADX INFO: renamed from: b */
    public final C9995e0<Context> f25426b = C9995e0.m40010H();

    /* JADX INFO: renamed from: c */
    public final C9995e0<Boolean> f25427c = C9995e0.m40010H();

    /* JADX INFO: renamed from: d */
    public final ThreadFactory f25428d;

    /* JADX INFO: renamed from: e */
    public final ThreadFactory f25429e;

    /* JADX INFO: renamed from: f */
    public final ThreadPoolExecutor f25430f;

    /* JADX INFO: renamed from: g */
    public final ThreadPoolExecutor f25431g;

    public C6609x() {
        ThreadFactory threadFactoryM40014b = new C9997f0().m40017g(10).m40016f("AppStartupTaskManager-Tasks-%d").m40018h(this).m40014b();
        this.f25428d = threadFactoryM40014b;
        ThreadFactory threadFactoryM40014b2 = new C9997f0().m40017g(5).m40016f("AppStartupTaskManager-DNS-%d").m40018h(this).m40014b();
        this.f25429e = threadFactoryM40014b2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f25430f = new ThreadPoolExecutor(5, 5, 5L, timeUnit, new LinkedBlockingDeque(), threadFactoryM40014b);
        this.f25431g = new ThreadPoolExecutor(0, 2, 5L, timeUnit, new LinkedBlockingDeque(), threadFactoryM40014b2);
        if (f25424j != null) {
            throw new IllegalStateException("Cannot re-instantiate app startup task manager as it is a singleton.");
        }
        for (EnumC6586q2 enumC6586q2 : EnumC6586q2.values()) {
            this.f25425a.put(enumC6586q2, C9995e0.m40010H());
        }
        this.f25430f.allowCoreThreadTimeOut(true);
        this.f25430f.prestartAllCoreThreads();
        m28007D();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m27993a(Runnable runnable, String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        runnable.run();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        LoggingProtocol.m16519l(str + "_begin", Long.valueOf(jElapsedRealtime));
        LoggingProtocol.m16519l(str + "_end", Long.valueOf(jElapsedRealtime2));
    }

    /* JADX INFO: renamed from: m */
    public static C6609x m28003m() {
        return f25424j;
    }

    /* JADX INFO: renamed from: A */
    public void m28004A() {
        m28012k("preload_native_libs", new Runnable() { // from class: ik.s
            @Override // java.lang.Runnable
            public final void run() {
                C3054a.m16099r();
            }
        });
    }

    /* JADX INFO: renamed from: B */
    public void m28005B() {
        this.f25426b.mo39979a(new Runnable() { // from class: ik.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f25354a.m28022v();
            }
        }, this.f25430f);
    }

    /* JADX INFO: renamed from: C */
    public final void m28006C(final Runnable runnable, final Executor executor) {
        m28014n(EnumC6586q2.ROBLOX).mo39979a(new Runnable() { // from class: ik.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f25403a.m28023w(runnable, executor);
            }
        }, executor);
    }

    /* JADX INFO: renamed from: D */
    public final void m28007D() {
        m28006C(new Runnable() { // from class: ik.m
            @Override // java.lang.Runnable
            public final void run() {
                LoggingProtocol.m16513d();
            }
        }, C9987a0.m39951a());
    }

    /* JADX INFO: renamed from: E */
    public void m28008E() {
        this.f25427c.mo39975D(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: F */
    public void m28009F(Context context) {
        this.f25426b.mo39975D(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: G */
    public void m28010G(EnumC6586q2 enumC6586q2, boolean z10) {
        if (this.f25425a.containsKey(enumC6586q2)) {
            m28014n(enumC6586q2).mo39975D(Boolean.valueOf(z10));
            return;
        }
        Log.e("AppStartupTaskManager", "Error setting isLibLoaded: " + enumC6586q2 + " is not a valid lib name");
    }

    /* JADX INFO: renamed from: H */
    public boolean m28011H(EnumC6586q2 enumC6586q2) {
        if (!this.f25425a.containsKey(enumC6586q2)) {
            Log.e("AppStartupTaskManager", "Error waiting for lib loaded: " + enumC6586q2 + " is not a valid lib name");
            return false;
        }
        try {
            return m28014n(enumC6586q2).get().booleanValue();
        } catch (InterruptedException e10) {
            Log.e("AppStartupTaskManager", "InterruptedException waiting for lib: " + enumC6586q2, e10);
            Thread.currentThread().interrupt();
            return false;
        } catch (ExecutionException e11) {
            Log.e("AppStartupTaskManager", "Error waiting for lib " + enumC6586q2 + " loaded: " + e11, e11);
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m28012k(final String str, final Runnable runnable) {
        this.f25430f.execute(new Runnable() { // from class: ik.u
            @Override // java.lang.Runnable
            public final void run() {
                C6609x.m27993a(runnable, str);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public final Context m28013l() {
        try {
            return this.f25426b.get();
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("AppStartupTaskManager", "Error getting application context: " + e10, e10);
            return null;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public C9995e0<Boolean> m28014n(EnumC6586q2 enumC6586q2) {
        C9995e0<Boolean> c9995e0 = this.f25425a.get(enumC6586q2);
        Objects.requireNonNull(c9995e0);
        return c9995e0;
    }

    /* JADX INFO: renamed from: o */
    public void m28015o() {
        m28012k("initialize_socket_factory", new Runnable() { // from class: ik.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f25360a.m28016p();
            }
        });
        this.f25426b.mo39979a(new Runnable() { // from class: ik.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f25368a.m28018r();
            }
        }, this.f25430f);
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m28016p() {
        C3055b.m16120j();
        m28026z();
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m28017q() {
        Context contextM28013l = m28013l();
        if (contextM28013l == null) {
            Log.e("AppStartupTaskManager", "Error initializing OkHttp cache: context is null");
            return;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C3055b.m16117g(contextM28013l).m34195e();
            Log.i("AppStartupTaskManager", "OkHttp Cache initialized in " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
        } catch (IOException e10) {
            Log.e("AppStartupTaskManager", "Error initializing OkHttp cache: " + e10, e10);
        }
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m28018r() {
        m28012k("initialize_okhttp_cache", new Runnable() { // from class: ik.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f25390a.m28017q();
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m28019s(String str) {
        m28025y(str + "." + C1250b1.m6747O());
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m28020t() {
        for (String str : f25422h) {
            C8079n.m32895d().m32897e(str + "." + C1250b1.m6747O());
        }
        for (final String str2 : f25423i) {
            this.f25431g.execute(new Runnable() { // from class: ik.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25351a.m28019s(str2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ void m28021u() {
        Context contextM28013l = m28013l();
        if (contextM28013l != null) {
            C8067b.m32865b().m32866a(contextM28013l, "06a11b9007aec583915468186bc3ce7251250c16a99abf9d626c481e046d3ff9");
        } else {
            Log.e("AppStartupTaskManager", "Error preloading dictionary, app context is null");
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th2) {
        Log.e("AppStartupTaskManager", "Uncaught exception in thread " + thread.getName(), th2);
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m28022v() {
        m28012k("preload_zstd_dictionary", new Runnable() { // from class: ik.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f25407a.m28021u();
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m28023w(Runnable runnable, Executor executor) {
        this.f25427c.mo39979a(runnable, executor);
    }

    /* JADX INFO: renamed from: x */
    public void m28024x() {
        m28012k("prewarm_dns", new Runnable() { // from class: ik.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f25373a.m28020t();
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public final void m28025y(String str) {
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Pre-warmed DNS for ");
            sb2.append(str);
            sb2.append(", address count: ");
            sb2.append(allByName == null ? 0 : allByName.length);
            Log.d("AppStartupTaskManager", sb2.toString());
        } catch (UnknownHostException e10) {
            Log.e("AppStartupTaskManager", "Error pre-warming DNS for " + str, e10);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m28026z() {
        try {
            C8401h0 c8401h0Mo34365j = C3055b.m16118h().mo34289a(new C8397f0.a().m34402t(C3055b.m16119i()).m34397o("HEAD", null).m34384b()).mo34365j();
            try {
                Log.d("AppStartupTaskManager", "Pre-warmed TLS: " + c8401h0Mo34365j.getCode());
                c8401h0Mo34365j.close();
            } catch (Throwable th2) {
                if (c8401h0Mo34365j != null) {
                    try {
                        c8401h0Mo34365j.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (Exception e10) {
            C3055b.m16122l();
            Log.e("AppStartupTaskManager", "Error pre-warming TLS: " + e10, e10);
        }
    }
}
