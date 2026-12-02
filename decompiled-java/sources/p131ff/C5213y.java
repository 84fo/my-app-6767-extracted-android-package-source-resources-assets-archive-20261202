package p131ff;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;
import p075df.C3820r0;
import p075df.C3824t0;
import p103ef.C4204g0;
import p530we.C12572b;
import re.InterfaceC10678a0;
import ye.C13213h;
import ye.C13236s0;

/* JADX INFO: renamed from: ff.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C5213y implements InterfaceC10678a0 {

    /* JADX INFO: renamed from: a */
    public static final C12572b.b f20687a = C12572b.b.f45921b;

    /* JADX INFO: renamed from: b */
    public static final C13213h<EnumC5203o, C3820r0.c> f20688b = C13213h.m50493a().m50496a(EnumC5203o.SHA256, C3820r0.c.f16034b).m50496a(EnumC5203o.SHA384, C3820r0.c.f16035c).m50496a(EnumC5203o.SHA512, C3820r0.c.f16036d).m50497b();

    /* JADX INFO: renamed from: c */
    public static final byte[] f20689c = new byte[0];

    /* JADX INFO: renamed from: d */
    public static final byte[] f20690d = {0};

    /* JADX INFO: renamed from: ff.y$b */
    public static final class b implements InterfaceC10678a0 {

        /* JADX INFO: renamed from: a */
        public final RSAPublicKey f20691a;

        /* JADX INFO: renamed from: b */
        public final EnumC5203o f20692b;

        /* JADX INFO: renamed from: c */
        public final EnumC5203o f20693c;

        /* JADX INFO: renamed from: d */
        public final int f20694d;

        /* JADX INFO: renamed from: e */
        public final byte[] f20695e;

        /* JADX INFO: renamed from: f */
        public final byte[] f20696f;

        /* JADX INFO: renamed from: c */
        private void m24219c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            BigInteger publicExponent = this.f20691a.getPublicExponent();
            BigInteger modulus = this.f20691a.getModulus();
            int iBitLength = (modulus.bitLength() + 7) / 8;
            int iBitLength2 = (modulus.bitLength() + 6) / 8;
            if (iBitLength != bArr.length) {
                throw new GeneralSecurityException("invalid signature's length");
            }
            BigInteger bigIntegerM24221a = C5214z.m24221a(bArr);
            if (bigIntegerM24221a.compareTo(modulus) >= 0) {
                throw new GeneralSecurityException("signature out of range");
            }
            m24220b(bArr2, C5214z.m24222b(bigIntegerM24221a.modPow(publicExponent, modulus), iBitLength2), modulus.bitLength() - 1);
        }

        @Override // re.InterfaceC10678a0
        /* JADX INFO: renamed from: a */
        public void mo19452a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            byte[] bArr3 = this.f20695e;
            if (bArr3.length == 0) {
                m24219c(bArr, bArr2);
            } else {
                if (!C13236s0.m50630e(bArr3, bArr)) {
                    throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
                }
                m24219c(Arrays.copyOfRange(bArr, this.f20695e.length, bArr.length), bArr2);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m24220b(byte[] bArr, byte[] bArr2, int i10) throws GeneralSecurityException {
            C5188a0.m24127e(this.f20692b);
            MessageDigest messageDigestM24185a = C5201m.f20629e.m24185a(C5214z.m24225e(this.f20692b));
            messageDigestM24185a.update(bArr);
            byte[] bArr3 = this.f20696f;
            if (bArr3.length != 0) {
                messageDigestM24185a.update(bArr3);
            }
            byte[] bArrDigest = messageDigestM24185a.digest();
            int digestLength = messageDigestM24185a.getDigestLength();
            int length = bArr2.length;
            if (length < this.f20694d + digestLength + 2) {
                throw new GeneralSecurityException("inconsistent");
            }
            byte b = 1;
            if (bArr2[bArr2.length - 1] != -68) {
                throw new GeneralSecurityException("inconsistent");
            }
            int i11 = length - digestLength;
            int i12 = i11 - 1;
            byte[] bArrCopyOf = Arrays.copyOf(bArr2, i12);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, bArrCopyOf.length, bArrCopyOf.length + digestLength);
            int i13 = 0;
            while (true) {
                int i14 = i13;
                byte b10 = b;
                int i15 = i12;
                long j10 = (((long) length) * 8) - ((long) i10);
                if (i13 < j10) {
                    if (((bArrCopyOf[i14 / 8] >> (7 - (i14 % 8))) & 1) != 0) {
                        throw new GeneralSecurityException("inconsistent");
                    }
                    i13 = i14 + 1;
                    b = b10;
                    i12 = i15;
                } else {
                    byte[] bArrM24224d = C5214z.m24224d(bArrCopyOfRange, i15, this.f20693c);
                    int length2 = bArrM24224d.length;
                    byte[] bArr4 = new byte[length2];
                    for (int i16 = 0; i16 < length2; i16++) {
                        bArr4[i16] = (byte) (bArrM24224d[i16] ^ bArrCopyOf[i16]);
                    }
                    for (int i17 = 0; i17 <= j10; i17++) {
                        int i18 = i17 / 8;
                        bArr4[i18] = (byte) ((~(b10 << (7 - (i17 % 8)))) & bArr4[i18]);
                    }
                    int i19 = 0;
                    while (true) {
                        int i20 = this.f20694d;
                        if (i19 >= (i11 - i20) - 2) {
                            if (bArr4[(i11 - i20) - 2] != b10) {
                                throw new GeneralSecurityException("inconsistent");
                            }
                            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr4, length2 - i20, length2);
                            int i21 = digestLength + 8;
                            byte[] bArr5 = new byte[this.f20694d + i21];
                            System.arraycopy(bArrDigest, 0, bArr5, 8, bArrDigest.length);
                            System.arraycopy(bArrCopyOfRange2, 0, bArr5, i21, bArrCopyOfRange2.length);
                            if (!C5193e.m24148b(messageDigestM24185a.digest(bArr5), bArrCopyOfRange)) {
                                throw new GeneralSecurityException("inconsistent");
                            }
                            return;
                        }
                        if (bArr4[i19] != 0) {
                            throw new GeneralSecurityException("inconsistent");
                        }
                        i19++;
                    }
                }
            }
        }

        public b(RSAPublicKey rSAPublicKey, EnumC5203o enumC5203o, EnumC5203o enumC5203o2, int i10, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (C12572b.m48125c()) {
                throw new GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            }
            C5188a0.m24127e(enumC5203o);
            if (!enumC5203o.equals(enumC5203o2)) {
                throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
            }
            C5188a0.m24125c(rSAPublicKey.getModulus().bitLength());
            C5188a0.m24126d(rSAPublicKey.getPublicExponent());
            this.f20691a = rSAPublicKey;
            this.f20692b = enumC5203o;
            this.f20693c = enumC5203o2;
            this.f20694d = i10;
            this.f20695e = bArr;
            this.f20696f = bArr2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC10678a0 m24218b(C3824t0 c3824t0) {
        try {
            return C4204g0.m20709c(c3824t0);
        } catch (NoSuchProviderException unused) {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) C5201m.f20632h.m24185a("RSA").generatePublic(new RSAPublicKeySpec(c3824t0.m19537d(), c3824t0.m19538e().m19509e()));
            C3820r0 c3820r0M19538e = c3824t0.m19538e();
            return new b(rSAPublicKey, (EnumC5203o) f20688b.m50495c(c3820r0M19538e.m19511g()), (EnumC5203o) f20688b.m50495c(c3820r0M19538e.m19507c()), c3820r0M19538e.m19510f(), c3824t0.mo19412b().m26155d(), c3824t0.m19538e().m19512h().equals(C3820r0.d.f16040d) ? f20690d : f20689c);
        }
    }
}
