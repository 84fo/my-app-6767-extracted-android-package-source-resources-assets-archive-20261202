package p499v6;

import android.content.Context;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p261l2.C7418b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: v6.f */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {BuildConfig.FLAVOR, "a", "()V", "Landroid/content/Context;", BuildConfig.FLAVOR, "permission", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;Ljava/lang/String;)Z", "coil-network-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11993f {
    /* JADX INFO: renamed from: a */
    public static final void m46524a() {
        if (Intrinsics.m30301c(Looper.myLooper(), Looper.getMainLooper())) {
            throw new NetworkOnMainThreadException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m46525b(@NotNull Context context, @NotNull String str) {
        return C7418b.m30981a(context, str) == 0;
    }
}
