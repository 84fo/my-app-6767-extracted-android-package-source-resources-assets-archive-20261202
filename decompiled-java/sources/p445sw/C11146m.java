package p445sw;

import java.util.Objects;

/* JADX INFO: renamed from: sw.m */
/* JADX INFO: loaded from: classes2.dex */
public class C11146m extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final int f41246a;

    /* JADX INFO: renamed from: b */
    public final String f41247b;

    /* JADX INFO: renamed from: c */
    public final transient C11157x<?> f41248c;

    public C11146m(C11157x<?> c11157x) {
        super(m43856b(c11157x));
        this.f41246a = c11157x.m43924b();
        this.f41247b = c11157x.m43928h();
        this.f41248c = c11157x;
    }

    /* JADX INFO: renamed from: b */
    public static String m43856b(C11157x<?> c11157x) {
        Objects.requireNonNull(c11157x, "response == null");
        return "HTTP " + c11157x.m43924b() + " " + c11157x.m43928h();
    }

    /* JADX INFO: renamed from: a */
    public int m43857a() {
        return this.f41246a;
    }

    /* JADX INFO: renamed from: c */
    public String m43858c() {
        return this.f41247b;
    }
}
