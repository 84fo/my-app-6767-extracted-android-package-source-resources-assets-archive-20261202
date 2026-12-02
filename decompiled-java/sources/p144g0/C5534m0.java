package p144g0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p549x2.C12778g;

/* JADX INFO: renamed from: g0.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5534m0 {

    /* JADX INFO: renamed from: a */
    public final List<C5567u1> f21682a;

    /* JADX INFO: renamed from: b */
    public final List<C5567u1> f21683b;

    /* JADX INFO: renamed from: c */
    public final List<C5567u1> f21684c;

    /* JADX INFO: renamed from: d */
    public final long f21685d;

    public C5534m0(a aVar) {
        this.f21682a = Collections.unmodifiableList(aVar.f21686a);
        this.f21683b = Collections.unmodifiableList(aVar.f21687b);
        this.f21684c = Collections.unmodifiableList(aVar.f21688c);
        this.f21685d = aVar.f21689d;
    }

    /* JADX INFO: renamed from: a */
    public long m25256a() {
        return this.f21685d;
    }

    /* JADX INFO: renamed from: b */
    public List<C5567u1> m25257b() {
        return this.f21683b;
    }

    /* JADX INFO: renamed from: c */
    public List<C5567u1> m25258c() {
        return this.f21682a;
    }

    /* JADX INFO: renamed from: d */
    public List<C5567u1> m25259d() {
        return this.f21684c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m25260e() {
        return this.f21685d > 0;
    }

    /* JADX INFO: renamed from: g0.m0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final List<C5567u1> f21686a;

        /* JADX INFO: renamed from: b */
        public final List<C5567u1> f21687b;

        /* JADX INFO: renamed from: c */
        public final List<C5567u1> f21688c;

        /* JADX INFO: renamed from: d */
        public long f21689d;

        public a(C5567u1 c5567u1, int i10) {
            this.f21686a = new ArrayList();
            this.f21687b = new ArrayList();
            this.f21688c = new ArrayList();
            this.f21689d = 5000L;
            m25261a(c5567u1, i10);
        }

        /* JADX INFO: renamed from: a */
        public a m25261a(C5567u1 c5567u1, int i10) {
            boolean z10 = false;
            C12778g.m48582b(c5567u1 != null, "Point cannot be null.");
            if (i10 >= 1 && i10 <= 7) {
                z10 = true;
            }
            C12778g.m48582b(z10, "Invalid metering mode " + i10);
            if ((i10 & 1) != 0) {
                this.f21686a.add(c5567u1);
            }
            if ((i10 & 2) != 0) {
                this.f21687b.add(c5567u1);
            }
            if ((i10 & 4) != 0) {
                this.f21688c.add(c5567u1);
            }
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C5534m0 m25262b() {
            return new C5534m0(this);
        }

        /* JADX INFO: renamed from: c */
        public a m25263c() {
            this.f21689d = 0L;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m25264d(int i10) {
            if ((i10 & 1) != 0) {
                this.f21686a.clear();
            }
            if ((i10 & 2) != 0) {
                this.f21687b.clear();
            }
            if ((i10 & 4) != 0) {
                this.f21688c.clear();
            }
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m25265e(long j10, TimeUnit timeUnit) {
            C12778g.m48582b(j10 >= 1, "autoCancelDuration must be at least 1");
            this.f21689d = timeUnit.toMillis(j10);
            return this;
        }

        public a(C5534m0 c5534m0) {
            ArrayList arrayList = new ArrayList();
            this.f21686a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f21687b = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            this.f21688c = arrayList3;
            this.f21689d = 5000L;
            arrayList.addAll(c5534m0.m25258c());
            arrayList2.addAll(c5534m0.m25257b());
            arrayList3.addAll(c5534m0.m25259d());
            this.f21689d = c5534m0.m25256a();
        }
    }
}
