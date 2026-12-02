package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p038c2.C1442a;
import p038c2.C1446e;
import p146g2.C5593d;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends AbstractC0319b {

    /* JADX INFO: renamed from: j */
    public int f1623j;

    /* JADX INFO: renamed from: k */
    public int f1624k;

    /* JADX INFO: renamed from: l */
    public C1442a f1625l;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.f1625l.m7729v1();
    }

    public int getMargin() {
        return this.f1625l.m7731x1();
    }

    public int getType() {
        return this.f1623j;
    }

    @Override // androidx.constraintlayout.widget.AbstractC0319b
    /* JADX INFO: renamed from: m */
    public void mo1683m(AttributeSet attributeSet) {
        super.mo1683m(attributeSet);
        this.f1625l = new C1442a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C5593d.f22074V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == C5593d.f22214l1) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C5593d.f22205k1) {
                    this.f1625l.m7721A1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == C5593d.f22223m1) {
                    this.f1625l.m7723C1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f1757d = this.f1625l;
        m1735s();
    }

    @Override // androidx.constraintlayout.widget.AbstractC0319b
    /* JADX INFO: renamed from: n */
    public void mo1684n(C1446e c1446e, boolean z10) {
        m1686t(c1446e, this.f1623j, z10);
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f1625l.m7721A1(z10);
    }

    public void setDpMargin(int i10) {
        this.f1625l.m7723C1((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.f1625l.m7723C1(i10);
    }

    public void setType(int i10) {
        this.f1623j = i10;
    }

    /* JADX INFO: renamed from: t */
    public final void m1686t(C1446e c1446e, int i10, boolean z10) {
        this.f1624k = i10;
        if (z10) {
            int i11 = this.f1623j;
            if (i11 == 5) {
                this.f1624k = 1;
            } else if (i11 == 6) {
                this.f1624k = 0;
            }
        } else {
            int i12 = this.f1623j;
            if (i12 == 5) {
                this.f1624k = 0;
            } else if (i12 == 6) {
                this.f1624k = 1;
            }
        }
        if (c1446e instanceof C1442a) {
            ((C1442a) c1446e).m7722B1(this.f1624k);
        }
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
