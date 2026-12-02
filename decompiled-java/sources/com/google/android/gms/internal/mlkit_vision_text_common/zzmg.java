package com.google.android.gms.internal.mlkit_vision_text_common;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzmg implements InterfaceC11371e {
    static final zzmg zza = new zzmg();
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
    private static final C11370d zzl;
    private static final C11370d zzm;
    private static final C11370d zzn;
    private static final C11370d zzo;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("appId");
        zzct zzctVar = new zzct();
        zzctVar.zza(1);
        zzb = bVarM44445a.m44450b(zzctVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("appVersion");
        zzct zzctVar2 = new zzct();
        zzctVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzctVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("firebaseProjectId");
        zzct zzctVar3 = new zzct();
        zzctVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzctVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("mlSdkVersion");
        zzct zzctVar4 = new zzct();
        zzctVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzctVar4.zzb()).m44449a();
        C11370d.b bVarM44445a5 = C11370d.m44445a("tfliteSchemaVersion");
        zzct zzctVar5 = new zzct();
        zzctVar5.zza(5);
        zzf = bVarM44445a5.m44450b(zzctVar5.zzb()).m44449a();
        C11370d.b bVarM44445a6 = C11370d.m44445a("gcmSenderId");
        zzct zzctVar6 = new zzct();
        zzctVar6.zza(6);
        zzg = bVarM44445a6.m44450b(zzctVar6.zzb()).m44449a();
        C11370d.b bVarM44445a7 = C11370d.m44445a("apiKey");
        zzct zzctVar7 = new zzct();
        zzctVar7.zza(7);
        zzh = bVarM44445a7.m44450b(zzctVar7.zzb()).m44449a();
        C11370d.b bVarM44445a8 = C11370d.m44445a("languages");
        zzct zzctVar8 = new zzct();
        zzctVar8.zza(8);
        zzi = bVarM44445a8.m44450b(zzctVar8.zzb()).m44449a();
        C11370d.b bVarM44445a9 = C11370d.m44445a("mlSdkInstanceId");
        zzct zzctVar9 = new zzct();
        zzctVar9.zza(9);
        zzj = bVarM44445a9.m44450b(zzctVar9.zzb()).m44449a();
        C11370d.b bVarM44445a10 = C11370d.m44445a("isClearcutClient");
        zzct zzctVar10 = new zzct();
        zzctVar10.zza(10);
        zzk = bVarM44445a10.m44450b(zzctVar10.zzb()).m44449a();
        C11370d.b bVarM44445a11 = C11370d.m44445a("isStandaloneMlkit");
        zzct zzctVar11 = new zzct();
        zzctVar11.zza(11);
        zzl = bVarM44445a11.m44450b(zzctVar11.zzb()).m44449a();
        C11370d.b bVarM44445a12 = C11370d.m44445a("isJsonLogging");
        zzct zzctVar12 = new zzct();
        zzctVar12.zza(12);
        zzm = bVarM44445a12.m44450b(zzctVar12.zzb()).m44449a();
        C11370d.b bVarM44445a13 = C11370d.m44445a("buildLevel");
        zzct zzctVar13 = new zzct();
        zzctVar13.zza(13);
        zzn = bVarM44445a13.m44450b(zzctVar13.zzb()).m44449a();
        C11370d.b bVarM44445a14 = C11370d.m44445a("optionalModuleVersion");
        zzct zzctVar14 = new zzct();
        zzctVar14.zza(14);
        zzo = bVarM44445a14.m44450b(zzctVar14.zzb()).m44449a();
    }

    private zzmg() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzst zzstVar = (zzst) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzstVar.zzg());
        interfaceC11372f2.add(zzc, zzstVar.zzh());
        interfaceC11372f2.add(zzd, (Object) null);
        interfaceC11372f2.add(zze, zzstVar.zzj());
        interfaceC11372f2.add(zzf, zzstVar.zzk());
        interfaceC11372f2.add(zzg, (Object) null);
        interfaceC11372f2.add(zzh, (Object) null);
        interfaceC11372f2.add(zzi, zzstVar.zza());
        interfaceC11372f2.add(zzj, zzstVar.zzi());
        interfaceC11372f2.add(zzk, zzstVar.zzb());
        interfaceC11372f2.add(zzl, zzstVar.zzd());
        interfaceC11372f2.add(zzm, zzstVar.zzc());
        interfaceC11372f2.add(zzn, zzstVar.zze());
        interfaceC11372f2.add(zzo, zzstVar.zzf());
    }
}
