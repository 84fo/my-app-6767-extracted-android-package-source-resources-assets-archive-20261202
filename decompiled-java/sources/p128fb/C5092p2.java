package p128fb;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: fb.p2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5092p2 extends AbstractC5032f2 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final MessageDigest f20325a;

    /* JADX INFO: renamed from: b */
    public final int f20326b;

    /* JADX INFO: renamed from: c */
    public final boolean f20327c;

    /* JADX INFO: renamed from: d */
    public final String f20328d;

    public C5092p2(String str, String str2) {
        MessageDigest messageDigestM24007a = m24007a("SHA-256");
        this.f20325a = messageDigestM24007a;
        this.f20326b = messageDigestM24007a.getDigestLength();
        this.f20328d = "Hashing.sha256()";
        this.f20327c = m24008b(messageDigestM24007a);
    }

    /* JADX INFO: renamed from: a */
    public static MessageDigest m24007a(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m24008b(MessageDigest messageDigest) {
        try {
            messageDigest.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    public final String toString() {
        return this.f20328d;
    }

    @Override // p128fb.InterfaceC5056j2
    public final InterfaceC5062k2 zza() {
        C5080n2 c5080n2 = null;
        if (this.f20327c) {
            try {
                return new C5086o2((MessageDigest) this.f20325a.clone(), this.f20326b, c5080n2);
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new C5086o2(m24007a(this.f20325a.getAlgorithm()), this.f20326b, c5080n2);
    }
}
