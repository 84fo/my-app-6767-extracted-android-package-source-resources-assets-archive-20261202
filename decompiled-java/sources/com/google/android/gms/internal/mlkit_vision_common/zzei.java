package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.sdk_base.referrer.Payload;
import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;

/* JADX INFO: loaded from: classes.dex */
final class zzei implements InterfaceC11371e {
    static final zzei zza = new zzei();
    private static final C11370d zzb;
    private static final C11370d zzc;

    static {
        C11370d.b bVarM44445a = C11370d.m44445a(Payload.SOURCE);
        zzae zzaeVar = new zzae();
        zzaeVar.zza(1);
        zzb = bVarM44445a.m44450b(zzaeVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("errorCode");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzaeVar2.zzb()).m44449a();
    }

    private zzei() {
    }

    @Override // tf.InterfaceC11368b
    public final /* bridge */ /* synthetic */ void encode(Object obj, InterfaceC11372f interfaceC11372f) {
        throw null;
    }
}
