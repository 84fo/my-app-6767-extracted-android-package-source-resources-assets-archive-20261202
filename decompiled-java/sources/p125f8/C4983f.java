package p125f8;

import wf.InterfaceC12576d;

/* JADX INFO: renamed from: f8.f */
/* JADX INFO: loaded from: classes.dex */
public final class C4983f {

    /* JADX INFO: renamed from: c */
    public static final C4983f f20200c = new a().m23842a();

    /* JADX INFO: renamed from: a */
    public final long f20201a;

    /* JADX INFO: renamed from: b */
    public final long f20202b;

    /* JADX INFO: renamed from: f8.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f20203a = 0;

        /* JADX INFO: renamed from: b */
        public long f20204b = 0;

        /* JADX INFO: renamed from: a */
        public C4983f m23842a() {
            return new C4983f(this.f20203a, this.f20204b);
        }

        /* JADX INFO: renamed from: b */
        public a m23843b(long j10) {
            this.f20204b = j10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m23844c(long j10) {
            this.f20203a = j10;
            return this;
        }
    }

    public C4983f(long j10, long j11) {
        this.f20201a = j10;
        this.f20202b = j11;
    }

    /* JADX INFO: renamed from: c */
    public static a m23839c() {
        return new a();
    }

    @InterfaceC12576d(tag = 2)
    /* JADX INFO: renamed from: a */
    public long m23840a() {
        return this.f20202b;
    }

    @InterfaceC12576d(tag = 1)
    /* JADX INFO: renamed from: b */
    public long m23841b() {
        return this.f20201a;
    }
}
