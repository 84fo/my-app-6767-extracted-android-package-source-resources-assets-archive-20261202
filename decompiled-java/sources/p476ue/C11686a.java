package p476ue;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p131ff.C5188a0;
import p131ff.C5193e;
import p131ff.C5201m;
import p131ff.C5204p;
import p131ff.C5209u;
import re.C10695j;
import re.InterfaceC10677a;
import se.C10980v;
import ye.C13236s0;

/* JADX INFO: renamed from: ue.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C11686a implements InterfaceC10677a {

    /* JADX INFO: renamed from: c */
    public static final byte[] f42817c = C5204p.m24195a("7a806c");

    /* JADX INFO: renamed from: d */
    public static final byte[] f42818d = C5204p.m24195a("46bb91c3c5");

    /* JADX INFO: renamed from: e */
    public static final byte[] f42819e = C5204p.m24195a("36864200e0eaf5284d884a0e77d31646");

    /* JADX INFO: renamed from: f */
    public static final byte[] f42820f = C5204p.m24195a("bae8e37fc83441b16034566b");

    /* JADX INFO: renamed from: g */
    public static final byte[] f42821g = C5204p.m24195a("af60eb711bd85bc1e4d3e0a462e074eea428a8");

    /* JADX INFO: renamed from: h */
    public static final ThreadLocal<Cipher> f42822h = new a();

    /* JADX INFO: renamed from: a */
    public final SecretKey f42823a;

    /* JADX INFO: renamed from: b */
    public final byte[] f42824b;

    /* JADX INFO: renamed from: ue.a$a */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                Cipher cipherM24185a = C5201m.f20626b.m24185a("AES/GCM-SIV/NoPadding");
                if (C11686a.m45293h(cipherM24185a)) {
                    return cipherM24185a;
                }
                return null;
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public C11686a(byte[] bArr, byte[] bArr2) throws InvalidAlgorithmParameterException {
        this.f42824b = bArr2;
        C5188a0.m24123a(bArr.length);
        this.f42823a = new SecretKeySpec(bArr, "AES");
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC10677a m45290d(C10980v c10980v) {
        return new C11686a(c10980v.m43265c().m26161d(C10695j.m42114a()), c10980v.m43266d().m26155d());
    }

    /* JADX INFO: renamed from: f */
    public static AlgorithmParameterSpec m45291f(byte[] bArr) {
        return m45292g(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: g */
    public static AlgorithmParameterSpec m45292g(byte[] bArr, int i10, int i11) {
        return new GCMParameterSpec(Barcode.FORMAT_ITF, bArr, i10, i11);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m45293h(Cipher cipher) {
        try {
            cipher.init(2, new SecretKeySpec(f42819e, "AES"), m45291f(f42820f));
            cipher.updateAAD(f42818d);
            byte[] bArr = f42821g;
            return C5193e.m24148b(cipher.doFinal(bArr, 0, bArr.length), f42817c);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: a */
    public byte[] mo24131a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrM45296j = m45296j(bArr, bArr2);
        byte[] bArr3 = this.f42824b;
        return bArr3.length == 0 ? bArrM45296j : C5193e.m24147a(bArr3, bArrM45296j);
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: b */
    public byte[] mo24132b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f42824b;
        if (bArr3.length == 0) {
            return m45295i(bArr, bArr2);
        }
        if (C13236s0.m50630e(bArr3, bArr)) {
            return m45295i(Arrays.copyOfRange(bArr, this.f42824b.length, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }

    /* JADX INFO: renamed from: e */
    public final Cipher m45294e() throws GeneralSecurityException {
        Cipher cipher = f42822h.get();
        if (cipher != null) {
            return cipher;
        }
        throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.");
    }

    /* JADX INFO: renamed from: i */
    public final byte[] m45295i(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Cipher cipherM45294e = m45294e();
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        cipherM45294e.init(2, this.f42823a, m45292g(bArr, 0, 12));
        if (bArr2 != null && bArr2.length != 0) {
            cipherM45294e.updateAAD(bArr2);
        }
        return cipherM45294e.doFinal(bArr, 12, bArr.length - 12);
    }

    /* JADX INFO: renamed from: j */
    public final byte[] m45296j(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Cipher cipherM45294e = m45294e();
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] bArrM24207a = C5209u.m24207a(12);
        System.arraycopy(bArrM24207a, 0, bArr3, 0, 12);
        cipherM45294e.init(1, this.f42823a, m45291f(bArrM24207a));
        if (bArr2 != null && bArr2.length != 0) {
            cipherM45294e.updateAAD(bArr2);
        }
        int iDoFinal = cipherM45294e.doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (iDoFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - bArr.length)));
    }
}
