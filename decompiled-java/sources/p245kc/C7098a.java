package p245kc;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import p163h4.C6093a;
import p163h4.C6094b;
import p163h4.C6095c;

/* JADX INFO: renamed from: kc.a */
/* JADX INFO: loaded from: classes2.dex */
public class C7098a {

    /* JADX INFO: renamed from: a */
    public static final TimeInterpolator f27837a = new LinearInterpolator();

    /* JADX INFO: renamed from: b */
    public static final TimeInterpolator f27838b = new C6094b();

    /* JADX INFO: renamed from: c */
    public static final TimeInterpolator f27839c = new C6093a();

    /* JADX INFO: renamed from: d */
    public static final TimeInterpolator f27840d = new C6095c();

    /* JADX INFO: renamed from: e */
    public static final TimeInterpolator f27841e = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    public static float m29605a(float f10, float f11, float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    /* JADX INFO: renamed from: b */
    public static float m29606b(float f10, float f11, float f12, float f13, float f14) {
        if (f14 <= f12) {
            return f10;
        }
        return f14 >= f13 ? f11 : m29605a(f10, f11, (f14 - f12) / (f13 - f12));
    }

    /* JADX INFO: renamed from: c */
    public static int m29607c(int i10, int i11, float f10) {
        return i10 + Math.round(f10 * (i11 - i10));
    }
}
