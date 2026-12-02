package p506vk;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.WindowManager;
import androidx.core.view.C0400o0;
import androidx.core.view.WindowInsetsCompat;
import bi.C1336h;
import p340ok.C9721q;
import uk.C11749d;

/* JADX INFO: renamed from: vk.b */
/* JADX INFO: loaded from: classes2.dex */
public class C12120b {

    /* JADX INFO: renamed from: h */
    public static boolean f44217h = false;

    /* JADX INFO: renamed from: a */
    public Rect f44218a;

    /* JADX INFO: renamed from: b */
    public int f44219b;

    /* JADX INFO: renamed from: c */
    public int f44220c;

    /* JADX INFO: renamed from: d */
    public int f44221d;

    /* JADX INFO: renamed from: e */
    public int f44222e;

    /* JADX INFO: renamed from: f */
    public int f44223f;

    /* JADX INFO: renamed from: g */
    public int f44224g;

    public C12120b(Rect rect, int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f44218a = rect;
        this.f44219b = i10;
        this.f44220c = i11;
        this.f44221d = i12;
        this.f44222e = i13;
        this.f44223f = i14;
        this.f44224g = i15;
    }

    /* JADX INFO: renamed from: a */
    public static int m46732a(boolean z10, boolean z11, int i10, int i11, int i12) {
        if (!z10) {
            return Math.max(0, i11 - i12);
        }
        if (z11) {
            return Math.max(0, i10 - i12);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static C12120b m46733b(View view, WindowManager windowManager, View view2, Rect rect) {
        return m46734c(view, windowManager, view2, rect, false, false, 0);
    }

    /* JADX INFO: renamed from: c */
    public static C12120b m46734c(View view, WindowManager windowManager, View view2, Rect rect, boolean z10, boolean z11, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        WindowInsetsCompat windowInsetsCompatM2231F;
        m46735d("getInfo() ------ start ------");
        Rect rect2 = new Rect();
        view.getWindowVisibleDisplayFrame(rect2);
        m46735d("getInfo() sr:" + rect2.toString());
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        m46735d("getInfo() ss:" + point.toString());
        int height = view.getHeight();
        int width = view.getWidth();
        if (C11749d.m45493a()) {
            i11 = 0;
            i12 = 0;
        } else {
            Point point2 = new Point();
            windowManager.getDefaultDisplay().getRealSize(point2);
            i11 = point2.y;
            i12 = point2.x;
        }
        m46735d("getInfo() sh1:" + height + " sh2:" + i11);
        if (height > i11) {
            i12 = width;
            i13 = height;
        } else {
            i13 = i11;
        }
        m46735d("getInfo() sh:" + i13);
        int i15 = rect != null ? rect.bottom : i13 - rect2.bottom;
        m46735d("getInfo() bm:" + i15);
        int i16 = i13 - point.y;
        if (C1336h.m7066a().mo7165O() && view.getContext().getApplicationInfo().targetSdkVersion >= 36 && rect != null && !C11749d.m45493a() && (windowInsetsCompatM2231F = C0400o0.m2231F(view)) != null) {
            i16 = windowInsetsCompatM2231F.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.navigationBars()).bottom;
        }
        m46735d("getInfo() sbh:" + i16);
        if (rect != null) {
            i14 = rect.top;
        } else {
            int[] iArr = new int[2];
            if (view2 != null) {
                view2.getLocationInWindow(iArr);
            }
            i14 = iArr[1];
        }
        int i17 = i14;
        m46735d("getInfo() top:" + i17);
        int i18 = rect2.bottom;
        if (C11749d.m45494b() && i17 < rect2.top) {
            m46735d("getInfo() adjusting top margin");
            int i19 = rect2.top;
            i18 -= i19;
            i16 -= i19;
        }
        int i20 = i18;
        m46735d("getInfo() kby:" + i20);
        int i21 = rect != null ? rect.right : i12 - point.x;
        m46735d("getInfo() rsbw:" + i21);
        int iMin = C11749d.m45493a() ? 0 : Math.min(i15, i16);
        m46735d("getInfo() rsbh:" + iMin);
        int iM46732a = m46732a(z10, z11, i10, i15, i16);
        m46735d("getInfo() kbh:" + iM46732a);
        return new C12120b(rect2, i13, iMin, i21, iM46732a, i20, i17);
    }

    /* JADX INFO: renamed from: d */
    public static void m46735d(String str) {
        if (f44217h) {
            C9721q.m38949i("rbx.screen", str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12120b)) {
            return false;
        }
        C12120b c12120b = (C12120b) obj;
        return c12120b.f44218a.equals(this.f44218a) && c12120b.f44219b == this.f44219b && c12120b.f44220c == this.f44220c && c12120b.f44221d == this.f44221d && c12120b.f44222e == this.f44222e && c12120b.f44223f == this.f44223f && c12120b.f44224g == this.f44224g;
    }
}
