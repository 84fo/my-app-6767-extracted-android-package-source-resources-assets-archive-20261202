package p089e;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e.x */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\" \u0010\u000e\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\" \u0010\u0011\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\t\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000b\"\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m29992d2 = {"Le/p;", "Le/u0;", "statusBarStyle", "navigationBarStyle", BuildConfig.FLAVOR, "b", "(Le/p;Le/u0;Le/u0;)V", BuildConfig.FLAVOR, "a", "I", "getDefaultLightScrim", "()I", "getDefaultLightScrim$annotations", "()V", "DefaultLightScrim", "getDefaultDarkScrim", "getDefaultDarkScrim$annotations", "DefaultDarkScrim", "Le/f0;", "c", "Le/f0;", "Impl", "activity"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C4000x {

    /* JADX INFO: renamed from: a */
    public static final int f16891a = Color.argb(230, 255, 255, 255);

    /* JADX INFO: renamed from: b */
    public static final int f16892b = Color.argb(Barcode.FORMAT_ITF, 27, 27, 27);

    /* JADX INFO: renamed from: c */
    @Nullable
    public static InterfaceC3965f0 f16893c;

    /* JADX INFO: renamed from: a */
    public static final void m20249a(@NotNull ActivityC3984p activityC3984p) {
        Intrinsics.checkNotNullParameter(activityC3984p, "<this>");
        m20251c(activityC3984p, null, null, 3, null);
    }

    /* JADX INFO: renamed from: b */
    public static final void m20250b(@NotNull ActivityC3984p activityC3984p, @NotNull C3995u0 statusBarStyle, @NotNull C3995u0 navigationBarStyle) {
        Intrinsics.checkNotNullParameter(activityC3984p, "<this>");
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        Intrinsics.checkNotNullParameter(navigationBarStyle, "navigationBarStyle");
        View decorView = activityC3984p.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        Function1<Resources, Boolean> function1M20227b = statusBarStyle.m20227b();
        Resources resources = decorView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        boolean zBooleanValue = function1M20227b.invoke(resources).booleanValue();
        Function1<Resources, Boolean> function1M20227b2 = navigationBarStyle.m20227b();
        Resources resources2 = decorView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        boolean zBooleanValue2 = function1M20227b2.invoke(resources2).booleanValue();
        InterfaceC3965f0 c3955a0 = f16893c;
        if (c3955a0 == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 35) {
                c3955a0 = new C3961d0();
            } else if (i10 >= 30) {
                c3955a0 = new C3959c0();
            } else if (i10 >= 29) {
                c3955a0 = new C3957b0();
            } else {
                c3955a0 = i10 >= 28 ? new C3955a0() : new C4001y();
            }
            f16893c = c3955a0;
        }
        InterfaceC3965f0 interfaceC3965f0 = c3955a0;
        Window window = activityC3984p.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        interfaceC3965f0.mo20135a(statusBarStyle, navigationBarStyle, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = activityC3984p.getWindow();
        Intrinsics.checkNotNullExpressionValue(window2, "getWindow(...)");
        interfaceC3965f0.mo20132b(window2);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m20251c(ActivityC3984p activityC3984p, C3995u0 c3995u0, C3995u0 c3995u1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c3995u0 = C3995u0.Companion.m20232d(C3995u0.INSTANCE, 0, 0, null, 4, null);
        }
        if ((i10 & 2) != 0) {
            c3995u1 = C3995u0.Companion.m20232d(C3995u0.INSTANCE, f16891a, f16892b, null, 4, null);
        }
        m20250b(activityC3984p, c3995u0, c3995u1);
    }
}
