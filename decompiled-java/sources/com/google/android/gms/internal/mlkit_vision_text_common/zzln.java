package com.google.android.gms.internal.mlkit_vision_text_common;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzln implements InterfaceC11371e {
    static final zzln zza = new zzln();
    private static final C11370d zzb;
    private static final C11370d zzc;
    private static final C11370d zzd;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("inferenceCommonLogEvent");
        zzct zzctVar = new zzct();
        zzctVar.zza(1);
        zzb = bVarM44445a.m44450b(zzctVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("imageInfo");
        zzct zzctVar2 = new zzct();
        zzctVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzctVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("recognizerOptions");
        zzct zzctVar3 = new zzct();
        zzctVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzctVar3.zzb()).m44449a();
    }

    private zzln() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzrz zzrzVar = (zzrz) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzrzVar.zzb());
        interfaceC11372f2.add(zzc, zzrzVar.zza());
        interfaceC11372f2.add(zzd, zzrzVar.zzc());
    }
}
