package com.google.android.gms.internal.mlkit_vision_text_common;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzid implements InterfaceC11371e {
    static final zzid zza = new zzid();
    private static final C11370d zzb;
    private static final C11370d zzc;
    private static final C11370d zzd;
    private static final C11370d zze;
    private static final C11370d zzf;
    private static final C11370d zzg;
    private static final C11370d zzh;
    private static final C11370d zzi;
    private static final C11370d zzj;
    private static final C11370d zzk;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("durationMs");
        zzct zzctVar = new zzct();
        zzctVar.zza(1);
        zzb = bVarM44445a.m44450b(zzctVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("errorCode");
        zzct zzctVar2 = new zzct();
        zzctVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzctVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("isColdCall");
        zzct zzctVar3 = new zzct();
        zzctVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzctVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("autoManageModelOnBackground");
        zzct zzctVar4 = new zzct();
        zzctVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzctVar4.zzb()).m44449a();
        C11370d.b bVarM44445a5 = C11370d.m44445a("autoManageModelOnLowMemory");
        zzct zzctVar5 = new zzct();
        zzctVar5.zza(5);
        zzf = bVarM44445a5.m44450b(zzctVar5.zzb()).m44449a();
        C11370d.b bVarM44445a6 = C11370d.m44445a("isNnApiEnabled");
        zzct zzctVar6 = new zzct();
        zzctVar6.zza(6);
        zzg = bVarM44445a6.m44450b(zzctVar6.zzb()).m44449a();
        C11370d.b bVarM44445a7 = C11370d.m44445a("eventsCount");
        zzct zzctVar7 = new zzct();
        zzctVar7.zza(7);
        zzh = bVarM44445a7.m44450b(zzctVar7.zzb()).m44449a();
        C11370d.b bVarM44445a8 = C11370d.m44445a("otherErrors");
        zzct zzctVar8 = new zzct();
        zzctVar8.zza(8);
        zzi = bVarM44445a8.m44450b(zzctVar8.zzb()).m44449a();
        C11370d.b bVarM44445a9 = C11370d.m44445a("remoteConfigValueForAcceleration");
        zzct zzctVar9 = new zzct();
        zzctVar9.zza(9);
        zzj = bVarM44445a9.m44450b(zzctVar9.zzb()).m44449a();
        C11370d.b bVarM44445a10 = C11370d.m44445a("isAccelerated");
        zzct zzctVar10 = new zzct();
        zzctVar10.zza(10);
        zzk = bVarM44445a10.m44450b(zzctVar10.zzb()).m44449a();
    }

    private zzid() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzoj zzojVar = (zzoj) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzojVar.zze());
        interfaceC11372f2.add(zzc, zzojVar.zza());
        interfaceC11372f2.add(zzd, zzojVar.zzd());
        interfaceC11372f2.add(zze, zzojVar.zzb());
        interfaceC11372f2.add(zzf, zzojVar.zzc());
        interfaceC11372f2.add(zzg, (Object) null);
        interfaceC11372f2.add(zzh, (Object) null);
        interfaceC11372f2.add(zzi, (Object) null);
        interfaceC11372f2.add(zzj, (Object) null);
        interfaceC11372f2.add(zzk, (Object) null);
    }
}
