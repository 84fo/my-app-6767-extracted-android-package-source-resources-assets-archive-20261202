package p559xe;

import android.util.Log;
import java.security.GeneralSecurityException;
import java.security.ProviderException;
import javax.crypto.BadPaddingException;
import re.InterfaceC10677a;

/* JADX INFO: renamed from: xe.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12836c implements InterfaceC10677a {

    /* JADX INFO: renamed from: b */
    public static final String f47082b = "c";

    /* JADX INFO: renamed from: a */
    public final InterfaceC10677a f47083a;

    public C12836c(String str) {
        this.f47083a = C12835b.m49149c(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m49153c() {
        try {
            Thread.sleep((int) (Math.random() * 100.0d));
        } catch (InterruptedException unused) {
        }
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: a */
    public byte[] mo24131a(byte[] bArr, byte[] bArr2) {
        try {
            return this.f47083a.mo24131a(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException e10) {
            Log.w(f47082b, "encountered a potentially transient KeyStore error, will wait and retry", e10);
            m49153c();
            return this.f47083a.mo24131a(bArr, bArr2);
        }
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: b */
    public byte[] mo24132b(byte[] bArr, byte[] bArr2) throws BadPaddingException {
        try {
            return this.f47083a.mo24132b(bArr, bArr2);
        } catch (GeneralSecurityException e10) {
            e = e10;
            Log.w(f47082b, "encountered a potentially transient KeyStore error, will wait and retry", e);
            m49153c();
            return this.f47083a.mo24132b(bArr, bArr2);
        } catch (ProviderException e11) {
            e = e11;
            Log.w(f47082b, "encountered a potentially transient KeyStore error, will wait and retry", e);
            m49153c();
            return this.f47083a.mo24132b(bArr, bArr2);
        } catch (BadPaddingException e12) {
            throw e12;
        }
    }
}
