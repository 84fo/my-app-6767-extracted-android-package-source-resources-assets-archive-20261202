package pe;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import je.C6866n;
import je.InterfaceC6858f;

/* JADX INFO: renamed from: pe.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC9992d<I, O, F, T> extends AbstractC10006m.a<O> implements Runnable {

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC10017x<? extends I> f37666h;

    /* JADX INFO: renamed from: i */
    public F f37667i;

    /* JADX INFO: renamed from: pe.d$a */
    public static final class a<I, O> extends AbstractRunnableC9992d<I, O, InterfaceC10002i<? super I, ? extends O>, InterfaceFutureC10017x<? extends O>> {
        public a(InterfaceFutureC10017x<? extends I> interfaceFutureC10017x, InterfaceC10002i<? super I, ? extends O> interfaceC10002i) {
            super(interfaceFutureC10017x, interfaceC10002i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // pe.AbstractRunnableC9992d
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public InterfaceFutureC10017x<? extends O> mo40004O(InterfaceC10002i<? super I, ? extends O> interfaceC10002i, I i10) {
            InterfaceFutureC10017x<? extends O> interfaceFutureC10017xApply = interfaceC10002i.apply(i10);
            C6866n.m28868n(interfaceFutureC10017xApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", interfaceC10002i);
            return interfaceFutureC10017xApply;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // pe.AbstractRunnableC9992d
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public void mo40005P(InterfaceFutureC10017x<? extends O> interfaceFutureC10017x) {
            m39977F(interfaceFutureC10017x);
        }
    }

    /* JADX INFO: renamed from: pe.d$b */
    public static final class b<I, O> extends AbstractRunnableC9992d<I, O, InterfaceC6858f<? super I, ? extends O>, O> {
        public b(InterfaceFutureC10017x<? extends I> interfaceFutureC10017x, InterfaceC6858f<? super I, ? extends O> interfaceC6858f) {
            super(interfaceFutureC10017x, interfaceC6858f);
        }

        @Override // pe.AbstractRunnableC9992d
        /* JADX INFO: renamed from: P */
        public void mo40005P(O o10) {
            mo39975D(o10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // pe.AbstractRunnableC9992d
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public O mo40004O(InterfaceC6858f<? super I, ? extends O> interfaceC6858f, I i10) {
            return interfaceC6858f.apply(i10);
        }
    }

    public AbstractRunnableC9992d(InterfaceFutureC10017x<? extends I> interfaceFutureC10017x, F f10) {
        this.f37666h = (InterfaceFutureC10017x) C6866n.m28866l(interfaceFutureC10017x);
        this.f37667i = (F) C6866n.m28866l(f10);
    }

    /* JADX INFO: renamed from: M */
    public static <I, O> InterfaceFutureC10017x<O> m40002M(InterfaceFutureC10017x<I> interfaceFutureC10017x, InterfaceC6858f<? super I, ? extends O> interfaceC6858f, Executor executor) {
        C6866n.m28866l(interfaceC6858f);
        b bVar = new b(interfaceFutureC10017x, interfaceC6858f);
        interfaceFutureC10017x.mo39979a(bVar, C9987a0.m39953c(executor, bVar));
        return bVar;
    }

    /* JADX INFO: renamed from: N */
    public static <I, O> InterfaceFutureC10017x<O> m40003N(InterfaceFutureC10017x<I> interfaceFutureC10017x, InterfaceC10002i<? super I, ? extends O> interfaceC10002i, Executor executor) {
        C6866n.m28866l(executor);
        a aVar = new a(interfaceFutureC10017x, interfaceC10002i);
        interfaceFutureC10017x.mo39979a(aVar, C9987a0.m39953c(executor, aVar));
        return aVar;
    }

    @Override // pe.AbstractC9988b
    /* JADX INFO: renamed from: A */
    public String mo39944A() {
        String string;
        InterfaceFutureC10017x<? extends I> interfaceFutureC10017x = this.f37666h;
        F f10 = this.f37667i;
        String strMo39944A = super.mo39944A();
        if (interfaceFutureC10017x != null) {
            String strValueOf = String.valueOf(interfaceFutureC10017x);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 16);
            sb2.append("inputFuture=[");
            sb2.append(strValueOf);
            sb2.append("], ");
            string = sb2.toString();
        } else {
            string = BuildConfig.FLAVOR;
        }
        if (f10 == null) {
            if (strMo39944A == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strMo39944A.length() != 0 ? strValueOf2.concat(strMo39944A) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(f10);
        StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 11 + strValueOf3.length());
        sb3.append(string);
        sb3.append("function=[");
        sb3.append(strValueOf3);
        sb3.append("]");
        return sb3.toString();
    }

    /* JADX INFO: renamed from: O */
    public abstract T mo40004O(F f10, I i10);

    /* JADX INFO: renamed from: P */
    public abstract void mo40005P(T t8);

    @Override // pe.AbstractC9988b
    /* JADX INFO: renamed from: o */
    public final void mo39947o() {
        m39988z(this.f37666h);
        this.f37666h = null;
        this.f37667i = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC10017x<? extends I> interfaceFutureC10017x = this.f37666h;
        F f10 = this.f37667i;
        if ((isCancelled() | (interfaceFutureC10017x == null)) || (f10 == null)) {
            return;
        }
        this.f37666h = null;
        if (interfaceFutureC10017x.isCancelled()) {
            m39977F(interfaceFutureC10017x);
            return;
        }
        try {
            try {
                Object objMo40004O = mo40004O(f10, C10012s.m40067f(interfaceFutureC10017x));
                this.f37667i = null;
                mo40005P(objMo40004O);
            } catch (Throwable th2) {
                try {
                    mo39976E(th2);
                } finally {
                    this.f37667i = null;
                }
            }
        } catch (Error e10) {
            mo39976E(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e11) {
            mo39976E(e11);
        } catch (ExecutionException e12) {
            mo39976E(e12.getCause());
        }
    }
}
