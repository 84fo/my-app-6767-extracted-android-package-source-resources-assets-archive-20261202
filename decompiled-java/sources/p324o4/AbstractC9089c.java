package p324o4;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: o4.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9089c<Result> {

    /* JADX INFO: renamed from: e */
    public static Handler f34598e;

    /* JADX INFO: renamed from: b */
    public volatile e f34600b = e.PENDING;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f34601c = new AtomicBoolean();

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f34602d = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public final FutureTask<Result> f34599a = new b(new a());

    /* JADX INFO: renamed from: o4.c$a */
    public class a implements Callable<Result> {
        public a() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.concurrent.Callable
        public Result call() {
            AbstractC9089c.this.f34602d.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) AbstractC9089c.this.mo37158b();
                Binder.flushPendingCommands();
                AbstractC9089c.this.m37185i(result);
                return result;
            } catch (Throwable th2) {
                try {
                    AbstractC9089c.this.f34601c.set(true);
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC9089c.this.m37185i(result);
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o4.c$b */
    public class b extends FutureTask<Result> {
        public b(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                AbstractC9089c.this.m37186j(get());
            } catch (InterruptedException e10) {
                Log.w("AsyncTask", e10);
            } catch (CancellationException unused) {
                AbstractC9089c.this.m37186j(null);
            } catch (ExecutionException e11) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e11.getCause());
            } catch (Throwable th2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th2);
            }
        }
    }

    /* JADX INFO: renamed from: o4.c$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f34605a;

        public c(Object obj) {
            this.f34605a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            AbstractC9089c.this.m37183d(this.f34605a);
        }
    }

    /* JADX INFO: renamed from: o4.c$d */
    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34607a;

        static {
            int[] iArr = new int[e.values().length];
            f34607a = iArr;
            try {
                iArr[e.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34607a[e.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: o4.c$e */
    public enum e {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* JADX INFO: renamed from: e */
    public static Handler m37180e() {
        Handler handler;
        synchronized (AbstractC9089c.class) {
            try {
                if (f34598e == null) {
                    f34598e = new Handler(Looper.getMainLooper());
                }
                handler = f34598e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m37181a(boolean z10) {
        this.f34601c.set(true);
        return this.f34599a.cancel(z10);
    }

    /* JADX INFO: renamed from: b */
    public abstract Result mo37158b();

    /* JADX INFO: renamed from: c */
    public final void m37182c(@NonNull Executor executor) {
        if (this.f34600b == e.PENDING) {
            this.f34600b = e.RUNNING;
            executor.execute(this.f34599a);
            return;
        }
        int i10 = d.f34607a[this.f34600b.ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    /* JADX INFO: renamed from: d */
    public void m37183d(Result result) {
        if (m37184f()) {
            mo37159g(result);
        } else {
            mo37160h(result);
        }
        this.f34600b = e.FINISHED;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m37184f() {
        return this.f34601c.get();
    }

    /* JADX INFO: renamed from: g */
    public void mo37159g(Result result) {
    }

    /* JADX INFO: renamed from: h */
    public void mo37160h(Result result) {
    }

    /* JADX INFO: renamed from: i */
    public void m37185i(Result result) {
        m37180e().post(new c(result));
    }

    /* JADX INFO: renamed from: j */
    public void m37186j(Result result) {
        if (this.f34602d.get()) {
            return;
        }
        m37185i(result);
    }
}
