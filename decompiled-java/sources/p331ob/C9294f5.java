package p331ob;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.C2088o0;
import com.google.android.gms.internal.measurement.C2124q0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ob.f5 */
/* JADX INFO: loaded from: classes.dex */
public final class C9294f5 extends C2088o0 implements InterfaceC9345i5 {
    public C9294f5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: F1 */
    public final void mo37720F1(C9339i c9339i, C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9339i);
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        m11022t2(12, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: G */
    public final void mo37721G(C9236bf c9236bf, C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9236bf);
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        m11022t2(2, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: H */
    public final void mo37722H(C9338hf c9338hf, Bundle bundle, InterfaceC9395l5 interfaceC9395l5) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        C2124q0.m11084c(parcelM11021s2, bundle);
        C2124q0.m11085d(parcelM11021s2, interfaceC9395l5);
        m11022t2(31, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: H0 */
    public final void mo37723H0(C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        m11022t2(6, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: I0 */
    public final void mo37724I0(C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        m11022t2(26, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: L */
    public final List mo37725L(String str, String str2, String str3) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeString(null);
        parcelM11021s2.writeString(str2);
        parcelM11021s2.writeString(str3);
        Parcel parcelM11020r2 = m11020r2(17, parcelM11021s2);
        ArrayList arrayListCreateTypedArrayList = parcelM11020r2.createTypedArrayList(C9339i.CREATOR);
        parcelM11020r2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: L1 */
    public final void mo37726L1(Bundle bundle, C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, bundle);
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        m11022t2(19, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: O */
    public final void mo37727O(C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        m11022t2(20, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: V1 */
    public final byte[] mo37728V1(C9340i0 c9340i0, String str) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9340i0);
        parcelM11021s2.writeString(str);
        Parcel parcelM11020r2 = m11020r2(9, parcelM11021s2);
        byte[] bArrCreateByteArray = parcelM11020r2.createByteArray();
        parcelM11020r2.recycle();
        return bArrCreateByteArray;
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: Y */
    public final C9457p mo37729Y(C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        Parcel parcelM11020r2 = m11020r2(21, parcelM11021s2);
        C9457p c9457p = (C9457p) C2124q0.m11083b(parcelM11020r2, C9457p.CREATOR);
        parcelM11020r2.recycle();
        return c9457p;
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: Y0 */
    public final String mo37730Y0(C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        Parcel parcelM11020r2 = m11020r2(11, parcelM11021s2);
        String string = parcelM11020r2.readString();
        parcelM11020r2.recycle();
        return string;
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: d0 */
    public final void mo37731d0(C9338hf c9338hf, C9305g c9305g) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        C2124q0.m11084c(parcelM11021s2, c9305g);
        m11022t2(30, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: d1 */
    public final void mo37732d1(long j10, String str, String str2, String str3) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeLong(j10);
        parcelM11021s2.writeString(str);
        parcelM11021s2.writeString(str2);
        parcelM11021s2.writeString(str3);
        m11022t2(10, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: i0 */
    public final void mo37733i0(C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        m11022t2(4, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: l1 */
    public final List mo37734l1(String str, String str2, C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeString(str);
        parcelM11021s2.writeString(str2);
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        Parcel parcelM11020r2 = m11020r2(16, parcelM11021s2);
        ArrayList arrayListCreateTypedArrayList = parcelM11020r2.createTypedArrayList(C9339i.CREATOR);
        parcelM11020r2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: o */
    public final List mo37735o(String str, String str2, String str3, boolean z10) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeString(null);
        parcelM11021s2.writeString(str2);
        parcelM11021s2.writeString(str3);
        ClassLoader classLoader = C2124q0.f8827a;
        parcelM11021s2.writeInt(z10 ? 1 : 0);
        Parcel parcelM11020r2 = m11020r2(15, parcelM11021s2);
        ArrayList arrayListCreateTypedArrayList = parcelM11020r2.createTypedArrayList(C9236bf.CREATOR);
        parcelM11020r2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: q */
    public final void mo37736q(C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        m11022t2(27, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: t0 */
    public final void mo37737t0(C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        m11022t2(25, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: v */
    public final void mo37738v(C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        m11022t2(18, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: x1 */
    public final List mo37739x1(String str, String str2, boolean z10, C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeString(str);
        parcelM11021s2.writeString(str2);
        ClassLoader classLoader = C2124q0.f8827a;
        parcelM11021s2.writeInt(z10 ? 1 : 0);
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        Parcel parcelM11020r2 = m11020r2(14, parcelM11021s2);
        ArrayList arrayListCreateTypedArrayList = parcelM11020r2.createTypedArrayList(C9236bf.CREATOR);
        parcelM11020r2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: y */
    public final void mo37740y(C9338hf c9338hf, C9252ce c9252ce, InterfaceC9446o5 interfaceC9446o5) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        C2124q0.m11084c(parcelM11021s2, c9252ce);
        C2124q0.m11085d(parcelM11021s2, interfaceC9446o5);
        m11022t2(29, parcelM11021s2);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: y1 */
    public final void mo37741y1(C9340i0 c9340i0, C9338hf c9338hf) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9340i0);
        C2124q0.m11084c(parcelM11021s2, c9338hf);
        m11022t2(1, parcelM11021s2);
    }
}
