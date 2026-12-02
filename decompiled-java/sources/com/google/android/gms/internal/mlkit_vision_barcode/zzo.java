package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class zzo extends AbstractC9975a {
    public static final Parcelable.Creator<zzo> CREATOR = new zzab();
    public double zza;
    public double zzb;

    public zzo() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39920i(parcel, 2, this.zza);
        C9977c.m39920i(parcel, 3, this.zzb);
        C9977c.m39913b(parcel, iM39912a);
    }

    public zzo(double d10, double d11) {
        this.zza = d10;
        this.zzb = d11;
    }
}
