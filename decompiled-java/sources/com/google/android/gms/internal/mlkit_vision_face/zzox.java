package com.google.android.gms.internal.mlkit_vision_face;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p361p9.C9976b;

/* JADX INFO: loaded from: classes.dex */
public final class zzox implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        Rect rect = null;
        ArrayList arrayListM39893l = null;
        ArrayList arrayListM39893l2 = null;
        float fM39900s = 0.0f;
        float fM39900s2 = 0.0f;
        float fM39900s3 = 0.0f;
        float fM39900s4 = 0.0f;
        float fM39900s5 = 0.0f;
        float fM39900s6 = 0.0f;
        float fM39900s7 = 0.0f;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 2:
                    rect = (Rect) C9976b.m39888g(parcel, iM39902u, Rect.CREATOR);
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
                    fM39900s5 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 8:
                    fM39900s6 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 9:
                    fM39900s7 = C9976b.m39900s(parcel, iM39902u);
                    break;
                case 10:
                    arrayListM39893l = C9976b.m39893l(parcel, iM39902u, zzpc.CREATOR);
                    break;
                case 11:
                    arrayListM39893l2 = C9976b.m39893l(parcel, iM39902u, zzos.CREATOR);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new zzow(iM39904w, rect, fM39900s, fM39900s2, fM39900s3, fM39900s4, fM39900s5, fM39900s6, fM39900s7, arrayListM39893l, arrayListM39893l2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzow[i10];
    }
}
