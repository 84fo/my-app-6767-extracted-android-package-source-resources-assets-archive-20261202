package com.google.android.gms.internal.mlkit_vision_face;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzhf implements InterfaceC11371e {
    static final zzhf zza = new zzhf();
    private static final C11370d zzb;
    private static final C11370d zzc;
    private static final C11370d zzd;
    private static final C11370d zze;
    private static final C11370d zzf;
    private static final C11370d zzg;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("inferenceCommonLogEvent");
        zzcq zzcqVar = new zzcq();
        zzcqVar.zza(1);
        zzb = bVarM44445a.m44450b(zzcqVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("options");
        zzcq zzcqVar2 = new zzcq();
        zzcqVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzcqVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("imageInfo");
        zzcq zzcqVar3 = new zzcq();
        zzcqVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzcqVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("detectorOptions");
        zzcq zzcqVar4 = new zzcq();
        zzcqVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzcqVar4.zzb()).m44449a();
        C11370d.b bVarM44445a5 = C11370d.m44445a("contourDetectedFaces");
        zzcq zzcqVar5 = new zzcq();
        zzcqVar5.zza(5);
        zzf = bVarM44445a5.m44450b(zzcqVar5.zzb()).m44449a();
        C11370d.b bVarM44445a6 = C11370d.m44445a("nonContourDetectedFaces");
        zzcq zzcqVar6 = new zzcq();
        zzcqVar6.zza(6);
        zzg = bVarM44445a6.m44450b(zzcqVar6.zzb()).m44449a();
    }

    private zzhf() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzll zzllVar = (zzll) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzllVar.zzc());
        interfaceC11372f2.add(zzc, (Object) null);
        interfaceC11372f2.add(zzd, zzllVar.zzb());
        interfaceC11372f2.add(zze, zzllVar.zza());
        interfaceC11372f2.add(zzf, zzllVar.zzd());
        interfaceC11372f2.add(zzg, zzllVar.zze());
    }
}
