package com.google.android.material.carousel;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p245kc.C7098a;

/* JADX INFO: renamed from: com.google.android.material.carousel.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C2642b {

    /* JADX INFO: renamed from: a */
    public final float f9949a;

    /* JADX INFO: renamed from: b */
    public final List<c> f9950b;

    /* JADX INFO: renamed from: c */
    public final int f9951c;

    /* JADX INFO: renamed from: d */
    public final int f9952d;

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final float f9953a;

        /* JADX INFO: renamed from: b */
        public final float f9954b;

        /* JADX INFO: renamed from: d */
        public c f9956d;

        /* JADX INFO: renamed from: e */
        public c f9957e;

        /* JADX INFO: renamed from: c */
        public final List<c> f9955c = new ArrayList();

        /* JADX INFO: renamed from: f */
        public int f9958f = -1;

        /* JADX INFO: renamed from: g */
        public int f9959g = -1;

        /* JADX INFO: renamed from: h */
        public float f9960h = 0.0f;

        /* JADX INFO: renamed from: i */
        public int f9961i = -1;

        public b(float f10, float f11) {
            this.f9953a = f10;
            this.f9954b = f11;
        }

        /* JADX INFO: renamed from: j */
        public static float m12705j(float f10, float f11, int i10, int i11) {
            return (f10 - (i10 * f11)) + (i11 * f11);
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public b m12706a(float f10, float f11, float f12) {
            return m12709d(f10, f11, f12, false, true);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public b m12707b(float f10, float f11, float f12) {
            return m12708c(f10, f11, f12, false);
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public b m12708c(float f10, float f11, float f12, boolean z10) {
            return m12709d(f10, f11, f12, z10, false);
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public b m12709d(float f10, float f11, float f12, boolean z10, boolean z11) {
            float fAbs;
            float f13 = f12 / 2.0f;
            float f14 = f10 - f13;
            float f15 = f13 + f10;
            float f16 = this.f9954b;
            if (f15 > f16) {
                fAbs = Math.abs(f15 - Math.max(f15 - f12, f16));
            } else {
                fAbs = 0.0f;
                if (f14 < 0.0f) {
                    fAbs = Math.abs(f14 - Math.min(f14 + f12, 0.0f));
                }
            }
            return m12710e(f10, f11, f12, z10, z11, fAbs);
        }

        @NonNull
        /* JADX INFO: renamed from: e */
        public b m12710e(float f10, float f11, float f12, boolean z10, boolean z11, float f13) {
            return m12711f(f10, f11, f12, z10, z11, f13, 0.0f, 0.0f);
        }

        @NonNull
        /* JADX INFO: renamed from: f */
        public b m12711f(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, float f15) {
            if (f12 <= 0.0f) {
                return this;
            }
            if (z11) {
                if (z10) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i10 = this.f9961i;
                if (i10 != -1 && i10 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f9961i = this.f9955c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f10, f11, f12, z11, f13, f14, f15);
            if (z10) {
                if (this.f9956d == null) {
                    this.f9956d = cVar;
                    this.f9958f = this.f9955c.size();
                }
                if (this.f9959g != -1 && this.f9955c.size() - this.f9959g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.f9956d.f9965d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f9957e = cVar;
                this.f9959g = this.f9955c.size();
            } else {
                if (this.f9956d == null && cVar.f9965d < this.f9960h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f9957e != null && cVar.f9965d > this.f9960h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f9960h = cVar.f9965d;
            this.f9955c.add(cVar);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: g */
        public b m12712g(float f10, float f11, float f12, int i10) {
            return m12713h(f10, f11, f12, i10, false);
        }

        @NonNull
        /* JADX INFO: renamed from: h */
        public b m12713h(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 > 0 && f12 > 0.0f) {
                for (int i11 = 0; i11 < i10; i11++) {
                    m12708c((i11 * f12) + f10, f11, f12, z10);
                }
            }
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: i */
        public C2642b m12714i() {
            if (this.f9956d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f9955c.size(); i10++) {
                c cVar = this.f9955c.get(i10);
                arrayList.add(new c(m12705j(this.f9956d.f9963b, this.f9953a, this.f9958f, i10), cVar.f9963b, cVar.f9964c, cVar.f9965d, cVar.f9966e, cVar.f9967f, cVar.f9968g, cVar.f9969h));
            }
            return new C2642b(this.f9953a, arrayList, this.f9958f, this.f9959g);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final float f9962a;

        /* JADX INFO: renamed from: b */
        public final float f9963b;

        /* JADX INFO: renamed from: c */
        public final float f9964c;

        /* JADX INFO: renamed from: d */
        public final float f9965d;

        /* JADX INFO: renamed from: e */
        public final boolean f9966e;

        /* JADX INFO: renamed from: f */
        public final float f9967f;

        /* JADX INFO: renamed from: g */
        public final float f9968g;

        /* JADX INFO: renamed from: h */
        public final float f9969h;

        public c(float f10, float f11, float f12, float f13) {
            this(f10, f11, f12, f13, false, 0.0f, 0.0f, 0.0f);
        }

        /* JADX INFO: renamed from: a */
        public static c m12715a(c cVar, c cVar2, float f10) {
            return new c(C7098a.m29605a(cVar.f9962a, cVar2.f9962a, f10), C7098a.m29605a(cVar.f9963b, cVar2.f9963b, f10), C7098a.m29605a(cVar.f9964c, cVar2.f9964c, f10), C7098a.m29605a(cVar.f9965d, cVar2.f9965d, f10));
        }

        public c(float f10, float f11, float f12, float f13, boolean z10, float f14, float f15, float f16) {
            this.f9962a = f10;
            this.f9963b = f11;
            this.f9964c = f12;
            this.f9965d = f13;
            this.f9966e = z10;
            this.f9967f = f14;
            this.f9968g = f15;
            this.f9969h = f16;
        }
    }

    /* JADX INFO: renamed from: m */
    public static C2642b m12691m(C2642b c2642b, C2642b c2642b2, float f10) {
        if (c2642b.m12698f() != c2642b2.m12698f()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List<c> listM12699g = c2642b.m12699g();
        List<c> listM12699g2 = c2642b2.m12699g();
        if (listM12699g.size() != listM12699g2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < c2642b.m12699g().size(); i10++) {
            arrayList.add(c.m12715a(listM12699g.get(i10), listM12699g2.get(i10), f10));
        }
        return new C2642b(c2642b.m12698f(), arrayList, C7098a.m29607c(c2642b.m12694b(), c2642b2.m12694b(), f10), C7098a.m29607c(c2642b.m12701i(), c2642b2.m12701i(), f10));
    }

    /* JADX INFO: renamed from: n */
    public static C2642b m12692n(C2642b c2642b, float f10) {
        b bVar = new b(c2642b.m12698f(), f10);
        float f11 = (f10 - c2642b.m12702j().f9963b) - (c2642b.m12702j().f9965d / 2.0f);
        int size = c2642b.m12699g().size() - 1;
        while (size >= 0) {
            c cVar = c2642b.m12699g().get(size);
            bVar.m12709d((cVar.f9965d / 2.0f) + f11, cVar.f9964c, cVar.f9965d, size >= c2642b.m12694b() && size <= c2642b.m12701i(), cVar.f9966e);
            f11 += cVar.f9965d;
            size--;
        }
        return bVar.m12714i();
    }

    /* JADX INFO: renamed from: a */
    public c m12693a() {
        return this.f9950b.get(this.f9951c);
    }

    /* JADX INFO: renamed from: b */
    public int m12694b() {
        return this.f9951c;
    }

    /* JADX INFO: renamed from: c */
    public c m12695c() {
        return this.f9950b.get(0);
    }

    /* JADX INFO: renamed from: d */
    public c m12696d() {
        for (int i10 = 0; i10 < this.f9950b.size(); i10++) {
            c cVar = this.f9950b.get(i10);
            if (!cVar.f9966e) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public List<c> m12697e() {
        return this.f9950b.subList(this.f9951c, this.f9952d + 1);
    }

    /* JADX INFO: renamed from: f */
    public float m12698f() {
        return this.f9949a;
    }

    /* JADX INFO: renamed from: g */
    public List<c> m12699g() {
        return this.f9950b;
    }

    /* JADX INFO: renamed from: h */
    public c m12700h() {
        return this.f9950b.get(this.f9952d);
    }

    /* JADX INFO: renamed from: i */
    public int m12701i() {
        return this.f9952d;
    }

    /* JADX INFO: renamed from: j */
    public c m12702j() {
        List<c> list = this.f9950b;
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: k */
    public c m12703k() {
        for (int size = this.f9950b.size() - 1; size >= 0; size--) {
            c cVar = this.f9950b.get(size);
            if (!cVar.f9966e) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public int m12704l() {
        Iterator<c> it = this.f9950b.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next().f9966e) {
                i10++;
            }
        }
        return this.f9950b.size() - i10;
    }

    public C2642b(float f10, List<c> list, int i10, int i11) {
        this.f9949a = f10;
        this.f9950b = Collections.unmodifiableList(list);
        this.f9951c = i10;
        this.f9952d = i11;
    }
}
