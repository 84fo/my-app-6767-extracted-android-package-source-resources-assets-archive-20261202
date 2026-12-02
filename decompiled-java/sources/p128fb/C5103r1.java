package p128fb;

/* JADX INFO: renamed from: fb.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5103r1 {
    /* JADX INFO: renamed from: a */
    public static Object m24016a(Object obj, int i10) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i10);
    }

    /* JADX INFO: renamed from: b */
    public static Object[] m24017b(Object[] objArr, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            m24016a(objArr[i11], i11);
        }
        return objArr;
    }
}
