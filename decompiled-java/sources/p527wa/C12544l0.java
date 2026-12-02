package p527wa;

import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import nf.C8669a;
import nf.InterfaceC8673e;
import p268l9.C7480a;
import p291m9.AbstractC7966u;
import p329o9.C9177s;
import p457tb.C11292k;
import p525w8.C12512c;

/* JADX INFO: renamed from: wa.l0 */
/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public final class C12544l0 extends AbstractC7966u {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C12546m0 f45890d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12544l0(C12546m0 c12546m0, C12542k0 c12542k0) {
        super(null, false, 28901);
        this.f45890d = c12546m0;
    }

    @Override // p291m9.AbstractC7966u
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ void mo32482d(C7480a.b bVar, C11292k c11292k) {
        C8669a c8669aMo35608i2 = ((InterfaceC8673e) ((C12554q0) bVar).getService()).mo35608i2(new BinderC12540j0(this, c11292k), this.f45890d.f45891a);
        int i10 = c8669aMo35608i2 == null ? 2 : c8669aMo35608i2.f33111f;
        boolean z10 = true;
        C12546m0 c12546m0 = null;
        if (i10 == 3) {
            if (C12556r0.m48113b(4)) {
                Log.i("AppIndex", "Queue was full. API call will be retried.");
            }
            if (c11292k.m44266e(null)) {
                synchronized (this.f45890d.f45893c.f45896c) {
                    try {
                        ExecutorC12548n0 executorC12548n0 = this.f45890d.f45893c;
                        if (executorC12548n0.f45897d == 0) {
                            c12546m0 = (C12546m0) executorC12548n0.f45896c.peek();
                            C9177s.m37511p(c12546m0 == this.f45890d);
                        } else {
                            executorC12548n0.f45897d = 2;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } else {
            if (i10 != 1) {
                String str = "API call failed. Status code: " + i10;
                if (C12556r0.m48113b(6)) {
                    Log.e("AppIndex", str);
                }
                if (c11292k.m44266e(null)) {
                    this.f45890d.f45892b.m44263b(new C12512c("Indexing error."));
                }
            }
            synchronized (this.f45890d.f45893c.f45896c) {
                if (((C12546m0) this.f45890d.f45893c.f45896c.poll()) != this.f45890d) {
                    z10 = false;
                }
                C9177s.m37511p(z10);
                c12546m0 = (C12546m0) this.f45890d.f45893c.f45896c.peek();
                this.f45890d.f45893c.f45897d = 0;
            }
        }
        if (c12546m0 != null) {
            c12546m0.m48103d();
        }
    }
}
