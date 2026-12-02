package p431rv;

import mv.C8401h0;
import mv.InterfaceC8387a0;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import sv.C11126g;

/* JADX INFO: renamed from: rv.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lrv/c;", "Lmv/a0;", "<init>", "()V", "Lmv/a0$a;", "chain", "Lmv/h0;", "intercept", "(Lmv/a0$a;)Lmv/h0;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10828c implements InterfaceC8387a0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C10828c f40037a = new C10828c();

    @Override // mv.InterfaceC8387a0
    @NotNull
    public C8401h0 intercept(@NotNull InterfaceC8387a0.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C11126g c11126g = (C11126g) chain;
        return C11126g.m43793d(c11126g, 0, c11126g.getCall().m42639x(c11126g), null, 0, 0, 0, 61, null).mo34176a(c11126g.m43799j());
    }
}
