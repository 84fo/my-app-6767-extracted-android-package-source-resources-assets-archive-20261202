package p131ff;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;
import p075df.C3804j0;
import p075df.C3808l0;
import p103ef.C4221x;
import p530we.C12572b;
import re.InterfaceC10678a0;
import ye.C13213h;
import ye.C13236s0;

/* JADX INFO: renamed from: ff.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C5211w implements InterfaceC10678a0 {

    /* JADX INFO: renamed from: a */
    public static final C12572b.b f20668a = C12572b.b.f45921b;

    /* JADX INFO: renamed from: b */
    public static final byte[] f20669b = new byte[0];

    /* JADX INFO: renamed from: c */
    public static final byte[] f20670c = {0};

    /* JADX INFO: renamed from: d */
    public static final C13213h<EnumC5203o, C3804j0.c> f20671d = C13213h.m50493a().m50496a(EnumC5203o.SHA256, C3804j0.c.f15973b).m50496a(EnumC5203o.SHA384, C3804j0.c.f15974c).m50496a(EnumC5203o.SHA512, C3804j0.c.f15975d).m50497b();

    /* JADX INFO: renamed from: ff.w$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20672a;

        static {
            int[] iArr = new int[EnumC5203o.values().length];
            f20672a = iArr;
            try {
                iArr[EnumC5203o.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20672a[EnumC5203o.SHA384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20672a[EnumC5203o.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: ff.w$b */
    public static final class b implements InterfaceC10678a0 {

        /* JADX INFO: renamed from: a */
        public final RSAPublicKey f20673a;

        /* JADX INFO: renamed from: b */
        public final EnumC5203o f20674b;

        /* JADX INFO: renamed from: c */
        public final byte[] f20675c;

        /* JADX INFO: renamed from: d */
        public final byte[] f20676d;

        public /* synthetic */ b(RSAPublicKey rSAPublicKey, EnumC5203o enumC5203o, byte[] bArr, byte[] bArr2, a aVar) {
            this(rSAPublicKey, enumC5203o, bArr, bArr2);
        }

        /* JADX INFO: renamed from: c */
        private void m24211c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            BigInteger publicExponent = this.f20673a.getPublicExponent();
            BigInteger modulus = this.f20673a.getModulus();
            int iBitLength = (modulus.bitLength() + 7) / 8;
            if (iBitLength != bArr.length) {
                throw new GeneralSecurityException("invalid signature's length");
            }
            BigInteger bigIntegerM24221a = C5214z.m24221a(bArr);
            if (bigIntegerM24221a.compareTo(modulus) >= 0) {
                throw new GeneralSecurityException("signature out of range");
            }
            if (!C5193e.m24148b(C5214z.m24222b(bigIntegerM24221a.modPow(publicExponent, modulus), iBitLength), m24212b(bArr2, iBitLength, this.f20674b))) {
                throw new GeneralSecurityException("invalid signature");
            }
        }

        @Override // re.InterfaceC10678a0
        /* JADX INFO: renamed from: a */
        public void mo19452a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            byte[] bArr3 = this.f20675c;
            if (bArr3.length == 0) {
                m24211c(bArr, bArr2);
            } else {
                if (!C13236s0.m50630e(bArr3, bArr)) {
                    throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
                }
                m24211c(Arrays.copyOfRange(bArr, this.f20675c.length, bArr.length), bArr2);
            }
        }

        /* JADX INFO: renamed from: b */
        public final byte[] m24212b(byte[] bArr, int i10, EnumC5203o enumC5203o) throws GeneralSecurityException {
            C5188a0.m24127e(enumC5203o);
            MessageDigest messageDigestM24185a = C5201m.f20629e.m24185a(C5214z.m24225e(this.f20674b));
            messageDigestM24185a.update(bArr);
            byte[] bArr2 = this.f20676d;
            if (bArr2.length != 0) {
                messageDigestM24185a.update(bArr2);
            }
            byte[] bArrDigest = messageDigestM24185a.digest();
            byte[] bArrM24213d = m24213d(enumC5203o);
            int length = bArrM24213d.length + bArrDigest.length;
            if (i10 < length + 11) {
                throw new GeneralSecurityException("intended encoded message length too short");
            }
            byte[] bArr3 = new byte[i10];
            bArr3[0] = 0;
            bArr3[1] = 1;
            int i11 = 2;
            int i12 = 0;
            while (i12 < (i10 - length) - 3) {
                bArr3[i11] = -1;
                i12++;
                i11++;
            }
            int i13 = i11 + 1;
            bArr3[i11] = 0;
            System.arraycopy(bArrM24213d, 0, bArr3, i13, bArrM24213d.length);
            System.arraycopy(bArrDigest, 0, bArr3, i13 + bArrM24213d.length, bArrDigest.length);
            return bArr3;
        }

        /* JADX INFO: renamed from: d */
        public final byte[] m24213d(EnumC5203o enumC5203o) throws GeneralSecurityException {
            int i10 = a.f20672a[enumC5203o.ordinal()];
            if (i10 == 1) {
                return C5204p.m24195a("3031300d060960864801650304020105000420");
            }
            if (i10 == 2) {
                return C5204p.m24195a("3041300d060960864801650304020205000430");
            }
            if (i10 == 3) {
                return C5204p.m24195a("3051300d060960864801650304020305000440");
            }
            throw new GeneralSecurityException("Unsupported hash " + enumC5203o);
        }

        public b(RSAPublicKey rSAPublicKey, EnumC5203o enumC5203o, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (C12572b.m48125c()) {
                throw new GeneralSecurityException("Conscrypt is not available, and we cannot use Java Implementation of RSA-PKCS1.5 in FIPS-mode.");
            }
            C5188a0.m24127e(enumC5203o);
            C5188a0.m24125c(rSAPublicKey.getModulus().bitLength());
            C5188a0.m24126d(rSAPublicKey.getPublicExponent());
            this.f20673a = rSAPublicKey;
            this.f20674b = enumC5203o;
            this.f20675c = bArr;
            this.f20676d = bArr2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC10678a0 m24210b(C3808l0 c3808l0) {
        try {
            return C4221x.m20754c(c3808l0);
        } catch (NoSuchProviderException unused) {
            return new b((RSAPublicKey) C5201m.f20632h.m24185a("RSA").generatePublic(new RSAPublicKeySpec(c3808l0.m19484d(), c3808l0.m19485e().m19460e())), (EnumC5203o) f20671d.m50495c(c3808l0.m19485e().m19458c()), c3808l0.mo19412b().m26155d(), c3808l0.m19485e().m19461f().equals(C3804j0.d.f15979d) ? f20670c : f20669b, null);
        }
    }
}
