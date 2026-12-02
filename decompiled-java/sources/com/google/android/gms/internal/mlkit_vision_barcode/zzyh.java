package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: loaded from: classes.dex */
public final class zzyh implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        zzxw zzxwVar = null;
        String strM39889h = null;
        String strM39889h2 = null;
        zzxx[] zzxxVarArr = null;
        zzxu[] zzxuVarArr = null;
        String[] strArrM39890i = null;
        zzxp[] zzxpVarArr = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    zzxwVar = (zzxw) C9976b.m39888g(parcel, iM39902u, zzxw.CREATOR);
                    break;
                case 2:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 3:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    zzxxVarArr = (zzxx[]) C9976b.m39892k(parcel, iM39902u, zzxx.CREATOR);
                    break;
                case 5:
                    zzxuVarArr = (zzxu[]) C9976b.m39892k(parcel, iM39902u, zzxu.CREATOR);
                    break;
                case 6:
                    strArrM39890i = C9976b.m39890i(parcel, iM39902u);
                    break;
                case 7:
                    zzxpVarArr = (zzxp[]) C9976b.m39892k(parcel, iM39902u, zzxp.CREATOR);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new zzxs(zzxwVar, strM39889h, strM39889h2, zzxxVarArr, zzxuVarArr, strArrM39890i, zzxpVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzxs[i10];
    }
}
