package p340ok;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ok.k */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Landroid/content/Context;", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;)Z", "utils_googleRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9715k {
    /* JADX INFO: renamed from: a */
    public static final boolean m38932a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getPackageManager().hasSystemFeature("android.software.leanback");
    }
}
