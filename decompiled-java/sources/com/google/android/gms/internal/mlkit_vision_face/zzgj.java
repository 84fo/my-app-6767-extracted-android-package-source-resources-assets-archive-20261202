package com.google.android.gms.internal.mlkit_vision_face;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzgj implements InterfaceC11371e {
    static final zzgj zza = new zzgj();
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
        zzcq zzcqVar = new zzcq();
        zzcqVar.zza(1);
        zzb = bVarM44445a.m44450b(zzcqVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("errorCode");
        zzcq zzcqVar2 = new zzcq();
        zzcqVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzcqVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("isColdCall");
        zzcq zzcqVar3 = new zzcq();
        zzcqVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzcqVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("autoManageModelOnBackground");
        zzcq zzcqVar4 = new zzcq();
        zzcqVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzcqVar4.zzb()).m44449a();
        C11370d.b bVarM44445a5 = C11370d.m44445a("autoManageModelOnLowMemory");
        zzcq zzcqVar5 = new zzcq();
        zzcqVar5.zza(5);
        zzf = bVarM44445a5.m44450b(zzcqVar5.zzb()).m44449a();
        C11370d.b bVarM44445a6 = C11370d.m44445a("isNnApiEnabled");
        zzcq zzcqVar6 = new zzcq();
        zzcqVar6.zza(6);
        zzg = bVarM44445a6.m44450b(zzcqVar6.zzb()).m44449a();
        C11370d.b bVarM44445a7 = C11370d.m44445a("eventsCount");
        zzcq zzcqVar7 = new zzcq();
        zzcqVar7.zza(7);
        zzh = bVarM44445a7.m44450b(zzcqVar7.zzb()).m44449a();
        C11370d.b bVarM44445a8 = C11370d.m44445a("otherErrors");
        zzcq zzcqVar8 = new zzcq();
        zzcqVar8.zza(8);
        zzi = bVarM44445a8.m44450b(zzcqVar8.zzb()).m44449a();
        C11370d.b bVarM44445a9 = C11370d.m44445a("remoteConfigValueForAcceleration");
        zzcq zzcqVar9 = new zzcq();
        zzcqVar9.zza(9);
        zzj = bVarM44445a9.m44450b(zzcqVar9.zzb()).m44449a();
        C11370d.b bVarM44445a10 = C11370d.m44445a("isAccelerated");
        zzcq zzcqVar10 = new zzcq();
        zzcqVar10.zza(10);
        zzk = bVarM44445a10.m44450b(zzcqVar10.zzb()).m44449a();
    }

    private zzgj() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzkl zzklVar = (zzkl) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzklVar.zze());
        interfaceC11372f2.add(zzc, zzklVar.zza());
        interfaceC11372f2.add(zzd, zzklVar.zzd());
        interfaceC11372f2.add(zze, zzklVar.zzb());
        interfaceC11372f2.add(zzf, zzklVar.zzc());
        interfaceC11372f2.add(zzg, (Object) null);
        interfaceC11372f2.add(zzh, (Object) null);
        interfaceC11372f2.add(zzi, (Object) null);
        interfaceC11372f2.add(zzj, (Object) null);
        interfaceC11372f2.add(zzk, (Object) null);
    }
}
