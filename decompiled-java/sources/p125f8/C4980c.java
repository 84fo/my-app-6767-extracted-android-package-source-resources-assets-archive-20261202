package p125f8;

import wf.InterfaceC12575c;
import wf.InterfaceC12576d;

/* JADX INFO: renamed from: f8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C4980c {

    /* JADX INFO: renamed from: c */
    public static final C4980c f20176c = new a().m23824a();

    /* JADX INFO: renamed from: a */
    public final long f20177a;

    /* JADX INFO: renamed from: b */
    public final b f20178b;

    /* JADX INFO: renamed from: f8.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f20179a = 0;

        /* JADX INFO: renamed from: b */
        public b f20180b = b.REASON_UNKNOWN;

        /* JADX INFO: renamed from: a */
        public C4980c m23824a() {
            return new C4980c(this.f20179a, this.f20180b);
        }

        /* JADX INFO: renamed from: b */
        public a m23825b(long j10) {
            this.f20179a = j10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m23826c(b bVar) {
            this.f20180b = bVar;
            return this;
        }
    }

    /* JADX INFO: renamed from: f8.c$b */
    public enum b implements InterfaceC12575c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);


        /* JADX INFO: renamed from: a */
        public final int f20189a;

        b(int i10) {
            this.f20189a = i10;
        }

        @Override // wf.InterfaceC12575c
        public int getNumber() {
            return this.f20189a;
        }
    }

    public C4980c(long j10, b bVar) {
        this.f20177a = j10;
        this.f20178b = bVar;
    }

    /* JADX INFO: renamed from: c */
    public static a m23821c() {
        return new a();
    }

    @InterfaceC12576d(tag = 1)
    /* JADX INFO: renamed from: a */
    public long m23822a() {
        return this.f20177a;
    }

    @InterfaceC12576d(tag = 3)
    /* JADX INFO: renamed from: b */
    public b m23823b() {
        return this.f20178b;
    }
}
