package com.google.android.gms.internal.play_billing;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2376g3 {

    /* JADX INFO: renamed from: a */
    public static volatile int f9153a = 100;

    /* JADX INFO: renamed from: a */
    public static int m11799a(byte[] bArr, int i10, C2365f3 c2365f3) {
        int iM11807i = m11807i(bArr, i10, c2365f3);
        int i11 = c2365f3.f9133a;
        if (i11 < 0) {
            throw new C2367f5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - iM11807i) {
            throw new C2367f5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i11 == 0) {
            c2365f3.f9135c = AbstractC2508s3.f9397b;
            return iM11807i;
        }
        c2365f3.f9135c = AbstractC2508s3.m12098j(bArr, iM11807i, i11);
        return iM11807i + i11;
    }

    /* JADX INFO: renamed from: b */
    public static int m11800b(byte[] bArr, int i10) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    /* JADX INFO: renamed from: c */
    public static int m11801c(InterfaceC2390h6 interfaceC2390h6, byte[] bArr, int i10, int i11, int i12, C2365f3 c2365f3) {
        Object objZze = interfaceC2390h6.zze();
        int iM11811m = m11811m(objZze, interfaceC2390h6, bArr, i10, i11, i12, c2365f3);
        interfaceC2390h6.mo11593b(objZze);
        c2365f3.f9135c = objZze;
        return iM11811m;
    }

    /* JADX INFO: renamed from: d */
    public static int m11802d(InterfaceC2390h6 interfaceC2390h6, byte[] bArr, int i10, int i11, C2365f3 c2365f3) {
        Object objZze = interfaceC2390h6.zze();
        int iM11812n = m11812n(objZze, interfaceC2390h6, bArr, i10, i11, c2365f3);
        interfaceC2390h6.mo11593b(objZze);
        c2365f3.f9135c = objZze;
        return iM11812n;
    }

    /* JADX INFO: renamed from: e */
    public static int m11803e(InterfaceC2390h6 interfaceC2390h6, int i10, byte[] bArr, int i11, int i12, InterfaceC2575y4 interfaceC2575y4, C2365f3 c2365f3) {
        int iM11802d = m11802d(interfaceC2390h6, bArr, i11, i12, c2365f3);
        interfaceC2575y4.add(c2365f3.f9135c);
        while (iM11802d < i12) {
            int iM11807i = m11807i(bArr, iM11802d, c2365f3);
            if (i10 != c2365f3.f9133a) {
                break;
            }
            iM11802d = m11802d(interfaceC2390h6, bArr, iM11807i, i12, c2365f3);
            interfaceC2575y4.add(c2365f3.f9135c);
        }
        return iM11802d;
    }

    /* JADX INFO: renamed from: f */
    public static int m11804f(byte[] bArr, int i10, InterfaceC2575y4 interfaceC2575y4, C2365f3 c2365f3) {
        C2531u4 c2531u4 = (C2531u4) interfaceC2575y4;
        int iM11807i = m11807i(bArr, i10, c2365f3);
        int i11 = c2365f3.f9133a;
        if (i11 < 0) {
            throw new C2367f5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - iM11807i) {
            throw new C2367f5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i12 = i11 + iM11807i;
        while (iM11807i < i12) {
            iM11807i = m11807i(bArr, iM11807i, c2365f3);
            c2531u4.mo12154z(c2365f3.f9133a);
        }
        if (iM11807i == i12) {
            return iM11807i;
        }
        throw new C2367f5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: g */
    public static int m11805g(byte[] bArr, int i10, C2365f3 c2365f3) {
        int i11;
        int iM11807i = m11807i(bArr, i10, c2365f3);
        int i12 = c2365f3.f9133a;
        if (i12 < 0) {
            throw new C2367f5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i12 == 0) {
            c2365f3.f9135c = BuildConfig.FLAVOR;
            return iM11807i;
        }
        int i13 = C2358e7.f9132a;
        int length = bArr.length;
        if ((((length - iM11807i) - i12) | iM11807i | i12) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iM11807i), Integer.valueOf(i12)));
        }
        int i14 = iM11807i + i12;
        char[] cArr = new char[i12];
        int i15 = 0;
        while (iM11807i < i14) {
            byte b = bArr[iM11807i];
            if (!C2325b7.m11698d(b)) {
                break;
            }
            iM11807i++;
            cArr[i15] = (char) b;
            i15++;
        }
        int i16 = i15;
        while (iM11807i < i14) {
            int i17 = iM11807i + 1;
            byte b10 = bArr[iM11807i];
            if (C2325b7.m11698d(b10)) {
                cArr[i16] = (char) b10;
                i16++;
                iM11807i = i17;
                while (iM11807i < i14) {
                    byte b11 = bArr[iM11807i];
                    if (!C2325b7.m11698d(b11)) {
                        break;
                    }
                    iM11807i++;
                    cArr[i16] = (char) b11;
                    i16++;
                }
            } else {
                if (b10 < -32) {
                    if (i17 >= i14) {
                        throw new C2367f5("Protocol message had invalid UTF-8.");
                    }
                    i11 = i16 + 1;
                    iM11807i += 2;
                    C2325b7.m11697c(b10, bArr[i17], cArr, i16);
                } else if (b10 < -16) {
                    if (i17 >= i14 - 1) {
                        throw new C2367f5("Protocol message had invalid UTF-8.");
                    }
                    i11 = i16 + 1;
                    int i18 = iM11807i + 2;
                    iM11807i += 3;
                    C2325b7.m11696b(b10, bArr[i17], bArr[i18], cArr, i16);
                } else {
                    if (i17 >= i14 - 2) {
                        throw new C2367f5("Protocol message had invalid UTF-8.");
                    }
                    byte b12 = bArr[i17];
                    int i19 = iM11807i + 3;
                    byte b13 = bArr[iM11807i + 2];
                    iM11807i += 4;
                    C2325b7.m11695a(b10, b12, b13, bArr[i19], cArr, i16);
                    i16 += 2;
                }
                i16 = i11;
            }
        }
        c2365f3.f9135c = new String(cArr, 0, i16);
        return i14;
    }

    /* JADX INFO: renamed from: h */
    public static int m11806h(int i10, byte[] bArr, int i11, int i12, C2533u6 c2533u6, C2365f3 c2365f3) {
        if ((i10 >>> 3) == 0) {
            throw new C2367f5("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iM11810l = m11810l(bArr, i11, c2365f3);
            c2533u6.m12164j(i10, Long.valueOf(c2365f3.f9134b));
            return iM11810l;
        }
        if (i13 == 1) {
            c2533u6.m12164j(i10, Long.valueOf(m11813o(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iM11807i = m11807i(bArr, i11, c2365f3);
            int i14 = c2365f3.f9133a;
            if (i14 < 0) {
                throw new C2367f5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i14 > bArr.length - iM11807i) {
                throw new C2367f5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i14 == 0) {
                c2533u6.m12164j(i10, AbstractC2508s3.f9397b);
            } else {
                c2533u6.m12164j(i10, AbstractC2508s3.m12098j(bArr, iM11807i, i14));
            }
            return iM11807i + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new C2367f5("Protocol message contained an invalid tag (zero).");
            }
            c2533u6.m12164j(i10, Integer.valueOf(m11800b(bArr, i11)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        C2533u6 c2533u6M12157f = C2533u6.m12157f();
        int i16 = c2365f3.f9137e + 1;
        c2365f3.f9137e = i16;
        m11814p(i16);
        int i17 = 0;
        while (i11 < i12) {
            int iM11807i2 = m11807i(bArr, i11, c2365f3);
            int i18 = c2365f3.f9133a;
            if (i18 == i15) {
                i17 = i18;
                i11 = iM11807i2;
                break;
            }
            i11 = m11806h(i18, bArr, iM11807i2, i12, c2533u6M12157f, c2365f3);
            i17 = i18;
        }
        c2365f3.f9137e--;
        if (i11 > i12 || i17 != i15) {
            throw new C2367f5("Failed to parse the message.");
        }
        c2533u6.m12164j(i10, c2533u6M12157f);
        return i11;
    }

    /* JADX INFO: renamed from: i */
    public static int m11807i(byte[] bArr, int i10, C2365f3 c2365f3) {
        int i11 = i10 + 1;
        byte b = bArr[i10];
        if (b < 0) {
            return m11808j(b, bArr, i11, c2365f3);
        }
        c2365f3.f9133a = b;
        return i11;
    }

    /* JADX INFO: renamed from: j */
    public static int m11808j(int i10, byte[] bArr, int i11, C2365f3 c2365f3) {
        byte b = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b >= 0) {
            c2365f3.f9133a = i13 | (b << 7);
            return i12;
        }
        int i14 = i13 | ((b & 127) << 7);
        int i15 = i11 + 2;
        byte b10 = bArr[i12];
        if (b10 >= 0) {
            c2365f3.f9133a = i14 | (b10 << 14);
            return i15;
        }
        int i16 = i14 | ((b10 & 127) << 14);
        int i17 = i11 + 3;
        byte b11 = bArr[i15];
        if (b11 >= 0) {
            c2365f3.f9133a = i16 | (b11 << 21);
            return i17;
        }
        int i18 = i16 | ((b11 & 127) << 21);
        int i19 = i11 + 4;
        byte b12 = bArr[i17];
        if (b12 >= 0) {
            c2365f3.f9133a = i18 | (b12 << 28);
            return i19;
        }
        int i20 = i18 | ((b12 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                c2365f3.f9133a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m11809k(int i10, byte[] bArr, int i11, int i12, InterfaceC2575y4 interfaceC2575y4, C2365f3 c2365f3) {
        C2531u4 c2531u4 = (C2531u4) interfaceC2575y4;
        int iM11807i = m11807i(bArr, i11, c2365f3);
        c2531u4.mo12154z(c2365f3.f9133a);
        while (iM11807i < i12) {
            int iM11807i2 = m11807i(bArr, iM11807i, c2365f3);
            if (i10 != c2365f3.f9133a) {
                break;
            }
            iM11807i = m11807i(bArr, iM11807i2, c2365f3);
            c2531u4.mo12154z(c2365f3.f9133a);
        }
        return iM11807i;
    }

    /* JADX INFO: renamed from: l */
    public static int m11810l(byte[] bArr, int i10, C2365f3 c2365f3) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            c2365f3.f9134b = j10;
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
        c2365f3.f9134b = j11;
        return i12;
    }

    /* JADX INFO: renamed from: m */
    public static int m11811m(Object obj, InterfaceC2390h6 interfaceC2390h6, byte[] bArr, int i10, int i11, int i12, C2365f3 c2365f3) {
        int i13 = c2365f3.f9137e + 1;
        c2365f3.f9137e = i13;
        m11814p(i13);
        int iM11610v = ((C2313a6) interfaceC2390h6).m11610v(obj, bArr, i10, i11, i12, c2365f3);
        c2365f3.f9137e--;
        c2365f3.f9135c = obj;
        return iM11610v;
    }

    /* JADX INFO: renamed from: n */
    public static int m11812n(Object obj, InterfaceC2390h6 interfaceC2390h6, byte[] bArr, int i10, int i11, C2365f3 c2365f3) {
        int iM11808j = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iM11808j = m11808j(i12, bArr, iM11808j, c2365f3);
            i12 = c2365f3.f9133a;
        }
        int i13 = iM11808j;
        if (i12 < 0 || i12 > i11 - i13) {
            throw new C2367f5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i14 = c2365f3.f9137e + 1;
        c2365f3.f9137e = i14;
        m11814p(i14);
        int i15 = i13 + i12;
        interfaceC2390h6.mo11597f(obj, bArr, i13, i15, c2365f3);
        c2365f3.f9137e--;
        c2365f3.f9135c = obj;
        return i15;
    }

    /* JADX INFO: renamed from: o */
    public static long m11813o(byte[] bArr, int i10) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: p */
    public static void m11814p(int i10) throws C2367f5 {
        if (i10 >= f9153a) {
            throw new C2367f5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
