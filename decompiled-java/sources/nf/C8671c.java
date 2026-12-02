package nf;

import android.os.IBinder;
import android.os.Parcel;
import p291m9.InterfaceC7924g;
import p527wa.C12521a;
import p527wa.C12565x;

/* JADX INFO: renamed from: nf.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8671c extends C12521a implements InterfaceC8673e {
    public C8671c(IBinder iBinder) {
        super(iBinder, "com.google.firebase.appindexing.internal.IAppIndexingService");
    }

    @Override // nf.InterfaceC8673e
    /* JADX INFO: renamed from: i2 */
    public final C8669a mo35608i2(InterfaceC7924g interfaceC7924g, C8675g c8675g) {
        Parcel parcelM48085r2 = m48085r2();
        C12565x.m48119d(parcelM48085r2, interfaceC7924g);
        C12565x.m48118c(parcelM48085r2, c8675g);
        Parcel parcelM48086s2 = m48086s2(8, parcelM48085r2);
        C8669a c8669a = (C8669a) C12565x.m48116a(parcelM48086s2, C8669a.CREATOR);
        parcelM48086s2.recycle();
        return c8669a;
    }
}
