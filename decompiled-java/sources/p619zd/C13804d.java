package p619zd;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: zd.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C13804d extends C13801a implements InterfaceC13806f {
    public C13804d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p619zd.InterfaceC13806f
    /* JADX INFO: renamed from: x0 */
    public final void mo52324x0(String str, Bundle bundle, InterfaceC13808h interfaceC13808h) {
        Parcel parcelM52321r2 = m52321r2();
        parcelM52321r2.writeString(str);
        int i10 = C13803c.f50218a;
        parcelM52321r2.writeInt(1);
        bundle.writeToParcel(parcelM52321r2, 0);
        parcelM52321r2.writeStrongBinder(interfaceC13808h);
        m52322s2(2, parcelM52321r2);
    }
}
