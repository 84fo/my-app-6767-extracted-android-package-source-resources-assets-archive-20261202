package p011aa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p101eb.C4158a;
import p101eb.C4172o;
import p617z9.InterfaceC13762a;

/* JADX INFO: renamed from: aa.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0146h extends C4158a implements IInterface {
    public C0146h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    /* JADX INFO: renamed from: t2 */
    public final InterfaceC13762a m432t2(InterfaceC13762a interfaceC13762a, String str, int i10) {
        Parcel parcelM20543s2 = m20543s2();
        C4172o.m20566d(parcelM20543s2, interfaceC13762a);
        parcelM20543s2.writeString(str);
        parcelM20543s2.writeInt(i10);
        Parcel parcelM20542r2 = m20542r2(2, parcelM20543s2);
        InterfaceC13762a interfaceC13762aM52294s2 = InterfaceC13762a.a.m52294s2(parcelM20542r2.readStrongBinder());
        parcelM20542r2.recycle();
        return interfaceC13762aM52294s2;
    }

    /* JADX INFO: renamed from: u2 */
    public final int m433u2(InterfaceC13762a interfaceC13762a, String str, boolean z10) {
        Parcel parcelM20543s2 = m20543s2();
        C4172o.m20566d(parcelM20543s2, interfaceC13762a);
        parcelM20543s2.writeString(str);
        parcelM20543s2.writeInt(z10 ? 1 : 0);
        Parcel parcelM20542r2 = m20542r2(3, parcelM20543s2);
        int i10 = parcelM20542r2.readInt();
        parcelM20542r2.recycle();
        return i10;
    }

    /* JADX INFO: renamed from: v2 */
    public final InterfaceC13762a m434v2(InterfaceC13762a interfaceC13762a, String str, int i10) {
        Parcel parcelM20543s2 = m20543s2();
        C4172o.m20566d(parcelM20543s2, interfaceC13762a);
        parcelM20543s2.writeString(str);
        parcelM20543s2.writeInt(i10);
        Parcel parcelM20542r2 = m20542r2(4, parcelM20543s2);
        InterfaceC13762a interfaceC13762aM52294s2 = InterfaceC13762a.a.m52294s2(parcelM20542r2.readStrongBinder());
        parcelM20542r2.recycle();
        return interfaceC13762aM52294s2;
    }

    /* JADX INFO: renamed from: w2 */
    public final int m435w2(InterfaceC13762a interfaceC13762a, String str, boolean z10) {
        Parcel parcelM20543s2 = m20543s2();
        C4172o.m20566d(parcelM20543s2, interfaceC13762a);
        parcelM20543s2.writeString(str);
        parcelM20543s2.writeInt(z10 ? 1 : 0);
        Parcel parcelM20542r2 = m20542r2(5, parcelM20543s2);
        int i10 = parcelM20542r2.readInt();
        parcelM20542r2.recycle();
        return i10;
    }

    /* JADX INFO: renamed from: x2 */
    public final int m436x2() {
        Parcel parcelM20542r2 = m20542r2(6, m20543s2());
        int i10 = parcelM20542r2.readInt();
        parcelM20542r2.recycle();
        return i10;
    }

    /* JADX INFO: renamed from: y2 */
    public final InterfaceC13762a m437y2(InterfaceC13762a interfaceC13762a, String str, boolean z10, long j10) {
        Parcel parcelM20543s2 = m20543s2();
        C4172o.m20566d(parcelM20543s2, interfaceC13762a);
        parcelM20543s2.writeString(str);
        parcelM20543s2.writeInt(z10 ? 1 : 0);
        parcelM20543s2.writeLong(j10);
        Parcel parcelM20542r2 = m20542r2(7, parcelM20543s2);
        InterfaceC13762a interfaceC13762aM52294s2 = InterfaceC13762a.a.m52294s2(parcelM20542r2.readStrongBinder());
        parcelM20542r2.recycle();
        return interfaceC13762aM52294s2;
    }

    /* JADX INFO: renamed from: z2 */
    public final InterfaceC13762a m438z2(InterfaceC13762a interfaceC13762a, String str, int i10, InterfaceC13762a interfaceC13762a2) {
        Parcel parcelM20543s2 = m20543s2();
        C4172o.m20566d(parcelM20543s2, interfaceC13762a);
        parcelM20543s2.writeString(str);
        parcelM20543s2.writeInt(i10);
        C4172o.m20566d(parcelM20543s2, interfaceC13762a2);
        Parcel parcelM20542r2 = m20542r2(8, parcelM20543s2);
        InterfaceC13762a interfaceC13762aM52294s2 = InterfaceC13762a.a.m52294s2(parcelM20542r2.readStrongBinder());
        parcelM20542r2.recycle();
        return interfaceC13762aM52294s2;
    }
}
