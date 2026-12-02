package p241k8;

import backtraceio.library.services.BacktraceMetrics;
import com.google.mlkit.common.MlKitException;

/* JADX INFO: renamed from: k8.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6997e {

    /* JADX INFO: renamed from: a */
    public static final AbstractC6997e f27635a = m29437a().mo29422f(10485760).mo29420d(MlKitException.CODE_SCANNER_UNAVAILABLE).mo29418b(BacktraceMetrics.defaultTimeBetweenRetriesMs).mo29419c(604800000).mo29421e(81920).mo29417a();

    /* JADX INFO: renamed from: k8.e$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC6997e mo29417a();

        /* JADX INFO: renamed from: b */
        public abstract a mo29418b(int i10);

        /* JADX INFO: renamed from: c */
        public abstract a mo29419c(long j10);

        /* JADX INFO: renamed from: d */
        public abstract a mo29420d(int i10);

        /* JADX INFO: renamed from: e */
        public abstract a mo29421e(int i10);

        /* JADX INFO: renamed from: f */
        public abstract a mo29422f(long j10);
    }

    /* JADX INFO: renamed from: a */
    public static a m29437a() {
        return new C6989a.b();
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo29412b();

    /* JADX INFO: renamed from: c */
    public abstract long mo29413c();

    /* JADX INFO: renamed from: d */
    public abstract int mo29414d();

    /* JADX INFO: renamed from: e */
    public abstract int mo29415e();

    /* JADX INFO: renamed from: f */
    public abstract long mo29416f();
}
