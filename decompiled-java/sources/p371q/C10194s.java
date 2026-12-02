package p371q;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import p065d3.C3551h;
import p183i.C6375j;

/* JADX INFO: renamed from: q.s */
/* JADX INFO: loaded from: classes.dex */
public class C10194s extends PopupWindow {

    /* JADX INFO: renamed from: b */
    public static final boolean f38375b = false;

    /* JADX INFO: renamed from: a */
    public boolean f38376a;

    public C10194s(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        m40812a(context, attributeSet, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public final void m40812a(Context context, AttributeSet attributeSet, int i10, int i11) {
        C10154b1 c10154b1M40545v = C10154b1.m40545v(context, attributeSet, C6375j.f24568a2, i10, i11);
        if (c10154b1M40545v.m40564s(C6375j.f24578c2)) {
            m40813b(c10154b1M40545v.m40546a(C6375j.f24578c2, false));
        }
        setBackgroundDrawable(c10154b1M40545v.m40552g(C6375j.f24573b2));
        c10154b1M40545v.m40566x();
    }

    /* JADX INFO: renamed from: b */
    public final void m40813b(boolean z10) {
        if (f38375b) {
            this.f38376a = z10;
        } else {
            C3551h.m18826a(this, z10);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11) {
        if (f38375b && this.f38376a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i10, int i11, int i12, int i13) {
        if (f38375b && this.f38376a) {
            i11 -= view.getHeight();
        }
        super.update(view, i10, i11, i12, i13);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11, int i12) {
        if (f38375b && this.f38376a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11, i12);
    }
}
