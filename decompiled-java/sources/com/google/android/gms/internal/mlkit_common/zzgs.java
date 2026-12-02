package com.google.android.gms.internal.mlkit_common;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzgs implements InterfaceC11371e {
    static final zzgs zza = new zzgs();
    private static final C11370d zzb;
    private static final C11370d zzc;
    private static final C11370d zzd;
    private static final C11370d zze;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("modelInfo");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        zzb = bVarM44445a.m44450b(zzayVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("initialDownloadConditions");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzayVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("updateDownloadConditions");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzayVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("isModelUpdateEnabled");
        zzay zzayVar4 = new zzay();
        zzayVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzayVar4.zzb()).m44449a();
    }

    private zzgs() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, ((zznl) obj).zza());
        interfaceC11372f2.add(zzc, (Object) null);
        interfaceC11372f2.add(zzd, (Object) null);
        interfaceC11372f2.add(zze, (Object) null);
    }
}
