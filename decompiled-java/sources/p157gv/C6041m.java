package p157gv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: gv.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {BuildConfig.FLAVOR, BuildConfig.FLAVOR, "a", "(I)V", "Lav/l0;", BuildConfig.FLAVOR, "name", "b", "(Lav/l0;Ljava/lang/String;)Lav/l0;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6041m {
    /* JADX INFO: renamed from: a */
    public static final void m26459a(int i10) {
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i10).toString());
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final AbstractC1003l0 m26460b(@NotNull AbstractC1003l0 abstractC1003l0, @Nullable String str) {
        return str != null ? new C6058w(abstractC1003l0, str) : abstractC1003l0;
    }
}
