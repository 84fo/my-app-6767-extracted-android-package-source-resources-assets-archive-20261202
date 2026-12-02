package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class zzk extends AbstractC9975a {
    public static final Parcelable.Creator<zzk> CREATOR = new zzx();
    public String zza;
    public String zzb;
    public String zzc;
    public String zzd;
    public String zze;
    public zzj zzf;
    public zzj zzg;

    public zzk() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, this.zza, false);
        C9977c.m39933v(parcel, 3, this.zzb, false);
        C9977c.m39933v(parcel, 4, this.zzc, false);
        C9977c.m39933v(parcel, 5, this.zzd, false);
        C9977c.m39933v(parcel, 6, this.zze, false);
        C9977c.m39931t(parcel, 7, this.zzf, i10, false);
        C9977c.m39931t(parcel, 8, this.zzg, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public zzk(String str, String str2, String str3, String str4, String str5, zzj zzjVar, zzj zzjVar2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = str5;
        this.zzf = zzjVar;
        this.zzg = zzjVar2;
    }
}
