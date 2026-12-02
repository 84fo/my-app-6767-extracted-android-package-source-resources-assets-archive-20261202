package p331ob;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: ob.m7 */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC9414m7 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f35671a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC9432n8 f35672b;

    public CallableC9414m7(BinderC9432n8 binderC9432n8, String str) {
        this.f35671a = str;
        Objects.requireNonNull(binderC9432n8);
        this.f35672b = binderC9432n8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC9432n8 binderC9432n8 = this.f35672b;
        binderC9432n8.m38082z2().m38317E();
        return binderC9432n8.m38082z2().m38319F0().m38410C0(this.f35671a);
    }
}
