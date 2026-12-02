package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p617z9.InterfaceC13762a;

/* JADX INFO: loaded from: classes.dex */
public final class zzaj extends zza implements IInterface {
    public zzaj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
    }

    public final void zzd() {
        zzc(3, zza());
    }

    public final zzu[] zze(InterfaceC13762a interfaceC13762a, zzan zzanVar) {
        Parcel parcelZza = zza();
        zzc.zzb(parcelZza, interfaceC13762a);
        zzc.zza(parcelZza, zzanVar);
        Parcel parcelZzb = zzb(1, parcelZza);
        zzu[] zzuVarArr = (zzu[]) parcelZzb.createTypedArray(zzu.CREATOR);
        parcelZzb.recycle();
        return zzuVarArr;
    }

    public final zzu[] zzf(InterfaceC13762a interfaceC13762a, zzan zzanVar) {
        Parcel parcelZza = zza();
        zzc.zzb(parcelZza, interfaceC13762a);
        zzc.zza(parcelZza, zzanVar);
        Parcel parcelZzb = zzb(2, parcelZza);
        zzu[] zzuVarArr = (zzu[]) parcelZzb.createTypedArray(zzu.CREATOR);
        parcelZzb.recycle();
        return zzuVarArr;
    }
}
