package p118f1;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: f1.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4774b {

    /* JADX INFO: renamed from: a */
    public static final Set<Integer> f19126a = Collections.unmodifiableSet(new HashSet(Arrays.asList(2, 3, 4)));

    /* JADX INFO: renamed from: e */
    public static AbstractC4774b m22644e(int i10, Throwable th2, double d10, long j10) {
        return new C4782d(i10, d10, j10, th2);
    }

    /* JADX INFO: renamed from: a */
    public abstract double mo22645a();

    /* JADX INFO: renamed from: b */
    public abstract long mo22646b();

    /* JADX INFO: renamed from: c */
    public abstract int mo22647c();

    /* JADX INFO: renamed from: d */
    public abstract Throwable mo22648d();
}
