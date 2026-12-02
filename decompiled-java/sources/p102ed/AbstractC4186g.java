package p102ed;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p245kc.C7098a;
import p377q5.AbstractC10229b;

/* JADX INFO: renamed from: ed.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4186g extends Drawable implements Animatable {

    /* JADX INFO: renamed from: o */
    public static final Property<AbstractC4186g, Float> f17236o = new c(Float.class, "growFraction");

    /* JADX INFO: renamed from: a */
    public final Context f17237a;

    /* JADX INFO: renamed from: b */
    public final AbstractC4181b f17238b;

    /* JADX INFO: renamed from: d */
    public ValueAnimator f17240d;

    /* JADX INFO: renamed from: e */
    public ValueAnimator f17241e;

    /* JADX INFO: renamed from: f */
    public boolean f17242f;

    /* JADX INFO: renamed from: g */
    public boolean f17243g;

    /* JADX INFO: renamed from: h */
    public float f17244h;

    /* JADX INFO: renamed from: i */
    public List<AbstractC10229b> f17245i;

    /* JADX INFO: renamed from: j */
    public AbstractC10229b f17246j;

    /* JADX INFO: renamed from: k */
    public boolean f17247k;

    /* JADX INFO: renamed from: l */
    public float f17248l;

    /* JADX INFO: renamed from: n */
    public int f17250n;

    /* JADX INFO: renamed from: m */
    public final Paint f17249m = new Paint();

    /* JADX INFO: renamed from: c */
    public C4180a f17239c = new C4180a();

    /* JADX INFO: renamed from: ed.g$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            AbstractC4186g.this.m20641f();
        }
    }

    /* JADX INFO: renamed from: ed.g$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            AbstractC4186g.super.setVisible(false, false);
            AbstractC4186g.this.m20640e();
        }
    }

    /* JADX INFO: renamed from: ed.g$c */
    public class c extends Property<AbstractC4186g, Float> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(AbstractC4186g abstractC4186g) {
            return Float.valueOf(abstractC4186g.m20643h());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(AbstractC4186g abstractC4186g, Float f10) {
            abstractC4186g.m20645n(f10.floatValue());
        }
    }

    public AbstractC4186g(@NonNull Context context, @NonNull AbstractC4181b abstractC4181b) {
        this.f17237a = context;
        this.f17238b = abstractC4181b;
        setAlpha(255);
    }

    /* JADX INFO: renamed from: d */
    public final void m20639d(@NonNull ValueAnimator... valueAnimatorArr) {
        boolean z10 = this.f17247k;
        this.f17247k = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.cancel();
        }
        this.f17247k = z10;
    }

    /* JADX INFO: renamed from: e */
    public final void m20640e() {
        AbstractC10229b abstractC10229b = this.f17246j;
        if (abstractC10229b != null) {
            abstractC10229b.mo12747b(this);
        }
        List<AbstractC10229b> list = this.f17245i;
        if (list == null || this.f17247k) {
            return;
        }
        Iterator<AbstractC10229b> it = list.iterator();
        while (it.hasNext()) {
            it.next().mo12747b(this);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m20641f() {
        AbstractC10229b abstractC10229b = this.f17246j;
        if (abstractC10229b != null) {
            abstractC10229b.mo12748c(this);
        }
        List<AbstractC10229b> list = this.f17245i;
        if (list == null || this.f17247k) {
            return;
        }
        Iterator<AbstractC10229b> it = list.iterator();
        while (it.hasNext()) {
            it.next().mo12748c(this);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m20642g(@NonNull ValueAnimator... valueAnimatorArr) {
        boolean z10 = this.f17247k;
        this.f17247k = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f17247k = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f17250n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: h */
    public float m20643h() {
        if (this.f17238b.m20579b() || this.f17238b.m20578a()) {
            return (this.f17243g || this.f17242f) ? this.f17244h : this.f17248l;
        }
        return 1.0f;
    }

    /* JADX INFO: renamed from: i */
    public boolean mo20621i() {
        return mo20625q(false, false, false);
    }

    public boolean isRunning() {
        return mo20623k() || mo20622j();
    }

    /* JADX INFO: renamed from: j */
    public boolean mo20622j() {
        ValueAnimator valueAnimator = this.f17241e;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f17243g;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo20623k() {
        ValueAnimator valueAnimator = this.f17240d;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f17242f;
    }

    /* JADX INFO: renamed from: l */
    public final void m20644l() {
        if (this.f17240d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f17236o, 0.0f, 1.0f);
            this.f17240d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f17240d.setInterpolator(C7098a.f27838b);
            m20647p(this.f17240d);
        }
        if (this.f17241e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f17236o, 1.0f, 0.0f);
            this.f17241e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f17241e.setInterpolator(C7098a.f27838b);
            m20646o(this.f17241e);
        }
    }

    /* JADX INFO: renamed from: m */
    public void mo20624m(@NonNull AbstractC10229b abstractC10229b) {
        if (this.f17245i == null) {
            this.f17245i = new ArrayList();
        }
        if (this.f17245i.contains(abstractC10229b)) {
            return;
        }
        this.f17245i.add(abstractC10229b);
    }

    /* JADX INFO: renamed from: n */
    public void m20645n(float f10) {
        if (this.f17248l != f10) {
            this.f17248l = f10;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m20646o(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f17241e;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.f17241e = valueAnimator;
        valueAnimator.addListener(new b());
    }

    /* JADX INFO: renamed from: p */
    public final void m20647p(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f17240d;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.f17240d = valueAnimator;
        valueAnimator.addListener(new a());
    }

    /* JADX INFO: renamed from: q */
    public boolean mo20625q(boolean z10, boolean z11, boolean z12) {
        return mo20626r(z10, z11, z12 && this.f17239c.m20577a(this.f17237a.getContentResolver()) > 0.0f);
    }

    /* JADX INFO: renamed from: r */
    public boolean mo20626r(boolean z10, boolean z11, boolean z12) {
        m20644l();
        if (!isVisible() && !z10) {
            return false;
        }
        ValueAnimator valueAnimator = z10 ? this.f17240d : this.f17241e;
        ValueAnimator valueAnimator2 = z10 ? this.f17241e : this.f17240d;
        if (!z12) {
            if (valueAnimator2.isRunning()) {
                m20639d(valueAnimator2);
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                m20642g(valueAnimator);
            }
            return super.setVisible(z10, false);
        }
        if (valueAnimator.isRunning()) {
            return false;
        }
        boolean z13 = !z10 || super.setVisible(z10, false);
        if (!(z10 ? this.f17238b.m20579b() : this.f17238b.m20578a())) {
            m20642g(valueAnimator);
            return z13;
        }
        if (z11 || !valueAnimator.isPaused()) {
            valueAnimator.start();
            return z13;
        }
        valueAnimator.resume();
        return z13;
    }

    /* JADX INFO: renamed from: s */
    public boolean mo20627s(@NonNull AbstractC10229b abstractC10229b) {
        List<AbstractC10229b> list = this.f17245i;
        if (list == null || !list.contains(abstractC10229b)) {
            return false;
        }
        this.f17245i.remove(abstractC10229b);
        if (!this.f17245i.isEmpty()) {
            return true;
        }
        this.f17245i = null;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f17250n = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f17249m.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        return mo20625q(z10, z11, true);
    }

    public void start() {
        mo20626r(true, true, false);
    }

    public void stop() {
        mo20626r(false, true, false);
    }
}
