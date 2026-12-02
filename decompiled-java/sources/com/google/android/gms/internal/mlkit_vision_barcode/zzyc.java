package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: loaded from: classes.dex */
public final class zzyc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        String strM39889h2 = null;
        byte[] bArrM39884c = null;
        Point[] pointArr = null;
        zzxu zzxuVar = null;
        zzxx zzxxVar = null;
        zzxy zzxyVar = null;
        zzya zzyaVar = null;
        zzxz zzxzVar = null;
        zzxv zzxvVar = null;
        zzxr zzxrVar = null;
        zzxs zzxsVar = null;
        zzxt zzxtVar = null;
        int iM39904w = 0;
        int iM39904w2 = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 2:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 3:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    bArrM39884c = C9976b.m39884c(parcel, iM39902u);
                    break;
                case 5:
                    pointArr = (Point[]) C9976b.m39892k(parcel, iM39902u, Point.CREATOR);
                    break;
                case 6:
                    iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 7:
                    zzxuVar = (zzxu) C9976b.m39888g(parcel, iM39902u, zzxu.CREATOR);
                    break;
                case 8:
                    zzxxVar = (zzxx) C9976b.m39888g(parcel, iM39902u, zzxx.CREATOR);
                    break;
                case 9:
                    zzxyVar = (zzxy) C9976b.m39888g(parcel, iM39902u, zzxy.CREATOR);
                    break;
                case 10:
                    zzyaVar = (zzya) C9976b.m39888g(parcel, iM39902u, zzya.CREATOR);
                    break;
                case 11:
                    zzxzVar = (zzxz) C9976b.m39888g(parcel, iM39902u, zzxz.CREATOR);
                    break;
                case 12:
                    zzxvVar = (zzxv) C9976b.m39888g(parcel, iM39902u, zzxv.CREATOR);
                    break;
                case 13:
                    zzxrVar = (zzxr) C9976b.m39888g(parcel, iM39902u, zzxr.CREATOR);
                    break;
                case 14:
                    zzxsVar = (zzxs) C9976b.m39888g(parcel, iM39902u, zzxs.CREATOR);
                    break;
                case 15:
                    zzxtVar = (zzxt) C9976b.m39888g(parcel, iM39902u, zzxt.CREATOR);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new zzyb(iM39904w, strM39889h, strM39889h2, bArrM39884c, pointArr, iM39904w2, zzxuVar, zzxxVar, zzxyVar, zzyaVar, zzxzVar, zzxvVar, zzxrVar, zzxsVar, zzxtVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzyb[i10];
    }
}
