package p101eb;

/* JADX INFO: renamed from: eb.r */
/* JADX INFO: loaded from: classes.dex */
public final class C4175r {
    /* JADX INFO: renamed from: a */
    public static Object m20568a(Class cls, String str, C4174q... c4174qArr) {
        return m20569b(cls, "isIsolated", null, false, c4174qArr);
    }

    /* JADX INFO: renamed from: b */
    public static Object m20569b(Class cls, String str, Object obj, boolean z10, C4174q... c4174qArr) {
        int length = c4174qArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        Object obj2 = null;
        if (c4174qArr.length <= 0) {
            return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
        }
        C4174q c4174q = c4174qArr[0];
        obj2.getClass();
        throw null;
    }
}
