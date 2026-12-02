package de;

import java.security.cert.X509Certificate;

/* JADX INFO: renamed from: de.c1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3716c1 extends C3719d1 {

    /* JADX INFO: renamed from: b */
    public final byte[] f15822b;

    public C3716c1(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.f15822b = bArr;
    }

    @Override // java.security.cert.Certificate
    public final byte[] getEncoded() {
        return this.f15822b;
    }
}
