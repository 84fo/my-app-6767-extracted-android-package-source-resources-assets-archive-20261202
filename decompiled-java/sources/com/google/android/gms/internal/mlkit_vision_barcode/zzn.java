package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class zzn extends AbstractC9975a {
    public static final Parcelable.Creator<zzn> CREATOR = new zzaa();
    public int zza;
    public String zzb;
    public String zzc;
    public String zzd;

    public zzn() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 2, this.zza);
        C9977c.m39933v(parcel, 3, this.zzb, false);
        C9977c.m39933v(parcel, 4, this.zzc, false);
        C9977c.m39933v(parcel, 5, this.zzd, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public zzn(int i10, String str, String str2, String str3) {
        this.zza = i10;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = str3;
    }
}
