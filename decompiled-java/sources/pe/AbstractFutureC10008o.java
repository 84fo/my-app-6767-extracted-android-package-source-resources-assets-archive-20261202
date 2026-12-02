package pe;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import ke.AbstractC7138o;

/* JADX INFO: renamed from: pe.o */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractFutureC10008o<V> extends AbstractC7138o implements Future<V> {
    /* JADX INFO: renamed from: c */
    public abstract Future<? extends V> mo40060c();

    public boolean cancel(boolean z10) {
        return mo40060c().cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return mo40060c().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return mo40060c().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return mo40060c().isDone();
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        return mo40060c().get(j10, timeUnit);
    }
}
