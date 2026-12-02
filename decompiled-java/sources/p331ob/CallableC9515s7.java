package p331ob;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: ob.s7 */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC9515s7 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f35915a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35916b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f35917c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ BinderC9432n8 f35918d;

    public CallableC9515s7(BinderC9432n8 binderC9432n8, String str, String str2, String str3) {
        this.f35915a = str;
        this.f35916b = str2;
        this.f35917c = str3;
        Objects.requireNonNull(binderC9432n8);
        this.f35918d = binderC9432n8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC9432n8 binderC9432n8 = this.f35918d;
        binderC9432n8.m38082z2().m38317E();
        return binderC9432n8.m38082z2().m38319F0().m38412D0(this.f35915a, this.f35916b, this.f35917c);
    }
}
