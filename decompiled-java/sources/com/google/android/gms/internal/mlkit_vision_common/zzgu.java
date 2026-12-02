package com.google.android.gms.internal.mlkit_vision_common;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzgu implements InterfaceC11371e {
    static final zzgu zza = new zzgu();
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
        zzae zzaeVar = new zzae();
        zzaeVar.zza(1);
        zzb = bVarM44445a.m44450b(zzaeVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("appVersion");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzaeVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("firebaseProjectId");
        zzae zzaeVar3 = new zzae();
        zzaeVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzaeVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("mlSdkVersion");
        zzae zzaeVar4 = new zzae();
        zzaeVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzaeVar4.zzb()).m44449a();
        C11370d.b bVarM44445a5 = C11370d.m44445a("tfliteSchemaVersion");
        zzae zzaeVar5 = new zzae();
        zzaeVar5.zza(5);
        zzf = bVarM44445a5.m44450b(zzaeVar5.zzb()).m44449a();
        C11370d.b bVarM44445a6 = C11370d.m44445a("gcmSenderId");
        zzae zzaeVar6 = new zzae();
        zzaeVar6.zza(6);
        zzg = bVarM44445a6.m44450b(zzaeVar6.zzb()).m44449a();
        C11370d.b bVarM44445a7 = C11370d.m44445a("apiKey");
        zzae zzaeVar7 = new zzae();
        zzaeVar7.zza(7);
        zzh = bVarM44445a7.m44450b(zzaeVar7.zzb()).m44449a();
        C11370d.b bVarM44445a8 = C11370d.m44445a("languages");
        zzae zzaeVar8 = new zzae();
        zzaeVar8.zza(8);
        zzi = bVarM44445a8.m44450b(zzaeVar8.zzb()).m44449a();
        C11370d.b bVarM44445a9 = C11370d.m44445a("mlSdkInstanceId");
        zzae zzaeVar9 = new zzae();
        zzaeVar9.zza(9);
        zzj = bVarM44445a9.m44450b(zzaeVar9.zzb()).m44449a();
        C11370d.b bVarM44445a10 = C11370d.m44445a("isClearcutClient");
        zzae zzaeVar10 = new zzae();
        zzaeVar10.zza(10);
        zzk = bVarM44445a10.m44450b(zzaeVar10.zzb()).m44449a();
        C11370d.b bVarM44445a11 = C11370d.m44445a("isStandaloneMlkit");
        zzae zzaeVar11 = new zzae();
        zzaeVar11.zza(11);
        zzl = bVarM44445a11.m44450b(zzaeVar11.zzb()).m44449a();
        C11370d.b bVarM44445a12 = C11370d.m44445a("isJsonLogging");
        zzae zzaeVar12 = new zzae();
        zzaeVar12.zza(12);
        zzm = bVarM44445a12.m44450b(zzaeVar12.zzb()).m44449a();
        C11370d.b bVarM44445a13 = C11370d.m44445a("buildLevel");
        zzae zzaeVar13 = new zzae();
        zzaeVar13.zza(13);
        zzn = bVarM44445a13.m44450b(zzaeVar13.zzb()).m44449a();
        C11370d.b bVarM44445a14 = C11370d.m44445a("optionalModuleVersion");
        zzae zzaeVar14 = new zzae();
        zzaeVar14.zza(14);
        zzo = bVarM44445a14.m44450b(zzaeVar14.zzb()).m44449a();
    }

    private zzgu() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzla zzlaVar = (zzla) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzlaVar.zzg());
        interfaceC11372f2.add(zzc, zzlaVar.zzh());
        interfaceC11372f2.add(zzd, (Object) null);
        interfaceC11372f2.add(zze, zzlaVar.zzj());
        interfaceC11372f2.add(zzf, zzlaVar.zzk());
        interfaceC11372f2.add(zzg, (Object) null);
        interfaceC11372f2.add(zzh, (Object) null);
        interfaceC11372f2.add(zzi, zzlaVar.zza());
        interfaceC11372f2.add(zzj, zzlaVar.zzi());
        interfaceC11372f2.add(zzk, zzlaVar.zzb());
        interfaceC11372f2.add(zzl, zzlaVar.zzd());
        interfaceC11372f2.add(zzm, zzlaVar.zzc());
        interfaceC11372f2.add(zzn, zzlaVar.zze());
        interfaceC11372f2.add(zzo, zzlaVar.zzf());
    }
}
