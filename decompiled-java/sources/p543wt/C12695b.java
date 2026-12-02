package p543wt;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: wt.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C12695b {
    /* JADX INFO: renamed from: a */
    public static int m48395a(int i10) {
        if (i10 < 3) {
            return i10 + 1;
        }
        if (i10 < 1073741824) {
            return (int) ((i10 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: b */
    public static <T> HashSet<T> m48396b(int i10) {
        return new HashSet<>(m48395a(i10));
    }

    /* JADX INFO: renamed from: c */
    public static <K, V> LinkedHashMap<K, V> m48397c(int i10) {
        return new LinkedHashMap<>(m48395a(i10));
    }

    /* JADX INFO: renamed from: d */
    public static <T> List<T> m48398d(int i10) {
        return i10 == 0 ? Collections.EMPTY_LIST : new ArrayList(i10);
    }
}
