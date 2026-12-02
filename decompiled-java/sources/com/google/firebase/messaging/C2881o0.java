package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: com.google.firebase.messaging.o0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2881o0 implements Parcelable.Creator<C2879n0> {
    /* JADX INFO: renamed from: c */
    public static void m15002c(C2879n0 c2879n0, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39917f(parcel, 2, c2879n0.f11376f, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C2879n0 createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        Bundle bundleM39883b = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            if (C9976b.m39895n(iM39902u) != 2) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                bundleM39883b = C9976b.m39883b(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C2879n0(bundleM39883b);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2879n0[] newArray(int i10) {
        return new C2879n0[i10];
    }
}
