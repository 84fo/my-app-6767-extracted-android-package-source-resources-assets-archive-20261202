package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: loaded from: classes.dex */
public final class zzm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        boolean zM39896o = false;
        int iM39904w2 = 0;
        int iM39904w3 = 0;
        zzr[] zzrVarArr = null;
        zzf zzfVar = null;
        zzf zzfVar2 = null;
        zzf zzfVar3 = null;
        String strM39889h = null;
        String strM39889h2 = null;
        float fM39900s = 0.0f;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 2:
                    zzrVarArr = (zzr[]) C9976b.m39892k(parcel, iM39902u, zzr.CREATOR);
                    break;
                case 3:
                    zzfVar = (zzf) C9976b.m39888g(parcel, iM39902u, zzf.CREATOR);
                    break;
                case 4:
                    zzfVar2 = (zzf) C9976b.m39888g(parcel, iM39902u, zzf.CREATOR);
                    break;
                case 5:
                    zzfVar3 = (zzf) C9976b.m39888g(parcel, iM39902u, zzf.CREATOR);
                    break;
                case 6:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 7:
                    fM39900s = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 8:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 9:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 10:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 11:
                    iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 12:
                    iM39904w3 = C9976b.m39904w(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new zzl(zzrVarArr, zzfVar, zzfVar2, zzfVar3, strM39889h, fM39900s, strM39889h2, iM39904w, zM39896o, iM39904w2, iM39904w3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzl[i10];
    }
}
