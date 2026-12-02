package p317nv;

import mv.C8401h0;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nv.i */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m29992d2 = {"Lmv/h0;", "a", "(Lmv/h0;)Lmv/h0;", "okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9051i {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C8401h0 m36943a(@NotNull C8401h0 c8401h0) {
        Intrinsics.checkNotNullParameter(c8401h0, "<this>");
        return c8401h0.m34451s().m34457b(new C9050h(c8401h0.getBody().getMediaType(), c8401h0.getBody().getContentLength())).m34458c();
    }
}
