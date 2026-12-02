package p502vd;

import com.google.android.gms.tasks.Task;
import ge.AbstractC5913t;
import java.util.Set;

/* JADX INFO: renamed from: vd.c */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC12032c {

    /* JADX INFO: renamed from: vd.c$a */
    public static abstract class a {

        /* JADX INFO: renamed from: vd.c$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC14247a {
            /* JADX INFO: renamed from: a */
            public abstract a mo46607a();

            /* JADX INFO: renamed from: b */
            public abstract AbstractC14247a mo46608b(long j10);
        }

        /* JADX INFO: renamed from: c */
        public static AbstractC14247a m46604c() {
            C12088v0 c12088v0 = new C12088v0();
            c12088v0.m46646c(0);
            return c12088v0;
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo46605a();

        /* JADX INFO: renamed from: b */
        public abstract long mo46606b();
    }

    /* JADX INFO: renamed from: vd.c$b */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract String mo46609a();
    }

    /* JADX INFO: renamed from: vd.c$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        Task<b> mo46610a(d dVar);
    }

    /* JADX INFO: renamed from: vd.c$d */
    public static abstract class d {

        /* JADX INFO: renamed from: vd.c$d$a */
        public static abstract class a {
            /* JADX INFO: renamed from: a */
            public abstract d mo46612a();

            /* JADX INFO: renamed from: b */
            public abstract a mo46613b(String str);
        }

        /* JADX INFO: renamed from: a */
        public static a m46611a() {
            C12094y0 c12094y0 = new C12094y0();
            c12094y0.m46648c(AbstractC5913t.m26139g());
            return c12094y0;
        }

        /* JADX INFO: renamed from: b */
        public abstract String mo46600b();

        /* JADX INFO: renamed from: c */
        public abstract Set<Integer> mo46601c();
    }

    /* JADX INFO: renamed from: a */
    Task<c> mo46603a(a aVar);
}
