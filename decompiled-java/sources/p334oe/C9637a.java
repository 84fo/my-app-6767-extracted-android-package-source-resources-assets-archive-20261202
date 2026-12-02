package p334oe;

import je.C6866n;

/* JADX INFO: renamed from: oe.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9637a extends AbstractC9638b {
    /* JADX INFO: renamed from: a */
    public static int m38608a(int i10, int i11, int i12) {
        C6866n.m28861g(i11 <= i12, "min (%s) must be less than or equal to max (%s)", i11, i12);
        return Math.min(Math.max(i10, i11), i12);
    }

    /* JADX INFO: renamed from: b */
    public static int m38609b(long j10) {
        if (j10 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j10 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j10;
    }
}
