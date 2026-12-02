package com.google.android.gms.internal.mlkit_vision_barcode;

import p329o9.C9171q;

/* JADX INFO: loaded from: classes.dex */
public final class zzvz {
    private final zzcs zza;

    public /* synthetic */ zzvz(zzvx zzvxVar, zzvy zzvyVar) {
        this.zza = zzvxVar.zza;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzvz) {
            return C9171q.m37480b(this.zza, ((zzvz) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return C9171q.m37481c(this.zza);
    }

    @zzfe(zza = 1)
    public final zzcs zza() {
        return this.zza;
    }
}
