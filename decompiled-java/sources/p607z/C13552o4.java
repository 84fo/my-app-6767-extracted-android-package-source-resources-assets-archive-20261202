package p607z;

import p144g0.C5555r1;

/* JADX INFO: renamed from: z.o4 */
/* JADX INFO: loaded from: classes.dex */
public class C13552o4 {
    /* JADX INFO: renamed from: a */
    public static int m51569a(int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                C5555r1.m25300l("LensFacingUtil", "The given lens facing integer: " + i10 + " can not be recognized.");
                return -1;
            }
        }
        return i11;
    }
}
