package com.google.android.gms.internal.mlkit_vision_text_common;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzht implements InterfaceC11371e {
    static final zzht zza = new zzht();
    private static final C11370d zzb;
    private static final C11370d zzc;
    private static final C11370d zzd;
    private static final C11370d zze;
    private static final C11370d zzf;
    private static final C11370d zzg;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("maxMs");
        zzct zzctVar = new zzct();
        zzctVar.zza(1);
        zzb = bVarM44445a.m44450b(zzctVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("minMs");
        zzct zzctVar2 = new zzct();
        zzctVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzctVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("avgMs");
        zzct zzctVar3 = new zzct();
        zzctVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzctVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("firstQuartileMs");
        zzct zzctVar4 = new zzct();
        zzctVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzctVar4.zzb()).m44449a();
        C11370d.b bVarM44445a5 = C11370d.m44445a("medianMs");
        zzct zzctVar5 = new zzct();
        zzctVar5.zza(5);
        zzf = bVarM44445a5.m44450b(zzctVar5.zzb()).m44449a();
        C11370d.b bVarM44445a6 = C11370d.m44445a("thirdQuartileMs");
        zzct zzctVar6 = new zzct();
        zzctVar6.zza(6);
        zzg = bVarM44445a6.m44450b(zzctVar6.zzb()).m44449a();
    }

    private zzht() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zznw zznwVar = (zznw) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zznwVar.zzc());
        interfaceC11372f2.add(zzc, zznwVar.zze());
        interfaceC11372f2.add(zzd, zznwVar.zza());
        interfaceC11372f2.add(zze, zznwVar.zzb());
        interfaceC11372f2.add(zzf, zznwVar.zzd());
        interfaceC11372f2.add(zzg, zznwVar.zzf());
    }
}
