package aq;

import org.jetbrains.annotations.NotNull;
import p143g.InterfaceC5475b;
import p158h.AbstractC6062a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: aq.i0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"I", "O", "Lh/a;", "contract", "Lg/b;", "callback", "Laq/h0;", "a", "(Lh/a;Lg/b;)Laq/h0;", "launchers_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0907i0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <I, O> C0905h0<I, O> m5392a(@NotNull AbstractC6062a<I, O> contract, @NotNull InterfaceC5475b<O> callback) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new C0905h0<>(contract, callback);
    }
}
