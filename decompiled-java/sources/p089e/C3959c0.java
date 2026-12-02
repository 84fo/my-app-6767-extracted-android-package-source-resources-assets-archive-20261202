package p089e;

import android.view.Window;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e.c0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0013\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Le/c0;", "Le/b0;", "<init>", "()V", "Landroid/view/Window;", "window", BuildConfig.FLAVOR, "b", "(Landroid/view/Window;)V", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public class C3959c0 extends C3957b0 {
    @Override // p089e.C3955a0, p089e.AbstractC3963e0, p089e.InterfaceC3965f0
    /* JADX INFO: renamed from: b */
    public void mo20132b(@NotNull Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        window.getAttributes().layoutInDisplayCutoutMode = 3;
    }
}
