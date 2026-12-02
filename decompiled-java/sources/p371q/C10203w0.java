package p371q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0339c;
import p183i.C6375j;

/* JADX INFO: renamed from: q.w0 */
/* JADX INFO: loaded from: classes.dex */
public class C10203w0 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<TypedValue> f38423a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b */
    public static final int[] f38424b = {-16842910};

    /* JADX INFO: renamed from: c */
    public static final int[] f38425c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    public static final int[] f38426d = {R.attr.state_activated};

    /* JADX INFO: renamed from: e */
    public static final int[] f38427e = {R.attr.state_pressed};

    /* JADX INFO: renamed from: f */
    public static final int[] f38428f = {R.attr.state_checked};

    /* JADX INFO: renamed from: g */
    public static final int[] f38429g = {R.attr.state_selected};

    /* JADX INFO: renamed from: h */
    public static final int[] f38430h = {-16842919, -16842908};

    /* JADX INFO: renamed from: i */
    public static final int[] f38431i = new int[0];

    /* JADX INFO: renamed from: j */
    public static final int[] f38432j = new int[1];

    /* JADX INFO: renamed from: a */
    public static void m40878a(@NonNull View view, @NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C6375j.f24442A0);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(C6375j.f24467F0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m40879b(@NonNull Context context, int i10) {
        ColorStateList colorStateListM40882e = m40882e(context, i10);
        if (colorStateListM40882e != null && colorStateListM40882e.isStateful()) {
            return colorStateListM40882e.getColorForState(f38424b, colorStateListM40882e.getDefaultColor());
        }
        TypedValue typedValueM40883f = m40883f();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueM40883f, true);
        return m40881d(context, i10, typedValueM40883f.getFloat());
    }

    /* JADX INFO: renamed from: c */
    public static int m40880c(@NonNull Context context, int i10) {
        int[] iArr = f38432j;
        iArr[0] = i10;
        C10154b1 c10154b1M40544u = C10154b1.m40544u(context, null, iArr);
        try {
            return c10154b1M40544u.m40547b(0, 0);
        } finally {
            c10154b1M40544u.m40566x();
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m40881d(@NonNull Context context, int i10, float f10) {
        int iM40880c = m40880c(context, i10);
        return C0339c.m1924l(iM40880c, Math.round(Color.alpha(iM40880c) * f10));
    }

    /* JADX INFO: renamed from: e */
    public static ColorStateList m40882e(@NonNull Context context, int i10) {
        int[] iArr = f38432j;
        iArr[0] = i10;
        C10154b1 c10154b1M40544u = C10154b1.m40544u(context, null, iArr);
        try {
            return c10154b1M40544u.m40548c(0);
        } finally {
            c10154b1M40544u.m40566x();
        }
    }

    /* JADX INFO: renamed from: f */
    public static TypedValue m40883f() {
        ThreadLocal<TypedValue> threadLocal = f38423a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
