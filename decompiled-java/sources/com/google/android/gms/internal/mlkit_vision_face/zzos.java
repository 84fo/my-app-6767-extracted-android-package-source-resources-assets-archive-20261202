package com.google.android.gms.internal.mlkit_vision_face;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class zzos extends AbstractC9975a {
    public static final Parcelable.Creator<zzos> CREATOR = new zzot();
    private final int zza;
    private final List zzb;

    public zzos(int i10, List list) {
        this.zza = i10;
        this.zzb = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.zza);
        C9977c.m39937z(parcel, 2, this.zzb, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public final int zza() {
        return this.zza;
    }

    public final List zzb() {
        return this.zzb;
    }
}
