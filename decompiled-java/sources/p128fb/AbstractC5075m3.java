package p128fb;

import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: fb.m3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5075m3 implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b */
    public static final AbstractC5075m3 f20299b = new C5057j3(C5111s3.f20405d);

    /* JADX INFO: renamed from: c */
    public static final Comparator f20300c;

    /* JADX INFO: renamed from: d */
    public static final C5069l3 f20301d;

    /* JADX INFO: renamed from: a */
    public int f20302a = 0;

    static {
        int i10 = C5015c3.f20235a;
        f20301d = new C5069l3(null);
        f20300c = new C5027e3();
    }

    /* JADX INFO: renamed from: j */
    public static int m23991j(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC5075m3 m23992m(byte[] bArr, int i10, int i11) {
        m23991j(0, i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        return new C5057j3(bArr2);
    }

    /* JADX INFO: renamed from: b */
    public abstract byte mo23917b(int i10);

    /* JADX INFO: renamed from: c */
    public abstract byte mo23918c(int i10);

    /* JADX INFO: renamed from: d */
    public abstract int mo23919d();

    /* JADX INFO: renamed from: e */
    public abstract void mo23920e(byte[] bArr, int i10, int i11, int i12);

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract int mo23964f(int i10, int i11, int i12);

    /* JADX INFO: renamed from: g */
    public abstract AbstractC5075m3 mo23965g(int i10, int i11);

    /* JADX INFO: renamed from: h */
    public abstract InputStream mo23966h();

    public final int hashCode() {
        int iMo23964f = this.f20302a;
        if (iMo23964f == 0) {
            int iMo23919d = mo23919d();
            iMo23964f = mo23964f(iMo23919d, 0, iMo23919d);
            if (iMo23964f == 0) {
                iMo23964f = 1;
            }
            this.f20302a = iMo23964f;
        }
        return iMo23964f;
    }

    /* JADX INFO: renamed from: i */
    public abstract ByteBuffer mo23967i();

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new C5021d3(this);
    }

    /* JADX INFO: renamed from: l */
    public final int m23993l() {
        return this.f20302a;
    }

    /* JADX INFO: renamed from: n */
    public final byte[] m23994n() {
        int iMo23919d = mo23919d();
        if (iMo23919d == 0) {
            return C5111s3.f20405d;
        }
        byte[] bArr = new byte[iMo23919d];
        mo23920e(bArr, 0, 0, iMo23919d);
        return bArr;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(mo23919d()), mo23919d() <= 50 ? C5117t3.m24023a(this) : C5117t3.m24023a(mo23965g(0, 47)).concat("..."));
    }
}
