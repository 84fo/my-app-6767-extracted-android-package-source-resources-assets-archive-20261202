package com.google.android.gms.internal.mlkit_vision_text_common;

import p329o9.C9171q;

/* JADX INFO: loaded from: classes.dex */
public final class zzod {
    private final zzob zza;
    private final Integer zzb;
    private final Integer zzc = null;
    private final Boolean zzd = null;

    public /* synthetic */ zzod(zzoa zzoaVar, zzoc zzocVar) {
        this.zza = zzoaVar.zza;
        this.zzb = zzoaVar.zzb;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzod)) {
            return false;
        }
        zzod zzodVar = (zzod) obj;
        return C9171q.m37480b(this.zza, zzodVar.zza) && C9171q.m37480b(this.zzb, zzodVar.zzb) && C9171q.m37480b(null, null) && C9171q.m37480b(null, null);
    }

    public final int hashCode() {
        return C9171q.m37481c(this.zza, this.zzb, null, null);
    }

    @zzcx(zza = 1)
    public final zzob zza() {
        return this.zza;
    }

    @zzcx(zza = 2)
    public final Integer zzb() {
        return this.zzb;
    }
}
