package p044c8;

import com.github.luben.zstd.BuildConfig;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: c8.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1503i {

    /* JADX INFO: renamed from: c8.i$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public final a m8207a(String str, int i10) {
            mo8168e().put(str, String.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m8208b(String str, long j10) {
            mo8168e().put(str, String.valueOf(j10));
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m8209c(String str, String str2) {
            mo8168e().put(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public abstract AbstractC1503i mo8167d();

        /* JADX INFO: renamed from: e */
        public abstract Map<String, String> mo8168e();

        /* JADX INFO: renamed from: f */
        public abstract a mo8169f(Map<String, String> map);

        /* JADX INFO: renamed from: g */
        public abstract a mo8170g(Integer num);

        /* JADX INFO: renamed from: h */
        public abstract a mo8171h(C1502h c1502h);

        /* JADX INFO: renamed from: i */
        public abstract a mo8172i(long j10);

        /* JADX INFO: renamed from: j */
        public abstract a mo8173j(String str);

        /* JADX INFO: renamed from: k */
        public abstract a mo8174k(long j10);
    }

    /* JADX INFO: renamed from: a */
    public static a m8201a() {
        return new C1496b.b().mo8169f(new HashMap());
    }

    /* JADX INFO: renamed from: b */
    public final String m8202b(String str) {
        String str2 = mo8161c().get(str);
        return str2 == null ? BuildConfig.FLAVOR : str2;
    }

    /* JADX INFO: renamed from: c */
    public abstract Map<String, String> mo8161c();

    /* JADX INFO: renamed from: d */
    public abstract Integer mo8162d();

    /* JADX INFO: renamed from: e */
    public abstract C1502h mo8163e();

    /* JADX INFO: renamed from: f */
    public abstract long mo8164f();

    /* JADX INFO: renamed from: g */
    public final int m8203g(String str) {
        String str2 = mo8161c().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX INFO: renamed from: h */
    public final long m8204h(String str) {
        String str2 = mo8161c().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }

    /* JADX INFO: renamed from: i */
    public final Map<String, String> m8205i() {
        return Collections.unmodifiableMap(mo8161c());
    }

    /* JADX INFO: renamed from: j */
    public abstract String mo8165j();

    /* JADX INFO: renamed from: k */
    public abstract long mo8166k();

    /* JADX INFO: renamed from: l */
    public a m8206l() {
        return new C1496b.b().mo8173j(mo8165j()).mo8170g(mo8162d()).mo8171h(mo8163e()).mo8172i(mo8164f()).mo8174k(mo8166k()).mo8169f(new HashMap(mo8161c()));
    }
}
