package p313nn;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {BuildConfig.FLAVOR, "me", "you", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "wf1-core-common"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8795h {
    /* JADX INFO: renamed from: a */
    public static final boolean m36156a(@NotNull Object me2, @NotNull Object you) {
        Intrinsics.checkNotNullParameter(me2, "me");
        Intrinsics.checkNotNullParameter(you, "you");
        if (!Intrinsics.m30301c(C7252d0.m30323b(me2.getClass()), C7252d0.m30323b(you.getClass()))) {
            return false;
        }
        if (me2 instanceof InterfaceC8793g) {
            return Intrinsics.m30301c(((InterfaceC8793g) me2).getCompatibilityKey(), ((InterfaceC8793g) you).getCompatibilityKey());
        }
        return true;
    }
}
