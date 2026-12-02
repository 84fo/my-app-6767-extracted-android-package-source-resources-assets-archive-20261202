package pe;

import com.github.luben.zstd.BuildConfig;
import java.lang.Throwable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import je.C6866n;
import je.InterfaceC6858f;
import p384qe.AbstractC10269a;
import p384qe.C10270b;

/* JADX INFO: renamed from: pe.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC9986a<V, X extends Throwable, F, T> extends AbstractC10006m.a<V> implements Runnable {

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC10017x<? extends V> f37624h;

    /* JADX INFO: renamed from: i */
    public Class<X> f37625i;

    /* JADX INFO: renamed from: j */
    public F f37626j;

    /* JADX INFO: renamed from: pe.a$a */
    public static final class a<V, X extends Throwable> extends AbstractRunnableC9986a<V, X, InterfaceC10002i<? super X, ? extends V>, InterfaceFutureC10017x<? extends V>> {
        public a(InterfaceFutureC10017x<? extends V> interfaceFutureC10017x, Class<X> cls, InterfaceC10002i<? super X, ? extends V> interfaceC10002i) {
            super(interfaceFutureC10017x, cls, interfaceC10002i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // pe.AbstractRunnableC9986a
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public InterfaceFutureC10017x<? extends V> mo39945O(InterfaceC10002i<? super X, ? extends V> interfaceC10002i, X x5) {
            InterfaceFutureC10017x<? extends V> interfaceFutureC10017xApply = interfaceC10002i.apply(x5);
            C6866n.m28868n(interfaceFutureC10017xApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", interfaceC10002i);
            return interfaceFutureC10017xApply;
        }

        @Override // pe.AbstractRunnableC9986a
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public void mo39946P(InterfaceFutureC10017x<? extends V> interfaceFutureC10017x) {
            m39977F(interfaceFutureC10017x);
        }
    }

    /* JADX INFO: renamed from: pe.a$b */
    public static final class b<V, X extends Throwable> extends AbstractRunnableC9986a<V, X, InterfaceC6858f<? super X, ? extends V>, V> {
        public b(InterfaceFutureC10017x<? extends V> interfaceFutureC10017x, Class<X> cls, InterfaceC6858f<? super X, ? extends V> interfaceC6858f) {
            super(interfaceFutureC10017x, cls, interfaceC6858f);
        }

        @Override // pe.AbstractRunnableC9986a
        /* JADX INFO: renamed from: P */
        public void mo39946P(V v8) {
            mo39975D(v8);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // pe.AbstractRunnableC9986a
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public V mo39945O(InterfaceC6858f<? super X, ? extends V> interfaceC6858f, X x5) {
            return interfaceC6858f.apply(x5);
        }
    }

    public AbstractRunnableC9986a(InterfaceFutureC10017x<? extends V> interfaceFutureC10017x, Class<X> cls, F f10) {
        this.f37624h = (InterfaceFutureC10017x) C6866n.m28866l(interfaceFutureC10017x);
        this.f37625i = (Class) C6866n.m28866l(cls);
        this.f37626j = (F) C6866n.m28866l(f10);
    }

    /* JADX INFO: renamed from: M */
    public static <V, X extends Throwable> InterfaceFutureC10017x<V> m39942M(InterfaceFutureC10017x<? extends V> interfaceFutureC10017x, Class<X> cls, InterfaceC6858f<? super X, ? extends V> interfaceC6858f, Executor executor) {
        b bVar = new b(interfaceFutureC10017x, cls, interfaceC6858f);
        interfaceFutureC10017x.mo39979a(bVar, C9987a0.m39953c(executor, bVar));
        return bVar;
    }

    /* JADX INFO: renamed from: N */
    public static <X extends Throwable, V> InterfaceFutureC10017x<V> m39943N(InterfaceFutureC10017x<? extends V> interfaceFutureC10017x, Class<X> cls, InterfaceC10002i<? super X, ? extends V> interfaceC10002i, Executor executor) {
        a aVar = new a(interfaceFutureC10017x, cls, interfaceC10002i);
        interfaceFutureC10017x.mo39979a(aVar, C9987a0.m39953c(executor, aVar));
        return aVar;
    }

    @Override // pe.AbstractC9988b
    /* JADX INFO: renamed from: A */
    public String mo39944A() {
        String string;
        InterfaceFutureC10017x<? extends V> interfaceFutureC10017x = this.f37624h;
        Class<X> cls = this.f37625i;
        F f10 = this.f37626j;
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
        if (cls == null || f10 == null) {
            if (strMo39944A == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strMo39944A.length() != 0 ? strValueOf2.concat(strMo39944A) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(cls);
        String strValueOf4 = String.valueOf(f10);
        StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 29 + strValueOf3.length() + strValueOf4.length());
        sb3.append(string);
        sb3.append("exceptionType=[");
        sb3.append(strValueOf3);
        sb3.append("], fallback=[");
        sb3.append(strValueOf4);
        sb3.append("]");
        return sb3.toString();
    }

    /* JADX INFO: renamed from: O */
    public abstract T mo39945O(F f10, X x5);

    /* JADX INFO: renamed from: P */
    public abstract void mo39946P(T t8);

    @Override // pe.AbstractC9988b
    /* JADX INFO: renamed from: o */
    public final void mo39947o() {
        m39988z(this.f37624h);
        this.f37624h = null;
        this.f37625i = null;
        this.f37626j = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [F, java.lang.Class<X extends java.lang.Throwable>] */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM40067f;
        InterfaceFutureC10017x<? extends V> interfaceFutureC10017x = this.f37624h;
        Class<X> cls = this.f37625i;
        F f10 = this.f37626j;
        if (((f10 == null) || ((interfaceFutureC10017x == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        ?? r10 = (Class<X>) null;
        this.f37624h = null;
        try {
            th = interfaceFutureC10017x instanceof AbstractC10269a ? C10270b.m41142a((AbstractC10269a) interfaceFutureC10017x) : null;
            objM40067f = th == null ? C10012s.m40067f(interfaceFutureC10017x) : null;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                String strValueOf = String.valueOf(interfaceFutureC10017x.getClass());
                String strValueOf2 = String.valueOf(e10.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 35 + strValueOf2.length());
                sb2.append("Future type ");
                sb2.append(strValueOf);
                sb2.append(" threw ");
                sb2.append(strValueOf2);
                sb2.append(" without a cause");
                cause = new NullPointerException(sb2.toString());
            }
            th = cause;
        } catch (Throwable th2) {
            th = th2;
        }
        if (th == null) {
            mo39975D(C9989b0.m39999a(objM40067f));
            return;
        }
        if (!C9993d0.m40009a(th, cls)) {
            m39977F(interfaceFutureC10017x);
            return;
        }
        try {
            Object objMo39945O = mo39945O(f10, th);
            this.f37625i = null;
            this.f37626j = null;
            mo39946P(objMo39945O);
        } catch (Throwable th3) {
            try {
                mo39976E(th3);
            } finally {
                this.f37625i = null;
                this.f37626j = null;
            }
        }
    }
}
