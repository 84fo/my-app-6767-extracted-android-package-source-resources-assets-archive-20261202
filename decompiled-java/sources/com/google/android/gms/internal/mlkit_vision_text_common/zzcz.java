package com.google.android.gms.internal.mlkit_vision_text_common;

import androidx.annotation.NonNull;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import tf.C11369c;
import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;
import tf.InterfaceC11373g;

/* JADX INFO: loaded from: classes.dex */
final class zzcz implements InterfaceC11372f {
    private static final Charset zza = Charset.forName("UTF-8");
    private static final C11370d zzb;
    private static final C11370d zzc;
    private static final InterfaceC11371e zzd;
    private OutputStream zze;
    private final Map zzf;
    private final Map zzg;
    private final InterfaceC11371e zzh;
    private final zzdd zzi = new zzdd(this);

    static {
        C11370d.b bVarM44445a = C11370d.m44445a("key");
        zzct zzctVar = new zzct();
        zzctVar.zza(1);
        zzb = bVarM44445a.m44450b(zzctVar.zzb()).m44449a();
        C11370d.b bVarM44445a2 = C11370d.m44445a("value");
        zzct zzctVar2 = new zzct();
        zzctVar2.zza(2);
        zzc = bVarM44445a2.m44450b(zzctVar2.zzb()).m44449a();
        zzd = new InterfaceC11371e() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.zzcy
            @Override // tf.InterfaceC11368b
            public final void encode(Object obj, InterfaceC11372f interfaceC11372f) {
                zzcz.zzg((Map.Entry) obj, interfaceC11372f);
            }
        };
    }

    public zzcz(OutputStream outputStream, Map map, Map map2, InterfaceC11371e interfaceC11371e) {
        this.zze = outputStream;
        this.zzf = map;
        this.zzg = map2;
        this.zzh = interfaceC11371e;
    }

    public static /* synthetic */ void zzg(Map.Entry entry, InterfaceC11372f interfaceC11372f) {
        interfaceC11372f.add(zzb, entry.getKey());
        interfaceC11372f.add(zzc, entry.getValue());
    }

    private static int zzh(C11370d c11370d) {
        zzcx zzcxVar = (zzcx) c11370d.m44448c(zzcx.class);
        if (zzcxVar != null) {
            return zzcxVar.zza();
        }
        throw new C11369c("Field has no @Protobuf config");
    }

    private final long zzi(InterfaceC11371e interfaceC11371e, Object obj) throws IOException {
        zzcu zzcuVar = new zzcu();
        try {
            OutputStream outputStream = this.zze;
            this.zze = zzcuVar;
            try {
                interfaceC11371e.encode(obj, this);
                this.zze = outputStream;
                long jZza = zzcuVar.zza();
                zzcuVar.close();
                return jZza;
            } catch (Throwable th2) {
                this.zze = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                zzcuVar.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    private static zzcx zzj(C11370d c11370d) {
        zzcx zzcxVar = (zzcx) c11370d.m44448c(zzcx.class);
        if (zzcxVar != null) {
            return zzcxVar;
        }
        throw new C11369c("Field has no @Protobuf config");
    }

    private final zzcz zzk(InterfaceC11371e interfaceC11371e, C11370d c11370d, Object obj, boolean z10) throws IOException {
        long jZzi = zzi(interfaceC11371e, obj);
        if (z10 && jZzi == 0) {
            return this;
        }
        zzn((zzh(c11370d) << 3) | 2);
        zzo(jZzi);
        interfaceC11371e.encode(obj, this);
        return this;
    }

    private final zzcz zzl(InterfaceC11373g interfaceC11373g, C11370d c11370d, Object obj, boolean z10) {
        this.zzi.zza(c11370d, z10);
        interfaceC11373g.encode(obj, this.zzi);
        return this;
    }

    private static ByteBuffer zzm(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void zzn(int i10) throws IOException {
        while (true) {
            int i11 = i10 & 127;
            if ((i10 & (-128)) == 0) {
                this.zze.write(i11);
                return;
            } else {
                this.zze.write(i11 | Barcode.FORMAT_ITF);
                i10 >>>= 7;
            }
        }
    }

    private final void zzo(long j10) throws IOException {
        while (true) {
            int i10 = ((int) j10) & 127;
            if (((-128) & j10) == 0) {
                this.zze.write(i10);
                return;
            } else {
                this.zze.write(i10 | Barcode.FORMAT_ITF);
                j10 >>>= 7;
            }
        }
    }

    @NonNull
    public final InterfaceC11372f add(@NonNull C11370d c11370d, double d10) throws IOException {
        zza(c11370d, d10, true);
        return this;
    }

    @NonNull
    public final InterfaceC11372f inline(Object obj) {
        zzf(obj);
        return this;
    }

    @NonNull
    public final InterfaceC11372f nested(@NonNull C11370d c11370d) {
        throw new C11369c("nested() is not implemented for protobuf encoding.");
    }

    public final InterfaceC11372f zza(@NonNull C11370d c11370d, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        zzn((zzh(c11370d) << 3) | 1);
        this.zze.write(zzm(8).putDouble(d10).array());
        return this;
    }

    public final InterfaceC11372f zzb(@NonNull C11370d c11370d, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        zzn((zzh(c11370d) << 3) | 5);
        this.zze.write(zzm(4).putFloat(f10).array());
        return this;
    }

    public final InterfaceC11372f zzc(@NonNull C11370d c11370d, Object obj, boolean z10) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z10 || charSequence.length() != 0) {
                    zzn((zzh(c11370d) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(zza);
                    zzn(bytes.length);
                    this.zze.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    zzc(c11370d, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    zzk(zzd, c11370d, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    zza(c11370d, ((Double) obj).doubleValue(), z10);
                    return this;
                }
                if (obj instanceof Float) {
                    zzb(c11370d, ((Float) obj).floatValue(), z10);
                    return this;
                }
                if (obj instanceof Number) {
                    zze(c11370d, ((Number) obj).longValue(), z10);
                    return this;
                }
                if (obj instanceof Boolean) {
                    zzd(c11370d, ((Boolean) obj).booleanValue() ? 1 : 0, z10);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    InterfaceC11371e interfaceC11371e = (InterfaceC11371e) this.zzf.get(obj.getClass());
                    if (interfaceC11371e != null) {
                        zzk(interfaceC11371e, c11370d, obj, z10);
                        return this;
                    }
                    InterfaceC11373g interfaceC11373g = (InterfaceC11373g) this.zzg.get(obj.getClass());
                    if (interfaceC11373g != null) {
                        zzl(interfaceC11373g, c11370d, obj, z10);
                        return this;
                    }
                    if (obj instanceof zzcv) {
                        zzd(c11370d, ((zzcv) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        zzd(c11370d, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    zzk(this.zzh, c11370d, obj, z10);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z10 || bArr.length != 0) {
                    zzn((zzh(c11370d) << 3) | 2);
                    zzn(bArr.length);
                    this.zze.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    public final zzcz zzd(@NonNull C11370d c11370d, int i10, boolean z10) throws IOException {
        if (!z10 || i10 != 0) {
            zzcx zzcxVarZzj = zzj(c11370d);
            int iOrdinal = zzcxVarZzj.zzb().ordinal();
            if (iOrdinal == 0) {
                zzn(zzcxVarZzj.zza() << 3);
                zzn(i10);
                return this;
            }
            if (iOrdinal == 1) {
                zzn(zzcxVarZzj.zza() << 3);
                zzn((i10 + i10) ^ (i10 >> 31));
                return this;
            }
            if (iOrdinal == 2) {
                zzn((zzcxVarZzj.zza() << 3) | 5);
                this.zze.write(zzm(4).putInt(i10).array());
                return this;
            }
        }
        return this;
    }

    public final zzcz zze(@NonNull C11370d c11370d, long j10, boolean z10) throws IOException {
        if (!z10 || j10 != 0) {
            zzcx zzcxVarZzj = zzj(c11370d);
            int iOrdinal = zzcxVarZzj.zzb().ordinal();
            if (iOrdinal == 0) {
                zzn(zzcxVarZzj.zza() << 3);
                zzo(j10);
                return this;
            }
            if (iOrdinal == 1) {
                zzn(zzcxVarZzj.zza() << 3);
                zzo((j10 >> 63) ^ (j10 + j10));
                return this;
            }
            if (iOrdinal == 2) {
                zzn((zzcxVarZzj.zza() << 3) | 1);
                this.zze.write(zzm(8).putLong(j10).array());
                return this;
            }
        }
        return this;
    }

    public final zzcz zzf(Object obj) {
        if (obj == null) {
            return this;
        }
        InterfaceC11371e interfaceC11371e = (InterfaceC11371e) this.zzf.get(obj.getClass());
        if (interfaceC11371e == null) {
            throw new C11369c("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        interfaceC11371e.encode(obj, this);
        return this;
    }

    @NonNull
    public final InterfaceC11372f add(@NonNull C11370d c11370d, float f10) throws IOException {
        zzb(c11370d, f10, true);
        return this;
    }

    @NonNull
    public final InterfaceC11372f nested(@NonNull String str) {
        return nested(C11370d.m44446d(str));
    }

    @Override // tf.InterfaceC11372f
    @NonNull
    public final /* synthetic */ InterfaceC11372f add(@NonNull C11370d c11370d, int i10) throws IOException {
        zzd(c11370d, i10, true);
        return this;
    }

    @Override // tf.InterfaceC11372f
    @NonNull
    public final /* synthetic */ InterfaceC11372f add(@NonNull C11370d c11370d, long j10) throws IOException {
        zze(c11370d, j10, true);
        return this;
    }

    @Override // tf.InterfaceC11372f
    @NonNull
    public final InterfaceC11372f add(@NonNull C11370d c11370d, Object obj) throws IOException {
        zzc(c11370d, obj, true);
        return this;
    }

    @NonNull
    public final /* synthetic */ InterfaceC11372f add(@NonNull C11370d c11370d, boolean z10) throws IOException {
        zzd(c11370d, z10 ? 1 : 0, true);
        return this;
    }

    @NonNull
    public final InterfaceC11372f add(@NonNull String str, double d10) throws IOException {
        zza(C11370d.m44446d(str), d10, true);
        return this;
    }

    @NonNull
    public final InterfaceC11372f add(@NonNull String str, int i10) throws IOException {
        zzd(C11370d.m44446d(str), i10, true);
        return this;
    }

    @NonNull
    public final InterfaceC11372f add(@NonNull String str, long j10) throws IOException {
        zze(C11370d.m44446d(str), j10, true);
        return this;
    }

    @NonNull
    public final InterfaceC11372f add(@NonNull String str, Object obj) throws IOException {
        zzc(C11370d.m44446d(str), obj, true);
        return this;
    }

    @NonNull
    public final InterfaceC11372f add(@NonNull String str, boolean z10) throws IOException {
        zzd(C11370d.m44446d(str), z10 ? 1 : 0, true);
        return this;
    }
}
