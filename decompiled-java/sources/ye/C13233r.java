package ye;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: ye.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C13233r {

    /* JADX INFO: renamed from: b */
    public static final C13233r f48492b = m50619a().m50621a();

    /* JADX INFO: renamed from: a */
    public final Map<String, String> f48493a;

    /* JADX INFO: renamed from: ye.r$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public HashMap<String, String> f48494a = new HashMap<>();

        /* JADX INFO: renamed from: a */
        public C13233r m50621a() {
            if (this.f48494a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            C13233r c13233r = new C13233r(Collections.unmodifiableMap(this.f48494a));
            this.f48494a = null;
            return c13233r;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m50619a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public Map<String, String> m50620b() {
        return this.f48493a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C13233r) {
            return this.f48493a.equals(((C13233r) obj).f48493a);
        }
        return false;
    }

    public int hashCode() {
        return this.f48493a.hashCode();
    }

    public String toString() {
        return this.f48493a.toString();
    }

    public C13233r(Map<String, String> map) {
        this.f48493a = map;
    }
}
