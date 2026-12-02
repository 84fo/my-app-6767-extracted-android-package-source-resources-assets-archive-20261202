package p305n8;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.util.HashMap;
import p615z7.EnumC13747e;

/* JADX INFO: renamed from: n8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8650a {

    /* JADX INFO: renamed from: a */
    public static SparseArray<EnumC13747e> f33087a = new SparseArray<>();

    /* JADX INFO: renamed from: b */
    public static HashMap<EnumC13747e, Integer> f33088b;

    static {
        HashMap<EnumC13747e, Integer> map = new HashMap<>();
        f33088b = map;
        map.put(EnumC13747e.DEFAULT, 0);
        f33088b.put(EnumC13747e.VERY_LOW, 1);
        f33088b.put(EnumC13747e.HIGHEST, 2);
        for (EnumC13747e enumC13747e : f33088b.keySet()) {
            f33087a.append(f33088b.get(enumC13747e).intValue(), enumC13747e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m35584a(@NonNull EnumC13747e enumC13747e) {
        Integer num = f33088b.get(enumC13747e);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC13747e);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static EnumC13747e m35585b(int i10) {
        EnumC13747e enumC13747e = f33087a.get(i10);
        if (enumC13747e != null) {
            return enumC13747e;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i10);
    }
}
