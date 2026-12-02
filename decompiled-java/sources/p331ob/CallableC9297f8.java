package p331ob;

import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: ob.f8 */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC9297f8 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9338hf f35325a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f35326b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC9432n8 f35327c;

    public CallableC9297f8(BinderC9432n8 binderC9432n8, C9338hf c9338hf, Bundle bundle) {
        this.f35325a = c9338hf;
        this.f35326b = bundle;
        Objects.requireNonNull(binderC9432n8);
        this.f35327c = binderC9432n8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC9432n8 binderC9432n8 = this.f35327c;
        binderC9432n8.m38082z2().m38317E();
        return binderC9432n8.m38082z2().m38375q0(this.f35325a, this.f35326b);
    }
}
