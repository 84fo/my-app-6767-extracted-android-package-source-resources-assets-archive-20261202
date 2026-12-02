package p358p5;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.i0 */
/* JADX INFO: loaded from: classes.dex */
public class C9926i0 {

    /* JADX INFO: renamed from: a */
    public static final C9928j0 f37331a;

    /* JADX INFO: renamed from: b */
    public static final Property<View, Float> f37332b;

    /* JADX INFO: renamed from: c */
    public static final Property<View, Rect> f37333c;

    /* JADX INFO: renamed from: p5.i0$a */
    public class a extends Property<View, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(C9926i0.m39645b(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            C9926i0.m39648e(view, f10.floatValue());
        }
    }

    /* JADX INFO: renamed from: p5.i0$b */
    public class b extends Property<View, Rect> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f37331a = new C9936n0();
        } else {
            f37331a = new C9934m0();
        }
        f37332b = new a(Float.class, "translationAlpha");
        f37333c = new b(Rect.class, "clipBounds");
    }

    /* JADX INFO: renamed from: a */
    public static void m39644a(@NonNull View view) {
        f37331a.m39658a(view);
    }

    /* JADX INFO: renamed from: b */
    public static float m39645b(@NonNull View view) {
        return f37331a.mo39659b(view);
    }

    /* JADX INFO: renamed from: c */
    public static void m39646c(@NonNull View view) {
        f37331a.m39660c(view);
    }

    /* JADX INFO: renamed from: d */
    public static void m39647d(@NonNull View view, int i10, int i11, int i12, int i13) {
        f37331a.mo39661d(view, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: e */
    public static void m39648e(@NonNull View view, float f10) {
        f37331a.mo39662e(view, f10);
    }

    /* JADX INFO: renamed from: f */
    public static void m39649f(@NonNull View view, int i10) {
        f37331a.mo39663f(view, i10);
    }

    /* JADX INFO: renamed from: g */
    public static void m39650g(@NonNull View view, @NonNull Matrix matrix) {
        f37331a.mo39664g(view, matrix);
    }

    /* JADX INFO: renamed from: h */
    public static void m39651h(@NonNull View view, @NonNull Matrix matrix) {
        f37331a.mo39665h(view, matrix);
    }
}
