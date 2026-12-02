package p131ff;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import ye.C13199a;
import ye.C13211g;

/* JADX INFO: renamed from: ff.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5199k {

    /* JADX INFO: renamed from: ff.k$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20609a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f20610b;

        static {
            int[] iArr = new int[b.values().length];
            f20610b = iArr;
            try {
                iArr[b.NIST_P256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20610b[b.NIST_P384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20610b[b.NIST_P521.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[d.values().length];
            f20609a = iArr2;
            try {
                iArr2[d.UNCOMPRESSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20609a[d.DO_NOT_USE_CRUNCHY_UNCOMPRESSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20609a[d.COMPRESSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: ff.k$b */
    public enum b {
        NIST_P256,
        NIST_P384,
        NIST_P521
    }

    /* JADX INFO: renamed from: ff.k$c */
    public enum c {
        IEEE_P1363,
        DER
    }

    /* JADX INFO: renamed from: ff.k$d */
    public enum d {
        UNCOMPRESSED,
        COMPRESSED,
        DO_NOT_USE_CRUNCHY_UNCOMPRESSED
    }

    /* JADX INFO: renamed from: a */
    public static void m24168a(ECPublicKey eCPublicKey) throws GeneralSecurityException {
        C13211g.m50476b(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m24169b(byte[] bArr, int i10) throws GeneralSecurityException {
        if (!m24181n(bArr)) {
            throw new GeneralSecurityException("Invalid DER encoding");
        }
        byte[] bArr2 = new byte[i10];
        int i11 = (bArr[1] & 255) >= 128 ? 3 : 2;
        int i12 = i11 + 1;
        int i13 = i11 + 2;
        int i14 = bArr[i12];
        int i15 = bArr[i13] == 0 ? 1 : 0;
        System.arraycopy(bArr, i13 + i15, bArr2, ((i10 / 2) - i14) + i15, i14 - i15);
        int i16 = i13 + i14 + 1;
        int i17 = i16 + 1;
        int i18 = bArr[i16];
        int i19 = bArr[i17] != 0 ? 0 : 1;
        System.arraycopy(bArr, i17 + i19, bArr2, (i10 - i18) + i19, i18 - i19);
        return bArr2;
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m24170c(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2;
        int i10;
        if (bArr.length % 2 != 0 || bArr.length == 0 || bArr.length > 132) {
            throw new GeneralSecurityException("Invalid IEEE_P1363 encoding");
        }
        byte[] bArrM24182o = m24182o(Arrays.copyOf(bArr, bArr.length / 2));
        byte[] bArrM24182o2 = m24182o(Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length));
        int length = bArrM24182o.length + 4 + bArrM24182o2.length;
        if (length >= 128) {
            bArr2 = new byte[length + 3];
            bArr2[0] = 48;
            bArr2[1] = -127;
            bArr2[2] = (byte) length;
            i10 = 3;
        } else {
            bArr2 = new byte[length + 2];
            bArr2[0] = 48;
            bArr2[1] = (byte) length;
            i10 = 2;
        }
        int i11 = i10 + 1;
        bArr2[i10] = 2;
        int i12 = i10 + 2;
        bArr2[i11] = (byte) bArrM24182o.length;
        System.arraycopy(bArrM24182o, 0, bArr2, i12, bArrM24182o.length);
        int length2 = i12 + bArrM24182o.length;
        bArr2[length2] = 2;
        bArr2[length2 + 1] = (byte) bArrM24182o2.length;
        System.arraycopy(bArrM24182o2, 0, bArr2, length2 + 2, bArrM24182o2.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    public static int m24171d(EllipticCurve ellipticCurve) {
        return m24177j(ellipticCurve).subtract(BigInteger.ONE).bitLength();
    }

    /* JADX INFO: renamed from: e */
    public static int m24172e(EllipticCurve ellipticCurve) {
        return (m24171d(ellipticCurve) + 7) / 8;
    }

    /* JADX INFO: renamed from: f */
    public static KeyPair m24173f(ECParameterSpec eCParameterSpec) throws InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGeneratorM24185a = C5201m.f20631g.m24185a("EC");
        keyPairGeneratorM24185a.initialize(eCParameterSpec);
        return keyPairGeneratorM24185a.generateKeyPair();
    }

    /* JADX INFO: renamed from: g */
    public static ECParameterSpec m24174g(b bVar) throws NoSuchAlgorithmException {
        int i10 = a.f20610b[bVar.ordinal()];
        if (i10 == 1) {
            return m24178k();
        }
        if (i10 == 2) {
            return m24179l();
        }
        if (i10 == 3) {
            return m24180m();
        }
        throw new NoSuchAlgorithmException("curve not implemented:" + bVar);
    }

    /* JADX INFO: renamed from: h */
    public static ECPrivateKey m24175h(b bVar, byte[] bArr) throws NoSuchAlgorithmException {
        return (ECPrivateKey) C5201m.f20632h.m24185a("EC").generatePrivate(new ECPrivateKeySpec(C13199a.m50397a(bArr), m24174g(bVar)));
    }

    /* JADX INFO: renamed from: i */
    public static ECPublicKey m24176i(b bVar, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ECParameterSpec eCParameterSpecM24174g = m24174g(bVar);
        ECPoint eCPoint = new ECPoint(new BigInteger(1, bArr), new BigInteger(1, bArr2));
        C13211g.m50476b(eCPoint, eCParameterSpecM24174g.getCurve());
        return (ECPublicKey) C5201m.f20632h.m24185a("EC").generatePublic(new ECPublicKeySpec(eCPoint, eCParameterSpecM24174g));
    }

    /* JADX INFO: renamed from: j */
    public static BigInteger m24177j(EllipticCurve ellipticCurve) {
        return C13211g.m50478d(ellipticCurve);
    }

    /* JADX INFO: renamed from: k */
    public static ECParameterSpec m24178k() {
        return C13211g.f48400a;
    }

    /* JADX INFO: renamed from: l */
    public static ECParameterSpec m24179l() {
        return C13211g.f48401b;
    }

    /* JADX INFO: renamed from: m */
    public static ECParameterSpec m24180m() {
        return C13211g.f48402c;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m24181n(byte[] bArr) {
        int i10;
        int i11;
        int i12;
        int i13;
        if (bArr.length < 8 || bArr[0] != 48) {
            return false;
        }
        int i14 = bArr[1] & 255;
        if (i14 == 129) {
            i14 = bArr[2] & 255;
            if (i14 < 128) {
                return false;
            }
            i10 = 2;
        } else {
            if (i14 == 128 || i14 > 129) {
                return false;
            }
            i10 = 1;
        }
        if (i14 != (bArr.length - 1) - i10 || bArr[i10 + 1] != 2 || (i13 = (i12 = i10 + 3 + (i11 = bArr[i10 + 2] & 255)) + 1) >= bArr.length || i11 == 0) {
            return false;
        }
        int i15 = i10 + 3;
        byte b10 = bArr[i15];
        if ((b10 & 255) >= 128) {
            return false;
        }
        if ((i11 > 1 && b10 == 0 && (bArr[i10 + 4] & 255) < 128) || bArr[i15 + i11] != 2) {
            return false;
        }
        int i16 = bArr[i13] & 255;
        if (i12 + 2 + i16 != bArr.length || i16 == 0) {
            return false;
        }
        byte b11 = bArr[i10 + 5 + i11];
        if ((b11 & 255) >= 128) {
            return false;
        }
        return i16 <= 1 || b11 != 0 || (bArr[(i10 + 6) + i11] & 255) >= 128;
    }

    /* JADX INFO: renamed from: o */
    public static byte[] m24182o(byte[] bArr) {
        int length = 0;
        while (length < bArr.length && bArr[length] == 0) {
            length++;
        }
        if (length == bArr.length) {
            length = bArr.length - 1;
        }
        int i10 = (bArr[length] & 128) == 128 ? 1 : 0;
        byte[] bArr2 = new byte[(bArr.length - length) + i10];
        System.arraycopy(bArr, length, bArr2, i10, bArr.length - length);
        return bArr2;
    }
}
