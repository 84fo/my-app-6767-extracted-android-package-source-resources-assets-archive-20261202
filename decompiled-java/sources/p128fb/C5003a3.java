package p128fb;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: renamed from: fb.a3 */
/* JADX INFO: loaded from: classes.dex */
public final class C5003a3 {

    /* JADX INFO: renamed from: a */
    public static final String f20227a;

    /* JADX INFO: renamed from: b */
    public static final Comparator f20228b;

    static {
        Comparator comparator;
        String strConcat = C5003a3.class.getName().concat("$UnsafeComparator");
        f20227a = strConcat;
        try {
            Object[] enumConstants = Class.forName(strConcat).getEnumConstants();
            Objects.requireNonNull(enumConstants);
            comparator = (Comparator) enumConstants[0];
        } catch (Throwable unused) {
            comparator = EnumC5151z2.INSTANCE;
        }
        f20228b = comparator;
    }
}
