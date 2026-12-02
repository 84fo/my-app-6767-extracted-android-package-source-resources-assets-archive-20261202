package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: loaded from: classes.dex */
public final class zzyg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        String strM39889h2 = null;
        String strM39889h3 = null;
        String strM39889h4 = null;
        String strM39889h5 = null;
        zzxq zzxqVar = null;
        zzxq zzxqVar2 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 2:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 3:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    strM39889h4 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 5:
                    strM39889h5 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 6:
                    zzxqVar = (zzxq) C9976b.m39888g(parcel, iM39902u, zzxq.CREATOR);
                    break;
                case 7:
                    zzxqVar2 = (zzxq) C9976b.m39888g(parcel, iM39902u, zzxq.CREATOR);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new zzxr(strM39889h, strM39889h2, strM39889h3, strM39889h4, strM39889h5, zzxqVar, zzxqVar2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzxr[i10];
    }
}
