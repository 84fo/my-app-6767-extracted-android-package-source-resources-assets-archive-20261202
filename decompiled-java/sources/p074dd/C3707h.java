package p074dd;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0345e;
import p129fd.C5154b;
import p610z2.C13649a;

/* JADX INFO: renamed from: dd.h */
/* JADX INFO: loaded from: classes2.dex */
public class C3707h {
    /* JADX INFO: renamed from: a */
    public static float m19252a(String[] strArr, int i10) {
        float f10 = Float.parseFloat(strArr[i10]);
        if (f10 >= 0.0f && f10 <= 1.0f) {
            return f10;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f10);
    }

    /* JADX INFO: renamed from: b */
    public static String m19253b(String str, String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    /* JADX INFO: renamed from: c */
    public static TimeInterpolator m19254c(String str) {
        if (!m19256e(str, "cubic-bezier")) {
            if (m19256e(str, "path")) {
                return C13649a.m52013b(C0345e.m1961e(m19253b(str, "path")));
            }
            throw new IllegalArgumentException("Invalid motion easing type: " + str);
        }
        String[] strArrSplit = m19253b(str, "cubic-bezier").split(",");
        if (strArrSplit.length == 4) {
            return C13649a.m52012a(m19252a(strArrSplit, 0), m19252a(strArrSplit, 1), m19252a(strArrSplit, 2), m19252a(strArrSplit, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m19255d(String str) {
        return m19256e(str, "cubic-bezier") || m19256e(str, "path");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m19256e(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append("(");
        return str.startsWith(sb2.toString()) && str.endsWith(")");
    }

    /* JADX INFO: renamed from: f */
    public static int m19257f(@NonNull Context context, int i10, int i11) {
        return C5154b.m24051c(context, i10, i11);
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public static TimeInterpolator m19258g(@NonNull Context context, int i10, @NonNull TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        return m19255d(strValueOf) ? m19254c(strValueOf) : AnimationUtils.loadInterpolator(context, typedValue.resourceId);
    }
}
