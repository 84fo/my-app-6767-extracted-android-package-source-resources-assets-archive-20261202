package p337oh;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import androidx.appcompat.app.DialogInterfaceC0220a;
import bh.C1303r0;
import com.github.luben.zstd.BuildConfig;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: oh.h */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00000\u0000*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Landroidx/appcompat/app/a;", BuildConfig.FLAVOR, "d", "(Landroidx/appcompat/app/a;)V", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "e", "(Landroid/content/Context;)Landroidx/appcompat/app/a;", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9694h {
    /* JADX INFO: renamed from: d */
    public static final void m38884d(DialogInterfaceC0220a dialogInterfaceC0220a) {
        if (dialogInterfaceC0220a.isShowing()) {
            dialogInterfaceC0220a.dismiss();
        }
    }

    /* JADX INFO: renamed from: e */
    public static final DialogInterfaceC0220a m38885e(Context context) {
        return new DialogInterfaceC0220a.a(context).m787d(false).m790g(C1303r0.f5467k).m795l(new DialogInterface.OnKeyListener() { // from class: oh.g
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                return C9694h.m38886f(dialogInterface, i10, keyEvent);
            }
        }).m801r();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m38886f(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        return i10 == 4;
    }
}
