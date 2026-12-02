package androidx.p637lifecycle;

import org.jetbrains.annotations.NotNull;
import p019av.C0979g1;
import p019av.C1063z2;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.q */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m29992d2 = {"Landroidx/lifecycle/l;", "Landroidx/lifecycle/m;", "a", "(Landroidx/lifecycle/l;)Landroidx/lifecycle/m;", "coroutineScope", "lifecycle-common"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C0712q {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final AbstractC0704m m3714a(@NotNull AbstractC0702l abstractC0702l) {
        C0706n c0706n;
        Intrinsics.checkNotNullParameter(abstractC0702l, "<this>");
        do {
            C0706n c0706n2 = (C0706n) abstractC0702l.m3680c().m3631b();
            if (c0706n2 != null) {
                return c0706n2;
            }
            c0706n = new C0706n(abstractC0702l, C1063z2.m5969b(null, 1, null).plus(C0979g1.m5663c().mo5873Y()));
        } while (!abstractC0702l.m3680c().m3630a(null, c0706n));
        c0706n.m3702c();
        return c0706n;
    }
}
