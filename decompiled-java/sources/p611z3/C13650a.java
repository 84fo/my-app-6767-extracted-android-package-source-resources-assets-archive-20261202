package p611z3;

import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import p519w1.C12405j;

/* JADX INFO: renamed from: z3.a */
/* JADX INFO: loaded from: classes.dex */
public class C13650a {

    /* JADX INFO: renamed from: g */
    public static final ThreadLocal<C13650a> f49878g = new ThreadLocal<>();

    /* JADX INFO: renamed from: d */
    public c f49882d;

    /* JADX INFO: renamed from: a */
    public final C12405j<b, Long> f49879a = new C12405j<>();

    /* JADX INFO: renamed from: b */
    public final ArrayList<b> f49880b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public final a f49881c = new a();

    /* JADX INFO: renamed from: e */
    public long f49883e = 0;

    /* JADX INFO: renamed from: f */
    public boolean f49884f = false;

    /* JADX INFO: renamed from: z3.a$a */
    public class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public void m52023a() {
            C13650a.this.f49883e = SystemClock.uptimeMillis();
            C13650a c13650a = C13650a.this;
            c13650a.m52019c(c13650a.f49883e);
            if (C13650a.this.f49880b.size() > 0) {
                C13650a.this.m52020e().mo52025a();
            }
        }
    }

    /* JADX INFO: renamed from: z3.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo52024a(long j10);
    }

    /* JADX INFO: renamed from: z3.a$c */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        public final a f49886a;

        public c(a aVar) {
            this.f49886a = aVar;
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo52025a();
    }

    /* JADX INFO: renamed from: z3.a$d */
    public static class d extends c {

        /* JADX INFO: renamed from: b */
        public final Choreographer f49887b;

        /* JADX INFO: renamed from: c */
        public final Choreographer.FrameCallback f49888c;

        /* JADX INFO: renamed from: z3.a$d$a */
        public class a implements Choreographer.FrameCallback {
            public a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j10) {
                d.this.f49886a.m52023a();
            }
        }

        public d(a aVar) {
            super(aVar);
            this.f49887b = Choreographer.getInstance();
            this.f49888c = new a();
        }

        @Override // p611z3.C13650a.c
        /* JADX INFO: renamed from: a */
        public void mo52025a() {
            this.f49887b.postFrameCallback(this.f49888c);
        }
    }

    /* JADX INFO: renamed from: d */
    public static C13650a m52016d() {
        ThreadLocal<C13650a> threadLocal = f49878g;
        if (threadLocal.get() == null) {
            threadLocal.set(new C13650a());
        }
        return threadLocal.get();
    }

    /* JADX INFO: renamed from: a */
    public void m52017a(b bVar, long j10) {
        if (this.f49880b.size() == 0) {
            m52020e().mo52025a();
        }
        if (!this.f49880b.contains(bVar)) {
            this.f49880b.add(bVar);
        }
        if (j10 > 0) {
            this.f49879a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j10));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m52018b() {
        if (this.f49884f) {
            for (int size = this.f49880b.size() - 1; size >= 0; size--) {
                if (this.f49880b.get(size) == null) {
                    this.f49880b.remove(size);
                }
            }
            this.f49884f = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m52019c(long j10) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i10 = 0; i10 < this.f49880b.size(); i10++) {
            b bVar = this.f49880b.get(i10);
            if (bVar != null && m52021f(bVar, jUptimeMillis)) {
                bVar.mo52024a(j10);
            }
        }
        m52018b();
    }

    /* JADX INFO: renamed from: e */
    public c m52020e() {
        if (this.f49882d == null) {
            this.f49882d = new d(this.f49881c);
        }
        return this.f49882d;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m52021f(b bVar, long j10) {
        Long l10 = this.f49879a.get(bVar);
        if (l10 == null) {
            return true;
        }
        if (l10.longValue() >= j10) {
            return false;
        }
        this.f49879a.remove(bVar);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void m52022g(b bVar) {
        this.f49879a.remove(bVar);
        int iIndexOf = this.f49880b.indexOf(bVar);
        if (iIndexOf >= 0) {
            this.f49880b.set(iIndexOf, null);
            this.f49884f = true;
        }
    }
}
