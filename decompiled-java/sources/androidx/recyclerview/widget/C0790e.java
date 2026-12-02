package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.e */
/* JADX INFO: loaded from: classes.dex */
public class C0790e {

    /* JADX INFO: renamed from: a */
    public final b f3504a;

    /* JADX INFO: renamed from: e */
    public View f3508e;

    /* JADX INFO: renamed from: d */
    public int f3507d = 0;

    /* JADX INFO: renamed from: b */
    public final a f3505b = new a();

    /* JADX INFO: renamed from: c */
    public final List<View> f3506c = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public long f3509a = 0;

        /* JADX INFO: renamed from: b */
        public a f3510b;

        /* JADX INFO: renamed from: a */
        public void m4638a(int i10) {
            if (i10 < 64) {
                this.f3509a &= ~(1 << i10);
                return;
            }
            a aVar = this.f3510b;
            if (aVar != null) {
                aVar.m4638a(i10 - 64);
            }
        }

        /* JADX INFO: renamed from: b */
        public int m4639b(int i10) {
            a aVar = this.f3510b;
            if (aVar == null) {
                return i10 >= 64 ? Long.bitCount(this.f3509a) : Long.bitCount(this.f3509a & ((1 << i10) - 1));
            }
            return i10 < 64 ? Long.bitCount(this.f3509a & ((1 << i10) - 1)) : aVar.m4639b(i10 - 64) + Long.bitCount(this.f3509a);
        }

        /* JADX INFO: renamed from: c */
        public final void m4640c() {
            if (this.f3510b == null) {
                this.f3510b = new a();
            }
        }

        /* JADX INFO: renamed from: d */
        public boolean m4641d(int i10) {
            if (i10 < 64) {
                return (this.f3509a & (1 << i10)) != 0;
            }
            m4640c();
            return this.f3510b.m4641d(i10 - 64);
        }

