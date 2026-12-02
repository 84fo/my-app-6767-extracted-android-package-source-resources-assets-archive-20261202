package com.google.android.gms.internal.mlkit_vision_face;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class zzf extends AbstractC9975a {
    public static final Parcelable.Creator<zzf> CREATOR = new zzg();
    public final int zza;
    public final int zzb;
    public final float zzc;
    public final float zzd;
    public final float zze;
    public final float zzf;
    public final float zzg;
    public final float zzh;
    public final float zzi;
    public final zzn[] zzj;
    public final float zzk;
    public final float zzl;
    public final float zzm;
    public final zzd[] zzn;
    public final float zzo;

    public zzf(int i10, int i11, float f10, float f11, float f12, float f13, float f14, float f15, float f16, zzn[] zznVarArr, float f17, float f18, float f19, zzd[] zzdVarArr, float f20) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = f10;
        this.zzd = f11;
        this.zze = f12;
        this.zzf = f13;
        this.zzg = f14;
        this.zzh = f15;
        this.zzi = f16;
        this.zzj = zznVarArr;
        this.zzk = f17;
        this.zzl = f18;
        this.zzm = f19;
        this.zzn = zzdVarArr;
        this.zzo = f20;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.zza);
        C9977c.m39925n(parcel, 2, this.zzb);
        C9977c.m39922k(parcel, 3, this.zzc);
        C9977c.m39922k(parcel, 4, this.zzd);
        C9977c.m39922k(parcel, 5, this.zze);
        C9977c.m39922k(parcel, 6, this.zzf);
        C9977c.m39922k(parcel, 7, this.zzg);
        C9977c.m39922k(parcel, 8, this.zzh);
        C9977c.m39936y(parcel, 9, this.zzj, i10, false);
        C9977c.m39922k(parcel, 10, this.zzk);
        C9977c.m39922k(parcel, 11, this.zzl);
        C9977c.m39922k(parcel, 12, this.zzm);
        C9977c.m39936y(parcel, 13, this.zzn, i10, false);
        C9977c.m39922k(parcel, 14, this.zzi);
        C9977c.m39922k(parcel, 15, this.zzo);
        C9977c.m39913b(parcel, iM39912a);
    }
}
