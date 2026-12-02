package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.aa */
/* JADX INFO: loaded from: classes.dex */
public final class C1835aa {

    /* JADX INFO: renamed from: a */
    public static volatile int f8261a = 100;

    /* JADX INFO: renamed from: a */
    public static int m10003a(byte[] bArr, int i10, C2295z9 c2295z9) {
        int i11 = i10 + 1;
        byte b = bArr[i10];
        if (b < 0) {
            return m10004b(b, bArr, i11, c2295z9);
        }
        c2295z9.f9054a = b;
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static int m10004b(int i10, byte[] bArr, int i11, C2295z9 c2295z9) {
        byte b = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b >= 0) {
            c2295z9.f9054a = i13 | (b << 7);
            return i12;
        }
        int i14 = i13 | ((b & 127) << 7);
        int i15 = i11 + 2;
        byte b10 = bArr[i12];
        if (b10 >= 0) {
            c2295z9.f9054a = i14 | (b10 << 14);
            return i15;
        }
        int i16 = i14 | ((b10 & 127) << 14);
        int i17 = i11 + 3;
        byte b11 = bArr[i15];
        if (b11 >= 0) {
            c2295z9.f9054a = i16 | (b11 << 21);
            return i17;
        }
        int i18 = i16 | ((b11 & 127) << 21);
        int i19 = i11 + 4;
        byte b12 = bArr[i17];
        if (b12 >= 0) {
            c2295z9.f9054a = i18 | (b12 << 28);
            return i19;
        }
        int i20 = i18 | ((b12 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                c2295z9.f9054a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m10005c(byte[] bArr, int i10, C2295z9 c2295z9) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            c2295z9.f9055b = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b & 127)) << 7);
        int i13 = 7;
        while (b < 0) {
            int i14 = i12 + 1;
            byte b10 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b10 & 127)) << i13;
            b = b10;
            i12 = i14;
        }
        c2295z9.f9055b = j11;
        return i12;
    }

    /* JADX INFO: renamed from: d */
    public static int m10006d(byte[] bArr, int i10) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    /* JADX INFO: renamed from: e */
    public static long m10007e(byte[] bArr, int i10) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: f */
    public static int m10008f(byte[] bArr, int i10, C2295z9 c2295z9) throws C2243wb {
        int i11;
        int iM10003a = m10003a(bArr, i10, c2295z9);
        int i12 = c2295z9.f9054a;
        if (i12 < 0) {
            throw new C2243wb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i12 == 0) {
            c2295z9.f9056c = BuildConfig.FLAVOR;
            return iM10003a;
        }
        int i13 = C2299zd.f9060a;
        int length = bArr.length;
        if ((((length - iM10003a) - i12) | iM10003a | i12) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iM10003a), Integer.valueOf(i12)));
        }
        int i14 = iM10003a + i12;
        char[] cArr = new char[i12];
        int i15 = 0;
        while (iM10003a < i14) {
            byte b = bArr[iM10003a];
            if (!C2263xd.m11432a(b)) {
                break;
            }
            iM10003a++;
            cArr[i15] = (char) b;
            i15++;
        }
        int i16 = i15;
        while (iM10003a < i14) {
            int i17 = iM10003a + 1;
            byte b10 = bArr[iM10003a];
            if (C2263xd.m11432a(b10)) {
                cArr[i16] = (char) b10;
                i16++;
                iM10003a = i17;
                while (iM10003a < i14) {
                    byte b11 = bArr[iM10003a];
                    if (!C2263xd.m11432a(b11)) {
                        break;
                    }
                    iM10003a++;
                    cArr[i16] = (char) b11;
                    i16++;
                }
            } else {
                if (b10 < -32) {
                    if (i17 >= i14) {
                        throw new C2243wb("Protocol message had invalid UTF-8.");
                    }
                    i11 = i16 + 1;
                    iM10003a += 2;
                    C2263xd.m11433b(b10, bArr[i17], cArr, i16);
                } else if (b10 < -16) {
                    if (i17 >= i14 - 1) {
                        throw new C2243wb("Protocol message had invalid UTF-8.");
                    }
                    i11 = i16 + 1;
                    int i18 = iM10003a + 2;
                    iM10003a += 3;
                    C2263xd.m11434c(b10, bArr[i17], bArr[i18], cArr, i16);
                } else {
                    if (i17 >= i14 - 2) {
                        throw new C2243wb("Protocol message had invalid UTF-8.");
                    }
                    byte b12 = bArr[i17];
                    int i19 = iM10003a + 3;
                    byte b13 = bArr[iM10003a + 2];
                    iM10003a += 4;
                    C2263xd.m11435d(b10, b12, b13, bArr[i19], cArr, i16);
                    i16 += 2;
                }
                i16 = i11;
            }
        }
        c2295z9.f9056c = new String(cArr, 0, i16);
        return i14;
    }

    /* JADX INFO: renamed from: g */
    public static int m10009g(byte[] bArr, int i10, C2295z9 c2295z9) throws C2243wb {
        int iM10003a = m10003a(bArr, i10, c2295z9);
        int i11 = c2295z9.f9054a;
        if (i11 < 0) {
            throw new C2243wb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - iM10003a) {
            throw new C2243wb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i11 == 0) {
            c2295z9.f9056c = AbstractC2043la.f8558b;
            return iM10003a;
        }
        c2295z9.f9056c = AbstractC2043la.m10896h(bArr, iM10003a, i11);
        return iM10003a + i11;
    }

    /* JADX INFO: renamed from: h */
    public static int m10010h(InterfaceC1895dd interfaceC1895dd, byte[] bArr, int i10, int i11, C2295z9 c2295z9) throws C2243wb {
        Object objZza = interfaceC1895dd.zza();
        int iM10012j = m10012j(objZza, interfaceC1895dd, bArr, i10, i11, c2295z9);
        interfaceC1895dd.mo10309c(objZza);
        c2295z9.f9056c = objZza;
        return iM10012j;
    }

    /* JADX INFO: renamed from: i */
    public static int m10011i(InterfaceC1895dd interfaceC1895dd, byte[] bArr, int i10, int i11, int i12, C2295z9 c2295z9) throws C2243wb {
        Object objZza = interfaceC1895dd.zza();
        int iM10013k = m10013k(objZza, interfaceC1895dd, bArr, i10, i11, i12, c2295z9);
        interfaceC1895dd.mo10309c(objZza);
        c2295z9.f9056c = objZza;
        return iM10013k;
    }

    /* JADX INFO: renamed from: j */
    public static int m10012j(Object obj, InterfaceC1895dd interfaceC1895dd, byte[] bArr, int i10, int i11, C2295z9 c2295z9) throws C2243wb {
        int iM10004b = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iM10004b = m10004b(i12, bArr, iM10004b, c2295z9);
            i12 = c2295z9.f9054a;
        }
        int i13 = iM10004b;
        if (i12 < 0 || i12 > i11 - i13) {
            throw new C2243wb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i14 = c2295z9.f9058e + 1;
        c2295z9.f9058e = i14;
        m10019q(i14);
        int i15 = i13 + i12;
        interfaceC1895dd.mo10310d(obj, bArr, i13, i15, c2295z9);
        c2295z9.f9058e--;
        c2295z9.f9056c = obj;
        return i15;
    }

    /* JADX INFO: renamed from: k */
    public static int m10013k(Object obj, InterfaceC1895dd interfaceC1895dd, byte[] bArr, int i10, int i11, int i12, C2295z9 c2295z9) throws C2243wb {
        int i13 = c2295z9.f9058e + 1;
        c2295z9.f9058e = i13;
        m10019q(i13);
        int iM11330x = ((C2226vc) interfaceC1895dd).m11330x(obj, bArr, i10, i11, i12, c2295z9);
        c2295z9.f9058e--;
        c2295z9.f9056c = obj;
        return iM11330x;
    }

    /* JADX INFO: renamed from: l */
    public static int m10014l(int i10, byte[] bArr, int i11, int i12, InterfaceC2189tb interfaceC2189tb, C2295z9 c2295z9) {
        C2044lb c2044lb = (C2044lb) interfaceC2189tb;
        int iM10003a = m10003a(bArr, i11, c2295z9);
        c2044lb.m10906z(c2295z9.f9054a);
        while (iM10003a < i12) {
            int iM10003a2 = m10003a(bArr, iM10003a, c2295z9);
            if (i10 != c2295z9.f9054a) {
                break;
            }
            iM10003a = m10003a(bArr, iM10003a2, c2295z9);
            c2044lb.m10906z(c2295z9.f9054a);
        }
        return iM10003a;
    }

    /* JADX INFO: renamed from: m */
    public static int m10015m(byte[] bArr, int i10, InterfaceC2189tb interfaceC2189tb, C2295z9 c2295z9) throws C2243wb {
        C2044lb c2044lb = (C2044lb) interfaceC2189tb;
        int iM10003a = m10003a(bArr, i10, c2295z9);
        int i11 = c2295z9.f9054a + iM10003a;
        while (iM10003a < i11) {
            iM10003a = m10003a(bArr, iM10003a, c2295z9);
            c2044lb.m10906z(c2295z9.f9054a);
        }
        if (iM10003a == i11) {
            return iM10003a;
        }
        throw new C2243wb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: n */
    public static int m10016n(InterfaceC1895dd interfaceC1895dd, int i10, byte[] bArr, int i11, int i12, InterfaceC2189tb interfaceC2189tb, C2295z9 c2295z9) throws C2243wb {
        int iM10010h = m10010h(interfaceC1895dd, bArr, i11, i12, c2295z9);
        interfaceC2189tb.add(c2295z9.f9056c);
        while (iM10010h < i12) {
            int iM10003a = m10003a(bArr, iM10010h, c2295z9);
            if (i10 != c2295z9.f9054a) {
                break;
            }
            iM10010h = m10010h(interfaceC1895dd, bArr, iM10003a, i12, c2295z9);
            interfaceC2189tb.add(c2295z9.f9056c);
        }
        return iM10010h;
    }

    /* JADX INFO: renamed from: o */
    public static int m10017o(int i10, byte[] bArr, int i11, int i12, C2137qd c2137qd, C2295z9 c2295z9) throws C2243wb {
        if ((i10 >>> 3) == 0) {
            throw new C2243wb("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iM10005c = m10005c(bArr, i11, c2295z9);
            c2137qd.m11117k(i10, Long.valueOf(c2295z9.f9055b));
            return iM10005c;
        }
        if (i13 == 1) {
            c2137qd.m11117k(i10, Long.valueOf(m10007e(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iM10003a = m10003a(bArr, i11, c2295z9);
            int i14 = c2295z9.f9054a;
            if (i14 < 0) {
                throw new C2243wb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i14 > bArr.length - iM10003a) {
                throw new C2243wb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i14 == 0) {
                c2137qd.m11117k(i10, AbstractC2043la.f8558b);
            } else {
                c2137qd.m11117k(i10, AbstractC2043la.m10896h(bArr, iM10003a, i14));
            }
            return iM10003a + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new C2243wb("Protocol message contained an invalid tag (zero).");
            }
            c2137qd.m11117k(i10, Integer.valueOf(m10006d(bArr, i11)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        C2137qd c2137qdM11108b = C2137qd.m11108b();
        int i16 = c2295z9.f9058e + 1;
        c2295z9.f9058e = i16;
        m10019q(i16);
        int i17 = 0;
        while (i11 < i12) {
            int iM10003a2 = m10003a(bArr, i11, c2295z9);
            int i18 = c2295z9.f9054a;
            if (i18 == i15) {
                i17 = i18;
                i11 = iM10003a2;
                break;
            }
            i11 = m10017o(i18, bArr, iM10003a2, i12, c2137qdM11108b, c2295z9);
            i17 = i18;
        }
        c2295z9.f9058e--;
        if (i11 > i12 || i17 != i15) {
            throw new C2243wb("Failed to parse the message.");
        }
        c2137qd.m11117k(i10, c2137qdM11108b);
        return i11;
    }

    /* JADX INFO: renamed from: p */
    public static int m10018p(int i10, byte[] bArr, int i11, int i12, C2295z9 c2295z9) throws C2243wb {
        if ((i10 >>> 3) == 0) {
            throw new C2243wb("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return m10005c(bArr, i11, c2295z9);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return m10003a(bArr, i11, c2295z9) + c2295z9.f9054a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new C2243wb("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = m10003a(bArr, i11, c2295z9);
            i15 = c2295z9.f9054a;
            if (i15 == i14) {
                break;
            }
            i11 = m10018p(i15, bArr, i11, i12, c2295z9);
        }
        if (i11 > i12 || i15 != i14) {
            throw new C2243wb("Failed to parse the message.");
        }
        return i11;
    }

    /* JADX INFO: renamed from: q */
    public static void m10019q(int i10) throws C2243wb {
        if (i10 >= f8261a) {
            throw new C2243wb("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
