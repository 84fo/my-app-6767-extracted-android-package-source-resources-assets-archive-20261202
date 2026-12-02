package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import p467u2.C11592o;

/* JADX INFO: renamed from: androidx.recyclerview.widget.j */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0795j implements Runnable {

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal<RunnableC0795j> f3627e = new ThreadLocal<>();

    /* JADX INFO: renamed from: f */
    public static Comparator<c> f3628f = new a();

    /* JADX INFO: renamed from: b */
    public long f3630b;

    /* JADX INFO: renamed from: c */
    public long f3631c;

    /* JADX INFO: renamed from: a */
    public ArrayList<RecyclerView> f3629a = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    public final ArrayList<c> f3632d = new ArrayList<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.j$a */
    public class a implements Comparator<c> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f3640d;
            if ((recyclerView == null) != (cVar2.f3640d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z10 = cVar.f3637a;
            if (z10 != cVar2.f3637a) {
                return z10 ? -1 : 1;
            }
            int i10 = cVar2.f3638b - cVar.f3638b;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.f3639c - cVar2.f3639c;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.j$b */
    @SuppressLint({"VisibleForTests"})
    public static class b implements RecyclerView.AbstractC0770q.c {

        /* JADX INFO: renamed from: a */
        public int f3633a;

        /* JADX INFO: renamed from: b */
        public int f3634b;

        /* JADX INFO: renamed from: c */
        public int[] f3635c;

        /* JADX INFO: renamed from: d */
        public int f3636d;

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q.c
        /* JADX INFO: renamed from: a */
        public void mo4390a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f3636d;
            int i13 = i12 * 2;
            int[] iArr = this.f3635c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f3635c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f3635c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f3635c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f3636d++;
        }

        /* JADX INFO: renamed from: b */
        public void m4723b() {
            int[] iArr = this.f3635c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3636d = 0;
        }

        /* JADX INFO: renamed from: c */
        public void m4724c(RecyclerView recyclerView, boolean z10) {
            this.f3636d = 0;
            int[] iArr = this.f3635c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC0770q abstractC0770q = recyclerView.f3256n;
            if (recyclerView.f3254m == null || abstractC0770q == null || !abstractC0770q.m4381y0()) {
                return;
            }
            if (z10) {
                if (!recyclerView.f3238e.m4587p()) {
                    abstractC0770q.mo3941u(recyclerView.f3254m.mo4216e(), this);
                }
            } else if (!recyclerView.m4093v0()) {
                abstractC0770q.mo3940t(this.f3633a, this.f3634b, recyclerView.f3249j0, this);
            }
            int i10 = this.f3636d;
            if (i10 > abstractC0770q.f3378m) {
                abstractC0770q.f3378m = i10;
                abstractC0770q.f3379n = z10;
                recyclerView.f3234c.m4433P();
            }
        }

        /* JADX INFO: renamed from: d */
        public boolean m4725d(int i10) {
            if (this.f3635c != null) {
                int i11 = this.f3636d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f3635c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void m4726e(int i10, int i11) {
            this.f3633a = i10;
            this.f3634b = i11;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.j$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public boolean f3637a;

        /* JADX INFO: renamed from: b */
        public int f3638b;

        /* JADX INFO: renamed from: c */
        public int f3639c;

        /* JADX INFO: renamed from: d */
        public RecyclerView f3640d;

        /* JADX INFO: renamed from: e */
        public int f3641e;

        /* JADX INFO: renamed from: a */
        public void m4727a() {
            this.f3637a = false;
            this.f3638b = 0;
            this.f3639c = 0;
            this.f3640d = null;
            this.f3641e = 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m4712e(RecyclerView recyclerView, int i10) {
        int iM4627j = recyclerView.f3240f.m4627j();
        for (int i11 = 0; i11 < iM4627j; i11++) {
            RecyclerView.AbstractC0760g0 abstractC0760g0M3975n0 = RecyclerView.m3975n0(recyclerView.f3240f.m4626i(i11));
            if (abstractC0760g0M3975n0.f3331c == i10 && !abstractC0760g0M3975n0.m4204u()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m4713a(RecyclerView recyclerView) {
        if (RecyclerView.f3192F0 && this.f3629a.contains(recyclerView)) {
            throw new IllegalStateException("RecyclerView already present in worker list!");
        }
        this.f3629a.add(recyclerView);
    }

    /* JADX INFO: renamed from: b */
    public final void m4714b() {
        c cVar;
        int size = this.f3629a.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = this.f3629a.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f3247i0.m4724c(recyclerView, false);
                i10 += recyclerView.f3247i0.f3636d;
            }
        }
        this.f3632d.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = this.f3629a.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f3247i0;
                int iAbs = Math.abs(bVar.f3633a) + Math.abs(bVar.f3634b);
                for (int i14 = 0; i14 < bVar.f3636d * 2; i14 += 2) {
                    if (i12 >= this.f3632d.size()) {
                        cVar = new c();
                        this.f3632d.add(cVar);
                    } else {
                        cVar = this.f3632d.get(i12);
                    }
                    int[] iArr = bVar.f3635c;
                    int i15 = iArr[i14 + 1];
                    cVar.f3637a = i15 <= iAbs;
                    cVar.f3638b = iAbs;
                    cVar.f3639c = i15;
                    cVar.f3640d = recyclerView2;
                    cVar.f3641e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f3632d, f3628f);
    }

    /* JADX INFO: renamed from: c */
    public final void m4715c(c cVar, long j10) {
        RecyclerView.AbstractC0760g0 abstractC0760g0M4720i = m4720i(cVar.f3640d, cVar.f3641e, cVar.f3637a ? Long.MAX_VALUE : j10);
        if (abstractC0760g0M4720i == null || abstractC0760g0M4720i.f3330b == null || !abstractC0760g0M4720i.m4203t() || abstractC0760g0M4720i.m4204u()) {
            return;
        }
        m4719h(abstractC0760g0M4720i.f3330b.get(), j10);
    }

    /* JADX INFO: renamed from: d */
    public final void m4716d(long j10) {
        for (int i10 = 0; i10 < this.f3632d.size(); i10++) {
            c cVar = this.f3632d.get(i10);
            if (cVar.f3640d == null) {
                return;
            }
            m4715c(cVar, j10);
            cVar.m4727a();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m4717f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.f3192F0 && !this.f3629a.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f3630b == 0) {
                this.f3630b = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        recyclerView.f3247i0.m4726e(i10, i11);
    }

    /* JADX INFO: renamed from: g */
    public void m4718g(long j10) {
        m4714b();
        m4716d(j10);
    }

    /* JADX INFO: renamed from: h */
    public final void m4719h(RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f3212F && recyclerView.f3240f.m4627j() != 0) {
            recyclerView.m4054g1();
        }
        b bVar = recyclerView.f3247i0;
        bVar.m4724c(recyclerView, true);
        if (bVar.f3636d != 0) {
            try {
                Trace.beginSection(j10 == Long.MAX_VALUE ? "RV Nested Prefetch" : "RV Nested Prefetch forced - needed next frame");
                recyclerView.f3249j0.m4139f(recyclerView.f3254m);
                for (int i10 = 0; i10 < bVar.f3636d * 2; i10 += 2) {
                    m4720i(recyclerView, bVar.f3635c[i10], j10);
                }
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final RecyclerView.AbstractC0760g0 m4720i(RecyclerView recyclerView, int i10, long j10) {
        if (m4712e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.C0777x c0777x = recyclerView.f3234c;
        if (j10 == Long.MAX_VALUE) {
            try {
                if (C11592o.m45004c()) {
                    Trace.beginSection("RV Prefetch forced - needed next frame");
                }
            } finally {
                recyclerView.m4027S0(false);
                Trace.endSection();
            }
        }
        recyclerView.m4023Q0();
        RecyclerView.AbstractC0760g0 abstractC0760g0M4431N = c0777x.m4431N(i10, false, j10);
        if (abstractC0760g0M4431N != null) {
            if (!abstractC0760g0M4431N.m4203t() || abstractC0760g0M4431N.m4204u()) {
                c0777x.m4436a(abstractC0760g0M4431N, false);
            } else {
                c0777x.m4424G(abstractC0760g0M4431N.f3329a);
            }
        }
        return abstractC0760g0M4431N;
    }

    /* JADX INFO: renamed from: j */
    public void m4721j(RecyclerView recyclerView) {
        boolean zRemove = this.f3629a.remove(recyclerView);
        if (RecyclerView.f3192F0 && !zRemove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Trace.beginSection("RV Prefetch");
            if (!this.f3629a.isEmpty()) {
                int size = this.f3629a.size();
                long jMax = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = this.f3629a.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m4718g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f3631c);
                }
            }
        } finally {
            this.f3630b = 0L;
            Trace.endSection();
        }
    }
}
