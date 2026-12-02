package p331ob;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: ob.v7 */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC9563v7 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f36014a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f36015b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f36016c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ BinderC9432n8 f36017d;

    public CallableC9563v7(BinderC9432n8 binderC9432n8, String str, String str2, String str3) {
        this.f36014a = str;
        this.f36015b = str2;
        this.f36016c = str3;
        Objects.requireNonNull(binderC9432n8);
        this.f36017d = binderC9432n8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC9432n8 binderC9432n8 = this.f36017d;
        binderC9432n8.m38082z2().m38317E();
        return binderC9432n8.m38082z2().m38319F0().m38420H0(this.f36014a, this.f36015b, this.f36016c);
    }
}
