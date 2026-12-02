package p354p1;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.util.Objects;
import p144g0.C5507f1;
import p144g0.C5555r1;
import p353p0.C9844z;
import p405r1.C10580a;

/* JADX INFO: renamed from: p1.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9856f0 extends View {

    /* JADX INFO: renamed from: a */
    public AbstractC9861i f37063a;

    /* JADX INFO: renamed from: b */
    public Window f37064b;

    /* JADX INFO: renamed from: c */
    public C5507f1.j f37065c;

    /* JADX INFO: renamed from: p1.f0$a */
    public class a implements C5507f1.j {

        /* JADX INFO: renamed from: a */
        public float f37066a;

        /* JADX INFO: renamed from: b */
        public ValueAnimator f37067b;

        public a() {
        }

        @Override // p144g0.C5507f1.j
        /* JADX INFO: renamed from: a */
        public void mo25166a(long j10, final C5507f1.k kVar) {
            C5555r1.m25289a("ScreenFlashView", "ScreenFlash#apply");
            this.f37066a = C9856f0.this.getBrightness();
            C9856f0.this.setBrightness(1.0f);
            ValueAnimator valueAnimator = this.f37067b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            C9856f0 c9856f0 = C9856f0.this;
            Objects.requireNonNull(kVar);
            this.f37067b = c9856f0.m39389e(new Runnable() { // from class: p1.e0
                @Override // java.lang.Runnable
                public final void run() {
                    kVar.mo25167a();
                }
            });
        }

        @Override // p144g0.C5507f1.j
        public void clear() {
            C5555r1.m25289a("ScreenFlashView", "ScreenFlash#clear");
            ValueAnimator valueAnimator = this.f37067b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f37067b = null;
            }
            C9856f0.this.setAlpha(0.0f);
            C9856f0.this.setBrightness(this.f37066a);
        }
    }

    /* JADX INFO: renamed from: p1.f0$b */
    public class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f37069a;

        public b(Runnable runnable) {
            this.f37069a = runnable;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C5555r1.m25289a("ScreenFlashView", "ScreenFlash#apply: onAnimationEnd");
            Runnable runnable = this.f37069a;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public C9856f0(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m39385a(C9856f0 c9856f0, ValueAnimator valueAnimator) {
        c9856f0.getClass();
        C5555r1.m25289a("ScreenFlashView", "animateToFullOpacity: value = " + ((Float) valueAnimator.getAnimatedValue()).floatValue());
        c9856f0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getBrightness() {
        Window window = this.f37064b;
        if (window != null) {
            return window.getAttributes().screenBrightness;
        }
        C5555r1.m25291c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
        return Float.NaN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f10) {
        if (this.f37064b == null) {
            C5555r1.m25291c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return;
        }
        if (Float.isNaN(f10)) {
            C5555r1.m25291c("ScreenFlashView", "setBrightness: value is NaN!");
            return;
        }
        WindowManager.LayoutParams attributes = this.f37064b.getAttributes();
        attributes.screenBrightness = f10;
        this.f37064b.setAttributes(attributes);
        C5555r1.m25289a("ScreenFlashView", "Brightness set to " + attributes.screenBrightness);
    }

    private void setScreenFlashUiInfo(C5507f1.j jVar) {
        AbstractC9861i abstractC9861i = this.f37063a;
        if (abstractC9861i == null) {
            C5555r1.m25289a("ScreenFlashView", "setScreenFlashUiInfo: mCameraController is null!");
        } else {
            abstractC9861i.m39400H(new C10580a(C10580a.a.SCREEN_FLASH_VIEW, jVar));
        }
    }

    /* JADX INFO: renamed from: e */
    public final ValueAnimator m39389e(Runnable runnable) {
        C5555r1.m25289a("ScreenFlashView", "animateToFullOpacity");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(getVisibilityRampUpAnimationDurationMillis());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p1.d0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C9856f0.m39385a(this.f37061a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new b(runnable));
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: f */
    public final void m39390f(Window window) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("updateScreenFlash: is new window null = ");
        sb2.append(window == null);
        sb2.append(",  is new window same as previous = ");
        sb2.append(window == this.f37064b);
        C5555r1.m25289a("ScreenFlashView", sb2.toString());
        if (this.f37064b != window) {
            this.f37065c = window == null ? null : new a();
        }
    }

    public C5507f1.j getScreenFlash() {
        return this.f37065c;
    }

    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    public void setController(AbstractC9861i abstractC9861i) {
        C9844z.m39373b();
        AbstractC9861i abstractC9861i2 = this.f37063a;
        if (abstractC9861i2 != null && abstractC9861i2 != abstractC9861i) {
            setScreenFlashUiInfo(null);
        }
        this.f37063a = abstractC9861i;
        if (abstractC9861i == null) {
            return;
        }
        if (abstractC9861i.m39426m() == 3 && this.f37064b == null) {
            throw new IllegalStateException("No window set despite setting FLASH_MODE_SCREEN in CameraController");
        }
        setScreenFlashUiInfo(getScreenFlash());
    }

    public void setScreenFlashWindow(Window window) {
        C9844z.m39373b();
        m39390f(window);
        this.f37064b = window;
        setScreenFlashUiInfo(getScreenFlash());
    }

    public C9856f0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C9856f0(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public C9856f0(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        setBackgroundColor(-1);
        setAlpha(0.0f);
        setElevation(Float.MAX_VALUE);
    }
}
