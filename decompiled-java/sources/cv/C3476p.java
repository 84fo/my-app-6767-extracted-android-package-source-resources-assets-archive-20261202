package cv;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1030r1;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: cv.p */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lcv/x;", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "a", "(Lcv/x;Ljava/lang/Throwable;)V", BuildConfig.FLAVOR, "DEFAULT_CLOSE_MESSAGE", "Ljava/lang/String;", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/channels/ChannelsKt")
public final /* synthetic */ class C3476p {
    /* JADX INFO: renamed from: a */
    public static final void m18533a(@NotNull InterfaceC3484x<?> interfaceC3484x, @Nullable Throwable th2) {
        CancellationException cancellationExceptionM5931a = null;
        if (th2 != null) {
            cancellationExceptionM5931a = th2 instanceof CancellationException ? (CancellationException) th2 : null;
            if (cancellationExceptionM5931a == null) {
                cancellationExceptionM5931a = C1030r1.m5931a("Channel was consumed, consumer had failed", th2);
            }
        }
        interfaceC3484x.mo18408c(cancellationExceptionM5931a);
    }
}
