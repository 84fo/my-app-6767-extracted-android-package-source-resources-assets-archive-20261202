package com.google.android.gms.internal.mlkit_common;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzgk implements InterfaceC11371e {
    static final zzgk zza = new zzgk();
    private static final C11370d zzb;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("api");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        zzb = bVarM44445a.m44450b(zzayVar.zzb()).m44449a();
    }

    private zzgk() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        interfaceC11372f.add(zzb, ((zzmp) obj).zza());
    }
}
