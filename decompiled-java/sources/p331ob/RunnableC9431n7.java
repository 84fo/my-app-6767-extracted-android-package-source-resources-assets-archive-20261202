package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.n7 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9431n7 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f35709a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC9432n8 f35710b;

    public RunnableC9431n7(BinderC9432n8 binderC9432n8, C9338hf c9338hf) {
        this.f35709a = c9338hf;
        Objects.requireNonNull(binderC9432n8);
        this.f35710b = binderC9432n8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC9432n8 binderC9432n8 = this.f35710b;
        binderC9432n8.m38082z2().m38317E();
        binderC9432n8.m38082z2().m38357h0(this.f35709a);
    }
}
