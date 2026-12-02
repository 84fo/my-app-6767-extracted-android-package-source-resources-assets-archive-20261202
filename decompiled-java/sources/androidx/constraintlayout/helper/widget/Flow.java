package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import p038c2.C1446e;
import p038c2.C1448g;
import p038c2.C1453l;
import p146g2.AbstractC5595f;
import p146g2.C5593d;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends AbstractC5595f {

    /* JADX INFO: renamed from: l */
    public C1448g f1622l;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // p146g2.AbstractC5595f, androidx.constraintlayout.widget.AbstractC0319b
    /* JADX INFO: renamed from: m */
    public void mo1683m(AttributeSet attributeSet) {
        super.mo1683m(attributeSet);
        this.f1622l = new C1448g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C5593d.f22074V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == C5593d.f22082W0) {
                    this.f1622l.m7936E2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C5593d.f22090X0) {
                    this.f1622l.m7993J1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C5593d.f22178h1) {
                    this.f1622l.m7998O1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C5593d.f22187i1) {
                    this.f1622l.m7995L1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C5593d.f22098Y0) {
                    this.f1622l.m7996M1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C5593d.f22106Z0) {
                    this.f1622l.m7999P1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C5593d.f22115a1) {
                    this.f1622l.m7997N1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C5593d.f22124b1) {
                    this.f1622l.m7994K1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C5593d.f21963H1) {
                    this.f1622l.m7941J2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C5593d.f22315x1) {
                    this.f1622l.m7956y2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C5593d.f21955G1) {
                    this.f1622l.m7940I2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C5593d.f22267r1) {
                    this.f1622l.m7950s2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C5593d.f22331z1) {
                    this.f1622l.m7931A2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C5593d.f22283t1) {
                    this.f1622l.m7952u2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C5593d.f21915B1) {
                    this.f1622l.m7933C2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C5593d.f22299v1) {
                    this.f1622l.m7954w2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C5593d.f22259q1) {
                    this.f1622l.m7949r2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C5593d.f22323y1) {
                    this.f1622l.m7957z2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C5593d.f22275s1) {
                    this.f1622l.m7951t2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C5593d.f21907A1) {
                    this.f1622l.m7932B2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C5593d.f21939E1) {
                    this.f1622l.m7938G2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C5593d.f22291u1) {
                    this.f1622l.m7953v2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == C5593d.f21931D1) {
                    this.f1622l.m7937F2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == C5593d.f22307w1) {
                    this.f1622l.m7955x2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C5593d.f21947F1) {
                    this.f1622l.m7939H2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C5593d.f21923C1) {
                    this.f1622l.m7935D2(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f1757d = this.f1622l;
        m1735s();
    }

    @Override // androidx.constraintlayout.widget.AbstractC0319b
    /* JADX INFO: renamed from: n */
    public void mo1684n(C1446e c1446e, boolean z10) {
        this.f1622l.m8000u1(z10);
    }

    @Override // androidx.constraintlayout.widget.AbstractC0319b, android.view.View
    @SuppressLint({"WrongCall"})
    public void onMeasure(int i10, int i11) {
        mo1685t(this.f1622l, i10, i11);
    }

    public void setFirstHorizontalBias(float f10) {
        this.f1622l.m7949r2(f10);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f1622l.m7950s2(i10);
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f1622l.m7951t2(f10);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f1622l.m7952u2(i10);
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f1622l.m7953v2(i10);
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f1622l.m7954w2(f10);
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f1622l.m7955x2(i10);
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f1622l.m7956y2(i10);
        requestLayout();
    }

    public void setLastHorizontalBias(float f10) {
        this.f1622l.m7957z2(f10);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i10) {
        this.f1622l.m7931A2(i10);
        requestLayout();
    }

    public void setLastVerticalBias(float f10) {
        this.f1622l.m7932B2(f10);
        requestLayout();
    }

    public void setLastVerticalStyle(int i10) {
        this.f1622l.m7933C2(i10);
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f1622l.m7935D2(i10);
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f1622l.m7936E2(i10);
        requestLayout();
    }

    public void setPadding(int i10) {
        this.f1622l.m7993J1(i10);
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f1622l.m7994K1(i10);
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f1622l.m7996M1(i10);
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f1622l.m7997N1(i10);
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f1622l.m7999P1(i10);
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f1622l.m7937F2(i10);
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f1622l.m7938G2(f10);
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f1622l.m7939H2(i10);
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f1622l.m7940I2(i10);
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f1622l.m7941J2(i10);
        requestLayout();
    }

    @Override // p146g2.AbstractC5595f
    /* JADX INFO: renamed from: t */
    public void mo1685t(C1453l c1453l, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (c1453l == null) {
            setMeasuredDimension(0, 0);
        } else {
            c1453l.mo7934D1(mode, size, mode2, size2);
            setMeasuredDimension(c1453l.m8004y1(), c1453l.m8003x1());
        }
    }
}
