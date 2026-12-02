package p331ob;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: ob.u7 */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC9547u7 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f35983a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35984b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f35985c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ BinderC9432n8 f35986d;

    public CallableC9547u7(BinderC9432n8 binderC9432n8, String str, String str2, String str3) {
        this.f35983a = str;
        this.f35984b = str2;
        this.f35985c = str3;
        Objects.requireNonNull(binderC9432n8);
        this.f35986d = binderC9432n8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC9432n8 binderC9432n8 = this.f35986d;
        binderC9432n8.m38082z2().m38317E();
        return binderC9432n8.m38082z2().m38319F0().m38420H0(this.f35983a, this.f35984b, this.f35985c);
    }
}
