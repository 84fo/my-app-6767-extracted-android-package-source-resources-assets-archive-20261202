package com.google.android.gms.internal.mlkit_vision_face;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzhg implements InterfaceC11371e {
    static final zzhg zza = new zzhg();
    private static final C11370d zzb;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("errorCode");
        zzcq zzcqVar = new zzcq();
        zzcqVar.zza(1);
        zzb = bVarM44445a.m44450b(zzcqVar.zzb()).m44449a();
    }

    private zzhg() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        interfaceC11372f.add(zzb, ((zzlo) obj).zza());
    }
}
