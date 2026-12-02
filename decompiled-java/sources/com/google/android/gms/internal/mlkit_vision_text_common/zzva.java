package com.google.android.gms.internal.mlkit_vision_text_common;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p361p9.C9976b;

/* JADX INFO: loaded from: classes.dex */
public final class zzva implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        Rect rect = null;
        ArrayList arrayListM39893l = null;
        String strM39889h2 = null;
        ArrayList arrayListM39893l2 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 2) {
                rect = (Rect) C9976b.m39888g(parcel, iM39902u, Rect.CREATOR);
            } else if (iM39895n == 3) {
                arrayListM39893l = C9976b.m39893l(parcel, iM39902u, Point.CREATOR);
            } else if (iM39895n == 4) {
                strM39889h2 = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n != 5) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                arrayListM39893l2 = C9976b.m39893l(parcel, iM39902u, zzvd.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new zzuz(strM39889h, rect, arrayListM39893l, strM39889h2, arrayListM39893l2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzuz[i10];
    }
}
