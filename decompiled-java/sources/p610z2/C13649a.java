package p610z2;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: renamed from: z2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13649a {

    /* JADX INFO: renamed from: z2.a$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Interpolator m52014a(float f10, float f11, float f12, float f13) {
            return new PathInterpolator(f10, f11, f12, f13);
        }

        /* JADX INFO: renamed from: b */
        public static Interpolator m52015b(Path path) {
            return new PathInterpolator(path);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Interpolator m52012a(float f10, float f11, float f12, float f13) {
        return a.m52014a(f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: b */
    public static Interpolator m52013b(Path path) {
        return a.m52015b(path);
    }
}
