package p377q5;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: q5.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10229b {

    /* JADX INFO: renamed from: a */
    public Animatable2.AnimationCallback f38567a;

    /* JADX INFO: renamed from: q5.b$a */
    public class a extends Animatable2.AnimationCallback {
        public a() {
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            AbstractC10229b.this.mo12747b(drawable);
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationStart(Drawable drawable) {
            AbstractC10229b.this.mo12748c(drawable);
        }
    }

    /* JADX INFO: renamed from: a */
    public Animatable2.AnimationCallback m40980a() {
        if (this.f38567a == null) {
            this.f38567a = new a();
        }
        return this.f38567a;
    }

    /* JADX INFO: renamed from: b */
    public void mo12747b(Drawable drawable) {
    }

    /* JADX INFO: renamed from: c */
    public void mo12748c(Drawable drawable) {
    }
}
