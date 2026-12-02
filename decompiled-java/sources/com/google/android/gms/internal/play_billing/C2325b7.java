package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2325b7 {
    /* JADX INFO: renamed from: a */
    public static /* bridge */ /* synthetic */ void m11695a(byte b, byte b10, byte b11, byte b12, char[] cArr, int i10) throws C2367f5 {
        if (m11699e(b10) || (((b << 28) + (b10 + 112)) >> 30) != 0 || m11699e(b11) || m11699e(b12)) {
            throw new C2367f5("Protocol message had invalid UTF-8.");
        }
        int i11 = ((b & 7) << 18) | ((b10 & 63) << 12) | ((b11 & 63) << 6) | (b12 & 63);
        cArr[i10] = (char) ((i11 >>> 10) + 55232);
        cArr[i10 + 1] = (char) ((i11 & 1023) + 56320);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:12:0x0016 A[PHI: r2
      0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    /* JADX INFO: renamed from: b */
    public static /* bridge */ /* synthetic */ void m11696b(byte b, byte b10, byte b11, char[] cArr, int i10) throws C2367f5 {
        if (!m11699e(b10)) {
            if (b != -32) {
                if (b != -19) {
                    if (!m11699e(b11)) {
                        cArr[i10] = (char) (((b & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
                        return;
                    }
                } else if (b10 < -96) {
                    b = -19;
                    if (!m11699e(b11)) {
                        cArr[i10] = (char) (((b & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
                        return;
                    }
                }
            } else if (b10 >= -96) {
                b = -32;
                if (b != -19) {
                    if (!m11699e(b11)) {
                        cArr[i10] = (char) (((b & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
                        return;
                    }
                } else if (b10 < -96) {
                    b = -19;
                    if (!m11699e(b11)) {
                        cArr[i10] = (char) (((b & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
                        return;
                    }
                }
            }
        }
        throw new C2367f5("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: c */
    public static /* bridge */ /* synthetic */ void m11697c(byte b, byte b10, char[] cArr, int i10) throws C2367f5 {
        if (b < -62 || m11699e(b10)) {
            throw new C2367f5("Protocol message had invalid UTF-8.");
        }
        cArr[i10] = (char) (((b & 31) << 6) | (b10 & 63));
    }

    /* JADX INFO: renamed from: d */
    public static /* bridge */ /* synthetic */ boolean m11698d(byte b) {
        return b >= 0;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m11699e(byte b) {
        return b > -65;
    }
}
