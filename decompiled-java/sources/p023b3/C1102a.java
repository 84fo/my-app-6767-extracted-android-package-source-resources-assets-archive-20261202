package p023b3;

import android.graphics.drawable.ColorDrawable;

/* JADX INFO: renamed from: b3.a */
/* JADX INFO: loaded from: classes.dex */
public class C1102a extends AbstractC1103b {

    /* JADX INFO: renamed from: p */
    public final ColorDrawable f4577p;

    /* JADX INFO: renamed from: q */
    public boolean f4578q;

    /* JADX INFO: renamed from: r */
    public int f4579r;

    public C1102a(int i10) {
        super(i10);
        this.f4577p = new ColorDrawable();
        this.f4579r = 0;
    }

    @Override // p023b3.AbstractC1103b
    /* JADX INFO: renamed from: a */
    public void mo6204a(int i10) {
        if (this.f4578q) {
            return;
        }
        m6207q(i10);
    }

    @Override // p023b3.AbstractC1103b
    /* JADX INFO: renamed from: g */
    public boolean mo6205g() {
        return true;
    }

    /* JADX INFO: renamed from: p */
    public void m6206p(int i10) {
        this.f4578q = true;
        m6207q(i10);
    }

    /* JADX INFO: renamed from: q */
    public final void m6207q(int i10) {
        if (this.f4579r != i10) {
            this.f4579r = i10;
            this.f4577p.setColor(i10);
            m6214i(this.f4577p);
        }
    }

    public C1102a(int i10, int i11) {
        this(i10);
        m6206p(i11);
    }
}
