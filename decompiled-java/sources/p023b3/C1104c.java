package p023b3;

import android.graphics.RectF;
import androidx.core.graphics.Insets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: b3.c */
/* JADX INFO: loaded from: classes.dex */
public class C1104c implements C1108g.c {

    /* JADX INFO: renamed from: a */
    public final ArrayList<AbstractC1103b> f4604a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public final C1108g f4605b;

    /* JADX INFO: renamed from: c */
    public Insets f4606c;

    /* JADX INFO: renamed from: d */
    public Insets f4607d;

    /* JADX INFO: renamed from: e */
    public int f4608e;

    /* JADX INFO: renamed from: f */
    public boolean f4609f;

    public C1104c(C1108g c1108g, List<AbstractC1103b> list) {
        Insets insets = Insets.NONE;
        this.f4606c = insets;
        this.f4607d = insets;
        m6261f(list, false);
        m6261f(list, true);
        c1108g.m6276g(this);
        this.f4605b = c1108g;
    }

    @Override // p023b3.C1108g.c
    /* JADX INFO: renamed from: a */
    public void mo6256a(int i10, Insets insets, RectF rectF) {
        Insets insets2 = this.f4607d;
        for (int size = this.f4604a.size() - 1; size >= 0; size--) {
            AbstractC1103b abstractC1103b = this.f4604a.get(size);
            int iM6211e = abstractC1103b.m6211e();
            if ((iM6211e & i10) != 0) {
                abstractC1103b.m6217l(true);
                if (iM6211e == 1) {
                    int i11 = insets2.left;
                    if (i11 > 0) {
                        abstractC1103b.m6216k(insets.left / i11);
                    }
                    abstractC1103b.m6215j(rectF.left);
                } else if (iM6211e == 2) {
                    int i12 = insets2.top;
                    if (i12 > 0) {
                        abstractC1103b.m6216k(insets.top / i12);
                    }
                    abstractC1103b.m6215j(rectF.top);
                } else if (iM6211e == 4) {
                    int i13 = insets2.right;
                    if (i13 > 0) {
                        abstractC1103b.m6216k(insets.right / i13);
                    }
                    abstractC1103b.m6215j(rectF.right);
                } else if (iM6211e == 8) {
                    int i14 = insets2.bottom;
                    if (i14 > 0) {
                        abstractC1103b.m6216k(insets.bottom / i14);
                    }
                    abstractC1103b.m6215j(rectF.bottom);
                }
            }
        }
    }

    @Override // p023b3.C1108g.c
    /* JADX INFO: renamed from: b */
    public void mo6257b(Insets insets, Insets insets2) {
        this.f4606c = insets;
        this.f4607d = insets2;
        m6265j();
    }

    @Override // p023b3.C1108g.c
    /* JADX INFO: renamed from: c */
    public void mo6258c() {
        this.f4608e++;
    }

    @Override // p023b3.C1108g.c
    /* JADX INFO: renamed from: d */
    public void mo6259d() {
        int i10 = this.f4608e;
        boolean z10 = i10 > 0;
        int i11 = i10 - 1;
        this.f4608e = i11;
        if (z10 && i11 == 0) {
            m6265j();
        }
    }

    @Override // p023b3.C1108g.c
    /* JADX INFO: renamed from: e */
    public void mo6260e(int i10) {
        for (int size = this.f4604a.size() - 1; size >= 0; size--) {
            this.f4604a.get(size).mo6204a(i10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m6261f(List<AbstractC1103b> list, boolean z10) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC1103b abstractC1103b = list.get(i10);
            if (abstractC1103b.mo6205g() == z10) {
                Object objM6210d = abstractC1103b.m6210d();
                if (objM6210d != null) {
                    throw new IllegalStateException(abstractC1103b + " is already controlled by " + objM6210d);
                }
                abstractC1103b.m6213h(this);
                this.f4604a.add(abstractC1103b);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m6262g() {
        if (this.f4609f) {
            return;
        }
        this.f4609f = true;
        this.f4605b.m6281l(this);
        for (int size = this.f4604a.size() - 1; size >= 0; size--) {
            this.f4604a.get(size).m6213h(null);
        }
        this.f4604a.clear();
    }

    /* JADX INFO: renamed from: h */
    public AbstractC1103b m6263h(int i10) {
        return this.f4604a.get(i10);
    }

    /* JADX INFO: renamed from: i */
    public int m6264i() {
        return this.f4604a.size();
    }

    /* JADX INFO: renamed from: j */
    public final void m6265j() {
        Insets insetsMax = Insets.NONE;
        for (int size = this.f4604a.size() - 1; size >= 0; size--) {
            insetsMax = Insets.max(insetsMax, this.f4604a.get(size).m6208b(this.f4606c, this.f4607d, insetsMax));
        }
    }
}
