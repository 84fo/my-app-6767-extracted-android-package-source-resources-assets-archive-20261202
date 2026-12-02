package p128fb;

/* JADX INFO: renamed from: fb.i2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5050i2 {

    /* JADX INFO: renamed from: a */
    public static final char[] f20270a = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: a */
    public abstract int mo23932a();

    /* JADX INFO: renamed from: b */
    public abstract int mo23933b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo23934c(AbstractC5050i2 abstractC5050i2);

    /* JADX INFO: renamed from: d */
    public abstract byte[] mo23935d();

    /* JADX INFO: renamed from: e */
    public abstract byte[] mo23936e();

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC5050i2) {
            AbstractC5050i2 abstractC5050i2 = (AbstractC5050i2) obj;
            if (mo23933b() == abstractC5050i2.mo23933b() && mo23934c(abstractC5050i2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (mo23933b() >= 32) {
            return mo23932a();
        }
        byte[] bArrMo23936e = mo23936e();
        int i10 = bArrMo23936e[0] & 255;
        for (int i11 = 1; i11 < bArrMo23936e.length; i11++) {
            i10 |= (bArrMo23936e[i11] & 255) << (i11 * 8);
        }
        return i10;
    }

    public final String toString() {
        byte[] bArrMo23936e = mo23936e();
        int length = bArrMo23936e.length;
        StringBuilder sb2 = new StringBuilder(length + length);
        for (byte b : bArrMo23936e) {
            char[] cArr = f20270a;
            sb2.append(cArr[(b >> 4) & 15]);
            sb2.append(cArr[b & 15]);
        }
        return sb2.toString();
    }
}
