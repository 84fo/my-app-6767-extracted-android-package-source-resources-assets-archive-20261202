package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class zzl extends AbstractC9975a {
    public static final Parcelable.Creator<zzl> CREATOR = new zzy();
    public zzp zza;
    public String zzb;
    public String zzc;
    public zzq[] zzd;
    public zzn[] zze;
    public String[] zzf;
    public zzi[] zzg;

    public zzl() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 2, this.zza, i10, false);
        C9977c.m39933v(parcel, 3, this.zzb, false);
        C9977c.m39933v(parcel, 4, this.zzc, false);
        C9977c.m39936y(parcel, 5, this.zzd, i10, false);
        C9977c.m39936y(parcel, 6, this.zze, i10, false);
        C9977c.m39934w(parcel, 7, this.zzf, false);
        C9977c.m39936y(parcel, 8, this.zzg, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public zzl(zzp zzpVar, String str, String str2, zzq[] zzqVarArr, zzn[] zznVarArr, String[] strArr, zzi[] zziVarArr) {
        this.zza = zzpVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zzqVarArr;
        this.zze = zznVarArr;
        this.zzf = strArr;
        this.zzg = zziVarArr;
    }
}
