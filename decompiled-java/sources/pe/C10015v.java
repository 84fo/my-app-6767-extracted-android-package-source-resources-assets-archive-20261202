package pe;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import je.C6866n;

/* JADX INFO: renamed from: pe.v */
/* JADX INFO: loaded from: classes2.dex */
public class C10015v<V> implements InterfaceFutureC10017x<V> {

    /* JADX INFO: renamed from: b */
    public static final InterfaceFutureC10017x<?> f37715b = new C10015v(null);

    /* JADX INFO: renamed from: c */
    public static final Logger f37716c = Logger.getLogger(C10015v.class.getName());

    /* JADX INFO: renamed from: a */
    public final V f37717a;

    /* JADX INFO: renamed from: pe.v$a */
    public static final class a<V> extends AbstractC9988b.j<V> {
        public a(Throwable th2) {
            mo39976E(th2);
        }
    }

    public C10015v(V v8) {
        this.f37717a = v8;
    }

    @Override // pe.InterfaceFutureC10017x
    /* JADX INFO: renamed from: a */
    public void mo39979a(Runnable runnable, Executor executor) {
        C6866n.m28867m(runnable, "Runnable was null.");
        C6866n.m28867m(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            Logger logger = f37716c;
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 57 + strValueOf2.length());
            sb2.append("RuntimeException while executing runnable ");
            sb2.append(strValueOf);
            sb2.append(" with executor ");
            sb2.append(strValueOf2);
            logger.log(level, sb2.toString(), (Throwable) e10);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.f37717a;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        String string = super.toString();
        String strValueOf = String.valueOf(this.f37717a);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 27 + strValueOf.length());
        sb2.append(string);
        sb2.append("[status=SUCCESS, result=[");
        sb2.append(strValueOf);
        sb2.append("]]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        C6866n.m28866l(timeUnit);
        return get();
    }
}
