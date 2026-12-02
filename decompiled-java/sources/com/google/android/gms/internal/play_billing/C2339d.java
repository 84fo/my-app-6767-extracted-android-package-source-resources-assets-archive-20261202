package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2339d extends C2372g implements InterfaceC2361f {
    public C2339d(IBinder iBinder) {
        super(iBinder, "com.android.vending.billing.IInAppBillingService");
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2361f
    /* JADX INFO: renamed from: G1 */
    public final void mo11722G1(int i10, String str, Bundle bundle, InterfaceC2328c interfaceC2328c) {
        Parcel parcelM11794r2 = m11794r2();
        parcelM11794r2.writeInt(25);
        parcelM11794r2.writeString(str);
        C2394i.m11846b(parcelM11794r2, bundle);
        C2394i.m11847c(parcelM11794r2, interfaceC2328c);
        m11796t2(2101, parcelM11794r2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2361f
    /* JADX INFO: renamed from: S */
    public final int mo11723S(int i10, String str, String str2) {
        Parcel parcelM11794r2 = m11794r2();
        parcelM11794r2.writeInt(i10);
        parcelM11794r2.writeString(str);
        parcelM11794r2.writeString(str2);
        Parcel parcelM11795s2 = m11795s2(1, parcelM11794r2);
        int i11 = parcelM11795s2.readInt();
        parcelM11795s2.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2361f
    /* JADX INFO: renamed from: U */
    public final Bundle mo11724U(int i10, String str, String str2, String str3) {
        Parcel parcelM11794r2 = m11794r2();
        parcelM11794r2.writeInt(3);
        parcelM11794r2.writeString(str);
        parcelM11794r2.writeString(str2);
        parcelM11794r2.writeString(str3);
        Parcel parcelM11795s2 = m11795s2(4, parcelM11794r2);
        Bundle bundle = (Bundle) C2394i.m11845a(parcelM11795s2, Bundle.CREATOR);
        parcelM11795s2.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2361f
    /* JADX INFO: renamed from: U0 */
    public final Bundle mo11725U0(int i10, String str, String str2, Bundle bundle) {
        Parcel parcelM11794r2 = m11794r2();
        parcelM11794r2.writeInt(9);
        parcelM11794r2.writeString(str);
        parcelM11794r2.writeString(str2);
        C2394i.m11846b(parcelM11794r2, bundle);
        Parcel parcelM11795s2 = m11795s2(12, parcelM11794r2);
        Bundle bundle2 = (Bundle) C2394i.m11845a(parcelM11795s2, Bundle.CREATOR);
        parcelM11795s2.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2361f
    /* JADX INFO: renamed from: a2 */
    public final int mo11726a2(int i10, String str, String str2, Bundle bundle) {
        Parcel parcelM11794r2 = m11794r2();
        parcelM11794r2.writeInt(i10);
        parcelM11794r2.writeString(str);
        parcelM11794r2.writeString(str2);
        C2394i.m11846b(parcelM11794r2, bundle);
        Parcel parcelM11795s2 = m11795s2(10, parcelM11794r2);
        int i11 = parcelM11795s2.readInt();
        parcelM11795s2.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2361f
    /* JADX INFO: renamed from: b2 */
    public final Bundle mo11727b2(int i10, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel parcelM11794r2 = m11794r2();
        parcelM11794r2.writeInt(i10);
        parcelM11794r2.writeString(str);
        parcelM11794r2.writeString(str2);
        C2394i.m11846b(parcelM11794r2, bundle);
        C2394i.m11846b(parcelM11794r2, bundle2);
        Parcel parcelM11795s2 = m11795s2(901, parcelM11794r2);
        Bundle bundle3 = (Bundle) C2394i.m11845a(parcelM11795s2, Bundle.CREATOR);
        parcelM11795s2.recycle();
        return bundle3;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2361f
    /* JADX INFO: renamed from: m0 */
    public final Bundle mo11728m0(int i10, String str, String str2, String str3, String str4, Bundle bundle) {
        Parcel parcelM11794r2 = m11794r2();
        parcelM11794r2.writeInt(i10);
        parcelM11794r2.writeString(str);
        parcelM11794r2.writeString(str2);
        parcelM11794r2.writeString(str3);
        parcelM11794r2.writeString(null);
        C2394i.m11846b(parcelM11794r2, bundle);
        Parcel parcelM11795s2 = m11795s2(8, parcelM11794r2);
        Bundle bundle2 = (Bundle) C2394i.m11845a(parcelM11795s2, Bundle.CREATOR);
        parcelM11795s2.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2361f
    /* JADX INFO: renamed from: n1 */
    public final Bundle mo11729n1(int i10, String str, String str2, String str3, String str4) {
        Parcel parcelM11794r2 = m11794r2();
        parcelM11794r2.writeInt(3);
        parcelM11794r2.writeString(str);
        parcelM11794r2.writeString(str2);
        parcelM11794r2.writeString(str3);
        parcelM11794r2.writeString(null);
        Parcel parcelM11795s2 = m11795s2(3, parcelM11794r2);
        Bundle bundle = (Bundle) C2394i.m11845a(parcelM11795s2, Bundle.CREATOR);
        parcelM11795s2.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2361f
    /* JADX INFO: renamed from: o2 */
    public final Bundle mo11730o2(int i10, String str, String str2, Bundle bundle) {
        Parcel parcelM11794r2 = m11794r2();
        parcelM11794r2.writeInt(9);
        parcelM11794r2.writeString(str);
        parcelM11794r2.writeString(str2);
        C2394i.m11846b(parcelM11794r2, bundle);
        Parcel parcelM11795s2 = m11795s2(902, parcelM11794r2);
        Bundle bundle2 = (Bundle) C2394i.m11845a(parcelM11795s2, Bundle.CREATOR);
        parcelM11795s2.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2361f
    /* JADX INFO: renamed from: w */
    public final int mo11731w(int i10, String str, String str2) {
        Parcel parcelM11794r2 = m11794r2();
        parcelM11794r2.writeInt(3);
        parcelM11794r2.writeString(str);
        parcelM11794r2.writeString(str2);
        Parcel parcelM11795s2 = m11795s2(5, parcelM11794r2);
        int i11 = parcelM11795s2.readInt();
        parcelM11795s2.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2361f
    /* JADX INFO: renamed from: z0 */
    public final Bundle mo11732z0(int i10, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelM11794r2 = m11794r2();
        parcelM11794r2.writeInt(i10);
        parcelM11794r2.writeString(str);
        parcelM11794r2.writeString(str2);
        parcelM11794r2.writeString(str3);
        C2394i.m11846b(parcelM11794r2, bundle);
        Parcel parcelM11795s2 = m11795s2(11, parcelM11794r2);
        Bundle bundle2 = (Bundle) C2394i.m11845a(parcelM11795s2, Bundle.CREATOR);
        parcelM11795s2.recycle();
        return bundle2;
    }
}
