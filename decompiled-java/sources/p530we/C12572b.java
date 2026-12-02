package p530we;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: renamed from: we.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12572b {

    /* JADX INFO: renamed from: a */
    public static final Logger f45918a = Logger.getLogger(C12572b.class.getName());

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean f45919b = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: we.b$b */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        public static final b f45920a;

        /* JADX INFO: renamed from: b */
        public static final b f45921b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ b[] f45922c;

        /* JADX INFO: renamed from: we.b$b$a */
        public final enum a extends b {
            public a(String str, int i10) {
                super(str, i10);
            }

            @Override // p530we.C12572b.b
            /* JADX INFO: renamed from: a */
            public boolean mo48126a() {
                return !C12572b.m48125c();
            }
        }

        /* JADX INFO: renamed from: we.b$b$b, reason: collision with other inner class name */
        public final enum C14271b extends b {
            public C14271b(String str, int i10) {
                super(str, i10);
            }

            @Override // p530we.C12572b.b
            /* JADX INFO: renamed from: a */
            public boolean mo48126a() {
                return !C12572b.m48125c() || C12572b.m48124b();
            }
        }

        static {
            a aVar = new a("ALGORITHM_NOT_FIPS", 0);
            f45920a = aVar;
            C14271b c14271b = new C14271b("ALGORITHM_REQUIRES_BORINGCRYPTO", 1);
            f45921b = c14271b;
            f45922c = new b[]{aVar, c14271b};
        }

        public b(String str, int i10) {
            super(str, i10);
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f45922c.clone();
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo48126a();
    }

    /* JADX INFO: renamed from: a */
    public static Boolean m48123a() {
        try {
            return (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            f45918a.info("Conscrypt is not available or does not support checking for FIPS build.");
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m48124b() {
        return m48123a().booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m48125c() {
        return C12571a.m48122a() || f45919b.get();
    }
}
