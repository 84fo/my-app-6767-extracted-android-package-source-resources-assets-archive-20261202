package p527wa;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import nf.C8675g;
import p268l9.AbstractC7486g;
import p329o9.C9177s;

/* JADX INFO: renamed from: wa.n0 */
/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public final class ExecutorC12548n0 implements OnCompleteListener, Executor {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final AbstractC7486g f45894a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Handler f45895b;

    /* JADX INFO: renamed from: c */
    public final Queue f45896c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    public int f45897d = 0;

    public ExecutorC12548n0(@NonNull AbstractC7486g abstractC7486g) {
        this.f45894a = abstractC7486g;
        this.f45895b = new HandlerC12529e(abstractC7486g.m31212I());
    }

    /* JADX INFO: renamed from: d */
    public final Task m48109d(C8675g c8675g) {
        boolean zIsEmpty;
        C12546m0 c12546m0 = new C12546m0(this, c8675g);
        Task taskM48102a = c12546m0.m48102a();
        taskM48102a.mo12259c(this, this);
        synchronized (this.f45896c) {
            zIsEmpty = this.f45896c.isEmpty();
            this.f45896c.add(c12546m0);
        }
        if (zIsEmpty) {
            c12546m0.m48103d();
        }
        return taskM48102a;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f45895b.post(runnable);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(@NonNull Task task) {
        C12546m0 c12546m0;
        synchronized (this.f45896c) {
            try {
                if (this.f45897d == 2) {
                    c12546m0 = (C12546m0) this.f45896c.peek();
                    C9177s.m37511p(c12546m0 != null);
                } else {
                    c12546m0 = null;
                }
                this.f45897d = 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c12546m0 != null) {
            c12546m0.m48103d();
        }
    }
}
