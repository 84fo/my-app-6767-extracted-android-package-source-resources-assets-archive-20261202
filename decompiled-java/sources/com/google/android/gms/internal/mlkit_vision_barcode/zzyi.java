package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: loaded from: classes.dex */
public final class zzyi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        String strM39889h2 = null;
        String strM39889h3 = null;
        String strM39889h4 = null;
        String strM39889h5 = null;
        String strM39889h6 = null;
        String strM39889h7 = null;
        String strM39889h8 = null;
        String strM39889h9 = null;
        String strM39889h10 = null;
        String strM39889h11 = null;
        String strM39889h12 = null;
        String strM39889h13 = null;
        String strM39889h14 = null;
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
                    strM39889h6 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 7:
                    strM39889h7 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 8:
                    strM39889h8 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 9:
                    strM39889h9 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 10:
                    strM39889h10 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 11:
                    strM39889h11 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 12:
                    strM39889h12 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 13:
                    strM39889h13 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 14:
                    strM39889h14 = C9976b.m39889h(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new zzxt(strM39889h, strM39889h2, strM39889h3, strM39889h4, strM39889h5, strM39889h6, strM39889h7, strM39889h8, strM39889h9, strM39889h10, strM39889h11, strM39889h12, strM39889h13, strM39889h14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzxt[i10];
    }
}
