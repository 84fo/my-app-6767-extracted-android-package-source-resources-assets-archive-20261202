package com.google.android.gms.internal.mlkit_vision_face;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class zzh extends AbstractC9975a {
    public static final Parcelable.Creator<zzh> CREATOR = new zzi();
    public int zza;
    public int zzb;
    public int zzc;
    public boolean zzd;
    public boolean zze;
    public float zzf;

    public zzh() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 2, this.zza);
        C9977c.m39925n(parcel, 3, this.zzb);
        C9977c.m39925n(parcel, 4, this.zzc);
        C9977c.m39914c(parcel, 5, this.zzd);
        C9977c.m39914c(parcel, 6, this.zze);
        C9977c.m39922k(parcel, 7, this.zzf);
        C9977c.m39913b(parcel, iM39912a);
    }

    public zzh(int i10, int i11, int i12, boolean z10, boolean z11, float f10) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
        this.zzd = z10;
        this.zze = z11;
        this.zzf = f10;
    }
}
