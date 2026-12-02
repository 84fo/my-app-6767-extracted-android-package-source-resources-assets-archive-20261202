package p065d3;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;

/* JADX INFO: renamed from: d3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3546c {

    /* JADX INFO: renamed from: d3.c$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m18798a(CheckedTextView checkedTextView, ColorStateList colorStateList) {
            checkedTextView.setCheckMarkTintList(colorStateList);
        }

        /* JADX INFO: renamed from: b */
        public static void m18799b(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
            checkedTextView.setCheckMarkTintMode(mode);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static Drawable m18795a(CheckedTextView checkedTextView) {
        return checkedTextView.getCheckMarkDrawable();
    }

    /* JADX INFO: renamed from: b */
    public static void m18796b(CheckedTextView checkedTextView, ColorStateList colorStateList) {
        a.m18798a(checkedTextView, colorStateList);
    }

    /* JADX INFO: renamed from: c */
    public static void m18797c(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
        a.m18799b(checkedTextView, mode);
    }
}
