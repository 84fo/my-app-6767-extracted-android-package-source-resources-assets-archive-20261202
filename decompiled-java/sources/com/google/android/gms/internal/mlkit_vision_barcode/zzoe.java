package com.google.android.gms.internal.mlkit_vision_barcode;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzoe implements InterfaceC11371e {
    static final zzoe zza = new zzoe();
    private static final C11370d zzb;
    private static final C11370d zzc;
    private static final C11370d zzd;
    private static final C11370d zze;
    private static final C11370d zzf;
    private static final C11370d zzg;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("appName");
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(1);
        zzb = bVarM44445a.m44450b(zzfaVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("sessionId");
        zzfa zzfaVar2 = new zzfa();
        zzfaVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzfaVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("startZoomLevel");
        zzfa zzfaVar3 = new zzfa();
        zzfaVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzfaVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("endZoomLevel");
        zzfa zzfaVar4 = new zzfa();
        zzfaVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzfaVar4.zzb()).m44449a();
        C11370d.b bVarM44445a5 = C11370d.m44445a("durationMs");
        zzfa zzfaVar5 = new zzfa();
        zzfaVar5.zza(5);
        zzf = bVarM44445a5.m44450b(zzfaVar5.zzb()).m44449a();
        C11370d.b bVarM44445a6 = C11370d.m44445a("predictedArea");
        zzfa zzfaVar6 = new zzfa();
        zzfaVar6.zza(6);
        zzg = bVarM44445a6.m44450b(zzfaVar6.zzb()).m44449a();
    }

    private zzoe() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzut zzutVar = (zzut) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzutVar.zze());
        interfaceC11372f2.add(zzc, zzutVar.zzf());
        interfaceC11372f2.add(zzd, zzutVar.zzc());
        interfaceC11372f2.add(zze, zzutVar.zzb());
        interfaceC11372f2.add(zzf, zzutVar.zzd());
        interfaceC11372f2.add(zzg, zzutVar.zza());
    }
}
