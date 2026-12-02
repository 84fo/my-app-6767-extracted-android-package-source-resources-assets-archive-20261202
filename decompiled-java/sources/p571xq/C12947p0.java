package p571xq;

import android.graphics.Color;
import android.view.View;
import android.view.Window;
import androidx.core.graphics.C0339c;
import androidx.core.view.C0394l1;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xq.p0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Landroid/view/Window;", BuildConfig.FLAVOR, "backgroundColor", BuildConfig.FLAVOR, "a", "(Landroid/view/Window;I)V", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12947p0 {
    /* JADX INFO: renamed from: a */
    public static final void m49550a(@NotNull Window window, int i10) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        int iRgb = Color.rgb(Color.red(i10), Color.green(i10), Color.blue(i10));
        double dM1916d = C0339c.m1916d(-1, iRgb);
        double dM1916d2 = C0339c.m1916d(-16777216, iRgb);
        View decorView = window.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        C0394l1 c0394l1 = new C0394l1(window, decorView);
        c0394l1.m2193d(dM1916d < dM1916d2);
        c0394l1.m2192c(dM1916d < dM1916d2);
    }
}
