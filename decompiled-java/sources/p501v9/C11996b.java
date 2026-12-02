package p501v9;

import androidx.annotation.NonNull;
import p329o9.C9171q;

/* JADX INFO: renamed from: v9.b */
/* JADX INFO: loaded from: classes.dex */
public final class C11996b {
    /* JADX INFO: renamed from: a */
    public static boolean m46528a(int[] iArr, int i10) {
        if (iArr != null) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static <T> boolean m46529b(@NonNull T[] tArr, T t8) {
        int length = tArr != null ? tArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            if (C9171q.m37480b(tArr[i10], t8)) {
                if (i10 >= 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
