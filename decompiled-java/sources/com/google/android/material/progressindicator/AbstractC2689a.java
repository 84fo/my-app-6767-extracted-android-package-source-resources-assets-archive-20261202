package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import bd.C1200o;
import java.util.Arrays;
import p102ed.AbstractC4181b;
import p102ed.AbstractC4186g;
import p102ed.AbstractC4187h;
import p102ed.C4180a;
import p102ed.C4185f;
import p102ed.C4189j;
import p217jc.C6833b;
import p217jc.C6841j;
import p217jc.C6842k;
import p333od.C9636a;
import p377q5.AbstractC10229b;
import vc.C12025a;

/* JADX INFO: renamed from: com.google.android.material.progressindicator.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2689a<S extends AbstractC4181b> extends ProgressBar {

    /* JADX INFO: renamed from: o */
    public static final int f10421o = C6841j.f26521A;

    /* JADX INFO: renamed from: a */
    public S f10422a;

    /* JADX INFO: renamed from: b */
    public int f10423b;

    /* JADX INFO: renamed from: c */
    public boolean f10424c;

    /* JADX INFO: renamed from: d */
    public boolean f10425d;

    /* JADX INFO: renamed from: e */
    public final int f10426e;

    /* JADX INFO: renamed from: f */
    public final int f10427f;

    /* JADX INFO: renamed from: g */
    public long f10428g;

    /* JADX INFO: renamed from: h */
    public C4180a f10429h;

    /* JADX INFO: renamed from: i */
    public boolean f10430i;

    /* JADX INFO: renamed from: j */
    public int f10431j;

    /* JADX INFO: renamed from: k */
    public final Runnable f10432k;

    /* JADX INFO: renamed from: l */
    public final Runnable f10433l;

    /* JADX INFO: renamed from: m */
    public final AbstractC10229b f10434m;

    /* JADX INFO: renamed from: n */
    public final AbstractC10229b f10435n;

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.a$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC2689a.this.m13236k();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.a$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC2689a.this.m13235j();
            AbstractC2689a.this.f10428g = -1L;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.a$c */
    public class c extends AbstractC10229b {
        public c() {
        }

        @Override // p377q5.AbstractC10229b
        /* JADX INFO: renamed from: b */
        public void mo12747b(Drawable drawable) {
            AbstractC2689a.this.setIndeterminate(false);
            AbstractC2689a abstractC2689a = AbstractC2689a.this;
            abstractC2689a.m13240o(abstractC2689a.f10423b, AbstractC2689a.this.f10424c);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.a$d */
    public class d extends AbstractC10229b {
        public d() {
        }

        @Override // p377q5.AbstractC10229b
        /* JADX INFO: renamed from: b */
        public void mo12747b(Drawable drawable) {
            super.mo12747b(drawable);
            if (AbstractC2689a.this.f10430i) {
                return;
            }
            AbstractC2689a abstractC2689a = AbstractC2689a.this;
            abstractC2689a.setVisibility(abstractC2689a.f10431j);
        }
    }

    public AbstractC2689a(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(C9636a.m38607c(context, attributeSet, i10, f10421o), attributeSet, i10);
        this.f10428g = -1L;
        this.f10430i = false;
        this.f10431j = 4;
        this.f10432k = new a();
        this.f10433l = new b();
        this.f10434m = new c();
        this.f10435n = new d();
        Context context2 = getContext();
        this.f10422a = (S) mo13224i(context2, attributeSet);
        TypedArray typedArrayM6584i = C1200o.m6584i(context2, attributeSet, C6842k.f26995x, i10, i11, new int[0]);
        this.f10426e = typedArrayM6584i.getInt(C6842k.f26578D, -1);
        this.f10427f = Math.min(typedArrayM6584i.getInt(C6842k.f26560B, -1), 1000);
        typedArrayM6584i.recycle();
        this.f10429h = new C4180a();
        this.f10425d = true;
    }

    private AbstractC4187h<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().m20655v();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().m20628w();
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f10422a.f17205f;
    }

    @NonNull
    public int[] getIndicatorColor() {
        return this.f10422a.f17202c;
    }

    public int getIndicatorTrackGapSize() {
        return this.f10422a.f17206g;
    }

    public int getShowAnimationBehavior() {
        return this.f10422a.f17204e;
    }

    public int getTrackColor() {
        return this.f10422a.f17203d;
    }

    public int getTrackCornerRadius() {
        return this.f10422a.f17201b;
    }

    public int getTrackThickness() {
        return this.f10422a.f17200a;
    }

    /* JADX INFO: renamed from: h */
    public void m13234h(boolean z10) {
        if (this.f10425d) {
            ((AbstractC4186g) getCurrentDrawable()).mo20625q(m13242q(), false, z10);
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract S mo13224i(@NonNull Context context, @NonNull AttributeSet attributeSet);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m13235j() {
        ((AbstractC4186g) getCurrentDrawable()).mo20625q(false, false, true);
        if (m13238m()) {
            setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m13236k() {
        if (this.f10427f > 0) {
            this.f10428g = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    /* JADX INFO: renamed from: l */
    public boolean m13237l() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m13238m() {
        if (getProgressDrawable() == null || !getProgressDrawable().isVisible()) {
            return getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible();
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final void m13239n() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().m20654u().mo20601d(this.f10434m);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo20624m(this.f10435n);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo20624m(this.f10435n);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m13240o(int i10, boolean z10) {
        if (!isIndeterminate()) {
            super.setProgress(i10);
            if (getProgressDrawable() == null || z10) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.f10423b = i10;
            this.f10424c = z10;
            this.f10430i = true;
            if (!getIndeterminateDrawable().isVisible() || this.f10429h.m20577a(getContext().getContentResolver()) == 0.0f) {
                this.f10434m.mo12747b(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().m20654u().mo20602f();
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m13239n();
        if (m13242q()) {
            m13236k();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f10433l);
        removeCallbacks(this.f10432k);
        ((AbstractC4186g) getCurrentDrawable()).mo20621i();
        m13241p();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(@NonNull Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i10, int i11) {
        try {
            AbstractC4187h<S> currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.mo20588f() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i10) : currentDrawingDelegate.mo20588f() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.mo20587e() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i11) : currentDrawingDelegate.mo20587e() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i10) {
        super.onVisibilityChanged(view, i10);
        m13234h(i10 == 0);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        m13234h(false);
    }

    /* JADX INFO: renamed from: p */
    public final void m13241p() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo20627s(this.f10435n);
            getIndeterminateDrawable().m20654u().mo20604h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo20627s(this.f10435n);
        }
    }

    /* JADX INFO: renamed from: q */
    public boolean m13242q() {
        return C0400o0.m2248Q(this) && getWindowVisibility() == 0 && m13237l();
    }

    public void setAnimatorDurationScaleProvider(@NonNull C4180a c4180a) {
        this.f10429h = c4180a;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f17239c = c4180a;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f17239c = c4180a;
        }
    }

    public void setHideAnimationBehavior(int i10) {
        this.f10422a.f17205f = i10;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z10) {
        try {
            if (z10 == isIndeterminate()) {
                return;
            }
            AbstractC4186g abstractC4186g = (AbstractC4186g) getCurrentDrawable();
            if (abstractC4186g != null) {
                abstractC4186g.mo20621i();
            }
            super.setIndeterminate(z10);
            AbstractC4186g abstractC4186g2 = (AbstractC4186g) getCurrentDrawable();
            if (abstractC4186g2 != null) {
                abstractC4186g2.mo20625q(m13242q(), false, false);
            }
            if ((abstractC4186g2 instanceof C4189j) && m13242q()) {
                ((C4189j) abstractC4186g2).m20654u().mo20603g();
            }
            this.f10430i = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof C4189j)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((AbstractC4186g) drawable).mo20621i();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{C12025a.m46586b(getContext(), C6833b.f26321l, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f10422a.f17202c = iArr;
        getIndeterminateDrawable().m20654u().mo20600c();
        invalidate();
    }

    public void setIndicatorTrackGapSize(int i10) {
        S s8 = this.f10422a;
        if (s8.f17206g != i10) {
            s8.f17206g = i10;
            s8.m20582e();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i10) {
        if (isIndeterminate()) {
            return;
        }
        m13240o(i10, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof C4185f)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            C4185f c4185f = (C4185f) drawable;
            c4185f.mo20621i();
            super.setProgressDrawable(c4185f);
            c4185f.m20620A(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i10) {
        this.f10422a.f17204e = i10;
        invalidate();
    }

    public void setTrackColor(int i10) {
        S s8 = this.f10422a;
        if (s8.f17203d != i10) {
            s8.f17203d = i10;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i10) {
        S s8 = this.f10422a;
        if (s8.f17201b != i10) {
            s8.f17201b = Math.min(i10, s8.f17200a / 2);
            invalidate();
        }
    }

    public void setTrackThickness(int i10) {
        S s8 = this.f10422a;
        if (s8.f17200a != i10) {
            s8.f17200a = i10;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i10) {
        if (i10 != 0 && i10 != 4 && i10 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f10431j = i10;
    }

    @Override // android.widget.ProgressBar
    public C4189j<S> getIndeterminateDrawable() {
        return (C4189j) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public C4185f<S> getProgressDrawable() {
        return (C4185f) super.getProgressDrawable();
    }
}
