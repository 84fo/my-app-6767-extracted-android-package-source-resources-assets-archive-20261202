package com.google.android.gms.internal.mlkit_vision_text_common;

import androidx.annotation.NonNull;
import java.io.IOException;
import tf.C11369c;
import tf.C11370d;
import tf.InterfaceC11374h;

/* JADX INFO: loaded from: classes.dex */
final class zzdd implements InterfaceC11374h {
    private boolean zza = false;
    private boolean zzb = false;
    private C11370d zzc;
    private final zzcz zzd;

    public zzdd(zzcz zzczVar) {
        this.zzd = zzczVar;
    }

    private final void zzb() {
        if (this.zza) {
            throw new C11369c("Cannot encode a second value in the ValueEncoderContext");
        }
        this.zza = true;
    }

    @NonNull
    public final InterfaceC11374h add(double d10) throws IOException {
        zzb();
        this.zzd.zza(this.zzc, d10, this.zzb);
        return this;
    }

    public final void zza(C11370d c11370d, boolean z10) {
        this.zza = false;
        this.zzc = c11370d;
        this.zzb = z10;
    }

    @NonNull
    public final InterfaceC11374h add(float f10) throws IOException {
        zzb();
        this.zzd.zzb(this.zzc, f10, this.zzb);
        return this;
    }

    @NonNull
    public final InterfaceC11374h add(int i10) throws IOException {
        zzb();
        this.zzd.zzd(this.zzc, i10, this.zzb);
        return this;
    }

    @NonNull
    public final InterfaceC11374h add(long j10) throws IOException {
        zzb();
        this.zzd.zze(this.zzc, j10, this.zzb);
        return this;
    }

    @Override // tf.InterfaceC11374h
    @NonNull
    public final InterfaceC11374h add(String str) throws IOException {
        zzb();
        this.zzd.zzc(this.zzc, str, this.zzb);
        return this;
    }

    @Override // tf.InterfaceC11374h
    @NonNull
    public final InterfaceC11374h add(boolean z10) throws IOException {
        zzb();
        this.zzd.zzd(this.zzc, z10 ? 1 : 0, this.zzb);
        return this;
    }

    @NonNull
    public final InterfaceC11374h add(@NonNull byte[] bArr) throws IOException {
        zzb();
        this.zzd.zzc(this.zzc, bArr, this.zzb);
        return this;
    }
}
