package com.google.android.gms.internal.mlkit_vision_face;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: loaded from: classes.dex */
public final class zzi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        int iM39904w2 = 0;
        int iM39904w3 = 0;
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        float fM39900s = -1.0f;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 2:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 3:
                    iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 4:
                    iM39904w3 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 5:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 6:
                    zM39896o2 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 7:
                    fM39900s = C9976b.m39900s(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new zzh(iM39904w, iM39904w2, iM39904w3, zM39896o, zM39896o2, fM39900s);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzh[i10];
    }
}
