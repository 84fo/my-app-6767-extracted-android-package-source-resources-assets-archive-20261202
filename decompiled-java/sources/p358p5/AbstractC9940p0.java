package p358p5;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.p0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9940p0 extends AbstractC9950z {

    /* JADX INFO: renamed from: a */
    public static final String[] f37385a = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    /* JADX INFO: renamed from: d */
    public static int m39698d(C9916d0 c9916d0, int i10) {
        int[] iArr;
        if (c9916d0 == null || (iArr = (int[]) c9916d0.f37289a.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i10];
    }

    @Override // p358p5.AbstractC9950z
    /* JADX INFO: renamed from: a */
    public void mo39699a(@NonNull C9916d0 c9916d0) {
        View view = c9916d0.f37290b;
        Integer numValueOf = (Integer) c9916d0.f37289a.get("android:visibility:visibility");
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        c9916d0.f37289a.put("android:visibilityPropagation:visibility", numValueOf);
        int[] iArr = {iRound, 0};
        view.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = iRound + (view.getWidth() / 2);
        int iRound2 = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iRound2;
        iArr[1] = iRound2 + (view.getHeight() / 2);
        c9916d0.f37289a.put("android:visibilityPropagation:center", iArr);
    }

    @Override // p358p5.AbstractC9950z
    /* JADX INFO: renamed from: b */
    public String[] mo39700b() {
        return f37385a;
    }

    /* JADX INFO: renamed from: e */
    public int m39701e(C9916d0 c9916d0) {
        Integer num;
        if (c9916d0 == null || (num = (Integer) c9916d0.f37289a.get("android:visibilityPropagation:visibility")) == null) {
            return 8;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: f */
    public int m39702f(C9916d0 c9916d0) {
        return m39698d(c9916d0, 0);
    }

    /* JADX INFO: renamed from: g */
    public int m39703g(C9916d0 c9916d0) {
        return m39698d(c9916d0, 1);
    }
}
