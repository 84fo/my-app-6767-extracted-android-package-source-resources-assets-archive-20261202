package p065d3;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;

/* JADX INFO: renamed from: d3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3547d {

    /* JADX INFO: renamed from: d3.d$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static ColorStateList m18805a(CompoundButton compoundButton) {
            return compoundButton.getButtonTintList();
        }

        /* JADX INFO: renamed from: b */
        public static PorterDuff.Mode m18806b(CompoundButton compoundButton) {
            return compoundButton.getButtonTintMode();
        }

        /* JADX INFO: renamed from: c */
        public static void m18807c(CompoundButton compoundButton, ColorStateList colorStateList) {
            compoundButton.setButtonTintList(colorStateList);
        }

        /* JADX INFO: renamed from: d */
        public static void m18808d(CompoundButton compoundButton, PorterDuff.Mode mode) {
            compoundButton.setButtonTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: d3.d$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Drawable m18809a(CompoundButton compoundButton) {
            return compoundButton.getButtonDrawable();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Drawable m18800a(CompoundButton compoundButton) {
        return b.m18809a(compoundButton);
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m18801b(CompoundButton compoundButton) {
        return a.m18805a(compoundButton);
    }

    /* JADX INFO: renamed from: c */
    public static PorterDuff.Mode m18802c(CompoundButton compoundButton) {
        return a.m18806b(compoundButton);
    }

    /* JADX INFO: renamed from: d */
    public static void m18803d(CompoundButton compoundButton, ColorStateList colorStateList) {
        a.m18807c(compoundButton, colorStateList);
    }

    /* JADX INFO: renamed from: e */
    public static void m18804e(CompoundButton compoundButton, PorterDuff.Mode mode) {
        a.m18808d(compoundButton, mode);
    }
}
