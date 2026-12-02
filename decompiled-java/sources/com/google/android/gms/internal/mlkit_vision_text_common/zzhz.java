package com.google.android.gms.internal.mlkit_vision_text_common;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzhz implements InterfaceC11371e {
    static final zzhz zza = new zzhz();
    private static final C11370d zzb;
    private static final C11370d zzc;
    private static final C11370d zzd;
    private static final C11370d zze;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("imageFormat");
        zzct zzctVar = new zzct();
        zzctVar.zza(1);
        zzb = bVarM44445a.m44450b(zzctVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("originalImageSize");
        zzct zzctVar2 = new zzct();
        zzctVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzctVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("compressedImageSize");
        zzct zzctVar3 = new zzct();
        zzctVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzctVar3.zzb()).m44449a();
        C11370d.b bVarM44445a4 = C11370d.m44445a("isOdmlImage");
        zzct zzctVar4 = new zzct();
        zzctVar4.zza(4);
        zze = bVarM44445a4.m44450b(zzctVar4.zzb()).m44449a();
    }

    private zzhz() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzod zzodVar = (zzod) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzodVar.zza());
        interfaceC11372f2.add(zzc, zzodVar.zzb());
        interfaceC11372f2.add(zzd, (Object) null);
        interfaceC11372f2.add(zze, (Object) null);
    }
}
