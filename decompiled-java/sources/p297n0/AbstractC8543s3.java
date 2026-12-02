package p297n0;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p404r0.C10577n;
import p549x2.C12778g;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: n0.s3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8543s3<T> implements InterfaceC8443a3<T> {

    /* JADX INFO: renamed from: b */
    public final AtomicReference<Object> f32639b;

    /* JADX INFO: renamed from: a */
    public final Object f32638a = new Object();

    /* JADX INFO: renamed from: c */
    public int f32640c = 0;

    /* JADX INFO: renamed from: d */
    public boolean f32641d = false;

    /* JADX INFO: renamed from: e */
    public final Map<InterfaceC8443a3.a<? super T>, b<T>> f32642e = new HashMap();

    /* JADX INFO: renamed from: f */
    public final CopyOnWriteArraySet<b<T>> f32643f = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: n0.s3$a */
    public static abstract class a {
        /* JADX INFO: renamed from: b */
        public static a m35126b(Throwable th2) {
            return new C8534r(th2);
        }

        /* JADX INFO: renamed from: a */
        public abstract Throwable mo35103a();
    }

    /* JADX INFO: renamed from: n0.s3$b */
    public static final class b<T> implements Runnable {

        /* JADX INFO: renamed from: h */
        public static final Object f32644h = new Object();

        /* JADX INFO: renamed from: a */
        public final Executor f32645a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC8443a3.a<? super T> f32646b;

        /* JADX INFO: renamed from: d */
        public final AtomicReference<Object> f32648d;

        /* JADX INFO: renamed from: c */
        public final AtomicBoolean f32647c = new AtomicBoolean(true);

        /* JADX INFO: renamed from: e */
        public Object f32649e = f32644h;

        /* JADX INFO: renamed from: f */
        public int f32650f = -1;

        /* JADX INFO: renamed from: g */
        public boolean f32651g = false;

        public b(AtomicReference<Object> atomicReference, Executor executor, InterfaceC8443a3.a<? super T> aVar) {
            this.f32648d = atomicReference;
            this.f32645a = executor;
            this.f32646b = aVar;
        }

        /* JADX INFO: renamed from: a */
        public void m35127a() {
            this.f32647c.set(false);
        }

        /* JADX INFO: renamed from: b */
        public void m35128b(int i10) {
            synchronized (this) {
                try {
                    if (this.f32647c.get()) {
                        if (i10 <= this.f32650f) {
                            return;
                        }
                        this.f32650f = i10;
                        if (this.f32651g) {
                            return;
                        }
                        this.f32651g = true;
                        try {
                            this.f32645a.execute(this);
                        } catch (Throwable unused) {
                            synchronized (this) {
                                this.f32651g = false;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                try {
                    if (!this.f32647c.get()) {
                        this.f32651g = false;
                        return;
                    }
                    Object obj = this.f32648d.get();
                    int i10 = this.f32650f;
                    while (true) {
                        if (!Objects.equals(this.f32649e, obj)) {
                            this.f32649e = obj;
                            if (obj instanceof a) {
                                this.f32646b.onError(((a) obj).mo35103a());
                            } else {
                                this.f32646b.mo1613a(obj);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (i10 == this.f32650f || !this.f32647c.get()) {
                                    break;
                                    break;
                                } else {
                                    obj = this.f32648d.get();
                                    i10 = this.f32650f;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    this.f32651g = false;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public AbstractC8543s3(Object obj, boolean z10) {
        if (!z10) {
            this.f32639b = new AtomicReference<>(obj);
        } else {
            C12778g.m48582b(obj instanceof Throwable, "Initial errors must be Throwable");
            this.f32639b = new AtomicReference<>(a.m35126b((Throwable) obj));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m35121a(InterfaceC8443a3.a<? super T> aVar) {
        b<T> bVarRemove = this.f32642e.remove(aVar);
        if (bVarRemove != null) {
            bVarRemove.m35127a();
            this.f32643f.remove(bVarRemove);
        }
    }

    @Override // p297n0.InterfaceC8443a3
    /* JADX INFO: renamed from: b */
    public InterfaceFutureC10017x<T> mo32253b() {
        Object obj = this.f32639b.get();
        return obj instanceof a ? C10577n.m41843n(((a) obj).mo35103a()) : C10577n.m41845p(obj);
    }

    @Override // p297n0.InterfaceC8443a3
    /* JADX INFO: renamed from: c */
    public void mo32254c(Executor executor, InterfaceC8443a3.a<? super T> aVar) {
        b<T> bVar;
        synchronized (this.f32638a) {
            m35121a(aVar);
            bVar = new b<>(this.f32639b, executor, aVar);
            this.f32642e.put(aVar, bVar);
            this.f32643f.add(bVar);
        }
        bVar.m35128b(0);
    }

    @Override // p297n0.InterfaceC8443a3
    /* JADX INFO: renamed from: d */
    public void mo32255d(InterfaceC8443a3.a<? super T> aVar) {
        synchronized (this.f32638a) {
            m35121a(aVar);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m35122f() {
        synchronized (this.f32638a) {
            try {
                Iterator it = new HashSet(this.f32642e.keySet()).iterator();
                while (it.hasNext()) {
                    m35121a((InterfaceC8443a3.a) it.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m35123g(T t8) {
        m35125i(t8);
    }

    /* JADX INFO: renamed from: h */
    public void m35124h(Throwable th2) {
        m35125i(a.m35126b(th2));
    }

    /* JADX INFO: renamed from: i */
    public final void m35125i(Object obj) {
        Iterator<b<T>> it;
        int i10;
        synchronized (this.f32638a) {
            try {
                if (Objects.equals(this.f32639b.getAndSet(obj), obj)) {
                    return;
                }
                int i11 = this.f32640c + 1;
                this.f32640c = i11;
                if (this.f32641d) {
                    return;
                }
                this.f32641d = true;
                Iterator<b<T>> it2 = this.f32643f.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        it2.next().m35128b(i11);
                    } else {
                        synchronized (this.f32638a) {
                            try {
                                if (this.f32640c == i11) {
                                    this.f32641d = false;
                                    return;
                                } else {
                                    it = this.f32643f.iterator();
                                    i10 = this.f32640c;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        it2 = it;
                        i11 = i10;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
