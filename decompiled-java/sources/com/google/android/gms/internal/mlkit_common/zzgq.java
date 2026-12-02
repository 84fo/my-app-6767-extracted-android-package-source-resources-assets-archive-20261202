package com.google.android.gms.internal.mlkit_common;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzgq implements InterfaceC11371e {
    static final zzgq zza = new zzgq();
    private static final C11370d zzb;
    private static final C11370d zzc;
    private static final C11370d zzd;
    private static final C11370d zze;
    private static final C11370d zzf;
    private static final C11370d zzg;
    private static final C11370d zzh;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("options");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        zzb = bVarM44445a.m44450b(zzayVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("roughDownloadDurationMs");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzayVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("errorCode");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzayVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("exactDownloadDurationMs");
        zzay zzayVar4 = new zzay();
        zzayVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzayVar4.zzb()).m44449a();
        C11370d.b bVarM44445a5 = C11370d.m44445a("downloadStatus");
        zzay zzayVar5 = new zzay();
        zzayVar5.zza(5);
        zzf = bVarM44445a5.m44450b(zzayVar5.zzb()).m44449a();
        C11370d.b bVarM44445a6 = C11370d.m44445a("downloadFailureStatus");
        zzay zzayVar6 = new zzay();
        zzayVar6.zza(6);
        zzg = bVarM44445a6.m44450b(zzayVar6.zzb()).m44449a();
        C11370d.b bVarM44445a7 = C11370d.m44445a("mddDownloadErrorCodes");
        zzay zzayVar7 = new zzay();
        zzayVar7.zza(7);
        zzh = bVarM44445a7.m44450b(zzayVar7.zzb()).m44449a();
    }

    private zzgq() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zznc zzncVar = (zznc) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzncVar.zzc());
        interfaceC11372f2.add(zzc, zzncVar.zzf());
        interfaceC11372f2.add(zzd, zzncVar.zza());
        interfaceC11372f2.add(zze, zzncVar.zze());
        interfaceC11372f2.add(zzf, zzncVar.zzb());
        interfaceC11372f2.add(zzg, zzncVar.zzd());
        interfaceC11372f2.add(zzh, (Object) null);
    }
}
