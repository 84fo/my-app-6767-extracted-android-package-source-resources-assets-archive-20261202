package p089e;

import android.view.View;
import android.view.Window;
import androidx.core.view.C0367c1;
import androidx.core.view.C0394l1;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e.b0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0013\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Le/b0;", "Le/a0;", "<init>", "()V", "Le/u0;", "statusBarStyle", "navigationBarStyle", "Landroid/view/Window;", "window", "Landroid/view/View;", "view", BuildConfig.FLAVOR, "statusBarIsDark", "navigationBarIsDark", BuildConfig.FLAVOR, "a", "(Le/u0;Le/u0;Landroid/view/Window;Landroid/view/View;ZZ)V", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public class C3957b0 extends C3955a0 {
    @Override // p089e.C4001y, p089e.InterfaceC3965f0
    /* JADX INFO: renamed from: a */
    public void mo20135a(@NotNull C3995u0 statusBarStyle, @NotNull C3995u0 navigationBarStyle, @NotNull Window window, @NotNull View view, boolean statusBarIsDark, boolean navigationBarIsDark) {
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        Intrinsics.checkNotNullParameter(navigationBarStyle, "navigationBarStyle");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(view, "view");
        C0367c1.m2063b(window, false);
        window.setStatusBarColor(statusBarStyle.m20230e(statusBarIsDark));
        window.setNavigationBarColor(navigationBarStyle.m20230e(navigationBarIsDark));
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(navigationBarStyle.getNightMode() == 0);
        C0394l1 c0394l1 = new C0394l1(window, view);
        c0394l1.m2193d(!statusBarIsDark);
        c0394l1.m2192c(true ^ navigationBarIsDark);
    }
}
