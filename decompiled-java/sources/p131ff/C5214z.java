package p131ff;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import ye.C13199a;

/* JADX INFO: renamed from: ff.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C5214z {

    /* JADX INFO: renamed from: ff.z$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20697a;

        static {
            int[] iArr = new int[EnumC5203o.values().length];
            f20697a = iArr;
            try {
                iArr[EnumC5203o.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20697a[EnumC5203o.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20697a[EnumC5203o.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20697a[EnumC5203o.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20697a[EnumC5203o.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static BigInteger m24221a(byte[] bArr) {
        return C13199a.m50397a(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m24222b(BigInteger bigInteger, int i10) {
        return C13199a.m50399c(bigInteger, i10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m24223c() {
        return "The Android Project".equals(System.getProperty("java.vendor"));
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m24224d(byte[] bArr, int i10, EnumC5203o enumC5203o) {
        MessageDigest messageDigestM24185a = C5201m.f20629e.m24185a(m24225e(enumC5203o));
        int digestLength = messageDigestM24185a.getDigestLength();
        byte[] bArr2 = new byte[i10];
        int length = 0;
        for (int i11 = 0; i11 <= (i10 - 1) / digestLength; i11++) {
            messageDigestM24185a.reset();
            messageDigestM24185a.update(bArr);
            messageDigestM24185a.update(m24222b(BigInteger.valueOf(i11), 4));
            byte[] bArrDigest = messageDigestM24185a.digest();
            System.arraycopy(bArrDigest, 0, bArr2, length, Math.min(bArrDigest.length, i10 - length));
            length += bArrDigest.length;
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    public static String m24225e(EnumC5203o enumC5203o) throws GeneralSecurityException {
        int i10 = a.f20697a[enumC5203o.ordinal()];
        if (i10 == 1) {
            return "SHA-1";
        }
        if (i10 == 2) {
            return "SHA-224";
        }
        if (i10 == 3) {
            return "SHA-256";
        }
        if (i10 == 4) {
            return "SHA-384";
        }
        if (i10 == 5) {
            return "SHA-512";
        }
        throw new GeneralSecurityException("Unsupported hash " + enumC5203o);
    }

    /* JADX INFO: renamed from: f */
    public static String m24226f(EnumC5203o enumC5203o) throws GeneralSecurityException {
        C5188a0.m24127e(enumC5203o);
        return enumC5203o + "withECDSA";
    }

    /* JADX INFO: renamed from: g */
    public static String m24227g(EnumC5203o enumC5203o) throws GeneralSecurityException {
        C5188a0.m24127e(enumC5203o);
        return enumC5203o + "withRSA";
    }
}
