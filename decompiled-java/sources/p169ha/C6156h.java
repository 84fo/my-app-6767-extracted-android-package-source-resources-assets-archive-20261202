package p169ha;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import gb.C5781a;
import gb.C5826l0;

/* JADX INFO: renamed from: ha.h */
/* JADX INFO: loaded from: classes.dex */
public final class C6156h extends C5781a implements IInterface {
    public C6156h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.games.internal.IGamesService");
    }

    /* JADX INFO: renamed from: t2 */
    public final void m26747t2(InterfaceC6155g interfaceC6155g, long j10) {
        Parcel parcelM25974r2 = m25974r2();
        C5826l0.m26039d(parcelM25974r2, interfaceC6155g);
        parcelM25974r2.writeLong(j10);
        m25975s2(15501, parcelM25974r2);
    }

    /* JADX INFO: renamed from: u2 */
    public final void m26748u2(long j10) {
        Parcel parcelM25974r2 = m25974r2();
        parcelM25974r2.writeLong(j10);
        m25975s2(5001, parcelM25974r2);
    }

    /* JADX INFO: renamed from: v2 */
    public final void m26749v2(InterfaceC6153e interfaceC6153e) {
        Parcel parcelM25974r2 = m25974r2();
        C5826l0.m26039d(parcelM25974r2, interfaceC6153e);
        m25975s2(5002, parcelM25974r2);
    }

    /* JADX INFO: renamed from: w2 */
    public final void m26750w2(IBinder iBinder, Bundle bundle) {
        Parcel parcelM25974r2 = m25974r2();
        parcelM25974r2.writeStrongBinder(iBinder);
        C5826l0.m26038c(parcelM25974r2, bundle);
        m25975s2(5005, parcelM25974r2);
    }

    /* JADX INFO: renamed from: x2 */
    public final void m26751x2() {
        m25975s2(5006, m25974r2());
    }

    /* JADX INFO: renamed from: y2 */
    public final void m26752y2(InterfaceC6153e interfaceC6153e, String str, IBinder iBinder, Bundle bundle) {
        Parcel parcelM25974r2 = m25974r2();
        C5826l0.m26039d(parcelM25974r2, interfaceC6153e);
        parcelM25974r2.writeString(str);
        parcelM25974r2.writeStrongBinder(iBinder);
        C5826l0.m26038c(parcelM25974r2, bundle);
        m25975s2(5024, parcelM25974r2);
    }

    /* JADX INFO: renamed from: z2 */
    public final void m26753z2(InterfaceC6153e interfaceC6153e, boolean z10) {
        Parcel parcelM25974r2 = m25974r2();
        C5826l0.m26039d(parcelM25974r2, interfaceC6153e);
        parcelM25974r2.writeInt(z10 ? 1 : 0);
        m25975s2(6001, parcelM25974r2);
    }
}
