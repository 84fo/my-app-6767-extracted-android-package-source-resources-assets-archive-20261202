package p309nh;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.Toolbar;
import bh.C1267f2;

/* JADX INFO: renamed from: nh.h */
/* JADX INFO: loaded from: classes2.dex */
public class C8723h {
    /* JADX INFO: renamed from: a */
    public static void m35748a(Toolbar toolbar, Context context, int i10, int i11) {
        View viewFindViewById = toolbar.findViewById(i10);
        if (viewFindViewById != null) {
            ActionMenuView.C0245c c0245c = (ActionMenuView.C0245c) viewFindViewById.getLayoutParams();
            ((LinearLayout.LayoutParams) c0245c).width = (int) C1267f2.m6845e(context, i11);
            viewFindViewById.setLayoutParams(c0245c);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m35749b(Toolbar toolbar, int i10) {
        for (int i11 = 0; i11 < toolbar.getChildCount(); i11++) {
            View childAt = toolbar.getChildAt(i11);
            if (childAt != null && childAt.getClass() == AppCompatImageButton.class) {
                ((AppCompatImageButton) childAt).setImageResource(i10);
            }
        }
    }
}
