package p358p5;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.o */
/* JADX INFO: loaded from: classes.dex */
public class C9937o extends AbstractC9940p0 {

    /* JADX INFO: renamed from: b */
    public float f37354b = 3.0f;

    /* JADX INFO: renamed from: c */
    public int f37355c = 80;

    @Override // p358p5.AbstractC9950z
    /* JADX INFO: renamed from: c */
    public long mo39681c(@NonNull ViewGroup viewGroup, @NonNull AbstractC9941q abstractC9941q, C9916d0 c9916d0, C9916d0 c9916d1) {
        int i10;
        int i11;
        int iCenterY;
        int i12;
        C9916d0 c9916d2 = c9916d0;
        if (c9916d2 == null && c9916d1 == null) {
            return 0L;
        }
        Rect rectM39710C = abstractC9941q.m39710C();
        if (c9916d1 == null || m39701e(c9916d2) == 0) {
            i10 = -1;
        } else {
            c9916d2 = c9916d1;
            i10 = 1;
        }
        int iM39702f = m39702f(c9916d2);
        int iM39703g = m39703g(c9916d2);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(viewGroup.getTranslationX());
        int iRound2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = viewGroup.getWidth() + iRound;
        int height = viewGroup.getHeight() + iRound2;
        if (rectM39710C != null) {
            int iCenterX = rectM39710C.centerX();
            i12 = iRound2;
            iCenterY = rectM39710C.centerY();
            i11 = iCenterX;
        } else {
            i11 = (iRound + width) / 2;
            iCenterY = (iRound2 + height) / 2;
            i12 = iRound2;
        }
        float fM39682h = m39682h(viewGroup, iM39702f, iM39703g, i11, iCenterY, iRound, i12, width, height) / m39683i(viewGroup);
        long jM39709B = abstractC9941q.m39709B();
        if (jM39709B < 0) {
            jM39709B = 300;
        }
        return Math.round(((jM39709B * ((long) i10)) / this.f37354b) * fM39682h);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    /* JADX INFO: renamed from: h */
    public final int m39682h(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = this.f37355c;
        if (i18 == 8388611) {
            if (view.getLayoutDirection() == 1) {
                i18 = 5;
            } else {
                i18 = 3;
            }
        } else if (i18 == 8388613) {
            if (view.getLayoutDirection() == 1) {
                i18 = 3;
            } else {
                i18 = 5;
            }
        }
        if (i18 == 3) {
            return (i16 - i10) + Math.abs(i13 - i11);
        }
        if (i18 == 5) {
            return (i10 - i14) + Math.abs(i13 - i11);
        }
        if (i18 == 48) {
            return (i17 - i11) + Math.abs(i12 - i10);
        }
        if (i18 != 80) {
            return 0;
        }
        return (i11 - i15) + Math.abs(i12 - i10);
    }

    /* JADX INFO: renamed from: i */
    public final int m39683i(ViewGroup viewGroup) {
        int i10 = this.f37355c;
        return (i10 == 3 || i10 == 5 || i10 == 8388611 || i10 == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight();
    }

    /* JADX INFO: renamed from: j */
    public void m39684j(int i10) {
        this.f37355c = i10;
    }
}
