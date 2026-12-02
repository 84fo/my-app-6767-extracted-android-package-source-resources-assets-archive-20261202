package p242k9;

/* JADX INFO: renamed from: k9.s */
/* JADX INFO: loaded from: classes.dex */
public final class C7070s {
    /* JADX INFO: renamed from: a */
    public static int m29600a(int i10) {
        int[] iArr = {1, 2, 3};
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = iArr[i11];
            int i13 = i12 - 1;
            if (i12 == 0) {
                throw null;
            }
            if (i13 == i10) {
                return i12;
            }
        }
        return 1;
    }
}
