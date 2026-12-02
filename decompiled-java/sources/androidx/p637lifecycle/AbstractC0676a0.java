package androidx.p637lifecycle;

import p403r.C10561c;
import p432s.C10852b;

/* JADX INFO: renamed from: androidx.lifecycle.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0676a0<T> {

    /* JADX INFO: renamed from: k */
    public static final Object f2934k = new Object();

    /* JADX INFO: renamed from: a */
    public final Object f2935a;

    /* JADX INFO: renamed from: b */
    public C10852b<InterfaceC0688e0<? super T>, AbstractC0676a0<T>.d> f2936b;

    /* JADX INFO: renamed from: c */
    public int f2937c;

    /* JADX INFO: renamed from: d */
    public boolean f2938d;

    /* JADX INFO: renamed from: e */
    public volatile Object f2939e;

    /* JADX INFO: renamed from: f */
    public volatile Object f2940f;

    /* JADX INFO: renamed from: g */
    public int f2941g;

    /* JADX INFO: renamed from: h */
    public boolean f2942h;

    /* JADX INFO: renamed from: i */
    public boolean f2943i;

    /* JADX INFO: renamed from: j */
    public final Runnable f2944j;

    /* JADX INFO: renamed from: androidx.lifecycle.a0$a */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (AbstractC0676a0.this.f2935a) {
                obj = AbstractC0676a0.this.f2940f;
                AbstractC0676a0.this.f2940f = AbstractC0676a0.f2934k;
            }
            AbstractC0676a0.this.mo3601o(obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.a0$b */
    public class b extends AbstractC0676a0<T>.d {
        public b(InterfaceC0688e0<? super T> interfaceC0688e0) {
            super(interfaceC0688e0);
        }

        @Override // androidx.p637lifecycle.AbstractC0676a0.d
        /* JADX INFO: renamed from: d */
        public boolean mo3602d() {
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.a0$c */
    public class c extends AbstractC0676a0<T>.d implements InterfaceC0710p {

        /* JADX INFO: renamed from: e */
        public final InterfaceC0716s f2947e;

        public c(InterfaceC0716s interfaceC0716s, InterfaceC0688e0<? super T> interfaceC0688e0) {
            super(interfaceC0688e0);
            this.f2947e = interfaceC0716s;
        }

        @Override // androidx.p637lifecycle.AbstractC0676a0.d
        /* JADX INFO: renamed from: b */
        public void mo3603b() {
            this.f2947e.mo3649a().mo3681d(this);
        }

        @Override // androidx.p637lifecycle.AbstractC0676a0.d
        /* JADX INFO: renamed from: c */
        public boolean mo3604c(InterfaceC0716s interfaceC0716s) {
            return this.f2947e == interfaceC0716s;
        }

        @Override // androidx.p637lifecycle.AbstractC0676a0.d
        /* JADX INFO: renamed from: d */
        public boolean mo3602d() {
            return this.f2947e.mo3649a().mo3679b().m3688b(AbstractC0702l.b.STARTED);
        }

        @Override // androidx.p637lifecycle.InterfaceC0710p
        /* JADX INFO: renamed from: g */
        public void mo3605g(InterfaceC0716s interfaceC0716s, AbstractC0702l.a aVar) {
            AbstractC0702l.b bVarMo3679b = this.f2947e.mo3649a().mo3679b();
            if (bVarMo3679b == AbstractC0702l.b.DESTROYED) {
                AbstractC0676a0.this.mo3600n(this.f2949a);
                return;
            }
            AbstractC0702l.b bVar = null;
            while (bVar != bVarMo3679b) {
                m3606a(mo3602d());
                bVar = bVarMo3679b;
                bVarMo3679b = this.f2947e.mo3649a().mo3679b();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.a0$d */
    public abstract class d {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0688e0<? super T> f2949a;

        /* JADX INFO: renamed from: b */
        public boolean f2950b;

        /* JADX INFO: renamed from: c */
        public int f2951c = -1;

        public d(InterfaceC0688e0<? super T> interfaceC0688e0) {
            this.f2949a = interfaceC0688e0;
        }

        /* JADX INFO: renamed from: a */
        public void m3606a(boolean z10) {
            if (z10 == this.f2950b) {
                return;
            }
            this.f2950b = z10;
            AbstractC0676a0.this.m3589c(z10 ? 1 : -1);
            if (this.f2950b) {
                AbstractC0676a0.this.m3591e(this);
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo3603b() {
        }

        /* JADX INFO: renamed from: c */
        public boolean mo3604c(InterfaceC0716s interfaceC0716s) {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public abstract boolean mo3602d();
    }

    public AbstractC0676a0(T t8) {
        this.f2935a = new Object();
        this.f2936b = new C10852b<>();
        this.f2937c = 0;
        this.f2940f = f2934k;
        this.f2944j = new a();
        this.f2939e = t8;
        this.f2941g = 0;
    }

    /* JADX INFO: renamed from: b */
    public static void m3588b(String str) {
        if (C10561c.m41816g().mo41818b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    /* JADX INFO: renamed from: c */
    public void m3589c(int i10) {
        int i11 = this.f2937c;
        this.f2937c = i10 + i11;
        if (this.f2938d) {
            return;
        }
        this.f2938d = true;
        while (true) {
            try {
                int i12 = this.f2937c;
                if (i11 == i12) {
                    this.f2938d = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    mo3597k();
                } else if (z11) {
                    mo3598l();
                }
                i11 = i12;
            } catch (Throwable th2) {
                this.f2938d = false;
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3590d(AbstractC0676a0<T>.d dVar) {
        if (dVar.f2950b) {
            if (!dVar.mo3602d()) {
                dVar.m3606a(false);
                return;
            }
            int i10 = dVar.f2951c;
            int i11 = this.f2941g;
            if (i10 >= i11) {
                return;
            }
            dVar.f2951c = i11;
            dVar.f2949a.mo3623a((Object) this.f2939e);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m3591e(AbstractC0676a0<T>.d dVar) {
        if (this.f2942h) {
            this.f2943i = true;
            return;
        }
        this.f2942h = true;
        do {
            this.f2943i = false;
            if (dVar != null) {
                m3590d(dVar);
                dVar = null;
            } else {
                C10852b<InterfaceC0688e0<? super T>, AbstractC0676a0<T>.d>.d dVarM42759c = this.f2936b.m42759c();
                while (dVarM42759c.hasNext()) {
                    m3590d((d) dVarM42759c.next().getValue());
                    if (this.f2943i) {
                        break;
                    }
                }
            }
        } while (this.f2943i);
        this.f2942h = false;
    }

    /* JADX INFO: renamed from: f */
    public T mo3592f() {
        T t8 = (T) this.f2939e;
        if (t8 != f2934k) {
            return t8;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public int m3593g() {
        return this.f2941g;
    }

    /* JADX INFO: renamed from: h */
    public boolean m3594h() {
        return this.f2937c > 0;
    }

    /* JADX INFO: renamed from: i */
    public void m3595i(InterfaceC0716s interfaceC0716s, InterfaceC0688e0<? super T> interfaceC0688e0) {
        m3588b("observe");
        if (interfaceC0716s.mo3649a().mo3679b() == AbstractC0702l.b.DESTROYED) {
            return;
        }
        c cVar = new c(interfaceC0716s, interfaceC0688e0);
        AbstractC0676a0<T>.d dVarMo42755f = this.f2936b.mo42755f(interfaceC0688e0, cVar);
        if (dVarMo42755f != null && !dVarMo42755f.mo3604c(interfaceC0716s)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarMo42755f != null) {
            return;
        }
        interfaceC0716s.mo3649a().mo3678a(cVar);
    }

    /* JADX INFO: renamed from: j */
    public void m3596j(InterfaceC0688e0<? super T> interfaceC0688e0) {
        m3588b("observeForever");
        b bVar = new b(interfaceC0688e0);
        AbstractC0676a0<T>.d dVarMo42755f = this.f2936b.mo42755f(interfaceC0688e0, bVar);
        if (dVarMo42755f instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarMo42755f != null) {
            return;
        }
        bVar.m3606a(true);
    }

    /* JADX INFO: renamed from: k */
    public void mo3597k() {
    }

    /* JADX INFO: renamed from: l */
    public void mo3598l() {
    }

    /* JADX INFO: renamed from: m */
    public void mo3599m(T t8) {
        boolean z10;
        synchronized (this.f2935a) {
            z10 = this.f2940f == f2934k;
            this.f2940f = t8;
        }
        if (z10) {
            C10561c.m41816g().mo41819c(this.f2944j);
        }
    }

    /* JADX INFO: renamed from: n */
    public void mo3600n(InterfaceC0688e0<? super T> interfaceC0688e0) {
        m3588b("removeObserver");
        AbstractC0676a0<T>.d dVarMo42756g = this.f2936b.mo42756g(interfaceC0688e0);
        if (dVarMo42756g == null) {
            return;
        }
        dVarMo42756g.mo3603b();
        dVarMo42756g.m3606a(false);
    }

    /* JADX INFO: renamed from: o */
    public void mo3601o(T t8) {
        m3588b("setValue");
        this.f2941g++;
        this.f2939e = t8;
        m3591e(null);
    }

    public AbstractC0676a0() {
        this.f2935a = new Object();
        this.f2936b = new C10852b<>();
        this.f2937c = 0;
        Object obj = f2934k;
        this.f2940f = obj;
        this.f2944j = new a();
        this.f2939e = obj;
        this.f2941g = -1;
    }
}
