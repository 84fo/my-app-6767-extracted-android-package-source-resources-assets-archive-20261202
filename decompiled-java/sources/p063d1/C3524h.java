package p063d1;

import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0691f0;
import androidx.p637lifecycle.InterfaceC0714r;
import androidx.p637lifecycle.InterfaceC0716s;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p144g0.C5512g2;
import p144g0.C5555r1;
import p144g0.C5557s;
import p159h0.InterfaceC6073a;
import p433s0.C10858f;
import p549x2.C12778g;

/* JADX INFO: renamed from: d1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C3524h {

    /* JADX INFO: renamed from: f */
    public static final Object f15198f = new Object();

    /* JADX INFO: renamed from: g */
    public static C3524h f15199g;

    /* JADX INFO: renamed from: a */
    public final Object f15200a = new Object();

    /* JADX INFO: renamed from: b */
    public final Map<a, C3519c> f15201b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Map<b, Set<a>> f15202c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final ArrayDeque<InterfaceC0716s> f15203d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e */
    public InterfaceC6073a f15204e;

    /* JADX INFO: renamed from: d1.h$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public static a m18670a(InterfaceC0716s interfaceC0716s, C5557s c5557s) {
            return new C3517a(System.identityHashCode(interfaceC0716s), c5557s);
        }

        /* JADX INFO: renamed from: b */
        public abstract C5557s mo18606b();

        /* JADX INFO: renamed from: c */
        public abstract int mo18607c();
    }

    /* JADX INFO: renamed from: d1.h$b */
    public static class b implements InterfaceC0714r {

        /* JADX INFO: renamed from: a */
        public final C3524h f15205a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0716s f15206b;

        public b(InterfaceC0716s interfaceC0716s, C3524h c3524h) {
            this.f15206b = interfaceC0716s;
            this.f15205a = c3524h;
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC0716s m18671a() {
            return this.f15206b;
        }

        @InterfaceC0691f0(AbstractC0702l.a.ON_DESTROY)
        public void onDestroy(InterfaceC0716s interfaceC0716s) {
            this.f15205a.m18668p(interfaceC0716s);
        }

        @InterfaceC0691f0(AbstractC0702l.a.ON_START)
        public void onStart(InterfaceC0716s interfaceC0716s) {
            this.f15205a.m18662j(interfaceC0716s);
        }

        @InterfaceC0691f0(AbstractC0702l.a.ON_STOP)
        public void onStop(InterfaceC0716s interfaceC0716s) {
            this.f15205a.m18663k(interfaceC0716s);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C3524h m18653c() {
        C3524h c3524h;
        synchronized (f15198f) {
            try {
                if (f15199g == null) {
                    f15199g = new C3524h();
                }
                c3524h = f15199g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3524h;
    }

    /* JADX INFO: renamed from: a */
    public void m18654a(C3519c c3519c, C5512g2 c5512g2, InterfaceC6073a interfaceC6073a) {
        synchronized (this.f15200a) {
            try {
                C12778g.m48581a(!c5512g2.m25202k().isEmpty());
                this.f15204e = interfaceC6073a;
                InterfaceC0716s interfaceC0716sM18614t = c3519c.m18614t();
                b bVarM18657e = m18657e(interfaceC0716sM18614t);
                if (bVarM18657e == null) {
                    return;
                }
                Set<a> set = this.f15202c.get(bVarM18657e);
                InterfaceC6073a interfaceC6073a2 = this.f15204e;
                if (interfaceC6073a2 == null || interfaceC6073a2.mo20255e() != 2) {
                    Iterator<a> it = set.iterator();
                    while (it.hasNext()) {
                        C3519c c3519c2 = (C3519c) C12778g.m48587g(this.f15201b.get(it.next()));
                        if (!c3519c2.equals(c3519c) && !c3519c2.m18615u().isEmpty()) {
                            if (c3519c2.m18617w() || c5512g2.mo25204m()) {
                                throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner. Please unbind first.");
                            }
                            c3519c2.m18620z();
                        }
                    }
                }
                try {
                    c3519c.m18612n(c5512g2);
                    if (interfaceC0716sM18614t.mo3649a().getState().m3688b(AbstractC0702l.b.STARTED)) {
                        m18662j(interfaceC0716sM18614t);
                    }
                } catch (C10858f.a e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public C3519c m18655b(InterfaceC0716s interfaceC0716s, C10858f c10858f) {
        synchronized (this.f15200a) {
            try {
                C12778g.m48582b(this.f15201b.get(a.m18670a(interfaceC0716s, c10858f.m42811J())) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
                C3519c c3519c = new C3519c(interfaceC0716s, c10858f);
                if (c10858f.m42814O().isEmpty()) {
                    c3519c.m18618x();
                }
                if (interfaceC0716s.mo3649a().getState() == AbstractC0702l.b.DESTROYED) {
                    return c3519c;
                }
                m18660h(c3519c);
                return c3519c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public C3519c m18656d(InterfaceC0716s interfaceC0716s, C5557s c5557s) {
        C3519c c3519c;
        synchronized (this.f15200a) {
            c3519c = this.f15201b.get(a.m18670a(interfaceC0716s, c5557s));
        }
        return c3519c;
    }

    /* JADX INFO: renamed from: e */
    public final b m18657e(InterfaceC0716s interfaceC0716s) {
        synchronized (this.f15200a) {
            try {
                for (b bVar : this.f15202c.keySet()) {
                    if (interfaceC0716s.equals(bVar.m18671a())) {
                        return bVar;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public Collection<C3519c> m18658f() {
        Collection<C3519c> collectionUnmodifiableCollection;
        synchronized (this.f15200a) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.f15201b.values());
        }
        return collectionUnmodifiableCollection;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m18659g(InterfaceC0716s interfaceC0716s) {
        synchronized (this.f15200a) {
            try {
                b bVarM18657e = m18657e(interfaceC0716s);
                if (bVarM18657e == null) {
                    return false;
                }
                Iterator<a> it = this.f15202c.get(bVarM18657e).iterator();
                while (it.hasNext()) {
                    if (!((C3519c) C12778g.m48587g(this.f15201b.get(it.next()))).m18615u().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m18660h(C3519c c3519c) {
        synchronized (this.f15200a) {
            try {
                InterfaceC0716s interfaceC0716sM18614t = c3519c.m18614t();
                a aVarM18670a = a.m18670a(interfaceC0716sM18614t, c3519c.m18613s().m42811J());
                b bVarM18657e = m18657e(interfaceC0716sM18614t);
                Set<a> hashSet = bVarM18657e != null ? this.f15202c.get(bVarM18657e) : new HashSet<>();
                hashSet.add(aVarM18670a);
                this.f15201b.put(aVarM18670a, c3519c);
                if (bVarM18657e == null) {
                    b bVar = new b(interfaceC0716sM18614t, this);
                    this.f15202c.put(bVar, hashSet);
                    interfaceC0716sM18614t.mo3649a().mo3678a(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m18661i(Set<a> set) {
        synchronized (this.f15200a) {
            if (set == null) {
                try {
                    set = this.f15201b.keySet();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (a aVar : set) {
                if (this.f15201b.containsKey(aVar)) {
                    m18667o(this.f15201b.get(aVar));
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m18662j(InterfaceC0716s interfaceC0716s) {
        synchronized (this.f15200a) {
            try {
                if (m18659g(interfaceC0716s)) {
                    if (this.f15203d.isEmpty()) {
                        this.f15203d.push(interfaceC0716s);
                    } else {
                        InterfaceC6073a interfaceC6073a = this.f15204e;
                        if (interfaceC6073a == null || interfaceC6073a.mo20255e() != 2) {
                            InterfaceC0716s interfaceC0716sPeek = this.f15203d.peek();
                            if (!interfaceC0716s.equals(interfaceC0716sPeek)) {
                                m18664l(interfaceC0716sPeek);
                                this.f15203d.remove(interfaceC0716s);
                                this.f15203d.push(interfaceC0716s);
                            }
                        }
                    }
                    m18669q(interfaceC0716s);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m18663k(InterfaceC0716s interfaceC0716s) {
        synchronized (this.f15200a) {
            try {
                this.f15203d.remove(interfaceC0716s);
                m18664l(interfaceC0716s);
                if (!this.f15203d.isEmpty()) {
                    m18669q(this.f15203d.peek());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m18664l(InterfaceC0716s interfaceC0716s) {
        synchronized (this.f15200a) {
            try {
                b bVarM18657e = m18657e(interfaceC0716s);
                if (bVarM18657e == null) {
                    return;
                }
                Iterator<a> it = this.f15202c.get(bVarM18657e).iterator();
                while (it.hasNext()) {
                    ((C3519c) C12778g.m48587g(this.f15201b.get(it.next()))).m18618x();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m18665m(C5512g2 c5512g2, Set<a> set) {
        synchronized (this.f15200a) {
            if (set == null) {
                try {
                    set = this.f15201b.keySet();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (a aVar : set) {
                if (this.f15201b.containsKey(aVar)) {
                    C3519c c3519c = this.f15201b.get(aVar);
                    boolean zIsEmpty = c3519c.m18615u().isEmpty();
                    c3519c.m18619y(c5512g2);
                    if (!zIsEmpty && c3519c.m18615u().isEmpty()) {
                        m18663k(c3519c.m18614t());
                    }
                } else {
                    C5555r1.m25300l("LifecycleCameraRepository", "Attempt to unbind use cases from an invalid camera.");
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m18666n(Set<a> set) {
        synchronized (this.f15200a) {
            if (set == null) {
                try {
                    set = this.f15201b.keySet();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Iterator<a> it = set.iterator();
            while (it.hasNext()) {
                C3519c c3519c = this.f15201b.get(it.next());
                if (c3519c != null) {
                    c3519c.m18620z();
                    m18663k(c3519c.m18614t());
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m18667o(C3519c c3519c) {
        synchronized (this.f15200a) {
            try {
                InterfaceC0716s interfaceC0716sM18614t = c3519c.m18614t();
                a aVarM18670a = a.m18670a(interfaceC0716sM18614t, c3519c.m18613s().m42811J());
                this.f15201b.remove(aVarM18670a);
                HashSet hashSet = new HashSet();
                for (b bVar : this.f15202c.keySet()) {
                    if (interfaceC0716sM18614t.equals(bVar.m18671a())) {
                        Set<a> set = this.f15202c.get(bVar);
                        set.remove(aVarM18670a);
                        if (set.isEmpty()) {
                            hashSet.add(bVar.m18671a());
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    m18668p((InterfaceC0716s) it.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public void m18668p(InterfaceC0716s interfaceC0716s) {
        synchronized (this.f15200a) {
            try {
                b bVarM18657e = m18657e(interfaceC0716s);
                if (bVarM18657e == null) {
                    return;
                }
                m18663k(interfaceC0716s);
                Iterator<a> it = this.f15202c.get(bVarM18657e).iterator();
                while (it.hasNext()) {
                    this.f15201b.remove(it.next());
                }
                this.f15202c.remove(bVarM18657e);
                bVarM18657e.m18671a().mo3649a().mo3681d(bVarM18657e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m18669q(InterfaceC0716s interfaceC0716s) {
        synchronized (this.f15200a) {
            try {
                Iterator<a> it = this.f15202c.get(m18657e(interfaceC0716s)).iterator();
                while (it.hasNext()) {
                    C3519c c3519c = this.f15201b.get(it.next());
                    if (!((C3519c) C12778g.m48587g(c3519c)).m18615u().isEmpty()) {
                        c3519c.m18609A();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
