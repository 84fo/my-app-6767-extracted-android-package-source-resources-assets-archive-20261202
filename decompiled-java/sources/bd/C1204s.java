package bd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: renamed from: bd.s */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class C1204s extends ImageButton {

    /* JADX INFO: renamed from: a */
    public int f5026a;

    public C1204s(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: b */
    public final void m6609b(int i10, boolean z10) {
        super.setVisibility(i10);
        if (z10) {
            this.f5026a = i10;
        }
    }

    public final int getUserSetVisibility() {
        return this.f5026a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        m6609b(i10, true);
    }

    public C1204s(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5026a = getVisibility();
    }
}
