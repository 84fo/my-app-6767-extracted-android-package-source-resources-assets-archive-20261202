package p131ff;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p530we.C12572b;
import re.C10695j;
import re.InterfaceC10677a;
import se.C10951l;
import ye.C13236s0;

/* JADX INFO: renamed from: ff.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5189b implements InterfaceC10677a {

    /* JADX INFO: renamed from: f */
    public static final C12572b.b f20553f = C12572b.b.f45920a;

    /* JADX INFO: renamed from: g */
    public static final ThreadLocal<Cipher> f20554g = new a();

    /* JADX INFO: renamed from: h */
    public static final ThreadLocal<Cipher> f20555h = new b();

    /* JADX INFO: renamed from: a */
    public final byte[] f20556a;

    /* JADX INFO: renamed from: b */
    public final byte[] f20557b;

    /* JADX INFO: renamed from: c */
    public final byte[] f20558c;

    /* JADX INFO: renamed from: d */
    public final SecretKeySpec f20559d;

    /* JADX INFO: renamed from: e */
    public final int f20560e;

    /* JADX INFO: renamed from: ff.b$a */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return C5201m.f20626b.m24185a("AES/ECB/NOPADDING");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: ff.b$b */
    public class b extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return C5201m.f20626b.m24185a("AES/CTR/NOPADDING");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public C5189b(byte[] bArr, int i10, byte[] bArr2) throws GeneralSecurityException {
        if (!f20553f.mo48126a()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i10 != 12 && i10 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f20560e = i10;
        C5188a0.m24123a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f20559d = secretKeySpec;
        Cipher cipher = f20554g.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrM24129d = m24129d(cipher.doFinal(new byte[16]));
        this.f20556a = bArrM24129d;
        this.f20557b = m24129d(bArrM24129d);
        this.f20558c = bArr2;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10677a m24128c(C10951l c10951l) throws GeneralSecurityException {
        if (!f20553f.mo48126a()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (c10951l.m43160e().m43194e() == 16) {
            return new C5189b(c10951l.m43158c().m26161d(C10695j.m42114a()), c10951l.m43160e().m43192c(), c10951l.m43159d().m26155d());
        }
        throw new GeneralSecurityException("AesEaxJce only supports 16 byte tag size, not " + c10951l.m43160e().m43194e());
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m24129d(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i10 = 0;
        while (i10 < 15) {
            int i11 = i10 + 1;
            bArr2[i10] = (byte) (((bArr[i10] << 1) ^ ((bArr[i11] & 255) >>> 7)) & 255);
            i10 = i11;
        }
        bArr2[15] = (byte) (((bArr[0] >> 7) & 135) ^ (bArr[15] << 1));
        return bArr2;
    }

    /* JADX INFO: renamed from: g */
    public static void m24130g(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: a */
    public byte[] mo24131a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f20558c;
        int length2 = Integer.MAX_VALUE - bArr3.length;
        int i10 = this.f20560e;
        if (length > (length2 - i10) - 16) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i10 + bArr.length + 16);
        byte[] bArrM24207a = C5209u.m24207a(this.f20560e);
        System.arraycopy(bArrM24207a, 0, bArrCopyOf, this.f20558c.length, this.f20560e);
        Cipher cipher = f20554g.get();
        cipher.init(1, this.f20559d);
        byte[] bArrM24133e = m24133e(cipher, 0, bArrM24207a, 0, bArrM24207a.length);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrM24133e2 = m24133e(cipher, 1, bArr4, 0, bArr4.length);
        Cipher cipher2 = f20555h.get();
        cipher2.init(1, this.f20559d, new IvParameterSpec(bArrM24133e));
        cipher2.doFinal(bArr, 0, bArr.length, bArrCopyOf, this.f20558c.length + this.f20560e);
        byte[] bArrM24133e3 = m24133e(cipher, 2, bArrCopyOf, this.f20558c.length + this.f20560e, bArr.length);
        int length3 = this.f20558c.length + bArr.length + this.f20560e;
        for (int i11 = 0; i11 < 16; i11++) {
            bArrCopyOf[length3 + i11] = (byte) ((bArrM24133e2[i11] ^ bArrM24133e[i11]) ^ bArrM24133e3[i11]);
        }
        return bArrCopyOf;
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: b */
    public byte[] mo24132b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.f20558c;
        int length2 = ((length - bArr3.length) - this.f20560e) - 16;
        if (length2 < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!C13236s0.m50630e(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        Cipher cipher = f20554g.get();
        cipher.init(1, this.f20559d);
        byte[] bArrM24133e = m24133e(cipher, 0, bArr, this.f20558c.length, this.f20560e);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrM24133e2 = m24133e(cipher, 1, bArr4, 0, bArr4.length);
        byte[] bArrM24133e3 = m24133e(cipher, 2, bArr, this.f20558c.length + this.f20560e, length2);
        int length3 = bArr.length - 16;
        byte b10 = 0;
        for (int i10 = 0; i10 < 16; i10++) {
            b10 = (byte) (b10 | (((bArr[length3 + i10] ^ bArrM24133e2[i10]) ^ bArrM24133e[i10]) ^ bArrM24133e3[i10]));
        }
        if (b10 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = f20555h.get();
        cipher2.init(1, this.f20559d, new IvParameterSpec(bArrM24133e));
        return cipher2.doFinal(bArr, this.f20558c.length + this.f20560e, length2);
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m24133e(Cipher cipher, int i10, byte[] bArr, int i11, int i12) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i10;
        if (i12 == 0) {
            m24130g(bArr2, this.f20556a);
            return cipher.doFinal(bArr2);
        }
        byte[] bArr3 = new byte[16];
        cipher.doFinal(bArr2, 0, 16, bArr3);
        byte[] bArr4 = bArr3;
        byte[] bArr5 = bArr2;
        int i13 = 0;
        while (i12 - i13 > 16) {
            for (int i14 = 0; i14 < 16; i14++) {
                bArr4[i14] = (byte) (bArr4[i14] ^ bArr[(i11 + i13) + i14]);
            }
            cipher.doFinal(bArr4, 0, 16, bArr5);
            i13 += 16;
            byte[] bArr6 = bArr4;
            bArr4 = bArr5;
            bArr5 = bArr6;
        }
        m24130g(bArr4, m24134f(bArr, i13 + i11, i11 + i12));
        cipher.doFinal(bArr4, 0, 16, bArr5);
        return bArr5;
    }

    /* JADX INFO: renamed from: f */
    public final byte[] m24134f(byte[] bArr, int i10, int i11) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i10, i11);
        if (bArrCopyOfRange.length == 16) {
            m24130g(bArrCopyOfRange, this.f20556a);
            return bArrCopyOfRange;
        }
        byte[] bArrCopyOf = Arrays.copyOf(this.f20557b, 16);
        for (int i12 = 0; i12 < bArrCopyOfRange.length; i12++) {
            bArrCopyOf[i12] = (byte) (bArrCopyOf[i12] ^ bArrCopyOfRange[i12]);
        }
        bArrCopyOf[bArrCopyOfRange.length] = (byte) (bArrCopyOf[bArrCopyOfRange.length] ^ 128);
        return bArrCopyOf;
    }
}
