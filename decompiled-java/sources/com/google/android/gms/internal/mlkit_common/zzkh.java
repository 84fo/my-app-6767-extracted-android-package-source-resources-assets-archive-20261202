package com.google.android.gms.internal.mlkit_common;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzkh implements InterfaceC11371e {
    static final zzkh zza = new zzkh();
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
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        zzb = bVarM44445a.m44450b(zzayVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("appVersion");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzayVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("firebaseProjectId");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzayVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("mlSdkVersion");
        zzay zzayVar4 = new zzay();
        zzayVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzayVar4.zzb()).m44449a();
        C11370d.b bVarM44445a5 = C11370d.m44445a("tfliteSchemaVersion");
        zzay zzayVar5 = new zzay();
        zzayVar5.zza(5);
        zzf = bVarM44445a5.m44450b(zzayVar5.zzb()).m44449a();
        C11370d.b bVarM44445a6 = C11370d.m44445a("gcmSenderId");
        zzay zzayVar6 = new zzay();
        zzayVar6.zza(6);
        zzg = bVarM44445a6.m44450b(zzayVar6.zzb()).m44449a();
        C11370d.b bVarM44445a7 = C11370d.m44445a("apiKey");
        zzay zzayVar7 = new zzay();
        zzayVar7.zza(7);
        zzh = bVarM44445a7.m44450b(zzayVar7.zzb()).m44449a();
        C11370d.b bVarM44445a8 = C11370d.m44445a("languages");
        zzay zzayVar8 = new zzay();
        zzayVar8.zza(8);
        zzi = bVarM44445a8.m44450b(zzayVar8.zzb()).m44449a();
        C11370d.b bVarM44445a9 = C11370d.m44445a("mlSdkInstanceId");
        zzay zzayVar9 = new zzay();
        zzayVar9.zza(9);
        zzj = bVarM44445a9.m44450b(zzayVar9.zzb()).m44449a();
        C11370d.b bVarM44445a10 = C11370d.m44445a("isClearcutClient");
        zzay zzayVar10 = new zzay();
        zzayVar10.zza(10);
        zzk = bVarM44445a10.m44450b(zzayVar10.zzb()).m44449a();
        C11370d.b bVarM44445a11 = C11370d.m44445a("isStandaloneMlkit");
        zzay zzayVar11 = new zzay();
        zzayVar11.zza(11);
        zzl = bVarM44445a11.m44450b(zzayVar11.zzb()).m44449a();
        C11370d.b bVarM44445a12 = C11370d.m44445a("isJsonLogging");
        zzay zzayVar12 = new zzay();
        zzayVar12.zza(12);
        zzm = bVarM44445a12.m44450b(zzayVar12.zzb()).m44449a();
        C11370d.b bVarM44445a13 = C11370d.m44445a("buildLevel");
        zzay zzayVar13 = new zzay();
        zzayVar13.zza(13);
        zzn = bVarM44445a13.m44450b(zzayVar13.zzb()).m44449a();
        C11370d.b bVarM44445a14 = C11370d.m44445a("optionalModuleVersion");
        zzay zzayVar14 = new zzay();
        zzayVar14.zza(14);
        zzo = bVarM44445a14.m44450b(zzayVar14.zzb()).m44449a();
    }

    private zzkh() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzqv zzqvVar = (zzqv) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzqvVar.zzg());
        interfaceC11372f2.add(zzc, zzqvVar.zzh());
        interfaceC11372f2.add(zzd, (Object) null);
        interfaceC11372f2.add(zze, zzqvVar.zzj());
        interfaceC11372f2.add(zzf, zzqvVar.zzk());
        interfaceC11372f2.add(zzg, (Object) null);
        interfaceC11372f2.add(zzh, (Object) null);
        interfaceC11372f2.add(zzi, zzqvVar.zza());
        interfaceC11372f2.add(zzj, zzqvVar.zzi());
        interfaceC11372f2.add(zzk, zzqvVar.zzb());
        interfaceC11372f2.add(zzl, zzqvVar.zzd());
        interfaceC11372f2.add(zzm, zzqvVar.zzc());
        interfaceC11372f2.add(zzn, zzqvVar.zze());
        interfaceC11372f2.add(zzo, zzqvVar.zzf());
    }
}
