package p331ob;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: ob.z7 */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC9627z7 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f36221a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC9432n8 f36222b;

    public CallableC9627z7(BinderC9432n8 binderC9432n8, C9338hf c9338hf) {
        this.f36221a = c9338hf;
        Objects.requireNonNull(binderC9432n8);
        this.f36222b = binderC9432n8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC9432n8 binderC9432n8 = this.f36222b;
        binderC9432n8.m38082z2().m38317E();
        return new C9457p(binderC9432n8.m38082z2().m38342S0(this.f36221a.f35475f));
    }
}
