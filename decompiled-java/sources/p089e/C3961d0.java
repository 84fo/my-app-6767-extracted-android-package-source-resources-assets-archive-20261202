package p089e;

import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.C0367c1;
import androidx.core.view.C0394l1;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import org.jetbrains.annotations.NotNull;
import p023b3.C1102a;
import p023b3.C1105d;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e.d0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Le/d0;", "Le/c0;", "<init>", "()V", "Le/u0;", "statusBarStyle", "navigationBarStyle", "Landroid/view/Window;", "window", "Landroid/view/View;", "view", BuildConfig.FLAVOR, "statusBarIsDark", "navigationBarIsDark", BuildConfig.FLAVOR, "a", "(Le/u0;Le/u0;Landroid/view/Window;Landroid/view/View;ZZ)V", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C3961d0 extends C3959c0 {
    @Override // p089e.C3957b0, p089e.C4001y, p089e.InterfaceC3965f0
    /* JADX INFO: renamed from: a */
    public void mo20135a(@NotNull C3995u0 statusBarStyle, @NotNull C3995u0 navigationBarStyle, @NotNull Window window, @NotNull View view, boolean statusBarIsDark, boolean navigationBarIsDark) {
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        Intrinsics.checkNotNullParameter(navigationBarStyle, "navigationBarStyle");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(view, "view");
        C0367c1.m2063b(window, false);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if ((attributes.flags & Barcode.FORMAT_QR_CODE) != 0 || attributes.width != -2 || attributes.height != -2) {
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
            int iM20230e = statusBarStyle.m20230e(statusBarIsDark);
            int iM20230e2 = navigationBarStyle.m20230e(navigationBarIsDark);
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.addView(new C1105d(viewGroup.getContext(), C7220p.m30218n(new C1102a(2, iM20230e), new C1102a(1, iM20230e2), new C1102a(4, iM20230e2), new C1102a(8, iM20230e2))));
        }
        window.setNavigationBarContrastEnforced(navigationBarStyle.getNightMode() == 0);
        C0394l1 c0394l1 = new C0394l1(window, view);
        c0394l1.m2193d(!statusBarIsDark);
        c0394l1.m2192c(!navigationBarIsDark);
    }
}
