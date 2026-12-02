package p131ff;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPublicKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import p075df.C3820r0;
import p075df.C3822s0;
import p103ef.C4202f0;
import p530we.C12572b;
import re.C10695j;
import re.InterfaceC10711z;

/* JADX INFO: renamed from: ff.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C5212x implements InterfaceC10711z {

    /* JADX INFO: renamed from: a */
    public static final C12572b.b f20677a = C12572b.b.f45921b;

    /* JADX INFO: renamed from: b */
    public static final byte[] f20678b = new byte[0];

    /* JADX INFO: renamed from: c */
    public static final byte[] f20679c = {0};

    /* JADX INFO: renamed from: ff.x$b */
    public static final class b implements InterfaceC10711z {

        /* JADX INFO: renamed from: a */
        public final RSAPrivateCrtKey f20680a;

        /* JADX INFO: renamed from: b */
        public final RSAPublicKey f20681b;

        /* JADX INFO: renamed from: c */
        public final EnumC5203o f20682c;

        /* JADX INFO: renamed from: d */
        public final EnumC5203o f20683d;

        /* JADX INFO: renamed from: e */
        public final int f20684e;

        /* JADX INFO: renamed from: f */
        public final byte[] f20685f;

        /* JADX INFO: renamed from: g */
        public final byte[] f20686g;

        /* JADX INFO: renamed from: c */
        private byte[] m24215c(byte[] bArr) {
            return m24217d(m24216b(bArr, this.f20681b.getModulus().bitLength() - 1));
        }

        @Override // re.InterfaceC10711z
        /* JADX INFO: renamed from: a */
        public byte[] mo19446a(byte[] bArr) {
            byte[] bArrM24215c = m24215c(bArr);
            byte[] bArr2 = this.f20685f;
            return bArr2.length == 0 ? bArrM24215c : C5193e.m24147a(bArr2, bArrM24215c);
        }

        /* JADX INFO: renamed from: b */
        public final byte[] m24216b(byte[] bArr, int i10) throws GeneralSecurityException {
            C5188a0.m24127e(this.f20682c);
            MessageDigest messageDigestM24185a = C5201m.f20629e.m24185a(C5214z.m24225e(this.f20682c));
            messageDigestM24185a.update(bArr);
            byte[] bArr2 = this.f20686g;
            if (bArr2.length != 0) {
                messageDigestM24185a.update(bArr2);
            }
            byte[] bArrDigest = messageDigestM24185a.digest();
            int digestLength = messageDigestM24185a.getDigestLength();
            int i11 = 1;
            int i12 = ((i10 - 1) / 8) + 1;
            int i13 = this.f20684e;
            if (i12 < digestLength + i13 + 2) {
                throw new GeneralSecurityException("encoding error");
            }
            byte[] bArrM24207a = C5209u.m24207a(i13);
            int i14 = digestLength + 8;
            byte[] bArr3 = new byte[this.f20684e + i14];
            System.arraycopy(bArrDigest, 0, bArr3, 8, digestLength);
            System.arraycopy(bArrM24207a, 0, bArr3, i14, bArrM24207a.length);
            byte[] bArrDigest2 = messageDigestM24185a.digest(bArr3);
            int i15 = (i12 - digestLength) - 1;
            byte[] bArr4 = new byte[i15];
            int i16 = this.f20684e;
            bArr4[((i12 - i16) - digestLength) - 2] = 1;
            System.arraycopy(bArrM24207a, 0, bArr4, ((i12 - i16) - digestLength) - 1, bArrM24207a.length);
            byte[] bArrM24224d = C5214z.m24224d(bArrDigest2, i15, this.f20683d);
            byte[] bArr5 = new byte[i15];
            for (int i17 = 0; i17 < i15; i17++) {
                bArr5[i17] = (byte) (bArr4[i17] ^ bArrM24224d[i17]);
            }
            int i18 = 0;
            while (true) {
                int i19 = i11;
                if (i18 >= (((long) i12) * 8) - ((long) i10)) {
                    int i20 = digestLength + i15;
                    byte[] bArr6 = new byte[i20 + 1];
                    System.arraycopy(bArr5, 0, bArr6, 0, i15);
                    System.arraycopy(bArrDigest2, 0, bArr6, i15, bArrDigest2.length);
                    bArr6[i20] = -68;
                    return bArr6;
                }
                int i21 = i18 / 8;
                bArr5[i21] = (byte) ((~(i19 << (7 - (i18 % 8)))) & bArr5[i21]);
                i18++;
                i11 = i19;
            }
        }

        /* JADX INFO: renamed from: d */
        public final byte[] m24217d(byte[] bArr) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException {
            C5201m<InterfaceC5202n.a, Cipher> c5201m = C5201m.f20626b;
            Cipher cipherM24185a = c5201m.m24185a("RSA/ECB/NOPADDING");
            cipherM24185a.init(2, this.f20680a);
            byte[] bArrDoFinal = cipherM24185a.doFinal(bArr);
            Cipher cipherM24185a2 = c5201m.m24185a("RSA/ECB/NOPADDING");
            cipherM24185a2.init(1, this.f20681b);
            if (new BigInteger(1, bArr).equals(new BigInteger(1, cipherM24185a2.doFinal(bArrDoFinal)))) {
                return bArrDoFinal;
            }
            throw new IllegalStateException("Security bug: RSA signature computation error");
        }

        public b(RSAPrivateCrtKey rSAPrivateCrtKey, EnumC5203o enumC5203o, EnumC5203o enumC5203o2, int i10, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (C12572b.m48125c()) {
                throw new GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            }
            C5188a0.m24127e(enumC5203o);
            if (!enumC5203o.equals(enumC5203o2)) {
                throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
            }
            C5188a0.m24125c(rSAPrivateCrtKey.getModulus().bitLength());
            C5188a0.m24126d(rSAPrivateCrtKey.getPublicExponent());
            this.f20680a = rSAPrivateCrtKey;
            this.f20681b = (RSAPublicKey) C5201m.f20632h.m24185a("RSA").generatePublic(new RSAPublicKeySpec(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent()));
            this.f20682c = enumC5203o;
            this.f20683d = enumC5203o2;
            this.f20684e = i10;
            this.f20685f = bArr;
            this.f20686g = bArr2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC10711z m24214b(C3822s0 c3822s0) {
        try {
            return C4202f0.m20682b(c3822s0);
        } catch (NoSuchProviderException unused) {
            RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) C5201m.f20632h.m24185a("RSA").generatePrivate(new RSAPrivateCrtKeySpec(c3822s0.mo19401c().m19537d(), c3822s0.m19523f().m19509e(), c3822s0.m19528k().m26157b(C10695j.m42114a()), c3822s0.m19526i().m26157b(C10695j.m42114a()), c3822s0.m19527j().m26157b(C10695j.m42114a()), c3822s0.m19524g().m26157b(C10695j.m42114a()), c3822s0.m19525h().m26157b(C10695j.m42114a()), c3822s0.m19522e().m26157b(C10695j.m42114a())));
            C3820r0 c3820r0M19523f = c3822s0.m19523f();
            return new b(rSAPrivateCrtKey, (EnumC5203o) C5213y.f20688b.m50495c(c3820r0M19523f.m19511g()), (EnumC5203o) C5213y.f20688b.m50495c(c3820r0M19523f.m19507c()), c3820r0M19523f.m19510f(), c3822s0.m19410b().m26155d(), c3822s0.m19523f().m19512h().equals(C3820r0.d.f16040d) ? f20679c : f20678b);
        }
    }
}
