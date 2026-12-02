package p118f1;

import android.util.Range;
import java.util.Arrays;

/* JADX INFO: renamed from: f1.c2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4781c2 {

    /* JADX INFO: renamed from: a */
    public static final Range<Integer> f19152a = new Range<>(0, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: b */
    public static final C4771a0 f19153b;

    /* JADX INFO: renamed from: f1.c2$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC4781c2 mo22667a();

        /* JADX INFO: renamed from: b */
        public abstract a mo22668b(int i10);

        /* JADX INFO: renamed from: c */
        public abstract a mo22669c(Range<Integer> range);

        /* JADX INFO: renamed from: d */
        public abstract a mo22670d(int i10);

        /* JADX INFO: renamed from: e */
        public abstract a mo22671e(C4771a0 c4771a0);
    }

    static {
        C4842x c4842x = C4842x.f19461c;
        f19153b = C4771a0.m22631e(Arrays.asList(c4842x, C4842x.f19460b, C4842x.f19459a), C4818p.m22743a(c4842x));
    }

    /* JADX INFO: renamed from: a */
    public static a m22661a() {
        return new C4812n.b().mo22671e(f19153b).mo22670d(0).mo22669c(f19152a).mo22668b(-1);
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo22662b();

    /* JADX INFO: renamed from: c */
    public abstract Range<Integer> mo22663c();

    /* JADX INFO: renamed from: d */
    public abstract int mo22664d();

    /* JADX INFO: renamed from: e */
    public abstract C4771a0 mo22665e();

    /* JADX INFO: renamed from: f */
    public abstract a mo22666f();
}
