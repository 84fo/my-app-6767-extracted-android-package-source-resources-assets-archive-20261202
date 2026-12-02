package p457tb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p329o9.C9177s;

/* JADX INFO: renamed from: tb.m */
/* JADX INFO: loaded from: classes.dex */
public final class C11296m {
    /* JADX INFO: renamed from: a */
    public static <TResult> TResult m44267a(@NonNull Task<TResult> task) throws InterruptedException {
        C9177s.m37505j();
        C9177s.m37503h();
        C9177s.m37508m(task, "Task must not be null");
        if (task.mo12269m()) {
            return (TResult) m44275i(task);
        }
        C11302p c11302p = new C11302p(null);
        m44276j(task, c11302p);
        c11302p.m44288b();
        return (TResult) m44275i(task);
    }

    /* JADX INFO: renamed from: b */
    public static <TResult> TResult m44268b(@NonNull Task<TResult> task, long j10, @NonNull TimeUnit timeUnit) throws TimeoutException {
        C9177s.m37505j();
        C9177s.m37503h();
        C9177s.m37508m(task, "Task must not be null");
        C9177s.m37508m(timeUnit, "TimeUnit must not be null");
        if (task.mo12269m()) {
            return (TResult) m44275i(task);
        }
        C11302p c11302p = new C11302p(null);
        m44276j(task, c11302p);
        if (c11302p.m44289c(j10, timeUnit)) {
            return (TResult) m44275i(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: c */
    public static <TResult> Task<TResult> m44269c(@NonNull Executor executor, @NonNull Callable<TResult> callable) {
        C9177s.m37508m(executor, "Executor must not be null");
        C9177s.m37508m(callable, "Callback must not be null");
        C11299n0 c11299n0 = new C11299n0();
        executor.execute(new RunnableC11301o0(c11299n0, callable));
        return c11299n0;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static <TResult> Task<TResult> m44270d() {
        C11299n0 c11299n0 = new C11299n0();
        c11299n0.m44281r();
        return c11299n0;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public static <TResult> Task<TResult> m44271e(@NonNull Exception exc) {
        C11299n0 c11299n0 = new C11299n0();
        c11299n0.m44279p(exc);
        return c11299n0;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public static <TResult> Task<TResult> m44272f(TResult tresult) {
        C11299n0 c11299n0 = new C11299n0();
        c11299n0.m44280q(tresult);
        return c11299n0;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public static Task<Void> m44273g(Collection<? extends Task<?>> collection) {
        if (collection == null || collection.isEmpty()) {
            return m44272f(null);
        }
        Iterator<? extends Task<?>> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        C11299n0 c11299n0 = new C11299n0();
        C11304r c11304r = new C11304r(collection.size(), c11299n0);
        Iterator<? extends Task<?>> it2 = collection.iterator();
        while (it2.hasNext()) {
            m44276j(it2.next(), c11304r);
        }
        return c11299n0;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public static Task<Void> m44274h(Task<?>... taskArr) {
        return (taskArr == null || taskArr.length == 0) ? m44272f(null) : m44273g(Arrays.asList(taskArr));
    }

    /* JADX INFO: renamed from: i */
    public static Object m44275i(@NonNull Task task) throws ExecutionException {
        if (task.isSuccessful()) {
            return task.getResult();
        }
        if (task.mo12268l()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.getException());
    }

    /* JADX INFO: renamed from: j */
    public static void m44276j(Task task, InterfaceC11303q interfaceC11303q) {
        Executor executor = C11294l.f41653b;
        task.mo12262f(executor, interfaceC11303q);
        task.mo12260d(executor, interfaceC11303q);
        task.mo12257a(executor, interfaceC11303q);
    }
}
