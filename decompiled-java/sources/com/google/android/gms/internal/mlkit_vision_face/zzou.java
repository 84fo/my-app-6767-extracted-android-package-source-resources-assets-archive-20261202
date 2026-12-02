package com.google.android.gms.internal.mlkit_vision_face;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: loaded from: classes.dex */
public final class zzou extends AbstractC9975a {
    public static final Parcelable.Creator<zzou> CREATOR = new zzov();
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final boolean zze;
    private final float zzf;

    public zzou(int i10, int i11, int i12, int i13, boolean z10, float f10) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
        this.zzd = i13;
        this.zze = z10;
        this.zzf = f10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, this.zza);
        C9977c.m39925n(parcel, 2, this.zzb);
        C9977c.m39925n(parcel, 3, this.zzc);
        C9977c.m39925n(parcel, 4, this.zzd);
        C9977c.m39914c(parcel, 5, this.zze);
        C9977c.m39922k(parcel, 6, this.zzf);
        C9977c.m39913b(parcel, iM39912a);
    }
}
