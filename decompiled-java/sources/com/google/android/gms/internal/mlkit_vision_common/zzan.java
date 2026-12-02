package com.google.android.gms.internal.mlkit_vision_common;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import tf.InterfaceC11371e;

/* JADX INFO: loaded from: classes.dex */
public final class zzan {
    private final Map zza;
    private final Map zzb;
    private final InterfaceC11371e zzc;

    public zzan(Map map, Map map2, InterfaceC11371e interfaceC11371e) {
        this.zza = map;
        this.zzb = map2;
        this.zzc = interfaceC11371e;
    }

    @NonNull
    public final byte[] zza(@NonNull Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new zzak(byteArrayOutputStream, this.zza, this.zzb, this.zzc).zzf(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
