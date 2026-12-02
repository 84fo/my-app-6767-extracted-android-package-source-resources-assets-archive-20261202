package p144g0;

import p297n0.C8441a1;
import p297n0.C8450b4;
import p297n0.InterfaceC8518n3;
import p549x2.C12778g;

/* JADX INFO: renamed from: g0.c2 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5496c2 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC5496c2 f21507a = new InterfaceC5496c2() { // from class: g0.b2
        @Override // p144g0.InterfaceC5496c2
        /* JADX INFO: renamed from: e */
        public final InterfaceC5496c2.c mo25037e(InterfaceC5496c2.b bVar) {
            return InterfaceC5496c2.c.f21512d;
        }
    };

    /* JADX INFO: renamed from: b */
    public static final InterfaceC5496c2 f21508b = new C8441a1.b(m25041c());

    /* JADX INFO: renamed from: c */
    public static final InterfaceC5496c2 f21509c = new C8441a1(m25041c());

    /* JADX INFO: renamed from: g0.c2$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC5496c2 f21510a;

        /* JADX INFO: renamed from: b */
        public long f21511b;

        public a(InterfaceC5496c2 interfaceC5496c2) {
            this.f21510a = interfaceC5496c2;
            this.f21511b = interfaceC5496c2.mo25043a();
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC5496c2 m25044a() {
            InterfaceC5496c2 interfaceC5496c2 = this.f21510a;
            return interfaceC5496c2 instanceof InterfaceC8518n3 ? ((InterfaceC8518n3) interfaceC5496c2).mo34689b(this.f21511b) : new C8450b4(this.f21511b, this.f21510a);
        }
    }

    /* JADX INFO: renamed from: g0.c2$b */
    public interface b {
        /* JADX INFO: renamed from: n */
        int mo25045n();

        /* JADX INFO: renamed from: o */
        Throwable mo25046o();

        /* JADX INFO: renamed from: p */
        long mo25047p();
    }

    /* JADX INFO: renamed from: g0.c2$c */
    public static final class c {

        /* JADX INFO: renamed from: d */
        public static final c f21512d = new c(false, 0);

        /* JADX INFO: renamed from: e */
        public static final c f21513e = new c(true);

        /* JADX INFO: renamed from: f */
        public static final c f21514f = new c(true, 100);

        /* JADX INFO: renamed from: g */
        public static c f21515g = new c(false, 0, true);

        /* JADX INFO: renamed from: a */
        public final long f21516a;

        /* JADX INFO: renamed from: b */
        public final boolean f21517b;

        /* JADX INFO: renamed from: c */
        public final boolean f21518c;

        public c(boolean z10) {
            this(z10, m25048a());
        }

        /* JADX INFO: renamed from: a */
        public static long m25048a() {
            return 500L;
        }

        /* JADX INFO: renamed from: b */
        public long m25049b() {
            return this.f21516a;
        }

        /* JADX INFO: renamed from: c */
        public boolean m25050c() {
            return this.f21518c;
        }

        /* JADX INFO: renamed from: d */
        public boolean m25051d() {
            return this.f21517b;
        }

        public c(boolean z10, long j10) {
            this(z10, j10, false);
        }

        public c(boolean z10, long j10, boolean z11) {
            this.f21517b = z10;
            this.f21516a = j10;
            if (z11) {
                C12778g.m48582b(!z10, "shouldRetry must be false when completeWithoutFailure is set to true");
            }
            this.f21518c = z11;
        }
    }

    /* JADX INFO: renamed from: c */
    static long m25041c() {
        return 6000L;
    }

    /* JADX INFO: renamed from: a */
    default long mo25043a() {
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    c mo25037e(b bVar);
}
