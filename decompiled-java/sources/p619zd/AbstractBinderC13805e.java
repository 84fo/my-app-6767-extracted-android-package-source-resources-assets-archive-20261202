package p619zd;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: zd.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC13805e extends BinderC13802b implements InterfaceC13806f {
    /* JADX INFO: renamed from: s2 */
    public static InterfaceC13806f m52325s2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC13806f ? (InterfaceC13806f) iInterfaceQueryLocalInterface : new C13804d(iBinder);
    }
}
