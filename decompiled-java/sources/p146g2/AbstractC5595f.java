package p146g2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.AbstractC0319b;
import androidx.constraintlayout.widget.ConstraintLayout;
import p038c2.C1453l;

/* JADX INFO: renamed from: g2.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5595f extends AbstractC0319b {

    /* JADX INFO: renamed from: j */
    public boolean f22339j;

    /* JADX INFO: renamed from: k */
    public boolean f22340k;

    public AbstractC5595f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.AbstractC0319b
    /* JADX INFO: renamed from: i */
    public void mo1727i(ConstraintLayout constraintLayout) {
        m1726h(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.AbstractC0319b
    /* JADX INFO: renamed from: m */
    public void mo1683m(AttributeSet attributeSet) {
        super.mo1683m(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C5593d.f22074V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == C5593d.f22133c1) {
                    this.f22339j = true;
                } else if (index == C5593d.f22196j1) {
                    this.f22340k = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.AbstractC0319b, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f22339j || this.f22340k) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i10 = 0; i10 < this.f1755b; i10++) {
                    View viewM1700q = constraintLayout.m1700q(this.f1754a[i10]);
                    if (viewM1700q != null) {
                        if (this.f22339j) {
                            viewM1700q.setVisibility(visibility);
                        }
                        if (this.f22340k && elevation > 0.0f) {
                            viewM1700q.setTranslationZ(viewM1700q.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        m1725g();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        m1725g();
    }

    /* JADX INFO: renamed from: t */
    public void mo1685t(C1453l c1453l, int i10, int i11) {
    }
}
