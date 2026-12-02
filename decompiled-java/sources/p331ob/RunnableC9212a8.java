package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.a8 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9212a8 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9340i0 f34991a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9338hf f34992b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC9432n8 f34993c;

    public RunnableC9212a8(BinderC9432n8 binderC9432n8, C9340i0 c9340i0, C9338hf c9338hf) {
        this.f34991a = c9340i0;
        this.f34992b = c9338hf;
        Objects.requireNonNull(binderC9432n8);
        this.f34993c = binderC9432n8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9340i0 c9340i0 = this.f34991a;
        C9338hf c9338hf = this.f34992b;
        BinderC9432n8 binderC9432n8 = this.f34993c;
        binderC9432n8.m38072D2(binderC9432n8.m38073E2(c9340i0, c9338hf), c9338hf);
    }
}
