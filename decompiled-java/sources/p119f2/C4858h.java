package p119f2;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.AbstractC0319b;
import androidx.constraintlayout.widget.ConstraintLayout;
import p146g2.C5593d;

/* JADX INFO: renamed from: f2.h */
/* JADX INFO: loaded from: classes.dex */
public class C4858h extends AbstractC0319b implements C4860j.c {

    /* JADX INFO: renamed from: j */
    public boolean f19536j;

    /* JADX INFO: renamed from: k */
    public boolean f19537k;

    /* JADX INFO: renamed from: l */
    public float f19538l;

    /* JADX INFO: renamed from: m */
    public View[] f19539m;

    @Override // p119f2.C4860j.c
    /* JADX INFO: renamed from: a */
    public void mo23031a(C4860j c4860j, int i10, int i11) {
    }

    @Override // p119f2.C4860j.c
    /* JADX INFO: renamed from: b */
    public void mo23032b(C4860j c4860j, int i10) {
    }

    @Override // p119f2.C4860j.c
    /* JADX INFO: renamed from: c */
    public void mo23033c(C4860j c4860j, int i10, int i11, float f10) {
    }

    public float getProgress() {
        return this.f19538l;
    }

    @Override // androidx.constraintlayout.widget.AbstractC0319b
    /* JADX INFO: renamed from: m */
    public void mo1683m(AttributeSet attributeSet) {
        super.mo1683m(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C5593d.f21920B6);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == C5593d.f21936D6) {
                    this.f19536j = typedArrayObtainStyledAttributes.getBoolean(index, this.f19536j);
                } else if (index == C5593d.f21928C6) {
                    this.f19537k = typedArrayObtainStyledAttributes.getBoolean(index, this.f19537k);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f10) {
        this.f19538l = f10;
        int i10 = 0;
        if (this.f1755b > 0) {
            this.f19539m = m1730l((ConstraintLayout) getParent());
            while (i10 < this.f1755b) {
                m23038x(this.f19539m[i10], f10);
                i10++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i10 < childCount) {
            View childAt = viewGroup.getChildAt(i10);
            if (!(childAt instanceof C4858h)) {
                m23038x(childAt, f10);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m23034t() {
        return false;
    }

    /* JADX INFO: renamed from: u */
    public boolean m23035u() {
        return this.f19537k;
    }

    /* JADX INFO: renamed from: v */
    public boolean m23036v() {
        return this.f19536j;
    }

    /* JADX INFO: renamed from: w */
    public void m23037w(Canvas canvas) {
    }

    /* JADX INFO: renamed from: x */
    public void m23038x(View view, float f10) {
    }
}
