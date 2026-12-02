package uk;

import android.content.res.Configuration;
import android.view.KeyEvent;
import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.NativeGLInterface;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: uk.h */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u001a"}, m29992d2 = {"Luk/h;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/res/Configuration;", "configuration", BuildConfig.FLAVOR, "c", "(Landroid/content/res/Configuration;)V", "newConfig", "d", "Landroid/view/KeyEvent;", "event", BuildConfig.FLAVOR, "e", "(Landroid/view/KeyEvent;)Z", "f", BuildConfig.FLAVOR, "keyCode", "a", "(I)Z", "value", "b", "Z", "()Z", "hardwareKeyboardDetected", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11753h {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11753h f43053a = new C11753h();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static boolean hardwareKeyboardDetected;

    /* JADX INFO: renamed from: a */
    public final boolean m45542a(int keyCode) {
        return (!hardwareKeyboardDetected || keyCode == 4 || keyCode == 25 || keyCode == 24) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m45543b() {
        return hardwareKeyboardDetected;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    /* JADX INFO: renamed from: c */
    public final void m45544c(@NotNull Configuration configuration) {
        boolean z10;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        if (configuration.keyboard == 2) {
            z10 = configuration.hardKeyboardHidden == 1;
        }
        hardwareKeyboardDetected = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    /* JADX INFO: renamed from: d */
    public final void m45545d(@NotNull Configuration newConfig) {
        boolean z10;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (newConfig.keyboard == 2) {
            z10 = newConfig.hardKeyboardHidden == 1;
        }
        hardwareKeyboardDetected = z10;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m45546e(@NotNull KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!m45542a(event.getKeyCode())) {
            return false;
        }
        NativeGLInterface.nativePassKeyEvent(true, event.getScanCode(), event.getKeyCode(), event.getRepeatCount() > 0);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m45547f(@NotNull KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!m45542a(event.getKeyCode())) {
            return false;
        }
        NativeGLInterface.nativePassKeyEvent(false, event.getScanCode(), event.getKeyCode(), event.getRepeatCount() > 0);
        return true;
    }
}
