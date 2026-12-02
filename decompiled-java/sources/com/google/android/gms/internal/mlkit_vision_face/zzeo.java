package com.google.android.gms.internal.mlkit_vision_face;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzeo implements InterfaceC11371e {
    static final zzeo zza = new zzeo();
    private static final C11370d zzb;
    private static final C11370d zzc;
    private static final C11370d zzd;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("logEventKey");
        zzcq zzcqVar = new zzcq();
        zzcqVar.zza(1);
        zzb = bVarM44445a.m44450b(zzcqVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("eventCount");
        zzcq zzcqVar2 = new zzcq();
        zzcqVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzcqVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("inferenceDurationStats");
        zzcq zzcqVar3 = new zzcq();
        zzcqVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzcqVar3.zzb()).m44449a();
    }

    private zzeo() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzdp zzdpVar = (zzdp) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzdpVar.zza());
        interfaceC11372f2.add(zzc, zzdpVar.zzc());
        interfaceC11372f2.add(zzd, zzdpVar.zzb());
    }
}
