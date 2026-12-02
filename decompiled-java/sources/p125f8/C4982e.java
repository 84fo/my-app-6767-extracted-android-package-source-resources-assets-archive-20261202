package p125f8;

import wf.InterfaceC12576d;

/* JADX INFO: renamed from: f8.e */
/* JADX INFO: loaded from: classes.dex */
public final class C4982e {

    /* JADX INFO: renamed from: c */
    public static final C4982e f20195c = new a().m23836a();

    /* JADX INFO: renamed from: a */
    public final long f20196a;

    /* JADX INFO: renamed from: b */
    public final long f20197b;

    /* JADX INFO: renamed from: f8.e$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f20198a = 0;

        /* JADX INFO: renamed from: b */
        public long f20199b = 0;

        /* JADX INFO: renamed from: a */
        public C4982e m23836a() {
            return new C4982e(this.f20198a, this.f20199b);
        }

        /* JADX INFO: renamed from: b */
        public a m23837b(long j10) {
            this.f20198a = j10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m23838c(long j10) {
            this.f20199b = j10;
            return this;
        }
    }

    public C4982e(long j10, long j11) {
        this.f20196a = j10;
        this.f20197b = j11;
    }

    /* JADX INFO: renamed from: c */
    public static a m23833c() {
        return new a();
    }

    @InterfaceC12576d(tag = 1)
    /* JADX INFO: renamed from: a */
    public long m23834a() {
        return this.f20196a;
    }

    @InterfaceC12576d(tag = 2)
    /* JADX INFO: renamed from: b */
    public long m23835b() {
        return this.f20197b;
    }
}
