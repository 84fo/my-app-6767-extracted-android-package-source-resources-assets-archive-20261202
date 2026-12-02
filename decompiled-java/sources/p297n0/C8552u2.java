package p297n0;

import android.os.SystemClock;
import androidx.p637lifecycle.C0685d0;
import androidx.p637lifecycle.InterfaceC0688e0;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import p372q0.C10212c;
import p549x2.C12778g;
import p579y1.C13018c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: n0.u2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8552u2<T> implements InterfaceC8443a3<T> {

    /* JADX INFO: renamed from: a */
    public final C0685d0<a<T>> f32684a = new C0685d0<>();

    /* JADX INFO: renamed from: b */
    public final Map<InterfaceC8443a3.a<? super T>, Executor> f32685b = new HashMap();

    /* JADX INFO: renamed from: c */
    public InterfaceC0688e0<a<T>> f32686c;

    /* JADX INFO: renamed from: n0.u2$a */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public final T f32687a;

        /* JADX INFO: renamed from: b */
        public final Throwable f32688b;

        public a(T t8, Throwable th2) {
            this.f32687a = t8;
            this.f32688b = th2;
        }

        /* JADX INFO: renamed from: b */
        public static <T> a<T> m35167b(T t8) {
            return new a<>(t8, null);
        }

        /* JADX INFO: renamed from: a */
        public boolean m35168a() {
            return this.f32688b == null;
        }

        /* JADX INFO: renamed from: c */
        public Throwable m35169c() {
            return this.f32688b;
        }

        /* JADX INFO: renamed from: d */
        public T m35170d() {
            if (m35168a()) {
                return this.f32687a;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[Result: <");
            if (m35168a()) {
                str = "Value: " + this.f32687a;
            } else {
                str = "Error: " + this.f32688b;
            }
            sb2.append(str);
            sb2.append(">]");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m35157a(C8552u2 c8552u2, final a aVar) {
        HashMap map;
        synchronized (c8552u2.f32685b) {
            map = new HashMap(c8552u2.f32685b);
        }
        for (final Map.Entry entry : map.entrySet()) {
            ((Executor) entry.getValue()).execute(new Runnable() { // from class: n0.q2
                @Override // java.lang.Runnable
                public final void run() {
                    C8552u2.m35158f(entry, aVar);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m35158f(Map.Entry entry, a aVar) {
        InterfaceC8443a3.a aVar2 = (InterfaceC8443a3.a) entry.getKey();
        if (aVar.m35168a()) {
            aVar2.mo1613a(aVar.m35170d());
        } else {
            C12778g.m48587g(aVar.m35169c());
            aVar2.onError(aVar.m35169c());
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Object m35159g(final C8552u2 c8552u2, final C13018c.a aVar) {
        c8552u2.getClass();
        C10212c.m40918e().execute(new Runnable() { // from class: n0.o2
            @Override // java.lang.Runnable
            public final void run() {
                C8552u2.m35163k(this.f32548a, aVar);
            }
        });
        return c8552u2 + " [fetch@" + SystemClock.uptimeMillis() + "]";
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m35160h(final C8552u2 c8552u2) {
        if (c8552u2.f32686c == null) {
            c8552u2.f32686c = new InterfaceC0688e0() { // from class: n0.p2
                @Override // androidx.p637lifecycle.InterfaceC0688e0
                /* JADX INFO: renamed from: a */
                public final void mo3623a(Object obj) {
                    C8552u2.m35157a(this.f32595a, (C8552u2.a) obj);
                }
            };
        }
        c8552u2.f32684a.m3596j(c8552u2.f32686c);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m35161i(C8552u2 c8552u2) {
        InterfaceC0688e0<a<T>> interfaceC0688e0 = c8552u2.f32686c;
        if (interfaceC0688e0 != null) {
            c8552u2.f32684a.mo3600n(interfaceC0688e0);
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m35162j(C8552u2 c8552u2, InterfaceC8443a3.a aVar) {
        a<T> aVarMo3592f = c8552u2.f32684a.mo3592f();
        if (aVarMo3592f == null) {
            return;
        }
        if (aVarMo3592f.m35168a()) {
            aVar.mo1613a(aVarMo3592f.m35170d());
        } else {
            C12778g.m48587g(aVarMo3592f.m35169c());
            aVar.onError(aVarMo3592f.m35169c());
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m35163k(C8552u2 c8552u2, C13018c.a aVar) {
        a<T> aVarMo3592f = c8552u2.f32684a.mo3592f();
        if (aVarMo3592f == null) {
            aVar.m49683f(new IllegalStateException("Observable has not yet been initialized with a value."));
        } else if (aVarMo3592f.m35168a()) {
            aVar.m49680c(aVarMo3592f.m35170d());
        } else {
            C12778g.m48587g(aVarMo3592f.m35169c());
            aVar.m49683f(aVarMo3592f.m35169c());
        }
    }

    @Override // p297n0.InterfaceC8443a3
    /* JADX INFO: renamed from: b */
    public InterfaceFutureC10017x<T> mo32253b() {
        return C13018c.m49677a(new C13018c.c() { // from class: n0.s2
            @Override // p579y1.C13018c.c
            /* JADX INFO: renamed from: a */
            public final Object mo18588a(C13018c.a aVar) {
                return C8552u2.m35159g(this.f32637a, aVar);
            }
        });
    }

    @Override // p297n0.InterfaceC8443a3
    /* JADX INFO: renamed from: c */
    public void mo32254c(Executor executor, final InterfaceC8443a3.a<? super T> aVar) {
        synchronized (this.f32685b) {
            try {
                boolean zIsEmpty = this.f32685b.isEmpty();
                this.f32685b.put(aVar, executor);
                if (zIsEmpty) {
                    m35165m();
                } else {
                    executor.execute(new Runnable() { // from class: n0.r2
                        @Override // java.lang.Runnable
                        public final void run() {
                            C8552u2.m35162j(this.f32617a, aVar);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p297n0.InterfaceC8443a3
    /* JADX INFO: renamed from: d */
    public void mo32255d(InterfaceC8443a3.a<? super T> aVar) {
        synchronized (this.f32685b) {
            try {
                this.f32685b.remove(aVar);
                if (this.f32685b.isEmpty()) {
                    m35164l();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m35164l() {
        C10212c.m40918e().execute(new Runnable() { // from class: n0.t2
            @Override // java.lang.Runnable
            public final void run() {
                C8552u2.m35161i(this.f32665a);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public final void m35165m() {
        C10212c.m40918e().execute(new Runnable() { // from class: n0.n2
            @Override // java.lang.Runnable
            public final void run() {
                C8552u2.m35160h(this.f32542a);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public void m35166n(T t8) {
        this.f32684a.mo3599m(a.m35167b(t8));
    }
}
