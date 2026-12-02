package p563xi;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import bh.C1300q0;
import bh.C1303r0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xi.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lxi/b;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/app/Activity;", "activity", BuildConfig.FLAVOR, "active", BuildConfig.FLAVOR, "b", "(Landroid/app/Activity;Z)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12848b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C12848b f47114a = new C12848b();

    /* JADX INFO: renamed from: c */
    public static final void m49185c(Activity activity, boolean z10) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        new AlertDialog.Builder(activity).setIcon(z10 ? C1300q0.f5366b : C1300q0.f5365a).setTitle(C1303r0.f5509y).setPositiveButton(C1303r0.f5497u, (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: renamed from: b */
    public final void m49186b(@NotNull final Activity activity, final boolean active) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C1336h.m7066a().mo7111G1()) {
            activity.runOnUiThread(new Runnable() { // from class: xi.a
                @Override // java.lang.Runnable
                public final void run() {
                    C12848b.m49185c(activity, active);
                }
            });
        }
    }
}
