package p118f1;

import p549x2.C12778g;

/* JADX INFO: renamed from: f1.f1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4790f1 {
    /* JADX INFO: renamed from: d */
    public static AbstractC4790f1 m22699d(long j10, long j11, AbstractC4774b abstractC4774b) {
        C12778g.m48582b(j10 >= 0, "duration must be positive value.");
        C12778g.m48582b(j11 >= 0, "bytes must be positive value.");
        return new C4806l(j10, j11, abstractC4774b);
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC4774b mo22700a();

    /* JADX INFO: renamed from: b */
    public abstract long mo22701b();

    /* JADX INFO: renamed from: c */
    public abstract long mo22702c();
}
