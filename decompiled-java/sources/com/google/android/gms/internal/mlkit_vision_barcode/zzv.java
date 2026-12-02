package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.common.MlKitException;
import p361p9.C9976b;

/* JADX INFO: loaded from: classes.dex */
public final class zzv implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        double dM39898q = 0.0d;
        int iM39904w = 0;
        int iM39904w2 = 0;
        boolean zM39896o = false;
        String strM39889h = null;
        String strM39889h2 = null;
        Point[] pointArr = null;
        zzn zznVar = null;
        zzq zzqVar = null;
        zzr zzrVar = null;
        zzt zztVar = null;
        zzs zzsVar = null;
        zzo zzoVar = null;
        zzk zzkVar = null;
        zzl zzlVar = null;
        zzm zzmVar = null;
        byte[] bArrM39884c = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 2:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 3:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 5:
                    iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 6:
                    pointArr = (Point[]) C9976b.m39892k(parcel, iM39902u, Point.CREATOR);
                    break;
                case 7:
                    zznVar = (zzn) C9976b.m39888g(parcel, iM39902u, zzn.CREATOR);
                    break;
                case 8:
                    zzqVar = (zzq) C9976b.m39888g(parcel, iM39902u, zzq.CREATOR);
                    break;
                case 9:
                    zzrVar = (zzr) C9976b.m39888g(parcel, iM39902u, zzr.CREATOR);
                    break;
                case 10:
                    zztVar = (zzt) C9976b.m39888g(parcel, iM39902u, zzt.CREATOR);
                    break;
                case 11:
                    zzsVar = (zzs) C9976b.m39888g(parcel, iM39902u, zzs.CREATOR);
                    break;
                case 12:
                    zzoVar = (zzo) C9976b.m39888g(parcel, iM39902u, zzo.CREATOR);
                    break;
                case 13:
                    zzkVar = (zzk) C9976b.m39888g(parcel, iM39902u, zzk.CREATOR);
                    break;
                case 14:
                    zzlVar = (zzl) C9976b.m39888g(parcel, iM39902u, zzl.CREATOR);
                    break;
                case 15:
                    zzmVar = (zzm) C9976b.m39888g(parcel, iM39902u, zzm.CREATOR);
                    break;
                case 16:
                    bArrM39884c = C9976b.m39884c(parcel, iM39902u);
                    break;
                case 17:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    dM39898q = C9976b.m39898q(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new zzu(iM39904w, strM39889h, strM39889h2, iM39904w2, pointArr, zznVar, zzqVar, zzrVar, zztVar, zzsVar, zzoVar, zzkVar, zzlVar, zzmVar, bArrM39884c, zM39896o, dM39898q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzu[i10];
    }
}
