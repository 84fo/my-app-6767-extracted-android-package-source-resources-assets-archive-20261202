package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: loaded from: classes.dex */
public final class zzs implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        boolean zM39896o = false;
        zzn[] zznVarArr = null;
        zzf zzfVar = null;
        zzf zzfVar2 = null;
        String strM39889h = null;
        String strM39889h2 = null;
        float fM39900s = 0.0f;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 2:
                    zznVarArr = (zzn[]) C9976b.m39892k(parcel, iM39902u, zzn.CREATOR);
                    break;
                case 3:
                    zzfVar = (zzf) C9976b.m39888g(parcel, iM39902u, zzf.CREATOR);
                    break;
                case 4:
                    zzfVar2 = (zzf) C9976b.m39888g(parcel, iM39902u, zzf.CREATOR);
                    break;
                case 5:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 6:
                    fM39900s = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 7:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 8:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new zzr(zznVarArr, zzfVar, zzfVar2, strM39889h, fM39900s, strM39889h2, zM39896o);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzr[i10];
    }
}
