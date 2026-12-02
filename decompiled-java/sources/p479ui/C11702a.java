package p479ui;

import android.graphics.Rect;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.C0400o0;
import androidx.core.view.InterfaceC0419y;
import androidx.core.view.WindowInsetsCompat;
import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.C0685d0;
import bi.C1336h;

/* JADX INFO: renamed from: ui.a */
/* JADX INFO: loaded from: classes2.dex */
public class C11702a implements InterfaceC0419y {

    /* JADX INFO: renamed from: a */
    public C0685d0<Rect> f42879a = new C0685d0<>();

    /* JADX INFO: renamed from: b */
    public C0685d0<Rect> f42880b = new C0685d0<>();

    /* JADX INFO: renamed from: c */
    public C0685d0<Rect> f42881c = new C0685d0<>();

    /* JADX INFO: renamed from: d */
    public boolean f42882d;

    /* JADX INFO: renamed from: e */
    public int f42883e;

    @Override // androidx.core.view.InterfaceC0419y
    /* JADX INFO: renamed from: J */
    public WindowInsetsCompat mo1838J(View view, WindowInsetsCompat windowInsetsCompat) {
        this.f42882d = windowInsetsCompat.isVisible(WindowInsetsCompat.Type.ime());
        this.f42883e = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        Rect rect = new Rect();
        if (C1336h.m7066a().mo7076B1()) {
            Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime() | WindowInsetsCompat.Type.displayCutout());
            rect.set(insets.left, insets.top, insets.right, insets.bottom);
        } else {
            rect.top = windowInsetsCompat.getSystemWindowInsetTop();
            rect.left = windowInsetsCompat.getSystemWindowInsetLeft();
            rect.right = windowInsetsCompat.getSystemWindowInsetRight();
            rect.bottom = windowInsetsCompat.getSystemWindowInsetBottom();
        }
        this.f42879a.mo3601o(rect);
        if (C1336h.m7066a().mo7281e1()) {
            Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
            Rect rect2 = new Rect();
            rect2.left = insets2.left;
            rect2.top = insets2.top;
            rect2.right = insets2.right;
            rect2.bottom = insets2.bottom;
            this.f42881c.mo3601o(rect2);
        }
        Insets insets3 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.displayCutout());
        Rect rect3 = new Rect();
        rect3.left = insets3.left;
        rect3.top = insets3.top;
        rect3.right = insets3.right;
        rect3.bottom = insets3.bottom;
        this.f42880b.mo3601o(rect3);
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC0676a0<Rect> m45346a() {
        return this.f42880b;
    }

    /* JADX INFO: renamed from: b */
    public int m45347b() {
        return this.f42883e;
    }

    /* JADX INFO: renamed from: c */
    public C0685d0<Rect> m45348c() {
        return this.f42879a;
    }

    /* JADX INFO: renamed from: d */
    public Rect m45349d() {
        return this.f42879a.mo3592f();
    }

    /* JADX INFO: renamed from: e */
    public AbstractC0676a0<Rect> m45350e() {
        return this.f42881c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m45351f() {
        return this.f42882d;
    }

    /* JADX INFO: renamed from: g */
    public void m45352g(View view) {
        C0400o0.m2222A0(view, this);
    }
}
