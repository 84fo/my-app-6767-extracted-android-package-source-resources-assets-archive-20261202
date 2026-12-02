package je;

import java.util.logging.Logger;

/* JADX INFO: renamed from: je.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C6865m {

    /* JADX INFO: renamed from: a */
    public static final Logger f27054a = Logger.getLogger(C6865m.class.getName());

    /* JADX INFO: renamed from: b */
    public static final InterfaceC6864l f27055b = m28853b();

    /* JADX INFO: renamed from: je.m$b */
    public static final class b implements InterfaceC6864l {
        public b() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m28852a(String str) {
        if (m28854c(str)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC6864l m28853b() {
        return new b();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m28854c(String str) {
        return str == null || str.isEmpty();
    }
}
