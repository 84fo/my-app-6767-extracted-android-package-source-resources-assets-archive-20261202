package com.google.android.gms.internal.mlkit_vision_barcode;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzkk implements InterfaceC11371e {
    static final zzkk zza = new zzkk();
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
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(1);
        zzb = bVarM44445a.m44450b(zzfaVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("errorCode");
        zzfa zzfaVar2 = new zzfa();
        zzfaVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzfaVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("isColdCall");
        zzfa zzfaVar3 = new zzfa();
        zzfaVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzfaVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("autoManageModelOnBackground");
        zzfa zzfaVar4 = new zzfa();
        zzfaVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzfaVar4.zzb()).m44449a();
        C11370d.b bVarM44445a5 = C11370d.m44445a("autoManageModelOnLowMemory");
        zzfa zzfaVar5 = new zzfa();
        zzfaVar5.zza(5);
        zzf = bVarM44445a5.m44450b(zzfaVar5.zzb()).m44449a();
        C11370d.b bVarM44445a6 = C11370d.m44445a("isNnApiEnabled");
        zzfa zzfaVar6 = new zzfa();
        zzfaVar6.zza(6);
        zzg = bVarM44445a6.m44450b(zzfaVar6.zzb()).m44449a();
        C11370d.b bVarM44445a7 = C11370d.m44445a("eventsCount");
        zzfa zzfaVar7 = new zzfa();
        zzfaVar7.zza(7);
        zzh = bVarM44445a7.m44450b(zzfaVar7.zzb()).m44449a();
        C11370d.b bVarM44445a8 = C11370d.m44445a("otherErrors");
        zzfa zzfaVar8 = new zzfa();
        zzfaVar8.zza(8);
        zzi = bVarM44445a8.m44450b(zzfaVar8.zzb()).m44449a();
        C11370d.b bVarM44445a9 = C11370d.m44445a("remoteConfigValueForAcceleration");
        zzfa zzfaVar9 = new zzfa();
        zzfaVar9.zza(9);
        zzj = bVarM44445a9.m44450b(zzfaVar9.zzb()).m44449a();
        C11370d.b bVarM44445a10 = C11370d.m44445a("isAccelerated");
        zzfa zzfaVar10 = new zzfa();
        zzfaVar10.zza(10);
        zzk = bVarM44445a10.m44450b(zzfaVar10.zzb()).m44449a();
    }

    private zzkk() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzqq zzqqVar = (zzqq) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzqqVar.zze());
        interfaceC11372f2.add(zzc, zzqqVar.zza());
        interfaceC11372f2.add(zzd, zzqqVar.zzd());
        interfaceC11372f2.add(zze, zzqqVar.zzb());
        interfaceC11372f2.add(zzf, zzqqVar.zzc());
        interfaceC11372f2.add(zzg, (Object) null);
        interfaceC11372f2.add(zzh, (Object) null);
        interfaceC11372f2.add(zzi, (Object) null);
        interfaceC11372f2.add(zzj, (Object) null);
        interfaceC11372f2.add(zzk, (Object) null);
    }
}
