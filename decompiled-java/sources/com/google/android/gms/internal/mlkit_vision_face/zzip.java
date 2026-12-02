package com.google.android.gms.internal.mlkit_vision_face;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzip implements InterfaceC11371e {
    static final zzip zza = new zzip();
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
        zzcq zzcqVar = new zzcq();
        zzcqVar.zza(1);
        zzb = bVarM44445a.m44450b(zzcqVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("appVersion");
        zzcq zzcqVar2 = new zzcq();
        zzcqVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzcqVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("firebaseProjectId");
        zzcq zzcqVar3 = new zzcq();
        zzcqVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzcqVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("mlSdkVersion");
        zzcq zzcqVar4 = new zzcq();
        zzcqVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzcqVar4.zzb()).m44449a();
        C11370d.b bVarM44445a5 = C11370d.m44445a("tfliteSchemaVersion");
        zzcq zzcqVar5 = new zzcq();
        zzcqVar5.zza(5);
        zzf = bVarM44445a5.m44450b(zzcqVar5.zzb()).m44449a();
        C11370d.b bVarM44445a6 = C11370d.m44445a("gcmSenderId");
        zzcq zzcqVar6 = new zzcq();
        zzcqVar6.zza(6);
        zzg = bVarM44445a6.m44450b(zzcqVar6.zzb()).m44449a();
        C11370d.b bVarM44445a7 = C11370d.m44445a("apiKey");
        zzcq zzcqVar7 = new zzcq();
        zzcqVar7.zza(7);
        zzh = bVarM44445a7.m44450b(zzcqVar7.zzb()).m44449a();
        C11370d.b bVarM44445a8 = C11370d.m44445a("languages");
        zzcq zzcqVar8 = new zzcq();
        zzcqVar8.zza(8);
        zzi = bVarM44445a8.m44450b(zzcqVar8.zzb()).m44449a();
        C11370d.b bVarM44445a9 = C11370d.m44445a("mlSdkInstanceId");
        zzcq zzcqVar9 = new zzcq();
        zzcqVar9.zza(9);
        zzj = bVarM44445a9.m44450b(zzcqVar9.zzb()).m44449a();
        C11370d.b bVarM44445a10 = C11370d.m44445a("isClearcutClient");
        zzcq zzcqVar10 = new zzcq();
        zzcqVar10.zza(10);
        zzk = bVarM44445a10.m44450b(zzcqVar10.zzb()).m44449a();
        C11370d.b bVarM44445a11 = C11370d.m44445a("isStandaloneMlkit");
        zzcq zzcqVar11 = new zzcq();
        zzcqVar11.zza(11);
        zzl = bVarM44445a11.m44450b(zzcqVar11.zzb()).m44449a();
        C11370d.b bVarM44445a12 = C11370d.m44445a("isJsonLogging");
        zzcq zzcqVar12 = new zzcq();
        zzcqVar12.zza(12);
        zzm = bVarM44445a12.m44450b(zzcqVar12.zzb()).m44449a();
        C11370d.b bVarM44445a13 = C11370d.m44445a("buildLevel");
        zzcq zzcqVar13 = new zzcq();
        zzcqVar13.zza(13);
        zzn = bVarM44445a13.m44450b(zzcqVar13.zzb()).m44449a();
        C11370d.b bVarM44445a14 = C11370d.m44445a("optionalModuleVersion");
        zzcq zzcqVar14 = new zzcq();
        zzcqVar14.zza(14);
        zzo = bVarM44445a14.m44450b(zzcqVar14.zzb()).m44449a();
    }

    private zzip() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzmv zzmvVar = (zzmv) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzmvVar.zzg());
        interfaceC11372f2.add(zzc, zzmvVar.zzh());
        interfaceC11372f2.add(zzd, (Object) null);
        interfaceC11372f2.add(zze, zzmvVar.zzj());
        interfaceC11372f2.add(zzf, zzmvVar.zzk());
        interfaceC11372f2.add(zzg, (Object) null);
        interfaceC11372f2.add(zzh, (Object) null);
        interfaceC11372f2.add(zzi, zzmvVar.zza());
        interfaceC11372f2.add(zzj, zzmvVar.zzi());
        interfaceC11372f2.add(zzk, zzmvVar.zzb());
        interfaceC11372f2.add(zzl, zzmvVar.zzd());
        interfaceC11372f2.add(zzm, zzmvVar.zzc());
        interfaceC11372f2.add(zzn, zzmvVar.zze());
        interfaceC11372f2.add(zzo, zzmvVar.zzf());
    }
}
