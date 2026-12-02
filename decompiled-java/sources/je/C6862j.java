package je;

import java.util.Arrays;

/* JADX INFO: renamed from: je.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C6862j extends AbstractC6857e {
    /* JADX INFO: renamed from: a */
    public static boolean m28848a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m28849b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
