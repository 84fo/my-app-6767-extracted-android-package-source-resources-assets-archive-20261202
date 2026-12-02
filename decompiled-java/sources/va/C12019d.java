package va;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: va.d */
/* JADX INFO: loaded from: classes.dex */
public final class C12019d extends C12016a implements InterfaceC12021f {
    public C12019d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // va.InterfaceC12021f
    /* JADX INFO: renamed from: D */
    public final boolean mo46581D(boolean z10) {
        Parcel parcelM46577r2 = m46577r2();
        C12018c.m46579a(parcelM46577r2, true);
        Parcel parcelM46578s2 = m46578s2(2, parcelM46577r2);
        boolean zM46580b = C12018c.m46580b(parcelM46578s2);
        parcelM46578s2.recycle();
        return zM46580b;
    }

    @Override // va.InterfaceC12021f
    public final String zzc() {
        Parcel parcelM46578s2 = m46578s2(1, m46577r2());
        String string = parcelM46578s2.readString();
        parcelM46578s2.recycle();
        return string;
    }
}
