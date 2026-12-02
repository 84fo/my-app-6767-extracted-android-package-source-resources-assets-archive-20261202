package p227jr;

import android.content.Context;
import android.graphics.Color;
import android.view.Window;
import androidx.core.graphics.C0339c;
import androidx.core.view.C0394l1;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p204j.ActivityC6690b;
import p571xq.C12928g;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jr.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000b*\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Ljr/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "controlNavigationBar", "controlStatusBar", "<init>", "(ZZ)V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "backgroundColor", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;I)V", "Landroid/view/Window;", "b", "(Landroid/view/Window;I)V", "Z", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6913a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean controlNavigationBar;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean controlStatusBar;

    public C6913a(boolean z10, boolean z11) {
        this.controlNavigationBar = z10;
        this.controlStatusBar = z11;
    }

    /* JADX INFO: renamed from: a */
    public final void m29014a(@NotNull Context context, int backgroundColor) {
        Window window;
        Intrinsics.checkNotNullParameter(context, "context");
        ActivityC6690b activityC6690bM49496a = C12928g.m49496a(context);
        if (activityC6690bM49496a == null || (window = activityC6690bM49496a.getWindow()) == null) {
            return;
        }
        m29015b(window, backgroundColor);
    }

    /* JADX INFO: renamed from: b */
    public final void m29015b(Window window, int i10) {
        int iRgb = Color.rgb(Color.red(i10), Color.green(i10), Color.blue(i10));
        double dM1916d = C0339c.m1916d(-1, iRgb);
        double dM1916d2 = C0339c.m1916d(-16777216, iRgb);
        C0394l1 c0394l1 = new C0394l1(window, window.getDecorView());
        if (this.controlNavigationBar) {
            c0394l1.m2192c(dM1916d < dM1916d2);
        }
        if (this.controlStatusBar) {
            c0394l1.m2193d(dM1916d < dM1916d2);
        }
    }
}
