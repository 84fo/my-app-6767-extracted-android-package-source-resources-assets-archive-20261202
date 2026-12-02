package aq;

import org.jetbrains.annotations.NotNull;
import p143g.C5474a;
import p143g.C5482i;
import p143g.InterfaceC5475b;
import p158h.C6071j;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: aq.e0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"Laq/h0;", "Lg/i;", "Lg/a;", "b", "()Laq/h0;", "launchers_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0899e0 {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final C0905h0<C5482i, C5474a> m5370b() {
        return new C0905h0<>(new C6071j(), new InterfaceC5475b() { // from class: aq.d0
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                C0899e0.m5371c((C5474a) obj);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static final void m5371c(C5474a success) {
        Intrinsics.checkNotNullParameter(success, "success");
        new C0903g0().m5383b(success);
    }
}
