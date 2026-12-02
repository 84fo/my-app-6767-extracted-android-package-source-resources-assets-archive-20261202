package p150g6;

import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g6.o1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lg6/j0;", "Lg6/w;", "a", "(Lg6/j0;)Lg6/w;", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C5686o1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final WorkGenerationalId m25692a(@NotNull C5670j0 c5670j0) {
        Intrinsics.checkNotNullParameter(c5670j0, "<this>");
        return new WorkGenerationalId(c5670j0.id, c5670j0.getGeneration());
    }
}
