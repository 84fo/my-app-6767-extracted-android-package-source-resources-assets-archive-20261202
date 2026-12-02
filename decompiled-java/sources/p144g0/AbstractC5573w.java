package p144g0;

/* JADX INFO: renamed from: g0.w */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5573w {

    /* JADX INFO: renamed from: g0.w$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public static a m25402a(int i10) {
            return m25403b(i10, null);
        }

        /* JADX INFO: renamed from: b */
        public static a m25403b(int i10, Throwable th2) {
            return new C5505f(i10, th2);
        }

        /* JADX INFO: renamed from: c */
        public abstract Throwable mo25055c();

        /* JADX INFO: renamed from: d */
        public abstract int mo25056d();
    }

    /* JADX INFO: renamed from: g0.w$b */
    public enum b {
        PENDING_OPEN,
        OPENING,
        OPEN,
        CLOSING,
        CLOSED
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5573w m25400a(b bVar) {
        return m25401b(bVar, null);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC5573w m25401b(b bVar, a aVar) {
        return new C5501e(bVar, aVar);
    }

    /* JADX INFO: renamed from: c */
    public abstract a mo25053c();

    /* JADX INFO: renamed from: d */
    public abstract b mo25054d();
}
