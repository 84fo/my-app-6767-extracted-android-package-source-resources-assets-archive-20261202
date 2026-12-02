package com.google.android.gms.internal.mlkit_vision_text_common;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import p477uf.InterfaceC11688b;
import tf.C11369c;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;
import tf.InterfaceC11373g;

/* JADX INFO: loaded from: classes.dex */
public final class zzdb implements InterfaceC11688b {
    public static final /* synthetic */ int zza = 0;
    private static final InterfaceC11371e zzb = new InterfaceC11371e() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.zzda
        @Override // tf.InterfaceC11368b
        public final void encode(Object obj, InterfaceC11372f interfaceC11372f) {
            int i10 = zzdb.zza;
            throw new C11369c("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private final InterfaceC11371e zze = zzb;

    @Override // p477uf.InterfaceC11688b
    @NonNull
    public final /* bridge */ /* synthetic */ InterfaceC11688b registerEncoder(@NonNull Class cls, @NonNull InterfaceC11371e interfaceC11371e) {
        this.zzc.put(cls, interfaceC11371e);
        this.zzd.remove(cls);
        return this;
    }

    public final zzdc zza() {
        return new zzdc(new HashMap(this.zzc), new HashMap(this.zzd), this.zze);
    }

    @NonNull
    public final /* bridge */ /* synthetic */ InterfaceC11688b registerEncoder(@NonNull Class cls, @NonNull InterfaceC11373g interfaceC11373g) {
        this.zzd.put(cls, interfaceC11373g);
        this.zzc.remove(cls);
        return this;
    }
}
