package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: loaded from: classes.dex */
public final class zzy implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        zzp zzpVar = null;
        String strM39889h = null;
        String strM39889h2 = null;
        zzq[] zzqVarArr = null;
        zzn[] zznVarArr = null;
        String[] strArrM39890i = null;
        zzi[] zziVarArr = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 2:
                    zzpVar = (zzp) C9976b.m39888g(parcel, iM39902u, zzp.CREATOR);
                    break;
                case 3:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 5:
                    zzqVarArr = (zzq[]) C9976b.m39892k(parcel, iM39902u, zzq.CREATOR);
                    break;
                case 6:
                    zznVarArr = (zzn[]) C9976b.m39892k(parcel, iM39902u, zzn.CREATOR);
                    break;
                case 7:
                    strArrM39890i = C9976b.m39890i(parcel, iM39902u);
                    break;
                case 8:
                    zziVarArr = (zzi[]) C9976b.m39892k(parcel, iM39902u, zzi.CREATOR);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new zzl(zzpVar, strM39889h, strM39889h2, zzqVarArr, zznVarArr, strArrM39890i, zziVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzl[i10];
    }
}
