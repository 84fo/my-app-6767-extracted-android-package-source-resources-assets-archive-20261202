package p556xa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p586y8.C13172d;

/* JADX INFO: renamed from: xa.g */
/* JADX INFO: loaded from: classes.dex */
public final class C12818g extends C12812a implements IInterface {
    public C12818g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.appset.internal.IAppSetService");
    }

    /* JADX INFO: renamed from: t2 */
    public final void m49100t2(C13172d c13172d, InterfaceC12817f interfaceC12817f) {
        Parcel parcelM49093r2 = m49093r2();
        C12814c.m49097b(parcelM49093r2, c13172d);
        C12814c.m49098c(parcelM49093r2, interfaceC12817f);
        m49094s2(1, parcelM49093r2);
    }
}
