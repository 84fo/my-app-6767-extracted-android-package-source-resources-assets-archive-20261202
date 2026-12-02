package p331ob;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: ob.t7 */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC9531t7 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f35951a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35952b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f35953c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ BinderC9432n8 f35954d;

    public CallableC9531t7(BinderC9432n8 binderC9432n8, String str, String str2, String str3) {
        this.f35951a = str;
        this.f35952b = str2;
        this.f35953c = str3;
        Objects.requireNonNull(binderC9432n8);
        this.f35954d = binderC9432n8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC9432n8 binderC9432n8 = this.f35954d;
        binderC9432n8.m38082z2().m38317E();
        return binderC9432n8.m38082z2().m38319F0().m38412D0(this.f35951a, this.f35952b, this.f35953c);
    }
}
