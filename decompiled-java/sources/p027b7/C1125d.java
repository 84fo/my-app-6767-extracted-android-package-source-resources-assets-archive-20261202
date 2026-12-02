package p027b7;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: b7.d */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\"\u001c\u0010\u0005\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m29992d2 = {"Landroid/content/Context;", "Lcoil3/PlatformContext;", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;)F", "density", "coil-svg_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1125d {
    /* JADX INFO: renamed from: a */
    public static final float m6329a(@NotNull Context context) {
        return context.getResources().getDisplayMetrics().density;
    }
}
