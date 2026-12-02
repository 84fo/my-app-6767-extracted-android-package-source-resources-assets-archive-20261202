package pe;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;
import je.C6866n;
import ke.AbstractC7144r;
import ke.AbstractC7159y0;

/* JADX INFO: renamed from: pe.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9998g<InputT, OutputT> extends AbstractC10000h<OutputT> {

    /* JADX INFO: renamed from: o */
    public static final Logger f37684o = Logger.getLogger(AbstractC9998g.class.getName());

    /* JADX INFO: renamed from: l */
    public AbstractC7144r<? extends InterfaceFutureC10017x<? extends InputT>> f37685l;

    /* JADX INFO: renamed from: m */
    public final boolean f37686m;

    /* JADX INFO: renamed from: n */
    public final boolean f37687n;

    /* JADX INFO: renamed from: pe.g$a */
    public enum a {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    public AbstractC9998g(AbstractC7144r<? extends InterfaceFutureC10017x<? extends InputT>> abstractC7144r, boolean z10, boolean z11) {
        super(abstractC7144r.size());
        this.f37685l = (AbstractC7144r) C6866n.m28866l(abstractC7144r);
        this.f37686m = z10;
        this.f37687n = z11;
    }

    /* JADX INFO: renamed from: P */
    public static /* synthetic */ void m40020P(AbstractC9998g abstractC9998g, InterfaceFutureC10017x interfaceFutureC10017x, int i10) {
        abstractC9998g.getClass();
        try {
            if (interfaceFutureC10017x.isCancelled()) {
                abstractC9998g.f37685l = null;
                abstractC9998g.cancel(false);
            } else {
                abstractC9998g.m40025S(i10, interfaceFutureC10017x);
            }
        } finally {
            abstractC9998g.m40026T(null);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m40021Q(Set<Throwable> set, Throwable th2) {
        while (th2 != null) {
            if (!set.add(th2)) {
                return false;
            }
            th2 = th2.getCause();
        }
        return true;
    }

    /* JADX INFO: renamed from: X */
    public static void m40022X(Throwable th2) {
        f37684o.log(Level.SEVERE, th2 instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th2);
    }

    @Override // pe.AbstractC9988b
    /* JADX INFO: renamed from: A */
    public final String mo39944A() {
        AbstractC7144r<? extends InterfaceFutureC10017x<? extends InputT>> abstractC7144r = this.f37685l;
        if (abstractC7144r == null) {
            return super.mo39944A();
        }
        String strValueOf = String.valueOf(abstractC7144r);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 8);
        sb2.append("futures=");
        sb2.append(strValueOf);
        return sb2.toString();
    }

    @Override // pe.AbstractC10000h
    /* JADX INFO: renamed from: K */
    public final void mo40023K(Set<Throwable> set) {
        C6866n.m28866l(set);
        if (isCancelled()) {
            return;
        }
        Throwable thMo39980c = mo39980c();
        Objects.requireNonNull(thMo39980c);
        m40021Q(set, thMo39980c);
    }

    /* JADX INFO: renamed from: R */
    public abstract void mo40024R(int i10, InputT inputt);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public final void m40025S(int i10, Future<? extends InputT> future) {
        try {
            mo40024R(i10, C10012s.m40067f(future));
        } catch (ExecutionException e10) {
            m40028V(e10.getCause());
        } catch (Throwable th2) {
            m40028V(th2);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m40026T(AbstractC7144r<? extends Future<? extends InputT>> abstractC7144r) {
        int iM40044M = m40044M();
        C6866n.m28873s(iM40044M >= 0, "Less than 0 remaining futures");
        if (iM40044M == 0) {
            m40030Y(abstractC7144r);
        }
    }

    /* JADX INFO: renamed from: U */
    public abstract void mo40027U();

    /* JADX INFO: renamed from: V */
    public final void m40028V(Throwable th2) {
        C6866n.m28866l(th2);
        if (this.f37686m && !mo39976E(th2) && m40021Q(m40045N(), th2)) {
            m40022X(th2);
        } else if (th2 instanceof Error) {
            m40022X(th2);
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m40029W() {
        Objects.requireNonNull(this.f37685l);
        if (this.f37685l.isEmpty()) {
            mo40027U();
            return;
        }
        if (!this.f37686m) {
            final AbstractC7144r<? extends InterfaceFutureC10017x<? extends InputT>> abstractC7144r = this.f37687n ? this.f37685l : null;
            Runnable runnable = new Runnable() { // from class: pe.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f37671a.m40026T(abstractC7144r);
                }
            };
            AbstractC7159y0<? extends InterfaceFutureC10017x<? extends InputT>> it = this.f37685l.iterator();
            while (it.hasNext()) {
                it.next().mo39979a(runnable, C9987a0.m39951a());
            }
            return;
        }
        AbstractC7159y0<? extends InterfaceFutureC10017x<? extends InputT>> it2 = this.f37685l.iterator();
        final int i10 = 0;
        while (it2.hasNext()) {
            final InterfaceFutureC10017x<? extends InputT> next = it2.next();
            next.mo39979a(new Runnable() { // from class: pe.e
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC9998g.m40020P(this.f37668a, next, i10);
                }
            }, C9987a0.m39951a());
            i10++;
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m40030Y(AbstractC7144r<? extends Future<? extends InputT>> abstractC7144r) {
        if (abstractC7144r != null) {
            AbstractC7159y0<? extends Future<? extends InputT>> it = abstractC7144r.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Future<? extends InputT> next = it.next();
                if (!next.isCancelled()) {
                    m40025S(i10, next);
                }
                i10++;
            }
        }
        m40043L();
        mo40027U();
        mo40031Z(a.ALL_INPUT_FUTURES_PROCESSED);
    }

    /* JADX INFO: renamed from: Z */
    public void mo40031Z(a aVar) {
        C6866n.m28866l(aVar);
        this.f37685l = null;
    }

    @Override // pe.AbstractC9988b
    /* JADX INFO: renamed from: o */
    public final void mo39947o() {
        super.mo39947o();
        AbstractC7144r<? extends InterfaceFutureC10017x<? extends InputT>> abstractC7144r = this.f37685l;
        mo40031Z(a.OUTPUT_FUTURE_DONE);
        if (isCancelled() && (abstractC7144r != null)) {
            boolean zM39978G = m39978G();
            AbstractC7159y0<? extends InterfaceFutureC10017x<? extends InputT>> it = abstractC7144r.iterator();
            while (it.hasNext()) {
                it.next().cancel(zM39978G);
            }
        }
    }
}