        /* JADX INFO: renamed from: e */
        public void m4642e(int i10, boolean z10) {
            if (i10 >= 64) {
                m4640c();
                this.f3510b.m4642e(i10 - 64, z10);
                return;
            }
            long j10 = this.f3509a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f3509a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                m4645h(i10);
            } else {
                m4638a(i10);
            }
            if (z11 || this.f3510b != null) {
                m4640c();
                this.f3510b.m4642e(0, z11);
            }
        }

        /* JADX INFO: renamed from: f */
        public boolean m4643f(int i10) {
            if (i10 >= 64) {
                m4640c();
                return this.f3510b.m4643f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f3509a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f3509a = j12;
            long j13 = j10 - 1;
            this.f3509a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f3510b;
            if (aVar != null) {
                if (aVar.m4641d(0)) {
                    m4645h(63);
                }
                this.f3510b.m4643f(0);
            }
            return z10;
        }

        /* JADX INFO: renamed from: g */
        public void m4644g() {
            this.f3509a = 0L;
            a aVar = this.f3510b;
            if (aVar != null) {
                aVar.m4644g();
            }
        }

        /* JADX INFO: renamed from: h */
        public void m4645h(int i10) {
            if (i10 < 64) {
                this.f3509a |= 1 << i10;
            } else {
                m4640c();
                this.f3510b.m4645h(i10 - 64);
            }
        }

        public String toString() {
            if (this.f3510b == null) {
                return Long.toBinaryString(this.f3509a);
            }
            return this.f3510b.toString() + "xx" + Long.toBinaryString(this.f3509a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        View mo4146a(int i10);

        void addView(View view, int i10);

        /* JADX INFO: renamed from: b */
        void mo4147b(View view);

        /* JADX INFO: renamed from: c */
        int mo4148c();

        /* JADX INFO: renamed from: d */
        RecyclerView.AbstractC0760g0 mo4149d(View view);

        /* JADX INFO: renamed from: e */
        void mo4150e(int i10);

        /* JADX INFO: renamed from: f */
        void mo4151f();

        /* JADX INFO: renamed from: g */
        int mo4152g(View view);

        /* JADX INFO: renamed from: h */
        void mo4153h(View view);

        /* JADX INFO: renamed from: i */
        void mo4154i(int i10);

        /* JADX INFO: renamed from: j */
        void mo4155j(View view, int i10, ViewGroup.LayoutParams layoutParams);
    }

    public C0790e(b bVar) {
        this.f3504a = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m4618a(View view, int i10, boolean z10) {
        int iMo4148c = i10 < 0 ? this.f3504a.mo4148c() : m4625h(i10);
        this.f3505b.m4642e(iMo4148c, z10);
        if (z10) {
            m4629l(view);
        }
        this.f3504a.addView(view, iMo4148c);
    }

    /* JADX INFO: renamed from: b */
    public void m4619b(View view, boolean z10) {
        m4618a(view, -1, z10);
    }

    /* JADX INFO: renamed from: c */
    public void m4620c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int iMo4148c = i10 < 0 ? this.f3504a.mo4148c() : m4625h(i10);
        this.f3505b.m4642e(iMo4148c, z10);
        if (z10) {
            m4629l(view);
        }
        this.f3504a.mo4155j(view, iMo4148c, layoutParams);
    }

    /* JADX INFO: renamed from: d */
    public void m4621d(int i10) {
        int iM4625h = m4625h(i10);
        this.f3505b.m4643f(iM4625h);
        this.f3504a.mo4150e(iM4625h);
    }

    /* JADX INFO: renamed from: e */
    public View m4622e(int i10) {
        int size = this.f3506c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = this.f3506c.get(i11);
            RecyclerView.AbstractC0760g0 abstractC0760g0Mo4149d = this.f3504a.mo4149d(view);
            if (abstractC0760g0Mo4149d.m4197n() == i10 && !abstractC0760g0Mo4149d.m4204u() && !abstractC0760g0Mo4149d.m4206w()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public View m4623f(int i10) {
        return this.f3504a.mo4146a(m4625h(i10));
    }

    /* JADX INFO: renamed from: g */
    public int m4624g() {
        return this.f3504a.mo4148c() - this.f3506c.size();
    }

    /* JADX INFO: renamed from: h */
    public final int m4625h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int iMo4148c = this.f3504a.mo4148c();
        int i11 = i10;
        while (i11 < iMo4148c) {
            int iM4639b = i10 - (i11 - this.f3505b.m4639b(i11));
            if (iM4639b == 0) {
                while (this.f3505b.m4641d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iM4639b;
        }
        return -1;
    }

    /* JADX INFO: renamed from: i */
    public View m4626i(int i10) {
        return this.f3504a.mo4146a(i10);
    }

    /* JADX INFO: renamed from: j */
    public int m4627j() {
        return this.f3504a.mo4148c();
    }

    /* JADX INFO: renamed from: k */
    public void m4628k(View view) {
        int iMo4152g = this.f3504a.mo4152g(view);
        if (iMo4152g >= 0) {
            this.f3505b.m4645h(iMo4152g);
            m4629l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m4629l(View view) {
        this.f3506c.add(view);
        this.f3504a.mo4147b(view);
    }

    /* JADX INFO: renamed from: m */
    public int m4630m(View view) {
        int iMo4152g = this.f3504a.mo4152g(view);
        if (iMo4152g == -1 || this.f3505b.m4641d(iMo4152g)) {
            return -1;
        }
        return iMo4152g - this.f3505b.m4639b(iMo4152g);
    }

    /* JADX INFO: renamed from: n */
    public boolean m4631n(View view) {
        return this.f3506c.contains(view);
    }

    /* JADX INFO: renamed from: o */
    public void m4632o() {
        this.f3505b.m4644g();
        for (int size = this.f3506c.size() - 1; size >= 0; size--) {
            this.f3504a.mo4153h(this.f3506c.get(size));
            this.f3506c.remove(size);
        }
        this.f3504a.mo4151f();
    }

    /* JADX INFO: renamed from: p */
    public void m4633p(View view) {
        int i10 = this.f3507d;
        if (i10 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            this.f3507d = 1;
            this.f3508e = view;
            int iMo4152g = this.f3504a.mo4152g(view);
            if (iMo4152g >= 0) {
                if (this.f3505b.m4643f(iMo4152g)) {
                    m4637t(view);
                }
                this.f3504a.mo4154i(iMo4152g);
            }
        } finally {
            this.f3507d = 0;
            this.f3508e = null;
        }
    }

    /* JADX INFO: renamed from: q */
    public void m4634q(int i10) {
        int i11 = this.f3507d;
        if (i11 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i11 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            int iM4625h = m4625h(i10);
            View viewMo4146a = this.f3504a.mo4146a(iM4625h);
            if (viewMo4146a != null) {
                this.f3507d = 1;
                this.f3508e = viewMo4146a;
                if (this.f3505b.m4643f(iM4625h)) {
                    m4637t(viewMo4146a);
                }
                this.f3504a.mo4154i(iM4625h);
            }
        } finally {
            this.f3507d = 0;
            this.f3508e = null;
        }
    }

    /* JADX INFO: renamed from: r */
    public boolean m4635r(View view) {
        int i10 = this.f3507d;
        if (i10 == 1) {
            if (this.f3508e == view) {
                return false;
            }
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
        }
        try {
            this.f3507d = 2;
            int iMo4152g = this.f3504a.mo4152g(view);
            if (iMo4152g == -1) {
                m4637t(view);
                return true;
            }
            if (!this.f3505b.m4641d(iMo4152g)) {
                return false;
            }
            this.f3505b.m4643f(iMo4152g);
            m4637t(view);
            this.f3504a.mo4154i(iMo4152g);
            return true;
        } finally {
            this.f3507d = 0;
        }
    }

    /* JADX INFO: renamed from: s */
    public void m4636s(View view) {
        int iMo4152g = this.f3504a.mo4152g(view);
        if (iMo4152g < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f3505b.m4641d(iMo4152g)) {
            this.f3505b.m4638a(iMo4152g);
            m4637t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m4637t(View view) {
        if (!this.f3506c.remove(view)) {
            return false;
        }
        this.f3504a.mo4153h(view);
        return true;
    }

    public String toString() {
        return this.f3505b.toString() + ", hidden list:" + this.f3506c.size();
    }
}
