package com.google.android.gms.internal.mlkit_vision_barcode;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzlf implements InterfaceC11371e {
    static final zzlf zza = new zzlf();
    private static final C11370d zzb;
    private static final C11370d zzc;
    private static final C11370d zzd;
    private static final C11370d zze;
    private static final C11370d zzf;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("inferenceCommonLogEvent");
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(1);
        zzb = bVarM44445a.m44450b(zzfaVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("options");
        zzfa zzfaVar2 = new zzfa();
        zzfaVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzfaVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("detectedBarcodeFormats");
        zzfa zzfaVar3 = new zzfa();
        zzfaVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzfaVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("detectedBarcodeValueTypes");
        zzfa zzfaVar4 = new zzfa();
        zzfaVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzfaVar4.zzb()).m44449a();
        C11370d.b bVarM44445a5 = C11370d.m44445a("imageInfo");
        zzfa zzfaVar5 = new zzfa();
        zzfaVar5.zza(5);
        zzf = bVarM44445a5.m44450b(zzfaVar5.zzb()).m44449a();
    }

    private zzlf() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzrr zzrrVar = (zzrr) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzrrVar.zzd());
        interfaceC11372f2.add(zzc, zzrrVar.zze());
        interfaceC11372f2.add(zzd, zzrrVar.zza());
        interfaceC11372f2.add(zze, zzrrVar.zzb());
        interfaceC11372f2.add(zzf, zzrrVar.zzc());
    }
}
