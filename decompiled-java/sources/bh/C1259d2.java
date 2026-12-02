package bh;

import android.content.res.Configuration;
import android.view.Window;
import androidx.core.view.C0367c1;
import androidx.core.view.C0394l1;
import androidx.core.view.WindowInsetsCompat;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: bh.d2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lbh/d2;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/view/Window;", "window", BuildConfig.FLAVOR, "b", "(Landroid/view/Window;)V", "c", "Landroid/content/res/Configuration;", "config", "a", "(Landroid/view/Window;Landroid/content/res/Configuration;)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1259d2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C1259d2 f5148a = new C1259d2();

    /* JADX INFO: renamed from: a */
    public static final void m6830a(@NotNull Window window, @NotNull Configuration config) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.orientation == 2) {
            m6831b(window);
        } else {
            m6832c(window);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6831b(@NotNull Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        C0394l1 c0394l1M2062a = C0367c1.m2062a(window, window.getDecorView());
        Intrinsics.checkNotNullExpressionValue(c0394l1M2062a, "getInsetsController(...)");
        c0394l1M2062a.m2190a(WindowInsetsCompat.Type.systemBars());
        c0394l1M2062a.m2190a(WindowInsetsCompat.Type.displayCutout());
        c0394l1M2062a.m2194e(2);
    }

    /* JADX INFO: renamed from: c */
    public static final void m6832c(@NotNull Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        C0394l1 c0394l1M2062a = C0367c1.m2062a(window, window.getDecorView());
        Intrinsics.checkNotNullExpressionValue(c0394l1M2062a, "getInsetsController(...)");
        c0394l1M2062a.m2195f(WindowInsetsCompat.Type.systemBars());
        c0394l1M2062a.m2195f(WindowInsetsCompat.Type.displayCutout());
    }
}
