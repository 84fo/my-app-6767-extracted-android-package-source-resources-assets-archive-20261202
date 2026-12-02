package com.google.android.gms.internal.mlkit_vision_face;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: loaded from: classes.dex */
public final class zzg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        int iM39904w2 = 0;
        float fM39900s = 0.0f;
        float fM39900s2 = 0.0f;
        float fM39900s3 = 0.0f;
        float fM39900s4 = 0.0f;
        float fM39900s5 = 0.0f;
        float fM39900s6 = 0.0f;
        float fM39900s7 = 0.0f;
        float fM39900s8 = Float.MAX_VALUE;
        float fM39900s9 = Float.MAX_VALUE;
        float fM39900s10 = Float.MAX_VALUE;
        zzn[] zznVarArr = null;
        zzd[] zzdVarArr = null;
        float fM39900s11 = -1.0f;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 2:
                    iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 3:
                    fM39900s = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 4:
                    fM39900s2 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 5:
                    fM39900s3 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 6:
                    fM39900s4 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 7:
                    fM39900s8 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 8:
                    fM39900s9 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 9:
                    zznVarArr = (zzn[]) C9976b.m39892k(parcel, iM39902u, zzn.CREATOR);
                    break;
                case 10:
                    fM39900s5 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 11:
                    fM39900s6 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 12:
                    fM39900s7 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 13:
                    zzdVarArr = (zzd[]) C9976b.m39892k(parcel, iM39902u, zzd.CREATOR);
                    break;
                case 14:
                    fM39900s10 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 15:
                    fM39900s11 = C9976b.m39900s(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new zzf(iM39904w, iM39904w2, fM39900s, fM39900s2, fM39900s3, fM39900s4, fM39900s8, fM39900s9, fM39900s10, zznVarArr, fM39900s5, fM39900s6, fM39900s7, zzdVarArr, fM39900s11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzf[i10];
    }
}
