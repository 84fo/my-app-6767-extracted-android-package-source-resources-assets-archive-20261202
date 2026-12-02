package pe;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import ke.C7149t0;
import p579y1.C13017b;

/* JADX INFO: renamed from: pe.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10000h<OutputT> extends AbstractC9988b.j<OutputT> {

    /* JADX INFO: renamed from: j */
    public static final b f37694j;

    /* JADX INFO: renamed from: k */
    public static final Logger f37695k = Logger.getLogger(AbstractC10000h.class.getName());

    /* JADX INFO: renamed from: h */
    public volatile Set<Throwable> f37696h = null;

    /* JADX INFO: renamed from: i */
    public volatile int f37697i;

    /* JADX INFO: renamed from: pe.h$b */
    public static abstract class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo40046a(AbstractC10000h<?> abstractC10000h, Set<Throwable> set, Set<Throwable> set2);

        /* JADX INFO: renamed from: b */
        public abstract int mo40047b(AbstractC10000h<?> abstractC10000h);
    }

    /* JADX INFO: renamed from: pe.h$c */
    public static final class c extends b {

        /* JADX INFO: renamed from: a */
        public final AtomicReferenceFieldUpdater<AbstractC10000h<?>, Set<Throwable>> f37698a;

        /* JADX INFO: renamed from: b */
        public final AtomicIntegerFieldUpdater<AbstractC10000h<?>> f37699b;

        public c(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
            super();
            this.f37698a = atomicReferenceFieldUpdater;
            this.f37699b = atomicIntegerFieldUpdater;
        }

        @Override // pe.AbstractC10000h.b
        /* JADX INFO: renamed from: a */
        public void mo40046a(AbstractC10000h<?> abstractC10000h, Set<Throwable> set, Set<Throwable> set2) {
            C13017b.m49676a(this.f37698a, abstractC10000h, set, set2);
        }

        @Override // pe.AbstractC10000h.b
        /* JADX INFO: renamed from: b */
        public int mo40047b(AbstractC10000h<?> abstractC10000h) {
            return this.f37699b.decrementAndGet(abstractC10000h);
        }
    }

    /* JADX INFO: renamed from: pe.h$d */
    public static final class d extends b {
        public d() {
            super();
        }

        @Override // pe.AbstractC10000h.b
        /* JADX INFO: renamed from: a */
        public void mo40046a(AbstractC10000h<?> abstractC10000h, Set<Throwable> set, Set<Throwable> set2) {
            synchronized (abstractC10000h) {
                try {
                    if (abstractC10000h.f37696h == set) {
                        abstractC10000h.f37696h = set2;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // pe.AbstractC10000h.b
        /* JADX INFO: renamed from: b */
        public int mo40047b(AbstractC10000h<?> abstractC10000h) {
            int iM40042J;
            synchronized (abstractC10000h) {
                iM40042J = AbstractC10000h.m40042J(abstractC10000h);
            }
            return iM40042J;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        b dVar;
        Throwable th2 = null;
        Object[] objArr = 0;
        try {
            dVar = new c(AtomicReferenceFieldUpdater.newUpdater(AbstractC10000h.class, Set.class, "h"), AtomicIntegerFieldUpdater.newUpdater(AbstractC10000h.class, "i"));
        } catch (Throwable th3) {
            dVar = new d();
            th2 = th3;
        }
        f37694j = dVar;
        if (th2 != null) {
            f37695k.log(Level.SEVERE, "SafeAtomicHelper is broken!", th2);
        }
    }

    public AbstractC10000h(int i10) {
        this.f37697i = i10;
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ int m40042J(AbstractC10000h abstractC10000h) {
        int i10 = abstractC10000h.f37697i - 1;
        abstractC10000h.f37697i = i10;
        return i10;
    }

    /* JADX INFO: renamed from: K */
    public abstract void mo40023K(Set<Throwable> set);

    /* JADX INFO: renamed from: L */
    public final void m40043L() {
        this.f37696h = null;
    }

    /* JADX INFO: renamed from: M */
    public final int m40044M() {
        return f37694j.mo40047b(this);
    }

    /* JADX INFO: renamed from: N */
    public final Set<Throwable> m40045N() {
        Set<Throwable> set = this.f37696h;
        if (set != null) {
            return set;
        }
        Set<Throwable> setM29872c = C7149t0.m29872c();
        mo40023K(setM29872c);
        f37694j.mo40046a(this, null, setM29872c);
        Set<Throwable> set2 = this.f37696h;
        Objects.requireNonNull(set2);
        return set2;
    }
}
