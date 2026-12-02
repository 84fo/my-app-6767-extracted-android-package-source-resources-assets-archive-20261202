package p631zq;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p019av.AbstractC1003l0;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zq.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, m29992d2 = {"Lzq/a;", BuildConfig.FLAVOR, "Lav/l0;", "defaultDispatcher", "<init>", "(Lav/l0;)V", "Lav/p0;", "a", "()Lav/p0;", "Lav/l0;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13909a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 defaultDispatcher;

    public C13909a(@NotNull AbstractC1003l0 defaultDispatcher) {
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.defaultDispatcher = defaultDispatcher;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC1021p0 m52606a() {
        return C1025q0.m5911a(this.defaultDispatcher.plus(C1063z2.m5969b(null, 1, null)));
    }
}
