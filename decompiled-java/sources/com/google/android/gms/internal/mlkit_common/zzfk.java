package com.google.android.gms.internal.mlkit_common;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzfk implements InterfaceC11371e {
    static final zzfk zza = new zzfk();
    private static final C11370d zzb;
    private static final C11370d zzc;
    private static final C11370d zzd;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("modelType");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        zzb = bVarM44445a.m44450b(zzayVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("isSuccessful");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzayVar2.zzb()).m44449a();
        C11370d.b bVarM44445a3 = C11370d.m44445a("modelName");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        zzd = bVarM44445a3.m44450b(zzayVar3.zzb()).m44449a();
    }

    private zzfk() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        zzlo zzloVar = (zzlo) obj;
        InterfaceC11372f interfaceC11372f2 = interfaceC11372f;
        interfaceC11372f2.add(zzb, zzloVar.zza());
        interfaceC11372f2.add(zzc, zzloVar.zzb());
        interfaceC11372f2.add(zzd, (Object) null);
    }
}
