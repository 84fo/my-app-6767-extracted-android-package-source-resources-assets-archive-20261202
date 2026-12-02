package com.google.android.gms.internal.mlkit_vision_face;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class zzpc extends AbstractC9975a {
    public static final Parcelable.Creator<zzpc> CREATOR = new zzpd();
    private final int zza;
    private final PointF zzb;

    public zzpc(int i10, PointF pointF) {
        this.zza = i10;
        this.zzb = pointF;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.zza);
        C9977c.m39931t(parcel, 2, this.zzb, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public final int zza() {
        return this.zza;
    }

    public final PointF zzb() {
        return this.zzb;
    }
}
