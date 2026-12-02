package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1883d1 {

    /* JADX INFO: renamed from: a */
    public final C2253x3 f8407a;

    /* JADX INFO: renamed from: b */
    public C2272y4 f8408b;

    /* JADX INFO: renamed from: c */
    public final C1862c f8409c;

    /* JADX INFO: renamed from: d */
    public final C2050lh f8410d;

    public C1883d1() {
        C2253x3 c2253x3 = new C2253x3();
        this.f8407a = c2253x3;
        this.f8408b = c2253x3.f8997b.m11442c();
        this.f8409c = new C1862c();
        this.f8410d = new C2050lh();
        c2253x3.f8999d.m10063a("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.c0
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f8389a.m10183g();
            }
        });
        c2253x3.f8999d.m10063a("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.a
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new C1872c9(this.f8254a.f8409c);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m10177a(String str, Callable callable) {
        this.f8407a.f8999d.m10063a(str, callable);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10178b(C1843b c1843b) throws C1884d2 {
        try {
            C1862c c1862c = this.f8409c;
            c1862c.m10083b(c1843b);
            this.f8407a.f8998c.m11444e("runtime.counter", new C1994j(Double.valueOf(0.0d)));
            this.f8410d.m10989b(this.f8408b.m11442c(), c1862c);
            return m10179c() || m10180d();
        } catch (Throwable th2) {
            throw new C1884d2(th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10179c() {
        C1862c c1862c = this.f8409c;
        return !c1862c.m10084c().equals(c1862c.m10082a());
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10180d() {
        return !this.f8409c.m10087f().isEmpty();
    }

    /* JADX INFO: renamed from: e */
    public final C1862c m10181e() {
        return this.f8409c;
    }

    /* JADX INFO: renamed from: f */
    public final void m10182f(C1871c8 c1871c8) throws C1884d2 {
        AbstractC2013k abstractC2013k;
        try {
            C2253x3 c2253x3 = this.f8407a;
            this.f8408b = c2253x3.f8997b.m11442c();
            if (c2253x3.m11424a(this.f8408b, (C1947g8[]) c1871c8.m10117F().toArray(new C1947g8[0])) instanceof C1957h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (C2293z7 c2293z7 : c1871c8.m10118G().m11427F()) {
                List listM11521G = c2293z7.m11521G();
                String strM11520F = c2293z7.m11520F();
                Iterator it = listM11521G.iterator();
                while (it.hasNext()) {
                    InterfaceC2123q interfaceC2123qM11424a = c2253x3.m11424a(this.f8408b, (C1947g8) it.next());
                    if (!(interfaceC2123qM11424a instanceof C2069n)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    C2272y4 c2272y4 = this.f8408b;
                    if (c2272y4.m11443d(strM11520F)) {
                        InterfaceC2123q interfaceC2123qM11447h = c2272y4.m11447h(strM11520F);
                        if (!(interfaceC2123qM11447h instanceof AbstractC2013k)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strM11520F)));
                        }
                        abstractC2013k = (AbstractC2013k) interfaceC2123qM11447h;
                    } else {
                        abstractC2013k = null;
                    }
                    if (abstractC2013k == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strM11520F)));
                    }
                    abstractC2013k.mo10119h(this.f8408b, Collections.singletonList(interfaceC2123qM11424a));
                }
            }
        } catch (Throwable th2) {
            throw new C1884d2(th2);
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC2013k m10183g() {
        return new C1975hh(this.f8410d);
    }
}
