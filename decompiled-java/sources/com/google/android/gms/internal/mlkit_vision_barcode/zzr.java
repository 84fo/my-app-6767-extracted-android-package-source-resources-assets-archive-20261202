package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class zzr extends AbstractC9975a {
    public static final Parcelable.Creator<zzr> CREATOR = new zzae();
    public String zza;
    public String zzb;

    public zzr() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 2, this.zza, false);
        C9977c.m39933v(parcel, 3, this.zzb, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public zzr(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }
}
