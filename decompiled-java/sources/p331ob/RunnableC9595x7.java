package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.x7 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9595x7 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f36140a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC9432n8 f36141b;

    public RunnableC9595x7(BinderC9432n8 binderC9432n8, C9338hf c9338hf) {
        this.f36140a = c9338hf;
        Objects.requireNonNull(binderC9432n8);
        this.f36141b = binderC9432n8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC9432n8 binderC9432n8 = this.f36141b;
        binderC9432n8.m38082z2().m38317E();
        binderC9432n8.m38082z2().m38348b0(this.f36140a);
    }
}
