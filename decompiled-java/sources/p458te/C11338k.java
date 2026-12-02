package p458te;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p131ff.C5188a0;
import p131ff.C5201m;
import ye.C13236s0;

/* JADX INFO: renamed from: te.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C11338k {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<Cipher> f41732a = new a();

    /* JADX INFO: renamed from: te.k$a */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return C5201m.f20626b.m24185a("AES/GCM/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static AlgorithmParameterSpec m44372a(byte[] bArr) {
        return m44373b(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: b */
    public static AlgorithmParameterSpec m44373b(byte[] bArr, int i10, int i11) {
        Integer numM50628c = C13236s0.m50628c();
        return (numM50628c == null || numM50628c.intValue() > 19) ? new GCMParameterSpec(Barcode.FORMAT_ITF, bArr, i10, i11) : new IvParameterSpec(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public static SecretKey m44374c(byte[] bArr) throws InvalidAlgorithmParameterException {
        C5188a0.m24123a(bArr.length);
        return new SecretKeySpec(bArr, "AES");
    }

    /* JADX INFO: renamed from: d */
    public static Cipher m44375d() {
        return f41732a.get();
    }
}
