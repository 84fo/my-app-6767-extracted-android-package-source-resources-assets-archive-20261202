package gb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: gb.j2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5820j2 extends C5781a implements IInterface {
    public C5820j2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.games.internal.connect.IGamesConnectService");
    }

    /* JADX INFO: renamed from: t2 */
    public final void m26028t2(InterfaceC5816i2 interfaceC5816i2, C5796d2 c5796d2) {
        Parcel parcelM25974r2 = m25974r2();
        C5826l0.m26039d(parcelM25974r2, interfaceC5816i2);
        C5826l0.m26038c(parcelM25974r2, c5796d2);
        m25975s2(2, parcelM25974r2);
    }
}
