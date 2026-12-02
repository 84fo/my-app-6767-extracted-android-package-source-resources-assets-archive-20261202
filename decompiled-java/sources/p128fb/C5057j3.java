package p128fb;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: fb.j3 */
/* JADX INFO: loaded from: classes.dex */
public class C5057j3 extends AbstractC5051i3 {

    /* JADX INFO: renamed from: e */
    public final byte[] f20276e;

    public C5057j3(byte[] bArr) {
        bArr.getClass();
        this.f20276e = bArr;
    }

    @Override // p128fb.AbstractC5075m3
    /* JADX INFO: renamed from: b */
    public byte mo23917b(int i10) {
        return this.f20276e[i10];
    }

    @Override // p128fb.AbstractC5075m3
    /* JADX INFO: renamed from: c */
    public byte mo23918c(int i10) {
        return this.f20276e[i10];
    }

    @Override // p128fb.AbstractC5075m3
    /* JADX INFO: renamed from: d */
    public int mo23919d() {
        return this.f20276e.length;
    }

    @Override // p128fb.AbstractC5075m3
    /* JADX INFO: renamed from: e */
    public void mo23920e(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f20276e, 0, bArr, 0, i12);
    }

    @Override // p128fb.AbstractC5075m3
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC5075m3) || mo23919d() != ((AbstractC5075m3) obj).mo23919d()) {
            return false;
        }
        if (mo23919d() == 0) {
            return true;
        }
        if (!(obj instanceof C5057j3)) {
            return obj.equals(this);
        }
        C5057j3 c5057j3 = (C5057j3) obj;
        int iM23993l = m23993l();
        int iM23993l2 = c5057j3.m23993l();
        if (iM23993l != 0 && iM23993l2 != 0 && iM23993l != iM23993l2) {
            return false;
        }
        int iMo23919d = mo23919d();
        if (iMo23919d > c5057j3.mo23919d()) {
            throw new IllegalArgumentException("Length too large: " + iMo23919d + mo23919d());
        }
        if (iMo23919d > c5057j3.mo23919d()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iMo23919d + ", " + c5057j3.mo23919d());
        }
        byte[] bArr = this.f20276e;
        byte[] bArr2 = c5057j3.f20276e;
        int iMo23921q = mo23921q() + iMo23919d;
        int iMo23921q2 = mo23921q();
        int iMo23921q3 = c5057j3.mo23921q();
        while (iMo23921q2 < iMo23921q) {
            if (bArr[iMo23921q2] != bArr2[iMo23921q3]) {
                return false;
            }
            iMo23921q2++;
            iMo23921q3++;
        }
        return true;
    }

    @Override // p128fb.AbstractC5075m3
    /* JADX INFO: renamed from: f */
    public final int mo23964f(int i10, int i11, int i12) {
        int iMo23921q = mo23921q();
        Charset charset = C5111s3.f20402a;
        for (int i13 = iMo23921q; i13 < iMo23921q + i12; i13++) {
            i10 = (i10 * 31) + this.f20276e[i13];
        }
        return i10;
    }

    @Override // p128fb.AbstractC5075m3
    /* JADX INFO: renamed from: g */
    public final AbstractC5075m3 mo23965g(int i10, int i11) {
        int iM23991j = AbstractC5075m3.m23991j(i10, i11, mo23919d());
        return iM23991j == 0 ? AbstractC5075m3.f20299b : new C5039g3(this.f20276e, mo23921q() + i10, iM23991j);
    }

    @Override // p128fb.AbstractC5075m3
    /* JADX INFO: renamed from: h */
    public final InputStream mo23966h() {
        return new ByteArrayInputStream(this.f20276e, mo23921q(), mo23919d());
    }

    @Override // p128fb.AbstractC5075m3
    /* JADX INFO: renamed from: i */
    public final ByteBuffer mo23967i() {
        return ByteBuffer.wrap(this.f20276e, mo23921q(), mo23919d()).asReadOnlyBuffer();
    }

    /* JADX INFO: renamed from: q */
    public int mo23921q() {
        return 0;
    }
}
