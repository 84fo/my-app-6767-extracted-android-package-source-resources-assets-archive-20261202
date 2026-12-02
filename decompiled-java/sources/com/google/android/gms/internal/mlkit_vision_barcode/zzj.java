package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class zzj extends AbstractC9975a {
    public static final Parcelable.Creator<zzj> CREATOR = new zzw();
    public int zza;
    public int zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public boolean zzg;
    public String zzh;

    public zzj() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 2, this.zza);
        C9977c.m39925n(parcel, 3, this.zzb);
        C9977c.m39925n(parcel, 4, this.zzc);
        C9977c.m39925n(parcel, 5, this.zzd);
        C9977c.m39925n(parcel, 6, this.zze);
        C9977c.m39925n(parcel, 7, this.zzf);
        C9977c.m39914c(parcel, 8, this.zzg);
        C9977c.m39933v(parcel, 9, this.zzh, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public zzj(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, String str) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
        this.zzd = i13;
        this.zze = i14;
        this.zzf = i15;
        this.zzg = z10;
        this.zzh = str;
    }
}
