package vc;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0339c;
import p129fd.C5154b;
import p261l2.C7418b;

/* JADX INFO: renamed from: vc.a */
/* JADX INFO: loaded from: classes2.dex */
public class C12025a {
    /* JADX INFO: renamed from: a */
    public static int m46585a(int i10, int i11) {
        return C0339c.m1924l(i10, (Color.alpha(i10) * i11) / 255);
    }

    /* JADX INFO: renamed from: b */
    public static int m46586b(@NonNull Context context, int i10, int i11) {
        Integer numM46590f = m46590f(context, i10);
        return numM46590f != null ? numM46590f.intValue() : i11;
    }

    /* JADX INFO: renamed from: c */
    public static int m46587c(Context context, int i10, String str) {
        return m46596l(context, C5154b.m24053e(context, i10, str));
    }

    /* JADX INFO: renamed from: d */
    public static int m46588d(@NonNull View view, int i10) {
        return m46596l(view.getContext(), C5154b.m24054f(view, i10));
    }

    /* JADX INFO: renamed from: e */
    public static int m46589e(@NonNull View view, int i10, int i11) {
        return m46586b(view.getContext(), i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public static Integer m46590f(@NonNull Context context, int i10) {
        TypedValue typedValueM24049a = C5154b.m24049a(context, i10);
        if (typedValueM24049a != null) {
            return Integer.valueOf(m46596l(context, typedValueM24049a));
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static ColorStateList m46591g(@NonNull Context context, int i10) {
        TypedValue typedValueM24049a = C5154b.m24049a(context, i10);
        if (typedValueM24049a == null) {
            return null;
        }
        int i11 = typedValueM24049a.resourceId;
        if (i11 != 0) {
            return C7418b.m30984d(context, i11);
        }
        int i12 = typedValueM24049a.data;
        if (i12 != 0) {
            return ColorStateList.valueOf(i12);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m46592h(int i10) {
        return i10 != 0 && C0339c.m1917e(i10) > 0.5d;
    }

    /* JADX INFO: renamed from: i */
    public static int m46593i(int i10, int i11) {
        return C0339c.m1920h(i11, i10);
    }

    /* JADX INFO: renamed from: j */
    public static int m46594j(int i10, int i11, float f10) {
        return m46593i(i10, C0339c.m1924l(i11, Math.round(Color.alpha(i11) * f10)));
    }

    /* JADX INFO: renamed from: k */
    public static int m46595k(@NonNull View view, int i10, int i11, float f10) {
        return m46594j(m46588d(view, i10), m46588d(view, i11), f10);
    }

    /* JADX INFO: renamed from: l */
    public static int m46596l(@NonNull Context context, @NonNull TypedValue typedValue) {
        int i10 = typedValue.resourceId;
        return i10 != 0 ? C7418b.m30983c(context, i10) : typedValue.data;
    }
}
