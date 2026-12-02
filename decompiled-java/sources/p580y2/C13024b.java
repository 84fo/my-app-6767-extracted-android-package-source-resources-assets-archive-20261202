package p580y2;

import android.annotation.SuppressLint;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: y2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13024b {
    @SuppressLint({"WrongConstant"})
    @Deprecated
    /* JADX INFO: renamed from: a */
    public static int m49692a(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getContentChangeTypes();
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static void m49693b(AccessibilityEvent accessibilityEvent, int i10) {
        accessibilityEvent.setContentChangeTypes(i10);
    }
}
