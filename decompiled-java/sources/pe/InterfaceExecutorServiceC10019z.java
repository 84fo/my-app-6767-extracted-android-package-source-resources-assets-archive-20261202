package pe;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import p089e.C3975k0;

/* JADX INFO: renamed from: pe.z */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceExecutorServiceC10019z extends ExecutorService, AutoCloseable {
    @Override // java.lang.AutoCloseable
    /* synthetic */ default void close() {
        C3975k0.m20141a(this);
    }

    @Override // java.util.concurrent.ExecutorService, pe.InterfaceExecutorServiceC10019z
    InterfaceFutureC10017x<?> submit(Runnable runnable);

    @Override // java.util.concurrent.ExecutorService, pe.InterfaceExecutorServiceC10019z
    <T> InterfaceFutureC10017x<T> submit(Runnable runnable, T t8);

    @Override // java.util.concurrent.ExecutorService, pe.InterfaceExecutorServiceC10019z
    <T> InterfaceFutureC10017x<T> submit(Callable<T> callable);
}
