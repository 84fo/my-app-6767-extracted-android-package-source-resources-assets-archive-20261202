package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class zzf extends AbstractC9975a {
    public static final Parcelable.Creator<zzf> CREATOR = new zzg();
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final float zze;

    public zzf(int i10, int i11, int i12, int i13, float f10) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
        this.zzd = i13;
        this.zze = f10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zza;
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 2, i11);
        C9977c.m39925n(parcel, 3, this.zzb);
        C9977c.m39925n(parcel, 4, this.zzc);
        C9977c.m39925n(parcel, 5, this.zzd);
        C9977c.m39922k(parcel, 6, this.zze);
        C9977c.m39913b(parcel, iM39912a);
    }
}
