package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {

    /* JADX INFO: renamed from: a */
    public boolean f1736a;

    public Guideline(Context context) {
        super(context);
        this.f1736a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(@NonNull Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z10) {
        this.f1736a = z10;
    }

    public void setGuidelineBegin(int i10) {
        ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) getLayoutParams();
        if (this.f1736a && c0315b.f1678a == i10) {
            return;
        }
        c0315b.f1678a = i10;
        setLayoutParams(c0315b);
    }

    public void setGuidelineEnd(int i10) {
        ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) getLayoutParams();
        if (this.f1736a && c0315b.f1680b == i10) {
            return;
        }
        c0315b.f1680b = i10;
        setLayoutParams(c0315b);
    }

    public void setGuidelinePercent(float f10) {
        ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) getLayoutParams();
        if (this.f1736a && c0315b.f1682c == f10) {
            return;
        }
        c0315b.f1682c = f10;
        setLayoutParams(c0315b);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1736a = true;
        super.setVisibility(8);
    }
}
