package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import backtraceio.library.services.BacktraceMetrics;

/* JADX INFO: renamed from: androidx.recyclerview.widget.l */
/* JADX INFO: loaded from: classes.dex */
public class C0797l extends RecyclerView.AbstractC0750b0 {

    /* JADX INFO: renamed from: k */
    @SuppressLint({"UnknownNullness"})
    public PointF f3653k;

    /* JADX INFO: renamed from: l */
    public final DisplayMetrics f3654l;

    /* JADX INFO: renamed from: n */
    public float f3656n;

    /* JADX INFO: renamed from: i */
    public final LinearInterpolator f3651i = new LinearInterpolator();

    /* JADX INFO: renamed from: j */
    public final DecelerateInterpolator f3652j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m */
    public boolean f3655m = false;

    /* JADX INFO: renamed from: o */
    public int f3657o = 0;

    /* JADX INFO: renamed from: p */
    public int f3658p = 0;

    @SuppressLint({"UnknownNullness"})
    public C0797l(Context context) {
        this.f3654l = context.getResources().getDisplayMetrics();
    }

    /* JADX INFO: renamed from: A */
    public final float m4730A() {
        if (!this.f3655m) {
            this.f3656n = mo4736v(this.f3654l);
            this.f3655m = true;
        }
        return this.f3656n;
    }

    /* JADX INFO: renamed from: B */
    public int m4731B() {
        PointF pointF = this.f3653k;
        if (pointF == null) {
            return 0;
        }
        float f10 = pointF.y;
        if (f10 == 0.0f) {
            return 0;
        }
        return f10 > 0.0f ? 1 : -1;
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: C */
    public void m4732C(RecyclerView.AbstractC0750b0.a aVar) {
        PointF pointFMo4111a = mo4111a(m4116f());
        if (pointFMo4111a == null || (pointFMo4111a.x == 0.0f && pointFMo4111a.y == 0.0f)) {
            aVar.m4130b(m4116f());
            m4128r();
            return;
        }
        m4119i(pointFMo4111a);
        this.f3653k = pointFMo4111a;
        this.f3657o = (int) (pointFMo4111a.x * 10000.0f);
        this.f3658p = (int) (pointFMo4111a.y * 10000.0f);
        aVar.m4132d((int) (this.f3657o * 1.2f), (int) (this.f3658p * 1.2f), (int) (mo4738x(BacktraceMetrics.defaultTimeBetweenRetriesMs) * 1.2f), this.f3651i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0750b0
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: l */
    public void mo4122l(int i10, int i11, RecyclerView.C0752c0 c0752c0, RecyclerView.AbstractC0750b0.a aVar) {
        if (m4113c() == 0) {
            m4128r();
            return;
        }
        this.f3657o = m4739y(this.f3657o, i10);
        int iM4739y = m4739y(this.f3658p, i11);
        this.f3658p = iM4739y;
        if (this.f3657o == 0 && iM4739y == 0) {
            m4732C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0750b0
    /* JADX INFO: renamed from: m */
    public void mo4123m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0750b0
    /* JADX INFO: renamed from: n */
    public void mo4124n() {
        this.f3658p = 0;
        this.f3657o = 0;
        this.f3653k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0750b0
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: o */
    public void mo4125o(View view, RecyclerView.C0752c0 c0752c0, RecyclerView.AbstractC0750b0.a aVar) {
        int iMo4734t = mo4734t(view, m4740z());
        int iMo4735u = mo4735u(view, m4731B());
        int iM4737w = m4737w((int) Math.sqrt((iMo4734t * iMo4734t) + (iMo4735u * iMo4735u)));
        if (iM4737w > 0) {
            aVar.m4132d(-iMo4734t, -iMo4735u, iM4737w, this.f3652j);
        }
    }

    /* JADX INFO: renamed from: s */
    public int m4733s(int i10, int i11, int i12, int i13, int i14) {
        if (i14 == -1) {
            return i12 - i10;
        }
        if (i14 != 0) {
            if (i14 == 1) {
                return i13 - i11;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i15 = i12 - i10;
        if (i15 > 0) {
            return i15;
        }
        int i16 = i13 - i11;
        if (i16 < 0) {
            return i16;
        }
        return 0;
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: t */
    public int mo4734t(View view, int i10) {
        RecyclerView.AbstractC0770q abstractC0770qM4115e = m4115e();
        if (abstractC0770qM4115e == null || !abstractC0770qM4115e.mo3934p()) {
            return 0;
        }
        RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
        return m4733s(abstractC0770qM4115e.m4327V(view) - ((ViewGroup.MarginLayoutParams) c0771r).leftMargin, abstractC0770qM4115e.m4331Y(view) + ((ViewGroup.MarginLayoutParams) c0771r).rightMargin, abstractC0770qM4115e.m4349i0(), abstractC0770qM4115e.m4370s0() - abstractC0770qM4115e.m4351j0(), i10);
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: u */
    public int mo4735u(View view, int i10) {
        RecyclerView.AbstractC0770q abstractC0770qM4115e = m4115e();
        if (abstractC0770qM4115e == null || !abstractC0770qM4115e.mo3936q()) {
            return 0;
        }
        RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
        return m4733s(abstractC0770qM4115e.m4332Z(view) - ((ViewGroup.MarginLayoutParams) c0771r).topMargin, abstractC0770qM4115e.m4324T(view) + ((ViewGroup.MarginLayoutParams) c0771r).bottomMargin, abstractC0770qM4115e.m4354k0(), abstractC0770qM4115e.m4335b0() - abstractC0770qM4115e.m4347h0(), i10);
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: v */
    public float mo4736v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: renamed from: w */
    public int m4737w(int i10) {
        return (int) Math.ceil(((double) mo4738x(i10)) / 0.3356d);
    }

    /* JADX INFO: renamed from: x */
    public int mo4738x(int i10) {
        return (int) Math.ceil(Math.abs(i10) * m4730A());
    }

    /* JADX INFO: renamed from: y */
    public final int m4739y(int i10, int i11) {
        int i12 = i10 - i11;
        if (i10 * i12 <= 0) {
            return 0;
        }
        return i12;
    }

    /* JADX INFO: renamed from: z */
    public int m4740z() {
        PointF pointF = this.f3653k;
        if (pointF == null) {
            return 0;
        }
        float f10 = pointF.x;
        if (f10 == 0.0f) {
            return 0;
        }
        return f10 > 0.0f ? 1 : -1;
    }
}
