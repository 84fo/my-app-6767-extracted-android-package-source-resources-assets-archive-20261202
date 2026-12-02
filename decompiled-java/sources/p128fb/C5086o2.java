package p128fb;

import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: renamed from: fb.o2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5086o2 extends AbstractC5026e2 {

    /* JADX INFO: renamed from: b */
    public final MessageDigest f20310b;

    /* JADX INFO: renamed from: c */
    public final int f20311c;

    /* JADX INFO: renamed from: d */
    public boolean f20312d;

    public /* synthetic */ C5086o2(MessageDigest messageDigest, int i10, C5080n2 c5080n2) {
        this.f20310b = messageDigest;
        this.f20311c = i10;
    }

    @Override // p128fb.AbstractC5026e2
    /* JADX INFO: renamed from: b */
    public final void mo23897b(byte[] bArr, int i10, int i11) {
        m24004c();
        this.f20310b.update(bArr, 0, i11);
    }

    /* JADX INFO: renamed from: c */
    public final void m24004c() {
        C5078n0.m24001f(!this.f20312d, "Cannot re-use a Hasher after calling hash() on it");
    }

    @Override // p128fb.InterfaceC5062k2
    public final AbstractC5050i2 zzc() {
        m24004c();
        this.f20312d = true;
        int i10 = this.f20311c;
        if (i10 == this.f20310b.getDigestLength()) {
            byte[] bArrDigest = this.f20310b.digest();
            char[] cArr = AbstractC5050i2.f20270a;
            return new C5044h2(bArrDigest);
        }
        byte[] bArrCopyOf = Arrays.copyOf(this.f20310b.digest(), i10);
        char[] cArr2 = AbstractC5050i2.f20270a;
        return new C5044h2(bArrCopyOf);
    }
}
