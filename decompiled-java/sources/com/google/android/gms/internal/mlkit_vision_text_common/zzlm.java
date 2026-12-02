package com.google.android.gms.internal.mlkit_vision_text_common;

import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzlm implements InterfaceC11371e {
    static final zzlm zza = new zzlm();
    private static final C11370d zzb;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("errorCode");
        zzct zzctVar = new zzct();
        zzctVar.zza(1);
        zzb = bVarM44445a.m44450b(zzctVar.zzb()).m44449a();
    }

    private zzlm() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        interfaceC11372f.add(zzb, ((zzrw) obj).zza());
    }
}
