package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.o7 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9448o7 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f35742a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC9432n8 f35743b;

    public RunnableC9448o7(BinderC9432n8 binderC9432n8, C9338hf c9338hf) {
        this.f35742a = c9338hf;
        Objects.requireNonNull(binderC9432n8);
        this.f35743b = binderC9432n8;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        BinderC9432n8 binderC9432n8 = this.f35743b;
        binderC9432n8.m38082z2().m38317E();
        binderC9432n8.m38082z2().m38359i0(this.f35742a);
    }
}
