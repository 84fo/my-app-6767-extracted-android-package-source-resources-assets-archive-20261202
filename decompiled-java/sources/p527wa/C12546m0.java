package p527wa;

import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.tasks.Task;
import nf.C8675g;
import p329o9.C9177s;
import p457tb.C11292k;
import p457tb.InterfaceC11282f;

/* JADX INFO: renamed from: wa.m0 */
/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public final class C12546m0 {

    /* JADX INFO: renamed from: a */
    public final C8675g f45891a;

    /* JADX INFO: renamed from: b */
    public final C11292k f45892b = new C11292k();

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ExecutorC12548n0 f45893c;

    public C12546m0(ExecutorC12548n0 executorC12548n0, C8675g c8675g) {
        this.f45893c = executorC12548n0;
        this.f45891a = c8675g;
    }

    /* JADX INFO: renamed from: a */
    public final Task m48102a() {
        return this.f45892b.m44262a();
    }

    /* JADX INFO: renamed from: d */
    public final void m48103d() {
        synchronized (this.f45893c.f45896c) {
            C9177s.m37511p(this.f45893c.f45897d == 0);
            this.f45893c.f45897d = 1;
        }
        this.f45893c.f45894a.m31207D(new C12544l0(this, null)).mo12260d(this.f45893c, new InterfaceC11282f() { // from class: wa.i0
            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception exc) {
                this.f45880a.m48104e(exc);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m48104e(Exception exc) {
        C12546m0 c12546m0;
        synchronized (this.f45893c.f45896c) {
            try {
                if (this.f45893c.f45896c.peek() == this) {
                    this.f45893c.f45896c.remove();
                    this.f45893c.f45897d = 0;
                    c12546m0 = (C12546m0) this.f45893c.f45896c.peek();
                } else {
                    c12546m0 = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f45892b.m44265d(exc);
        if (c12546m0 != null) {
            c12546m0.m48103d();
        }
    }
}
