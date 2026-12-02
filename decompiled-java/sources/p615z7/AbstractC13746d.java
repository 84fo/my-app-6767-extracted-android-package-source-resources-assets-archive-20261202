package p615z7;

/* JADX INFO: renamed from: z7.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13746d<T> {
    /* JADX INFO: renamed from: e */
    public static <T> AbstractC13746d<T> m52284e(T t8) {
        return new C13743a(null, t8, EnumC13747e.DEFAULT, null);
    }

    /* JADX INFO: renamed from: f */
    public static <T> AbstractC13746d<T> m52285f(T t8, AbstractC13748f abstractC13748f) {
        return new C13743a(null, t8, EnumC13747e.DEFAULT, abstractC13748f);
    }

    /* JADX INFO: renamed from: g */
    public static <T> AbstractC13746d<T> m52286g(T t8) {
        return new C13743a(null, t8, EnumC13747e.VERY_LOW, null);
    }

    /* JADX INFO: renamed from: a */
    public abstract Integer mo52277a();

    /* JADX INFO: renamed from: b */
    public abstract T mo52278b();

    /* JADX INFO: renamed from: c */
    public abstract EnumC13747e mo52279c();

    /* JADX INFO: renamed from: d */
    public abstract AbstractC13748f mo52280d();
}
