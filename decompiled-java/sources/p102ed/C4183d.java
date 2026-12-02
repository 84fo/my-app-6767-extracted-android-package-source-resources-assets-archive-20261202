package p102ed;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.NonNull;
import p163h4.C6094b;
import p245kc.C7100c;
import p377q5.AbstractC10229b;

/* JADX INFO: renamed from: ed.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4183d extends AbstractC4188i<ObjectAnimator> {

    /* JADX INFO: renamed from: k */
    public static final int[] f17212k = {0, 1350, 2700, 4050};

    /* JADX INFO: renamed from: l */
    public static final int[] f17213l = {667, 2017, 3367, 4717};

    /* JADX INFO: renamed from: m */
    public static final int[] f17214m = {1000, 2350, 3700, 5050};

    /* JADX INFO: renamed from: n */
    public static final Property<C4183d, Float> f17215n = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: o */
    public static final Property<C4183d, Float> f17216o = new d(Float.class, "completeEndFraction");

    /* JADX INFO: renamed from: c */
    public ObjectAnimator f17217c;

    /* JADX INFO: renamed from: d */
    public ObjectAnimator f17218d;

    /* JADX INFO: renamed from: e */
    public final C6094b f17219e;

    /* JADX INFO: renamed from: f */
    public final AbstractC4181b f17220f;

    /* JADX INFO: renamed from: g */
    public int f17221g;

    /* JADX INFO: renamed from: h */
    public float f17222h;

    /* JADX INFO: renamed from: i */
    public float f17223i;

    /* JADX INFO: renamed from: j */
    public AbstractC10229b f17224j;

    /* JADX INFO: renamed from: ed.d$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C4183d c4183d = C4183d.this;
            c4183d.f17221g = (c4183d.f17221g + 4) % C4183d.this.f17220f.f17202c.length;
        }
    }

    /* JADX INFO: renamed from: ed.d$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C4183d.this.mo20599a();
            C4183d c4183d = C4183d.this;
            AbstractC10229b abstractC10229b = c4183d.f17224j;
            if (abstractC10229b != null) {
                abstractC10229b.mo12747b(c4183d.f17258a);
            }
        }
    }

    /* JADX INFO: renamed from: ed.d$c */
    public class c extends Property<C4183d, Float> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C4183d c4183d) {
            return Float.valueOf(c4183d.m20605o());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C4183d c4183d, Float f10) {
            c4183d.m20610t(f10.floatValue());
        }
    }

    /* JADX INFO: renamed from: ed.d$d */
    public class d extends Property<C4183d, Float> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C4183d c4183d) {
            return Float.valueOf(c4183d.m20606p());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C4183d c4183d, Float f10) {
            c4183d.m20611u(f10.floatValue());
        }
    }

    public C4183d(@NonNull C4184e c4184e) {
        super(1);
        this.f17221g = 0;
        this.f17224j = null;
        this.f17220f = c4184e;
        this.f17219e = new C6094b();
    }

    @Override // p102ed.AbstractC4188i
    /* JADX INFO: renamed from: a */
    public void mo20599a() {
        ObjectAnimator objectAnimator = this.f17217c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p102ed.AbstractC4188i
    /* JADX INFO: renamed from: c */
    public void mo20600c() {
        m20609s();
    }

    @Override // p102ed.AbstractC4188i
    /* JADX INFO: renamed from: d */
    public void mo20601d(@NonNull AbstractC10229b abstractC10229b) {
        this.f17224j = abstractC10229b;
    }

    @Override // p102ed.AbstractC4188i
    /* JADX INFO: renamed from: f */
    public void mo20602f() {
        ObjectAnimator objectAnimator = this.f17218d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f17258a.isVisible()) {
            this.f17218d.start();
        } else {
            mo20599a();
        }
    }

    @Override // p102ed.AbstractC4188i
    /* JADX INFO: renamed from: g */
    public void mo20603g() {
        m20607q();
        m20609s();
        this.f17217c.start();
    }

    @Override // p102ed.AbstractC4188i
    /* JADX INFO: renamed from: h */
    public void mo20604h() {
        this.f17224j = null;
    }

    /* JADX INFO: renamed from: o */
    public final float m20605o() {
        return this.f17222h;
    }

    /* JADX INFO: renamed from: p */
    public final float m20606p() {
        return this.f17223i;
    }

    /* JADX INFO: renamed from: q */
    public final void m20607q() {
        if (this.f17217c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f17215n, 0.0f, 1.0f);
            this.f17217c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.f17217c.setInterpolator(null);
            this.f17217c.setRepeatCount(-1);
            this.f17217c.addListener(new a());
        }
        if (this.f17218d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f17216o, 0.0f, 1.0f);
            this.f17218d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.f17218d.setInterpolator(this.f17219e);
            this.f17218d.addListener(new b());
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m20608r(int i10) {
        for (int i11 = 0; i11 < 4; i11++) {
            float fM20651b = m20651b(i10, f17214m[i11], 333);
            if (fM20651b >= 0.0f && fM20651b <= 1.0f) {
                int i12 = i11 + this.f17221g;
                int[] iArr = this.f17220f.f17202c;
                int length = i12 % iArr.length;
                int length2 = (length + 1) % iArr.length;
                int i13 = iArr[length];
                int i14 = iArr[length2];
                this.f17259b.get(0).f17256c = C7100c.m29609b().evaluate(this.f17219e.getInterpolation(fM20651b), Integer.valueOf(i13), Integer.valueOf(i14)).intValue();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m20609s() {
        this.f17221g = 0;
        this.f17259b.get(0).f17256c = this.f17220f.f17202c[0];
        this.f17223i = 0.0f;
    }

    /* JADX INFO: renamed from: t */
    public void m20610t(float f10) {
        this.f17222h = f10;
        int i10 = (int) (f10 * 5400.0f);
        m20612v(i10);
        m20608r(i10);
        this.f17258a.invalidateSelf();
    }

    /* JADX INFO: renamed from: u */
    public final void m20611u(float f10) {
        this.f17223i = f10;
    }

    /* JADX INFO: renamed from: v */
    public final void m20612v(int i10) {
        AbstractC4187h.a aVar = this.f17259b.get(0);
        float f10 = this.f17222h;
        aVar.f17254a = (f10 * 1520.0f) - 20.0f;
        aVar.f17255b = f10 * 1520.0f;
        for (int i11 = 0; i11 < 4; i11++) {
            aVar.f17255b += this.f17219e.getInterpolation(m20651b(i10, f17212k[i11], 667)) * 250.0f;
            aVar.f17254a += this.f17219e.getInterpolation(m20651b(i10, f17213l[i11], 667)) * 250.0f;
        }
        float f11 = aVar.f17254a;
        float f12 = aVar.f17255b;
        aVar.f17254a = (f11 + ((f12 - f11) * this.f17223i)) / 360.0f;
        aVar.f17255b = f12 / 360.0f;
    }
}
