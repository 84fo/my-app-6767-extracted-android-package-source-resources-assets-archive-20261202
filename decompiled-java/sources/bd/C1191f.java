package bd;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.C0397n;
import androidx.core.view.C0400o0;
import p217jc.C6837f;

/* JADX INFO: renamed from: bd.f */
/* JADX INFO: loaded from: classes2.dex */
public class C1191f extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public int f4976a;

    /* JADX INFO: renamed from: b */
    public int f4977b;

    /* JADX INFO: renamed from: c */
    public boolean f4978c;

    /* JADX INFO: renamed from: d */
    public int f4979d;

    /* JADX INFO: renamed from: a */
    public static int m6545a(int i10, int i11, int i12) {
        if (i11 != Integer.MIN_VALUE) {
            return i11 != 1073741824 ? i12 : i10;
        }
        return Math.min(i12, i10);
    }

    /* JADX INFO: renamed from: b */
    public int m6546b(@NonNull View view) {
        Object tag = view.getTag(C6837f.f26432J);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo6547c() {
        return this.f4978c;
    }

    public int getItemSpacing() {
        return this.f4977b;
    }

    public int getLineSpacing() {
        return this.f4976a;
    }

    public int getRowCount() {
        return this.f4979d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iM2217a;
        int iM2218b;
        if (getChildCount() == 0) {
            this.f4979d = 0;
            return;
        }
        this.f4979d = 1;
        boolean z11 = C0400o0.m2308z(this) == 1;
        int paddingRight = z11 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z11 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i14 = (i12 - i10) - paddingLeft;
        int measuredWidth = paddingRight;
        int i15 = paddingTop;
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(C6837f.f26432J, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iM2218b = C0397n.m2218b(marginLayoutParams);
                    iM2217a = C0397n.m2217a(marginLayoutParams);
                } else {
                    iM2217a = 0;
                    iM2218b = 0;
                }
                int measuredWidth2 = measuredWidth + iM2218b + childAt.getMeasuredWidth();
                if (!this.f4978c && measuredWidth2 > i14) {
                    i15 = this.f4976a + paddingTop;
                    this.f4979d++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(C6837f.f26432J, Integer.valueOf(this.f4979d - 1));
                int i17 = measuredWidth + iM2218b;
                int measuredWidth3 = childAt.getMeasuredWidth() + i17;
                int measuredHeight = childAt.getMeasuredHeight() + i15;
                if (z11) {
                    childAt.layout(i14 - measuredWidth3, i15, (i14 - measuredWidth) - iM2218b, measuredHeight);
                } else {
                    childAt.layout(i17, i15, measuredWidth3, measuredHeight);
                }
                measuredWidth += iM2218b + iM2217a + childAt.getMeasuredWidth() + this.f4977b;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i14 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i14 - getPaddingRight();
        int i15 = paddingTop;
        int i16 = 0;
        for (int i17 = 0; i17 < getChildCount(); i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i10, i11);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i12 = marginLayoutParams.leftMargin;
                    i13 = marginLayoutParams.rightMargin;
                } else {
                    i12 = 0;
                    i13 = 0;
                }
                int i18 = paddingLeft2;
                if (paddingLeft2 + i12 + childAt.getMeasuredWidth() <= paddingRight || mo6547c()) {
                    paddingLeft = i18;
                } else {
                    paddingLeft = getPaddingLeft();
                    i15 = this.f4976a + paddingTop;
                }
                int measuredWidth = paddingLeft + i12 + childAt.getMeasuredWidth();
                int measuredHeight = i15 + childAt.getMeasuredHeight();
                if (measuredWidth > i16) {
                    i16 = measuredWidth;
                }
                paddingLeft2 = paddingLeft + i12 + i13 + childAt.getMeasuredWidth() + this.f4977b;
                if (i17 == getChildCount() - 1) {
                    i16 += i13;
                }
                paddingTop = measuredHeight;
            }
        }
        setMeasuredDimension(m6545a(size, mode, i16 + getPaddingRight()), m6545a(size2, mode2, paddingTop + getPaddingBottom()));
    }

    public void setItemSpacing(int i10) {
        this.f4977b = i10;
    }

    public void setLineSpacing(int i10) {
        this.f4976a = i10;
    }

    public void setSingleLine(boolean z10) {
        this.f4978c = z10;
    }
}
