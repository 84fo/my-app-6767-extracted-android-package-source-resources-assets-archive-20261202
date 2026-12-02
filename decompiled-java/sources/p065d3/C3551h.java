package p065d3;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: d3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C3551h {

    /* JADX INFO: renamed from: d3.h$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m18829a(PopupWindow popupWindow, boolean z10) {
            popupWindow.setOverlapAnchor(z10);
        }

        /* JADX INFO: renamed from: b */
        public static void m18830b(PopupWindow popupWindow, int i10) {
            popupWindow.setWindowLayoutType(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18826a(PopupWindow popupWindow, boolean z10) {
        a.m18829a(popupWindow, z10);
    }

    /* JADX INFO: renamed from: b */
    public static void m18827b(PopupWindow popupWindow, int i10) {
        a.m18830b(popupWindow, i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public static void m18828c(PopupWindow popupWindow, View view, int i10, int i11, int i12) {
        popupWindow.showAsDropDown(view, i10, i11, i12);
    }
}
