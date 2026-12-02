package je;

import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: je.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C6860h {

    /* JADX INFO: renamed from: je.h$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f27046a;

        /* JADX INFO: renamed from: b */
        public final a f27047b;

        /* JADX INFO: renamed from: c */
        public a f27048c;

        /* JADX INFO: renamed from: d */
        public boolean f27049d;

        /* JADX INFO: renamed from: e */
        public boolean f27050e;

        /* JADX INFO: renamed from: je.h$b$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public String f27051a;

            /* JADX INFO: renamed from: b */
            public Object f27052b;

            /* JADX INFO: renamed from: c */
            public a f27053c;

            public a() {
            }
        }

        /* JADX INFO: renamed from: d */
        public static boolean m28843d(Object obj) {
            if (obj instanceof CharSequence) {
                return ((CharSequence) obj).length() == 0;
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof AbstractC6863k) {
                return !((AbstractC6863k) obj).mo28822c();
            }
            return obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        /* JADX INFO: renamed from: a */
        public final a m28844a() {
            a aVar = new a();
            this.f27048c.f27053c = aVar;
            this.f27048c = aVar;
            return aVar;
        }

        /* JADX INFO: renamed from: b */
        public final b m28845b(Object obj) {
            m28844a().f27052b = obj;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m28846c(Object obj) {
            return m28845b(obj);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002c  */
        /* JADX WARN: Code duplicated, block: B:13:0x0033  */
        /* JADX WARN: Code duplicated, block: B:18:0x0059  */
        public String toString() {
            String str;
            boolean z10 = this.f27049d;
            boolean z11 = this.f27050e;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f27046a);
            sb2.append('{');
            String str2 = BuildConfig.FLAVOR;
            for (a aVar = this.f27047b.f27053c; aVar != null; aVar = aVar.f27053c) {
                Object obj = aVar.f27052b;
                if (obj == null) {
                    if (!z10) {
                        sb2.append(str2);
                        str = aVar.f27051a;
                        if (str != null) {
                            sb2.append(str);
                            sb2.append('=');
                        }
                        if (obj == null && obj.getClass().isArray()) {
                            String strDeepToString = Arrays.deepToString(new Object[]{obj});
                            sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                        } else {
                            sb2.append(obj);
                        }
                        str2 = ", ";
                    }
                } else if (!z11 || !m28843d(obj)) {
                    sb2.append(str2);
                    str = aVar.f27051a;
                    if (str != null) {
                        sb2.append(str);
                        sb2.append('=');
                    }
                    if (obj == null) {
                        sb2.append(obj);
                    } else {
                        sb2.append(obj);
                    }
                    str2 = ", ";
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        public b(String str) {
            a aVar = new a();
            this.f27047b = aVar;
            this.f27048c = aVar;
            this.f27049d = false;
            this.f27050e = false;
            this.f27046a = (String) C6866n.m28866l(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m28841a(T t8, T t10) {
        if (t8 != null) {
            return t8;
        }
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException("Both parameters are null");
    }

    /* JADX INFO: renamed from: b */
    public static b m28842b(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
