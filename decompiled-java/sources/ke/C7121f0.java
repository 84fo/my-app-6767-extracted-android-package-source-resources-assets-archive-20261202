package ke;

import java.util.Map;
import je.InterfaceC6858f;

/* JADX INFO: renamed from: ke.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7121f0 {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: ke.f0$a */
    public static abstract class a implements InterfaceC6858f<Map.Entry<?, ?>, Object> {

        /* JADX INFO: renamed from: a */
        public static final a f27878a = new C14121a("KEY", 0);

        /* JADX INFO: renamed from: b */
        public static final a f27879b = new b("VALUE", 1);

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ a[] f27880c = m29664a();

        /* JADX INFO: renamed from: ke.f0$a$a, reason: collision with other inner class name */
        public final enum C14121a extends a {
            public C14121a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // je.InterfaceC6858f
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        /* JADX INFO: renamed from: ke.f0$a$b */
        public final enum b extends a {
            public b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // je.InterfaceC6858f
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        public a(String str, int i10) {
            super(str, i10);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ a[] m29664a() {
            return new a[]{f27878a, f27879b};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f27880c.clone();
        }

        public /* synthetic */ a(String str, int i10, C7119e0 c7119e0) {
            this(str, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m29659a(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static <K, V> Map.Entry<K, V> m29660b(K k10, V v8) {
        return new C7146s(k10, v8);
    }

    /* JADX INFO: renamed from: c */
    public static <K> InterfaceC6858f<Map.Entry<K, ?>, K> m29661c() {
        return a.f27878a;
    }

    /* JADX INFO: renamed from: d */
    public static String m29662d(Map<?, ?> map) {
        StringBuilder sbM29670a = C7124h.m29670a(map.size());
        sbM29670a.append('{');
        boolean z10 = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z10) {
                sbM29670a.append(", ");
            }
            sbM29670a.append(entry.getKey());
            sbM29670a.append('=');
            sbM29670a.append(entry.getValue());
            z10 = false;
        }
        sbM29670a.append('}');
        return sbM29670a.toString();
    }

    /* JADX INFO: renamed from: e */
    public static <V> InterfaceC6858f<Map.Entry<?, V>, V> m29663e() {
        return a.f27879b;
    }
}
