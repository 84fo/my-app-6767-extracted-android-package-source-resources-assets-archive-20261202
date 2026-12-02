package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.MenuItem;
import p406r2.InterfaceMenuItemC10582b;

/* JADX INFO: renamed from: androidx.core.view.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0403q {

    /* JADX INFO: renamed from: androidx.core.view.q$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static MenuItem m2393a(MenuItem menuItem, char c10, int i10) {
            return menuItem.setAlphabeticShortcut(c10, i10);
        }

        /* JADX INFO: renamed from: b */
        public static MenuItem m2394b(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        /* JADX INFO: renamed from: c */
        public static MenuItem m2395c(MenuItem menuItem, ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        /* JADX INFO: renamed from: d */
        public static MenuItem m2396d(MenuItem menuItem, PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }

        /* JADX INFO: renamed from: e */
        public static MenuItem m2397e(MenuItem menuItem, char c10, int i10) {
            return menuItem.setNumericShortcut(c10, i10);
        }

        /* JADX INFO: renamed from: f */
        public static MenuItem m2398f(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: renamed from: a */
    public static MenuItem m2386a(MenuItem menuItem, AbstractC0362b abstractC0362b) {
        if (menuItem instanceof InterfaceMenuItemC10582b) {
            return ((InterfaceMenuItemC10582b) menuItem).mo933b(abstractC0362b);
        }
        Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    /* JADX INFO: renamed from: b */
    public static void m2387b(MenuItem menuItem, char c10, int i10) {
        if (menuItem instanceof InterfaceMenuItemC10582b) {
            ((InterfaceMenuItemC10582b) menuItem).setAlphabeticShortcut(c10, i10);
        } else {
            a.m2393a(menuItem, c10, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m2388c(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC10582b) {
            ((InterfaceMenuItemC10582b) menuItem).setContentDescription(charSequence);
        } else {
            a.m2394b(menuItem, charSequence);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m2389d(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof InterfaceMenuItemC10582b) {
            ((InterfaceMenuItemC10582b) menuItem).setIconTintList(colorStateList);
        } else {
            a.m2395c(menuItem, colorStateList);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m2390e(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof InterfaceMenuItemC10582b) {
            ((InterfaceMenuItemC10582b) menuItem).setIconTintMode(mode);
        } else {
            a.m2396d(menuItem, mode);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m2391f(MenuItem menuItem, char c10, int i10) {
        if (menuItem instanceof InterfaceMenuItemC10582b) {
            ((InterfaceMenuItemC10582b) menuItem).setNumericShortcut(c10, i10);
        } else {
            a.m2397e(menuItem, c10, i10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m2392g(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC10582b) {
            ((InterfaceMenuItemC10582b) menuItem).setTooltipText(charSequence);
        } else {
            a.m2398f(menuItem, charSequence);
        }
    }
}
