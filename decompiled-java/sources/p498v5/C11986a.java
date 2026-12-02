package p498v5;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: v5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C11986a {

    /* JADX INFO: renamed from: b */
    public static final ViewGroup.MarginLayoutParams f43991b;

    /* JADX INFO: renamed from: a */
    public LinearLayoutManager f43992a;

    /* JADX INFO: renamed from: v5.a$a */
    public class a implements Comparator<int[]> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(int[] iArr, int[] iArr2) {
            return iArr[0] - iArr2[0];
        }
    }

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f43991b = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    public C11986a(@NonNull LinearLayoutManager linearLayoutManager) {
        this.f43992a = linearLayoutManager;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m46510c(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (m46510c(viewGroup.getChildAt(i10))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m46511a() {
        int top;
        int i10;
        int bottom;
        int i11;
        int iM4317O = this.f43992a.m4317O();
        if (iM4317O == 0) {
            return true;
        }
        boolean z10 = this.f43992a.m3937q2() == 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iM4317O, 2);
        for (int i12 = 0; i12 < iM4317O; i12++) {
            View viewM4316N = this.f43992a.m4316N(i12);
            if (viewM4316N == null) {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
            ViewGroup.LayoutParams layoutParams = viewM4316N.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f43991b;
            int[] iArr2 = iArr[i12];
            if (z10) {
                top = viewM4316N.getLeft();
                i10 = marginLayoutParams.leftMargin;
            } else {
                top = viewM4316N.getTop();
                i10 = marginLayoutParams.topMargin;
            }
            iArr2[0] = top - i10;
            int[] iArr3 = iArr[i12];
            if (z10) {
                bottom = viewM4316N.getRight();
                i11 = marginLayoutParams.rightMargin;
            } else {
                bottom = viewM4316N.getBottom();
                i11 = marginLayoutParams.bottomMargin;
            }
            iArr3[1] = bottom + i11;
        }
        Arrays.sort(iArr, new a());
        for (int i13 = 1; i13 < iM4317O; i13++) {
            if (iArr[i13 - 1][1] != iArr[i13][0]) {
                return false;
            }
        }
        int[] iArr4 = iArr[0];
        int i14 = iArr4[1];
        int i15 = iArr4[0];
        return i15 <= 0 && iArr[iM4317O - 1][1] >= i14 - i15;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m46512b() {
        int iM4317O = this.f43992a.m4317O();
        for (int i10 = 0; i10 < iM4317O; i10++) {
            if (m46510c(this.f43992a.m4316N(i10))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m46513d() {
        return (!m46511a() || this.f43992a.m4317O() <= 1) && m46512b();
    }
}
