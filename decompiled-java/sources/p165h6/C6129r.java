package p165h6;

import android.net.NetworkRequest;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h6.r */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m29992d2 = {"Lh6/r;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/net/NetworkRequest;", "request", BuildConfig.FLAVOR, "a", "(Landroid/net/NetworkRequest;)[I", "b", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6129r {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6129r f23469a = new C6129r();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final int[] m26689a(@NotNull NetworkRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        int[] capabilities = request.getCapabilities();
        Intrinsics.checkNotNullExpressionValue(capabilities, "getCapabilities(...)");
        return capabilities;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final int[] m26690b(@NotNull NetworkRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        int[] transportTypes = request.getTransportTypes();
        Intrinsics.checkNotNullExpressionValue(transportTypes, "getTransportTypes(...)");
        return transportTypes;
    }
}
