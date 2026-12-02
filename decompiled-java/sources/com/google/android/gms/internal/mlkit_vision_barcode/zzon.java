package com.google.android.gms.internal.mlkit_vision_barcode;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzon implements InterfaceC11371e {
    static final zzon zza = new zzon();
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
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(1);
        zzb = bVarM44445a.m44450b(zzfaVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("appVersion");
        zzfa zzfaVar2 = new zzfa();
        zzfaVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzfaVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("firebaseProjectId");
        zzfa zzfaVar3 = new zzfa();
        zzfaVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzfaVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("mlSdkVersion");
        zzfa zzfaVar4 = new zzfa();
        zzfaVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzfaVar4.zzb()).m44449a();
        C11370d.b bVarM44445a5 = C11370d.m44445a("tfliteSchemaVersion");
        zzfa zzfaVar5 = new zzfa();
        zzfaVar5.zza(5);
        zzf = bVarM44445a5.m44450b(zzfaVar5.zzb()).m44449a();
        C11370d.b bVarM44445a6 = C11370d.m44445a("gcmSenderId");
        zzfa zzfaVar6 = new zzfa();
        zzfaVar6.zza(6);
        zzg = bVarM44445a6.m44450b(zzfaVar6.zzb()).m44449a();
        C11370d.b bVarM44445a7 = C11370d.m44445a("apiKey");
        zzfa zzfaVar7 = new zzfa();
        zzfaVar7.zza(7);
        zzh = bVarM44445a7.m44450b(zzfaVar7.zzb()).m44449a();
        C11370d.b bVarM44445a8 = C11370d.m44445a("languages");
        zzfa zzfaVar8 = new zzfa();
        zzfaVar8.zza(8);
        zzi = bVarM44445a8.m44450b(zzfaVar8.zzb()).m44449a();
        C11370d.b bVarM44445a9 = C11370d.m44445a("mlSdkInstanceId");
        zzfa zzfaVar9 = new zzfa();
        zzfaVar9.zza(9);
        zzj = bVarM44445a9.m44450b(zzfaVar9.zzb()).m44449a();
        C11370d.b bVarM44445a10 = C11370d.m44445a("isClearcutClient");
        zzfa zzfaVar10 = new zzfa();
        zzfaVar10.zza(10);
        zzk = bVarM44445a10.m44450b(zzfaVar10.zzb()).m44449a();
        C11370d.b bVarM44445a11 = C11370d.m44445a("isStandaloneMlkit");
        zzfa zzfaVar11 = new zzfa();
        zzfaVar11.zza(11);
        zzl = bVarM44445a11.m44450b(zzfaVar11.zzb()).m44449a();
        C11370d.b bVarM44445a12 = C11370d.m44445a("isJsonLogging");
        zzfa zzfaVar12 = new zzfa();
        zzfaVar12.zza(12);
        zzm = bVarM44445a12.m44450b(zzfaVar12.zzb()).m44449a();
        C11370d.b bVarM44445a13 = C11370d.m44445a("buildLevel");
        zzfa zzfaVar13 = new zzfa();
        zzfaVar13.zza(13);
        zzn = bVarM44445a13.m44450b(zzfaVar13.zzb()).m44449a();
        C11370d.b bVarM44445a14 = C11370d.m44445a("optionalModuleVersion");
        zzfa zzfaVar14 = new zzfa();
        zzfaVar14.zza(14);
        zzo = bVarM44445a14.m44450b(zzfaVar14.zzb()).m44449a();
    }

    private zzon() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzvd zzvdVar = (zzvd) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzvdVar.zzg());
        interfaceC11372f2.add(zzc, zzvdVar.zzh());
        interfaceC11372f2.add(zzd, (Object) null);
        interfaceC11372f2.add(zze, zzvdVar.zzj());
        interfaceC11372f2.add(zzf, zzvdVar.zzk());
        interfaceC11372f2.add(zzg, (Object) null);
        interfaceC11372f2.add(zzh, (Object) null);
        interfaceC11372f2.add(zzi, zzvdVar.zza());
        interfaceC11372f2.add(zzj, zzvdVar.zzi());
        interfaceC11372f2.add(zzk, zzvdVar.zzb());
        interfaceC11372f2.add(zzl, zzvdVar.zzd());
        interfaceC11372f2.add(zzm, zzvdVar.zzc());
        interfaceC11372f2.add(zzn, zzvdVar.zze());
        interfaceC11372f2.add(zzo, zzvdVar.zzf());
    }
}
