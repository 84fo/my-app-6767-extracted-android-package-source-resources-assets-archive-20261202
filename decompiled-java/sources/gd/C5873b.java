package gd;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: gd.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5873b {

    /* JADX INFO: renamed from: a */
    public static final boolean f22947a = true;

    /* JADX INFO: renamed from: b */
    public static final int[] f22948b = {R.attr.state_pressed};

    /* JADX INFO: renamed from: c */
    public static final int[] f22949c = {R.attr.state_hovered, R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    public static final int[] f22950d = {R.attr.state_focused};

    /* JADX INFO: renamed from: e */
    public static final int[] f22951e = {R.attr.state_hovered};

    /* JADX INFO: renamed from: f */
    public static final int[] f22952f = {R.attr.state_selected, R.attr.state_pressed};

    /* JADX INFO: renamed from: g */
    public static final int[] f22953g = {R.attr.state_selected, R.attr.state_hovered, R.attr.state_focused};

    /* JADX INFO: renamed from: h */
    public static final int[] f22954h = {R.attr.state_selected, R.attr.state_focused};

    /* JADX INFO: renamed from: i */
    public static final int[] f22955i = {R.attr.state_selected, R.attr.state_hovered};

    /* JADX INFO: renamed from: j */
    public static final int[] f22956j = {R.attr.state_selected};

    /* JADX INFO: renamed from: k */
    public static final int[] f22957k = {R.attr.state_enabled, R.attr.state_pressed};

    /* JADX INFO: renamed from: l */
    public static final String f22958l = C5873b.class.getSimpleName();

    @NonNull
    /* JADX INFO: renamed from: a */
    public static ColorStateList m26069a(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f22957k, 0)) != 0) {
            Log.w(f22958l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m26070b(@NonNull int[] iArr) {
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 : iArr) {
            if (i10 == 16842910) {
                z10 = true;
            } else if (i10 == 16842908 || i10 == 16842919 || i10 == 16843623) {
                z11 = true;
            }
        }
        return z10 && z11;
    }
}
