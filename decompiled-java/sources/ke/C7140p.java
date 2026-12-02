package ke;

/* JADX INFO: renamed from: ke.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C7140p {
    /* JADX INFO: renamed from: a */
    public static int m29789a(int i10, double d10) {
        int iMax = Math.max(i10, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (d10 * ((double) iHighestOneBit)))) {
            return iHighestOneBit;
        }
        int i11 = iHighestOneBit << 1;
        if (i11 > 0) {
            return i11;
        }
        return 1073741824;
    }

    /* JADX INFO: renamed from: b */
    public static int m29790b(int i10) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i10) * (-862048943)), 15)) * 461845907);
    }

    /* JADX INFO: renamed from: c */
    public static int m29791c(Object obj) {
        return m29790b(obj == null ? 0 : obj.hashCode());
    }
}
