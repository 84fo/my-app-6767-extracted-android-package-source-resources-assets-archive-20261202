package com.google.android.gms.internal.measurement;

import android.app.Application;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p329o9.C9177s;
import p331ob.C9262d7;
import p331ob.C9300fb;
import p331ob.InterfaceC9213a9;
import p331ob.InterfaceC9628z8;
import p501v9.C12002h;
import p501v9.InterfaceC11999e;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2289z3 {

    /* JADX INFO: renamed from: j */
    public static volatile C2289z3 f9042j;

    /* JADX INFO: renamed from: a */
    public final String f9043a = "FA";

    /* JADX INFO: renamed from: b */
    public final InterfaceC11999e f9044b = C12002h.m46540d();

    /* JADX INFO: renamed from: c */
    public final ExecutorService f9045c;

    /* JADX INFO: renamed from: d */
    public final AppMeasurementSdk f9046d;

    /* JADX INFO: renamed from: e */
    public final List f9047e;

    /* JADX INFO: renamed from: f */
    public int f9048f;

    /* JADX INFO: renamed from: g */
    public boolean f9049g;

    /* JADX INFO: renamed from: h */
    public final String f9050h;

    /* JADX INFO: renamed from: i */
    public volatile InterfaceC2197u1 f9051i;

    public C2289z3(Context context, Bundle bundle) {
        C2107p1.m11062a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1923f3(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f9045c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f9046d = new AppMeasurementSdk(this);
        this.f9047e = new ArrayList();
        try {
            if (C9300fb.m37742a(context, "google_app_id", C9262d7.m37701a(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, C2289z3.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.f9050h = null;
                    this.f9049g = true;
                    Log.w(this.f9043a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        this.f9050h = "fa";
        m11479i(new C2162s2(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f9043a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new C2271y3(this));
        }
    }

    /* JADX INFO: renamed from: r */
    public static C2289z3 m11458r(Context context, Bundle bundle) {
        C9177s.m37507l(context);
        if (f9042j == null) {
            synchronized (C2289z3.class) {
                try {
                    if (f9042j == null) {
                        f9042j = new C2289z3(context, bundle);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f9042j;
    }

    /* JADX INFO: renamed from: A */
    public final void m11459A(Bundle bundle) {
        m11479i(new C2054m2(this, bundle));
    }

    /* JADX INFO: renamed from: B */
    public final void m11460B(String str, String str2, Bundle bundle) {
        m11479i(new C2072n2(this, str, str2, bundle));
    }

    /* JADX INFO: renamed from: C */
    public final List m11461C(String str, String str2) {
        BinderC2143r1 binderC2143r1 = new BinderC2143r1();
        m11479i(new C2090o2(this, str, str2, binderC2143r1));
        List list = (List) BinderC2143r1.m11128v2(binderC2143r1.m11132u2(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    /* JADX INFO: renamed from: D */
    public final void m11462D(C1997j2 c1997j2, String str, String str2) {
        m11479i(new C2108p2(this, c1997j2, str, str2));
    }

    /* JADX INFO: renamed from: E */
    public final void m11463E(Boolean bool) {
        m11479i(new C2126q2(this, bool));
    }

    /* JADX INFO: renamed from: F */
    public final void m11464F(Bundle bundle) {
        m11479i(new C2144r2(this, bundle));
    }

    /* JADX INFO: renamed from: G */
    public final void m11465G(String str) {
        m11479i(new C2180t2(this, str));
    }

    /* JADX INFO: renamed from: H */
    public final void m11466H(String str) {
        m11479i(new C2198u2(this, str));
    }

    /* JADX INFO: renamed from: I */
    public final void m11467I(Runnable runnable) {
        m11479i(new C2234w2(this, runnable));
    }

    /* JADX INFO: renamed from: J */
    public final String m11468J() {
        BinderC2143r1 binderC2143r1 = new BinderC2143r1();
        m11479i(new C2252x2(this, binderC2143r1));
        return binderC2143r1.m11130s2(500L);
    }

    /* JADX INFO: renamed from: K */
    public final String m11469K() {
        BinderC2143r1 binderC2143r1 = new BinderC2143r1();
        m11479i(new C2270y2(this, binderC2143r1));
        return binderC2143r1.m11130s2(50L);
    }

    /* JADX INFO: renamed from: L */
    public final long m11470L() {
        BinderC2143r1 binderC2143r1 = new BinderC2143r1();
        m11479i(new C2288z2(this, binderC2143r1));
        Long lM11131t2 = binderC2143r1.m11131t2(500L);
        if (lM11131t2 != null) {
            return lM11131t2.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.f9044b.mo46534a()).nextLong();
        int i10 = this.f9048f + 1;
        this.f9048f = i10;
        return jNextLong + ((long) i10);
    }

    /* JADX INFO: renamed from: a */
    public final String m11471a() {
        BinderC2143r1 binderC2143r1 = new BinderC2143r1();
        m11479i(new C1828a3(this, binderC2143r1));
        return binderC2143r1.m11130s2(500L);
    }

    /* JADX INFO: renamed from: b */
    public final String m11472b() {
        BinderC2143r1 binderC2143r1 = new BinderC2143r1();
        m11479i(new C1866c3(this, binderC2143r1));
        return binderC2143r1.m11130s2(500L);
    }

    /* JADX INFO: renamed from: c */
    public final Map m11473c(String str, String str2, boolean z10) {
        BinderC2143r1 binderC2143r1 = new BinderC2143r1();
        m11479i(new C1885d3(this, str, str2, z10, binderC2143r1));
        Bundle bundleM11132u2 = binderC2143r1.m11132u2(5000L);
        if (bundleM11132u2 == null || bundleM11132u2.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleM11132u2.size());
        for (String str3 : bundleM11132u2.keySet()) {
            Object obj = bundleM11132u2.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: d */
    public final void m11474d(int i10, String str, Object obj, Object obj2, Object obj3) {
        m11479i(new C1904e3(this, false, 5, str, obj, null, null));
    }

    /* JADX INFO: renamed from: e */
    public final Bundle m11475e(Bundle bundle, boolean z10) {
        BinderC2143r1 binderC2143r1 = new BinderC2143r1();
        m11479i(new C1942g3(this, bundle, binderC2143r1));
        if (z10) {
            return binderC2143r1.m11132u2(5000L);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final int m11476f(String str) {
        BinderC2143r1 binderC2143r1 = new BinderC2143r1();
        m11479i(new C1961h3(this, str, binderC2143r1));
        Integer num = (Integer) BinderC2143r1.m11128v2(binderC2143r1.m11132u2(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: g */
    public final String m11477g() {
        return this.f9050h;
    }

    /* JADX INFO: renamed from: h */
    public final void m11478h(boolean z10) {
        m11479i(new C1980i3(this, z10));
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String m11481k() {
        return this.f9043a;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean m11482l() {
        return this.f9049g;
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ InterfaceC2197u1 m11483m() {
        return this.f9051i;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m11484n(InterfaceC2197u1 interfaceC2197u1) {
        this.f9051i = interfaceC2197u1;
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void m11479i(AbstractRunnableC2073n3 abstractRunnableC2073n3) {
        this.f9045c.execute(abstractRunnableC2073n3);
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void m11480j(Exception exc, boolean z10, boolean z11) {
        C2289z3 c2289z3;
        Exception exc2;
        this.f9049g |= z10;
        if (z10) {
            Log.w(this.f9043a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z11) {
            c2289z3 = this;
            exc2 = exc;
            c2289z3.m11474d(5, "Error with data collection. Data lost.", exc2, null, null);
        } else {
            c2289z3 = this;
            exc2 = exc;
        }
        Log.w(c2289z3.f9043a, "Error with data collection. Data lost.", exc2);
    }

    /* JADX INFO: renamed from: q */
    public final void m11487q(String str, String str2, Bundle bundle, boolean z10, boolean z11, Long l10) {
        m11479i(new C2055m3(this, l10, str, str2, bundle, z10, z11));
    }

    /* JADX INFO: renamed from: s */
    public final AppMeasurementSdk m11488s() {
        return this.f9046d;
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC2197u1 m11489t(Context context, boolean z10) {
        try {
            return AbstractBinderC2179t1.asInterface(DynamiteModule.m9787e(context, z10 ? DynamiteModule.f8033e : DynamiteModule.f8031c, ModuleDescriptor.MODULE_ID).m9796d("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.C1809a e10) {
            m11480j(e10, true, false);
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m11490u(InterfaceC9628z8 interfaceC9628z8) {
        BinderC2091o3 binderC2091o3 = new BinderC2091o3(interfaceC9628z8);
        if (this.f9051i != null) {
            try {
                this.f9051i.setEventInterceptor(binderC2091o3);
                return;
            } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                Log.w(this.f9043a, "Failed to set event interceptor on calling thread. Trying again on the dynamite thread.");
            }
        }
        m11479i(new C1998j3(this, binderC2091o3));
    }

    /* JADX INFO: renamed from: v */
    public final void m11491v(InterfaceC9213a9 interfaceC9213a9) {
        C9177s.m37507l(interfaceC9213a9);
        List list = this.f9047e;
        synchronized (list) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                try {
                    if (interfaceC9213a9.equals(((Pair) list.get(i10)).first)) {
                        Log.w(this.f9043a, "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            BinderC2109p3 binderC2109p3 = new BinderC2109p3(interfaceC9213a9);
            list.add(new Pair(interfaceC9213a9, binderC2109p3));
            if (this.f9051i != null) {
                try {
                    this.f9051i.registerOnMeasurementEventListener(binderC2109p3);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.f9043a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            m11479i(new C2017k3(this, binderC2109p3));
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m11492w(InterfaceC9213a9 interfaceC9213a9) {
        Pair pair;
        C9177s.m37507l(interfaceC9213a9);
        List list = this.f9047e;
        synchronized (list) {
            int i10 = 0;
            while (true) {
                try {
                    if (i10 >= list.size()) {
                        pair = null;
                        break;
                    } else {
                        if (interfaceC9213a9.equals(((Pair) list.get(i10)).first)) {
                            pair = (Pair) list.get(i10);
                            break;
                        }
                        i10++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (pair == null) {
                Log.w(this.f9043a, "OnEventListener had not been registered.");
                return;
            }
            list.remove(pair);
            BinderC2109p3 binderC2109p3 = (BinderC2109p3) pair.second;
            if (this.f9051i != null) {
                try {
                    this.f9051i.unregisterOnMeasurementEventListener(binderC2109p3);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.f9043a, "Failed to unregister event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            m11479i(new C2036l3(this, binderC2109p3));
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m11493x(String str, String str2, Bundle bundle) {
        m11487q(str, str2, bundle, true, true, null);
    }

    /* JADX INFO: renamed from: y */
    public final void m11494y(String str, String str2, Bundle bundle, long j10) {
        m11487q(str, str2, bundle, true, false, Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: z */
    public final void m11495z(String str, String str2, Object obj, boolean z10) {
        m11479i(new C2035l2(this, str, str2, obj, z10));
    }
}
