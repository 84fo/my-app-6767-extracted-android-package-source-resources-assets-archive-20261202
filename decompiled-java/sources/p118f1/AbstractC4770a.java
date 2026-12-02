package p118f1;

import android.util.Range;

/* JADX INFO: renamed from: f1.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4770a {

    /* JADX INFO: renamed from: a */
    public static final Range<Integer> f19117a = new Range<>(0, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: b */
    public static final Range<Integer> f19118b = new Range<>(0, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: c */
    public static final AbstractC4770a f19119c = m22617a().mo22625c(0).mo22623a();

    /* JADX INFO: renamed from: f1.a$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC4770a mo22623a();

        /* JADX INFO: renamed from: b */
        public abstract a mo22624b(Range<Integer> range);

        /* JADX INFO: renamed from: c */
        public abstract a mo22625c(int i10);

        /* JADX INFO: renamed from: d */
        public abstract a mo22626d(Range<Integer> range);

        /* JADX INFO: renamed from: e */
        public abstract a mo22627e(int i10);
    }

    /* JADX INFO: renamed from: a */
    public static a m22617a() {
        return new C4778c.b().m22660f(-1).mo22627e(-1).mo22625c(-1).mo22624b(f19117a).mo22626d(f19118b);
    }

    /* JADX INFO: renamed from: b */
    public abstract Range<Integer> mo22618b();

    /* JADX INFO: renamed from: c */
    public abstract int mo22619c();

    /* JADX INFO: renamed from: d */
    public abstract Range<Integer> mo22620d();

    /* JADX INFO: renamed from: e */
    public abstract int mo22621e();

    /* JADX INFO: renamed from: f */
    public abstract int mo22622f();
}
