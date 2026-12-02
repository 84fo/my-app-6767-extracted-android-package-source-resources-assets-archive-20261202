package sb;

import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p244kb.C7090b;
import p244kb.C7096h;
import p244kb.C7097i;
import p329o9.C9177s;
import p501v9.C12002h;
import p501v9.C12009o;
import p501v9.C12011q;
import p501v9.InterfaceC11999e;

/* JADX INFO: renamed from: sb.a */
/* JADX INFO: loaded from: classes.dex */
public class C10908a {

    /* JADX INFO: renamed from: r */
    public static final long f40401r = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: s */
    public static volatile ScheduledExecutorService f40402s = null;

    /* JADX INFO: renamed from: t */
    public static final Object f40403t = new Object();

    /* JADX INFO: renamed from: u */
    public static volatile InterfaceC10912e f40404u = new C10910c();

    /* JADX INFO: renamed from: a */
    public final Object f40405a;

    /* JADX INFO: renamed from: b */
    public final PowerManager.WakeLock f40406b;

    /* JADX INFO: renamed from: c */
    public int f40407c;

    /* JADX INFO: renamed from: d */
    public Future<?> f40408d;

    /* JADX INFO: renamed from: e */
    public long f40409e;

    /* JADX INFO: renamed from: f */
    public final Set<C10913f> f40410f;

    /* JADX INFO: renamed from: g */
    public boolean f40411g;

    /* JADX INFO: renamed from: h */
    public int f40412h;

    /* JADX INFO: renamed from: i */
    public C7090b f40413i;

    /* JADX INFO: renamed from: j */
    public InterfaceC11999e f40414j;

    /* JADX INFO: renamed from: k */
    public WorkSource f40415k;

    /* JADX INFO: renamed from: l */
    public final String f40416l;

    /* JADX INFO: renamed from: m */
    public final String f40417m;

    /* JADX INFO: renamed from: n */
    public final Context f40418n;

    /* JADX INFO: renamed from: o */
    public final Map<String, C10911d> f40419o;

    /* JADX INFO: renamed from: p */
    public AtomicInteger f40420p;

    /* JADX INFO: renamed from: q */
    public final ScheduledExecutorService f40421q;

    public C10908a(@NonNull Context context, int i10, @NonNull String str) {
        String packageName = context.getPackageName();
        this.f40405a = new Object();
        this.f40407c = 0;
        this.f40410f = new HashSet();
        this.f40411g = true;
        this.f40414j = C12002h.m46540d();
        this.f40419o = new HashMap();
        this.f40420p = new AtomicInteger(0);
        C9177s.m37508m(context, "WakeLock: context must not be null");
        C9177s.m37502g(str, "WakeLock: wakeLockName must not be empty");
        this.f40418n = context.getApplicationContext();
        this.f40417m = str;
        this.f40413i = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f40416l = str;
        } else {
            String strValueOf = String.valueOf(str);
            this.f40416l = strValueOf.length() != 0 ? "*gcore*:".concat(strValueOf) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new C7097i(sb2.toString());
        }
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(i10, str);
        this.f40406b = wakeLockNewWakeLock;
        if (C12011q.m46572c(context)) {
            WorkSource workSourceM46571b = C12011q.m46571b(context, C12009o.m46567a(packageName) ? context.getPackageName() : packageName);
            this.f40415k = workSourceM46571b;
            if (workSourceM46571b != null) {
                m43069i(wakeLockNewWakeLock, workSourceM46571b);
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f40402s;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f40403t) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f40402s;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        C7096h.m29604a();
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f40402s = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f40421q = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m43068e(@NonNull C10908a c10908a) {
        synchronized (c10908a.f40405a) {
            try {
                if (c10908a.m43071b()) {
                    Log.e("WakeLock", String.valueOf(c10908a.f40416l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                    c10908a.m43075g();
                    if (c10908a.m43071b()) {
                        c10908a.f40407c = 1;
                        c10908a.m43076h(0);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m43069i(PowerManager.WakeLock wakeLock, WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e10) {
            Log.wtf("WakeLock", e10.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43070a(long j10) {
        this.f40420p.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f40401r), 1L);
        if (j10 > 0) {
            jMax = Math.min(j10, jMax);
        }
        synchronized (this.f40405a) {
            try {
                if (!m43071b()) {
                    this.f40413i = C7090b.m29603a(false, null);
                    this.f40406b.acquire();
                    this.f40414j.mo46535b();
                }
                this.f40407c++;
                this.f40412h++;
                m43074f(null);
                C10911d c10911d = this.f40419o.get(null);
                if (c10911d == null) {
                    c10911d = new C10911d(null);
                    this.f40419o.put(null, c10911d);
                }
                c10911d.f40423a++;
                long jMo46535b = this.f40414j.mo46535b();
                long j11 = Long.MAX_VALUE - jMo46535b > jMax ? jMo46535b + jMax : Long.MAX_VALUE;
                if (j11 > this.f40409e) {
                    this.f40409e = j11;
                    Future<?> future = this.f40408d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f40408d = this.f40421q.schedule(new Runnable() { // from class: sb.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            C10908a.m43068e(this.f40422a);
                        }
                    }, jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m43071b() {
        boolean z10;
        synchronized (this.f40405a) {
            z10 = this.f40407c > 0;
        }
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public void m43072c() {
        if (this.f40420p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f40416l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f40405a) {
            try {
                m43074f(null);
                if (this.f40419o.containsKey(null)) {
                    C10911d c10911d = this.f40419o.get(null);
                    if (c10911d != null) {
                        int i10 = c10911d.f40423a - 1;
                        c10911d.f40423a = i10;
                        if (i10 == 0) {
                            this.f40419o.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f40416l).concat(" counter does not exist"));
                }
                m43076h(0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m43073d(boolean z10) {
        synchronized (this.f40405a) {
            this.f40411g = z10;
        }
    }

    /* JADX INFO: renamed from: f */
    public final String m43074f(String str) {
        if (this.f40411g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m43075g() {
        if (this.f40410f.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f40410f);
        this.f40410f.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public final void m43076h(int i10) {
        synchronized (this.f40405a) {
            try {
                if (m43071b()) {
                    if (this.f40411g) {
                        int i11 = this.f40407c - 1;
                        this.f40407c = i11;
                        if (i11 > 0) {
                            return;
                        }
                    } else {
                        this.f40407c = 0;
                    }
                    m43075g();
                    Iterator<C10911d> it = this.f40419o.values().iterator();
                    while (it.hasNext()) {
                        it.next().f40423a = 0;
                    }
                    this.f40419o.clear();
                    Future<?> future = this.f40408d;
                    if (future != null) {
                        future.cancel(false);
                        this.f40408d = null;
                        this.f40409e = 0L;
                    }
                    this.f40412h = 0;
                    if (this.f40406b.isHeld()) {
                        try {
                            try {
                                this.f40406b.release();
                                if (this.f40413i != null) {
                                    this.f40413i = null;
                                }
                            } catch (RuntimeException e10) {
                                if (!e10.getClass().equals(RuntimeException.class)) {
                                    throw e10;
                                }
                                Log.e("WakeLock", String.valueOf(this.f40416l).concat(" failed to release!"), e10);
                                if (this.f40413i != null) {
                                    this.f40413i = null;
                                }
                            }
                        } catch (Throwable th2) {
                            if (this.f40413i != null) {
                                this.f40413i = null;
                            }
                            throw th2;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f40416l).concat(" should be held!"));
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
