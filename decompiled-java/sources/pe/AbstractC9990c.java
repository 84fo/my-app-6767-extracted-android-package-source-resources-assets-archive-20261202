package pe;

import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import p089e.C3975k0;

/* JADX INFO: renamed from: pe.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9990c extends AbstractExecutorService implements InterfaceExecutorServiceC10019z, AutoCloseable {
    @Override // pe.InterfaceExecutorServiceC10019z, java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C3975k0.m20141a(this);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final <T> RunnableFuture<T> newTaskFor(Runnable runnable, T t8) {
        return RunnableFutureC9999g0.m40033M(runnable, t8);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final <T> RunnableFuture<T> newTaskFor(Callable<T> callable) {
        return RunnableFutureC9999g0.m40034N(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, pe.InterfaceExecutorServiceC10019z
    public InterfaceFutureC10017x<?> submit(Runnable runnable) {
        return (InterfaceFutureC10017x) super.submit(runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, pe.InterfaceExecutorServiceC10019z
    public <T> InterfaceFutureC10017x<T> submit(Runnable runnable, T t8) {
        return (InterfaceFutureC10017x) super.submit(runnable, (Object) t8);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, pe.InterfaceExecutorServiceC10019z
    public <T> InterfaceFutureC10017x<T> submit(Callable<T> callable) {
        return (InterfaceFutureC10017x) super.submit((Callable) callable);
    }
}
