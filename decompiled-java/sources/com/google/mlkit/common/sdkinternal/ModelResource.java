package com.google.mlkit.common.sdkinternal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_common.zzrr;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p329o9.C9177s;
import p457tb.AbstractC11272a;
import p457tb.C11274b;
import p457tb.C11292k;
import p457tb.C11296m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ModelResource {

    @NonNull
    protected final TaskQueue taskQueue;
    private final AtomicInteger zza;
    private final AtomicBoolean zzb;

    public ModelResource() {
        this.zza = new AtomicInteger(0);
        this.zzb = new AtomicBoolean(false);
        this.taskQueue = new TaskQueue();
    }

    @NonNull
    public <T> Task<T> callAfterLoad(@NonNull final Executor executor, @NonNull final Callable<T> callable, @NonNull final AbstractC11272a abstractC11272a) {
        C9177s.m37511p(this.zza.get() > 0);
        if (abstractC11272a.mo44244a()) {
            return C11296m.m44270d();
        }
        final C11274b c11274b = new C11274b();
        final C11292k c11292k = new C11292k(c11274b.m44250b());
        this.taskQueue.submit(new Executor() { // from class: com.google.mlkit.common.sdkinternal.zzm
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e10) {
                    if (abstractC11272a.mo44244a()) {
                        c11274b.m44249a();
                    } else {
                        c11292k.m44263b(e10);
                    }
                    throw e10;
                }
            }
        }, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzn
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(abstractC11272a, c11274b, callable, c11292k);
            }
        });
        return c11292k.m44262a();
    }

    public boolean isLoaded() {
        return this.zzb.get();
    }

    public abstract void load();

    public void pin() {
        this.zza.incrementAndGet();
    }

    public abstract void release();

    public void unpin(@NonNull Executor executor) {
        unpinWithTask(executor);
    }

    @NonNull
    public Task<Void> unpinWithTask(@NonNull Executor executor) {
        C9177s.m37511p(this.zza.get() > 0);
        final C11292k c11292k = new C11292k();
        this.taskQueue.submit(executor, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzl
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(c11292k);
            }
        });
        return c11292k.m44262a();
    }

    public final /* synthetic */ void zza(AbstractC11272a abstractC11272a, C11274b c11274b, Callable callable, C11292k c11292k) {
        try {
            if (abstractC11272a.mo44244a()) {
                c11274b.m44249a();
                return;
            }
            try {
                if (!this.zzb.get()) {
                    load();
                    this.zzb.set(true);
                }
                if (abstractC11272a.mo44244a()) {
                    c11274b.m44249a();
                    return;
                }
                Object objCall = callable.call();
                if (abstractC11272a.mo44244a()) {
                    c11274b.m44249a();
                } else {
                    c11292k.m44264c(objCall);
                }
            } catch (RuntimeException e10) {
                throw new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e10);
            }
        } catch (Exception e11) {
            if (abstractC11272a.mo44244a()) {
                c11274b.m44249a();
            } else {
                c11292k.m44263b(e11);
            }
        }
    }

    public final /* synthetic */ void zzb(C11292k c11292k) {
        int iDecrementAndGet = this.zza.decrementAndGet();
        C9177s.m37511p(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            release();
            this.zzb.set(false);
        }
        zzrr.zza();
        c11292k.m44264c(null);
    }

    public ModelResource(@NonNull TaskQueue taskQueue) {
        this.zza = new AtomicInteger(0);
        this.zzb = new AtomicBoolean(false);
        this.taskQueue = taskQueue;
    }
}
