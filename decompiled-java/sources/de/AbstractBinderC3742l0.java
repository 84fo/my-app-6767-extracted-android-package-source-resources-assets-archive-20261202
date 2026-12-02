package de;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: renamed from: de.l0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC3742l0 extends BinderC3731h1 implements InterfaceC3745m0 {
    public AbstractBinderC3742l0() {
        super("com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceCallback");
    }

    @Override // de.BinderC3731h1
    /* JADX INFO: renamed from: r2 */
    public final boolean mo19326r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 2:
                int i12 = parcel.readInt();
                Bundle bundle = (Bundle) C3734i1.m19330a(parcel, Bundle.CREATOR);
                C3734i1.m19331b(parcel);
                mo8335j0(i12, bundle);
                return true;
            case 3:
                int i13 = parcel.readInt();
                Bundle bundle2 = (Bundle) C3734i1.m19330a(parcel, Bundle.CREATOR);
                C3734i1.m19331b(parcel);
                mo8337V(i13, bundle2);
                return true;
            case 4:
                int i14 = parcel.readInt();
                Bundle bundle3 = (Bundle) C3734i1.m19330a(parcel, Bundle.CREATOR);
                C3734i1.m19331b(parcel);
                mo8340i(i14, bundle3);
                return true;
            case 5:
                int i15 = parcel.readInt();
                Bundle bundle4 = (Bundle) C3734i1.m19330a(parcel, Bundle.CREATOR);
                C3734i1.m19331b(parcel);
                mo8336A0(i15, bundle4);
                return true;
            case 6:
                Bundle bundle5 = (Bundle) C3734i1.m19330a(parcel, Bundle.CREATOR);
                C3734i1.m19331b(parcel);
                mo8339g0(bundle5);
                return true;
            case 7:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                C3734i1.m19331b(parcel);
                mo8344s(arrayListCreateTypedArrayList);
                return true;
            case 8:
                Bundle bundle6 = (Bundle) C3734i1.m19330a(parcel, Bundle.CREATOR);
                C3734i1.m19331b(parcel);
                mo8333Z0(bundle6);
                return true;
            case 9:
                Bundle bundle7 = (Bundle) C3734i1.m19330a(parcel, Bundle.CREATOR);
                C3734i1.m19331b(parcel);
                mo8324z1(bundle7);
                return true;
            case 10:
                Bundle bundle8 = (Bundle) C3734i1.m19330a(parcel, Bundle.CREATOR);
                C3734i1.m19331b(parcel);
                mo8338X(bundle8);
                return true;
            case 11:
                Bundle bundle9 = (Bundle) C3734i1.m19330a(parcel, Bundle.CREATOR);
                C3734i1.m19331b(parcel);
                mo8343r0(bundle9);
                return true;
            case 12:
                Bundle bundle10 = (Bundle) C3734i1.m19330a(parcel, Bundle.CREATOR);
                C3734i1.m19331b(parcel);
                mo8342m1(bundle10);
                return true;
            case 13:
                Bundle bundle11 = (Bundle) C3734i1.m19330a(parcel, Bundle.CREATOR);
                C3734i1.m19331b(parcel);
                mo8341j(bundle11);
                return true;
            default:
                return false;
        }
    }
}
