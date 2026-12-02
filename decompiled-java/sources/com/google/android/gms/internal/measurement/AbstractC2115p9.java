package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import je.AbstractC6863k;
import je.C6866n;
import je.C6872t;
import je.InterfaceC6871s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2115p9 {

    /* JADX INFO: renamed from: g */
    public static final Object f8806g = new Object();

    /* JADX INFO: renamed from: h */
    public static volatile AbstractC2023k9 f8807h;

    /* JADX INFO: renamed from: i */
    public static final AtomicInteger f8808i;

    /* JADX INFO: renamed from: a */
    public final C2004j9 f8809a;

    /* JADX INFO: renamed from: b */
    public final String f8810b;

    /* JADX INFO: renamed from: c */
    public Object f8811c;

    /* JADX INFO: renamed from: d */
    public volatile int f8812d = -1;

    /* JADX INFO: renamed from: e */
    public volatile Object f8813e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f8814f;

    static {
        new AtomicReference();
        C6866n.m28867m(new Object() { // from class: com.google.android.gms.internal.measurement.n9
        }, "BuildInfo must be non-null");
        f8808i = new AtomicInteger();
    }

    public /* synthetic */ AbstractC2115p9(C2004j9 c2004j9, String str, Object obj, boolean z10, byte[] bArr) {
        if (c2004j9.f8518a == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f8809a = c2004j9;
        this.f8810b = str;
        this.f8811c = obj;
        this.f8814f = false;
    }

    /* JADX INFO: renamed from: b */
    public static void m11075b(final Context context) {
        if (f8807h != null || context == null) {
            return;
        }
        Object obj = f8806g;
        synchronized (obj) {
            try {
                if (f8807h == null) {
                    synchronized (obj) {
                        try {
                            AbstractC2023k9 abstractC2023k9 = f8807h;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            if (abstractC2023k9 == null || abstractC2023k9.mo10760a() != context) {
                                if (abstractC2023k9 != null) {
                                    C2186t8.m11210f();
                                    C2151r9.m11152d();
                                    C1834a9.m9999e();
                                }
                                f8807h = new C2114p8(context, C6872t.m28897a(new InterfaceC6871s() { // from class: com.google.android.gms.internal.measurement.o9
                                    @Override // je.InterfaceC6871s
                                    public final /* synthetic */ Object get() {
                                        Object obj2 = AbstractC2115p9.f8806g;
                                        return C1853b9.m10064a(context);
                                    }
                                }));
                                f8808i.incrementAndGet();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m11076c() {
        f8808i.incrementAndGet();
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo10541a(Object obj);

    /* JADX WARN: Code duplicated, block: B:16:0x004a A[PHI: r2
      0x004a: PHI (r2v1 je.k) = (r2v0 je.k), (r2v0 je.k), (r2v7 je.k) binds: [B:8:0x0016, B:10:0x001c, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: d */
    public final Object m11077d() {
        String strM11293a;
        InterfaceC2258x8 interfaceC2258x8M11151c;
        String strM10001d;
        Object objMo10000b;
        int i10 = f8808i.get();
        if (this.f8812d < i10) {
            synchronized (this) {
                try {
                    if (this.f8812d < i10) {
                        AbstractC2023k9 abstractC2023k9 = f8807h;
                        AbstractC6863k abstractC6863kM28850a = AbstractC6863k.m28850a();
                        Object objMo10541a = null;
                        if (abstractC2023k9 == null || abstractC2023k9.mo10761b() == null) {
                            strM11293a = null;
                        } else {
                            abstractC6863kM28850a = (AbstractC6863k) ((InterfaceC6871s) C6866n.m28866l(abstractC2023k9.mo10761b())).get();
                            if (abstractC6863kM28850a.mo28822c()) {
                                C2222v8 c2222v8 = (C2222v8) abstractC6863kM28850a.mo28821b();
                                C2004j9 c2004j9 = this.f8809a;
                                strM11293a = c2222v8.m11293a(c2004j9.f8518a, null, c2004j9.f8520c, this.f8810b);
                            } else {
                                strM11293a = null;
                            }
                        }
                        C6866n.m28873s(abstractC2023k9 != null, "Must call PhenotypeFlagInitializer.maybeInit() first");
                        C2004j9 c2004j10 = this.f8809a;
                        Uri uri = c2004j10.f8518a;
                        if (uri != null) {
                            interfaceC2258x8M11151c = C1891d9.m10303a(abstractC2023k9.mo10760a(), uri) ? C2186t8.m11209c(abstractC2023k9.mo10760a().getContentResolver(), uri, new Runnable() { // from class: com.google.android.gms.internal.measurement.m9
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    AbstractC2115p9.m11076c();
                                }
                            }) : null;
                        } else {
                            interfaceC2258x8M11151c = C2151r9.m11151c(abstractC2023k9.mo10760a(), (String) C6866n.m28866l(null), new Runnable() { // from class: com.google.android.gms.internal.measurement.l9
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    AbstractC2115p9.m11076c();
                                }
                            });
                        }
                        Object objMo10541a2 = (interfaceC2258x8M11151c == null || (objMo10000b = interfaceC2258x8M11151c.mo10000b(this.f8810b)) == null) ? null : mo10541a(objMo10000b);
                        if (objMo10541a2 == null) {
                            if (!c2004j10.f8521d && (strM10001d = C1834a9.m9998c(abstractC2023k9.mo10760a()).mo10000b(this.f8810b)) != null) {
                                objMo10541a = mo10541a(strM10001d);
                            }
                            objMo10541a2 = objMo10541a == null ? this.f8811c : objMo10541a;
                        }
                        if (abstractC6863kM28850a.mo28822c()) {
                            objMo10541a2 = strM11293a == null ? this.f8811c : mo10541a(strM11293a);
                        }
                        this.f8813e = objMo10541a2;
                        this.f8812d = i10;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f8813e;
    }
}
