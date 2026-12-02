package mq;

import com.github.luben.zstd.BuildConfig;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p313nn.InterfaceC8784b0;
import p314nq.C9004p0;
import p486uq.C11876f;
import p638kotlin.Metadata;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mq.n0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, m29992d2 = {"Lmq/n0;", BuildConfig.FLAVOR, "a", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC8275n0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f30831a;

    /* JADX INFO: renamed from: mq.n0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lmq/n0$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lmq/p;", "oldSelfieCameraScreenViewFactory", "Lnq/p0;", "selfieCameraScreenViewFactory", BuildConfig.FLAVOR, "Lnn/b0;", "a", "(Lmq/p;Lnq/p0;)Ljava/util/Set;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f30831a = new Companion();

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Set<InterfaceC8784b0<?>> m33360a(@NotNull C8288p oldSelfieCameraScreenViewFactory, @NotNull C9004p0 selfieCameraScreenViewFactory) {
            Intrinsics.checkNotNullParameter(oldSelfieCameraScreenViewFactory, "oldSelfieCameraScreenViewFactory");
            Intrinsics.checkNotNullParameter(selfieCameraScreenViewFactory, "selfieCameraScreenViewFactory");
            return C7223q0.m30234g(C8261l0.INSTANCE, oldSelfieCameraScreenViewFactory, selfieCameraScreenViewFactory, C11876f.INSTANCE, C8296q0.INSTANCE, C8331v0.INSTANCE);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    static Set<InterfaceC8784b0<?>> m33359a(@NotNull C8288p c8288p, @NotNull C9004p0 c9004p0) {
        return INSTANCE.m33360a(c8288p, c9004p0);
    }
}
