package p089e;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e.v0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Landroid/view/View;", "Le/i0;", "fullyDrawnReporterOwner", BuildConfig.FLAVOR, "a", "(Landroid/view/View;Le/i0;)V", "activity"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C3997v0 {
    /* JADX INFO: renamed from: a */
    public static final void m20236a(@NotNull View view, @NotNull InterfaceC3971i0 fullyDrawnReporterOwner) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(fullyDrawnReporterOwner, "fullyDrawnReporterOwner");
        view.setTag(C3991s0.f16877a, fullyDrawnReporterOwner);
    }
}
