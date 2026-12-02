package p457tb;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import p329o9.C9177s;

/* JADX INFO: renamed from: tb.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11299n0<TResult> extends Task<TResult> {

    /* JADX INFO: renamed from: a */
    public final Object f41657a = new Object();

    /* JADX INFO: renamed from: b */
    public final C11289i0 f41658b = new C11289i0();

    /* JADX INFO: renamed from: c */
    public boolean f41659c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f41660d;

    /* JADX INFO: renamed from: e */
    public Object f41661e;

    /* JADX INFO: renamed from: f */
    public Exception f41662f;

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* JADX INFO: renamed from: a */
    public final Task<TResult> mo12257a(@NonNull Executor executor, @NonNull InterfaceC11280e interfaceC11280e) {
        this.f41658b.m44259a(new C11311y(executor, interfaceC11280e));
        m44287x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCompleteListener(@NonNull OnCompleteListener<TResult> onCompleteListener) {
        this.f41658b.m44259a(new C11273a0(C11294l.f41652a, onCompleteListener));
        m44287x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* JADX INFO: renamed from: b */
    public final Task<TResult> mo12258b(@NonNull Activity activity, @NonNull OnCompleteListener<TResult> onCompleteListener) {
        C11273a0 c11273a0 = new C11273a0(C11294l.f41652a, onCompleteListener);
        this.f41658b.m44259a(c11273a0);
        C11297m0.m44277l(activity).m44278m(c11273a0);
        m44287x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* JADX INFO: renamed from: c */
    public final Task<TResult> mo12259c(@NonNull Executor executor, @NonNull OnCompleteListener<TResult> onCompleteListener) {
        this.f41658b.m44259a(new C11273a0(executor, onCompleteListener));
        m44287x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* JADX INFO: renamed from: d */
    public final Task<TResult> mo12260d(@NonNull Executor executor, @NonNull InterfaceC11282f interfaceC11282f) {
        this.f41658b.m44259a(new C11277c0(executor, interfaceC11282f));
        m44287x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* JADX INFO: renamed from: e */
    public final Task<TResult> mo12261e(@NonNull InterfaceC11282f interfaceC11282f) {
        mo12260d(C11294l.f41652a, interfaceC11282f);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* JADX INFO: renamed from: f */
    public final Task<TResult> mo12262f(@NonNull Executor executor, @NonNull InterfaceC11284g<? super TResult> interfaceC11284g) {
        this.f41658b.m44259a(new C11281e0(executor, interfaceC11284g));
        m44287x();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* JADX INFO: renamed from: g */
    public final Task<TResult> mo12263g(@NonNull InterfaceC11284g<? super TResult> interfaceC11284g) {
        mo12262f(C11294l.f41652a, interfaceC11284g);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception getException() {
        Exception exc;
        synchronized (this.f41657a) {
            exc = this.f41662f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    public final TResult getResult() {
        TResult tresult;
        synchronized (this.f41657a) {
            try {
                m44284u();
                m44285v();
                Exception exc = this.f41662f;
                if (exc != null) {
                    throw new C11288i(exc);
                }
                tresult = (TResult) this.f41661e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* JADX INFO: renamed from: h */
    public final <TContinuationResult> Task<TContinuationResult> mo12264h(@NonNull Executor executor, @NonNull InterfaceC11276c<TResult, TContinuationResult> interfaceC11276c) {
        C11299n0 c11299n0 = new C11299n0();
        this.f41658b.m44259a(new C11307u(executor, interfaceC11276c, c11299n0));
        m44287x();
        return c11299n0;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* JADX INFO: renamed from: i */
    public final <TContinuationResult> Task<TContinuationResult> mo12265i(@NonNull Executor executor, @NonNull InterfaceC11276c<TResult, Task<TContinuationResult>> interfaceC11276c) {
        C11299n0 c11299n0 = new C11299n0();
        this.f41658b.m44259a(new C11309w(executor, interfaceC11276c, c11299n0));
        m44287x();
        return c11299n0;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isSuccessful() {
        boolean z10;
        synchronized (this.f41657a) {
            try {
                z10 = false;
                if (this.f41659c && !this.f41660d && this.f41662f == null) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* JADX INFO: renamed from: j */
    public final <TContinuationResult> Task<TContinuationResult> mo12266j(@NonNull InterfaceC11276c<TResult, Task<TContinuationResult>> interfaceC11276c) {
        return mo12265i(C11294l.f41652a, interfaceC11276c);
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: k */
    public final <X extends Throwable> TResult mo12267k(@NonNull Class<X> cls) {
        TResult tresult;
        synchronized (this.f41657a) {
            try {
                m44284u();
                m44285v();
                if (cls.isInstance(this.f41662f)) {
                    throw cls.cast(this.f41662f);
                }
                Exception exc = this.f41662f;
                if (exc != null) {
                    throw new C11288i(exc);
                }
                tresult = (TResult) this.f41661e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: l */
    public final boolean mo12268l() {
        return this.f41660d;
    }

    @Override // com.google.android.gms.tasks.Task
    /* JADX INFO: renamed from: m */
    public final boolean mo12269m() {
        boolean z10;
        synchronized (this.f41657a) {
            z10 = this.f41659c;
        }
        return z10;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* JADX INFO: renamed from: n */
    public final <TContinuationResult> Task<TContinuationResult> mo12270n(Executor executor, InterfaceC11290j<TResult, TContinuationResult> interfaceC11290j) {
        C11299n0 c11299n0 = new C11299n0();
        this.f41658b.m44259a(new C11285g0(executor, interfaceC11290j, c11299n0));
        m44287x();
        return c11299n0;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* JADX INFO: renamed from: o */
    public final <TContinuationResult> Task<TContinuationResult> mo12271o(@NonNull InterfaceC11290j<TResult, TContinuationResult> interfaceC11290j) {
        Executor executor = C11294l.f41652a;
        C11299n0 c11299n0 = new C11299n0();
        this.f41658b.m44259a(new C11285g0(executor, interfaceC11290j, c11299n0));
        m44287x();
        return c11299n0;
    }

    /* JADX INFO: renamed from: p */
    public final void m44279p(@NonNull Exception exc) {
        C9177s.m37508m(exc, "Exception must not be null");
        synchronized (this.f41657a) {
            m44286w();
            this.f41659c = true;
            this.f41662f = exc;
        }
        this.f41658b.m44260b(this);
    }

    /* JADX INFO: renamed from: q */
    public final void m44280q(Object obj) {
        synchronized (this.f41657a) {
            m44286w();
            this.f41659c = true;
            this.f41661e = obj;
        }
        this.f41658b.m44260b(this);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m44281r() {
        synchronized (this.f41657a) {
            try {
                if (this.f41659c) {
                    return false;
                }
                this.f41659c = true;
                this.f41660d = true;
                this.f41658b.m44260b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m44282s(@NonNull Exception exc) {
        C9177s.m37508m(exc, "Exception must not be null");
        synchronized (this.f41657a) {
            try {
                if (this.f41659c) {
                    return false;
                }
                this.f41659c = true;
                this.f41662f = exc;
                this.f41658b.m44260b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m44283t(Object obj) {
        synchronized (this.f41657a) {
            try {
                if (this.f41659c) {
                    return false;
                }
                this.f41659c = true;
                this.f41661e = obj;
                this.f41658b.m44260b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m44284u() {
        C9177s.m37512q(this.f41659c, "Task is not yet complete");
    }

    /* JADX INFO: renamed from: v */
    public final void m44285v() {
        if (this.f41660d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m44286w() {
        if (this.f41659c) {
            throw C11278d.m44253a(this);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m44287x() {
        synchronized (this.f41657a) {
            try {
                if (this.f41659c) {
                    this.f41658b.m44260b(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
