package p011aa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p101eb.C4158a;
import p101eb.C4172o;
import p617z9.InterfaceC13762a;

/* JADX INFO: renamed from: aa.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0147i extends C4158a implements IInterface {
    public C0147i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    /* JADX INFO: renamed from: t2 */
    public final InterfaceC13762a m439t2(InterfaceC13762a interfaceC13762a, String str, int i10, InterfaceC13762a interfaceC13762a2) {
        Parcel parcelM20543s2 = m20543s2();
        C4172o.m20566d(parcelM20543s2, interfaceC13762a);
        parcelM20543s2.writeString(str);
        parcelM20543s2.writeInt(i10);
        C4172o.m20566d(parcelM20543s2, interfaceC13762a2);
        Parcel parcelM20542r2 = m20542r2(2, parcelM20543s2);
        InterfaceC13762a interfaceC13762aM52294s2 = InterfaceC13762a.a.m52294s2(parcelM20542r2.readStrongBinder());
        parcelM20542r2.recycle();
        return interfaceC13762aM52294s2;
    }

    /* JADX INFO: renamed from: u2 */
    public final InterfaceC13762a m440u2(InterfaceC13762a interfaceC13762a, String str, int i10, InterfaceC13762a interfaceC13762a2) {
        Parcel parcelM20543s2 = m20543s2();
        C4172o.m20566d(parcelM20543s2, interfaceC13762a);
        parcelM20543s2.writeString(str);
        parcelM20543s2.writeInt(i10);
        C4172o.m20566d(parcelM20543s2, interfaceC13762a2);
        Parcel parcelM20542r2 = m20542r2(3, parcelM20543s2);
        InterfaceC13762a interfaceC13762aM52294s2 = InterfaceC13762a.a.m52294s2(parcelM20542r2.readStrongBinder());
        parcelM20542r2.recycle();
        return interfaceC13762aM52294s2;
    }
}
