package p458te;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p131ff.C5201m;
import p131ff.C5204p;
import p131ff.C5209u;
import p530we.C12572b;
import re.C10695j;
import re.InterfaceC10677a;
import se.C10919a0;
import ye.C13236s0;

/* JADX INFO: renamed from: te.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C11360v implements InterfaceC10677a {

    /* JADX INFO: renamed from: c */
    public static final C12572b.b f41757c = C12572b.b.f45920a;

    /* JADX INFO: renamed from: d */
    public static final byte[] f41758d = C5204p.m24195a("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");

    /* JADX INFO: renamed from: e */
    public static final byte[] f41759e = C5204p.m24195a("070000004041424344454647");

    /* JADX INFO: renamed from: f */
    public static final byte[] f41760f = C5204p.m24195a("a0784d7a4716f3feb4f64e7f4b39bf04");

    /* JADX INFO: renamed from: g */
    public static final ThreadLocal<Cipher> f41761g = new a();

    /* JADX INFO: renamed from: a */
    public final SecretKey f41762a;

    /* JADX INFO: renamed from: b */
    public final byte[] f41763b;

    /* JADX INFO: renamed from: te.v$a */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                Cipher cipherM24185a = C5201m.f20626b.m24185a("ChaCha20-Poly1305");
                if (C11360v.m44429g(cipherM24185a)) {
                    return cipherM24185a;
                }
                return null;
            } catch (GeneralSecurityException unused) {
                return null;
            }
        }
    }

    public C11360v(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!f41757c.mo48126a()) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        if (!m44428f()) {
            throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f41762a = new SecretKeySpec(bArr, "ChaCha20");
        this.f41763b = bArr2;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC10677a m44426d(C10919a0 c10919a0) {
        return new C11360v(c10919a0.m43088c().m26161d(C10695j.m42114a()), c10919a0.m43089d().m26155d());
    }

    /* JADX INFO: renamed from: e */
    public static Cipher m44427e() {
        return f41761g.get();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m44428f() {
        return f41761g.get() != null;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m44429g(Cipher cipher) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f41759e);
            byte[] bArr = f41758d;
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            byte[] bArr2 = f41760f;
            if (cipher.doFinal(bArr2).length != 0) {
                return false;
            }
            cipher.init(2, new SecretKeySpec(bArr, "ChaCha20"), ivParameterSpec);
            return cipher.doFinal(bArr2).length == 0;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: a */
    public byte[] mo24131a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrM24207a = C5209u.m24207a(12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrM24207a);
        Cipher cipher = f41761g.get();
        cipher.init(1, this.f41762a, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        int outputSize = cipher.getOutputSize(bArr.length);
        byte[] bArr3 = this.f41763b;
        if (outputSize > 2147483635 - bArr3.length) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + 12 + outputSize);
        System.arraycopy(bArrM24207a, 0, bArrCopyOf, this.f41763b.length, 12);
        if (cipher.doFinal(bArr, 0, bArr.length, bArrCopyOf, this.f41763b.length + 12) == outputSize) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException("not enough data written");
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: b */
    public byte[] mo24132b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        int length = bArr.length;
        byte[] bArr3 = this.f41763b;
        if (length < bArr3.length + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!C13236s0.m50630e(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArr4 = new byte[12];
        System.arraycopy(bArr, this.f41763b.length, bArr4, 0, 12);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        Cipher cipher = f41761g.get();
        cipher.init(2, this.f41762a, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        byte[] bArr5 = this.f41763b;
        return cipher.doFinal(bArr, bArr5.length + 12, (bArr.length - bArr5.length) - 12);
    }
}
