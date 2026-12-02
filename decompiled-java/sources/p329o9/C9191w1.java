package p329o9;

import android.os.IBinder;
import android.os.Parcel;
import p101eb.C4158a;
import p617z9.InterfaceC13762a;

/* JADX INFO: renamed from: o9.w1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9191w1 extends C4158a implements InterfaceC9197y1 {
    public C9191w1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // p329o9.InterfaceC9197y1
    public final InterfaceC13762a zzd() {
        Parcel parcelM20542r2 = m20542r2(1, m20543s2());
        InterfaceC13762a interfaceC13762aM52294s2 = InterfaceC13762a.a.m52294s2(parcelM20542r2.readStrongBinder());
        parcelM20542r2.recycle();
        return interfaceC13762aM52294s2;
    }

    @Override // p329o9.InterfaceC9197y1
    public final int zze() {
        Parcel parcelM20542r2 = m20542r2(2, m20543s2());
        int i10 = parcelM20542r2.readInt();
        parcelM20542r2.recycle();
        return i10;
    }
}
