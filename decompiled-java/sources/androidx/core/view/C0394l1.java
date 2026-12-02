package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.google.mlkit.vision.barcode.common.Barcode;
import p519w1.C12405j;

/* JADX INFO: renamed from: androidx.core.view.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0394l1 {

    /* JADX INFO: renamed from: a */
    public final g f2129a;

    /* JADX INFO: renamed from: androidx.core.view.l1$a */
    public static class a extends g {

        /* JADX INFO: renamed from: a */
        public final Window f2130a;

        /* JADX INFO: renamed from: b */
        public final C0384i0 f2131b;

        public a(Window window, C0384i0 c0384i0) {
            this.f2130a = window;
            this.f2131b = c0384i0;
        }

        @Override // androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: a */
        public void mo2196a(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    m2199g(i11);
                }
            }
        }

        @Override // androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: e */
        public void mo2197e(int i10) {
            this.f2130a.getDecorView().setTag(356039078, Integer.valueOf(i10));
            if (i10 == 0) {
                m2203k(6144);
                return;
            }
            if (i10 == 1) {
                m2203k(Barcode.FORMAT_AZTEC);
                m2200h(Barcode.FORMAT_PDF417);
            } else {
                if (i10 != 2) {
                    return;
                }
                m2203k(Barcode.FORMAT_PDF417);
                m2200h(Barcode.FORMAT_AZTEC);
            }
        }

        @Override // androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: f */
        public void mo2198f(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    m2202j(i11);
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m2199g(int i10) {
            if (i10 == 1) {
                m2200h(4);
            } else if (i10 == 2) {
                m2200h(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f2131b.m2152a();
            }
        }

        /* JADX INFO: renamed from: h */
        public void m2200h(int i10) {
            View decorView = this.f2130a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: i */
        public void m2201i(int i10) {
            this.f2130a.addFlags(i10);
        }

        /* JADX INFO: renamed from: j */
        public final void m2202j(int i10) {
            if (i10 == 1) {
                m2203k(4);
                m2204l(Barcode.FORMAT_UPC_E);
            } else if (i10 == 2) {
                m2203k(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f2131b.m2153b();
            }
        }

        /* JADX INFO: renamed from: k */
        public void m2203k(int i10) {
            View decorView = this.f2130a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: l */
        public void m2204l(int i10) {
            this.f2130a.clearFlags(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.l1$b */
    public static class b extends a {
        public b(Window window, C0384i0 c0384i0) {
            super(window, c0384i0);
        }

        @Override // androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: b */
        public boolean mo2205b() {
            return (this.f2130a.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        @Override // androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: d */
        public void mo2206d(boolean z10) {
            if (!z10) {
                m2203k(8192);
                return;
            }
            m2204l(67108864);
            m2201i(Integer.MIN_VALUE);
            m2200h(8192);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.l1$c */
    public static class c extends b {
        public c(Window window, C0384i0 c0384i0) {
            super(window, c0384i0);
        }

        @Override // androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: c */
        public void mo2207c(boolean z10) {
            if (!z10) {
                m2203k(16);
                return;
            }
            m2204l(134217728);
            m2201i(Integer.MIN_VALUE);
            m2200h(16);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.l1$e */
    public static class e extends d {
        public e(Window window, C0394l1 c0394l1, C0384i0 c0384i0) {
            super(window, c0394l1, c0384i0);
        }

        @Override // androidx.core.view.C0394l1.d, androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: e */
        public void mo2197e(int i10) {
            this.f2133b.setSystemBarsBehavior(i10);
        }

        public e(WindowInsetsController windowInsetsController, C0394l1 c0394l1, C0384i0 c0384i0) {
            super(windowInsetsController, c0394l1, c0384i0);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.l1$f */
    public static class f extends e {
        public f(Window window, C0394l1 c0394l1, C0384i0 c0384i0) {
            super(window, c0394l1, c0384i0);
        }

        @Override // androidx.core.view.C0394l1.d, androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: b */
        public boolean mo2205b() {
            return (this.f2133b.getSystemBarsAppearance() & 8) != 0;
        }

        public f(WindowInsetsController windowInsetsController, C0394l1 c0394l1, C0384i0 c0384i0) {
            super(windowInsetsController, c0394l1, c0384i0);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.l1$g */
    public static class g {
        /* JADX INFO: renamed from: a */
        public void mo2196a(int i10) {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo2205b() {
            throw null;
        }

        /* JADX INFO: renamed from: c */
        public void mo2207c(boolean z10) {
            throw null;
        }

        /* JADX INFO: renamed from: d */
        public void mo2206d(boolean z10) {
            throw null;
        }

        /* JADX INFO: renamed from: e */
        public void mo2197e(int i10) {
            throw null;
        }

        /* JADX INFO: renamed from: f */
        public void mo2198f(int i10) {
            throw null;
        }
    }

    @Deprecated
    public C0394l1(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f2129a = new f(windowInsetsController, this, new C0384i0(windowInsetsController));
        } else {
            this.f2129a = new d(windowInsetsController, this, new C0384i0(windowInsetsController));
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public static C0394l1 m2189g(WindowInsetsController windowInsetsController) {
        return new C0394l1(windowInsetsController);
    }

    /* JADX INFO: renamed from: a */
    public void m2190a(int i10) {
        this.f2129a.mo2196a(i10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m2191b() {
        return this.f2129a.mo2205b();
    }

    /* JADX INFO: renamed from: c */
    public void m2192c(boolean z10) {
        this.f2129a.mo2207c(z10);
    }

    /* JADX INFO: renamed from: d */
    public void m2193d(boolean z10) {
        this.f2129a.mo2206d(z10);
    }

    /* JADX INFO: renamed from: e */
    public void m2194e(int i10) {
        this.f2129a.mo2197e(i10);
    }

    /* JADX INFO: renamed from: f */
    public void m2195f(int i10) {
        this.f2129a.mo2198f(i10);
    }

    /* JADX INFO: renamed from: androidx.core.view.l1$d */
    public static class d extends g {

        /* JADX INFO: renamed from: a */
        public final C0394l1 f2132a;

        /* JADX INFO: renamed from: b */
        public final WindowInsetsController f2133b;

        /* JADX INFO: renamed from: c */
        public final C0384i0 f2134c;

        /* JADX INFO: renamed from: d */
        public final C12405j<Object, WindowInsetsController.OnControllableInsetsChangedListener> f2135d;

        /* JADX INFO: renamed from: e */
        public Window f2136e;

        public d(Window window, C0394l1 c0394l1, C0384i0 c0384i0) {
            this(window.getInsetsController(), c0394l1, c0384i0);
            this.f2136e = window;
        }

        @Override // androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: a */
        public void mo2196a(int i10) {
            if ((i10 & 8) != 0) {
                this.f2134c.m2152a();
            }
            this.f2133b.hide(i10 & (-9));
        }

        @Override // androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: b */
        public boolean mo2205b() {
            this.f2133b.setSystemBarsAppearance(0, 0);
            return (this.f2133b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: c */
        public void mo2207c(boolean z10) {
            if (z10) {
                if (this.f2136e != null) {
                    m2208g(16);
                }
                this.f2133b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f2136e != null) {
                    m2209h(16);
                }
                this.f2133b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: d */
        public void mo2206d(boolean z10) {
            if (z10) {
                if (this.f2136e != null) {
                    m2208g(8192);
                }
                this.f2133b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f2136e != null) {
                    m2209h(8192);
                }
                this.f2133b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: e */
        public void mo2197e(int i10) {
            Window window = this.f2136e;
            if (window == null) {
                this.f2133b.setSystemBarsBehavior(i10);
                return;
            }
            window.getDecorView().setTag(356039078, Integer.valueOf(i10));
            if (i10 == 0) {
                m2209h(6144);
                return;
            }
            if (i10 == 1) {
                m2209h(Barcode.FORMAT_AZTEC);
                m2208g(Barcode.FORMAT_PDF417);
            } else {
                if (i10 != 2) {
                    return;
                }
                m2209h(Barcode.FORMAT_PDF417);
                m2208g(Barcode.FORMAT_AZTEC);
            }
        }

        @Override // androidx.core.view.C0394l1.g
        /* JADX INFO: renamed from: f */
        public void mo2198f(int i10) {
            if ((i10 & 8) != 0) {
                this.f2134c.m2153b();
            }
            this.f2133b.show(i10 & (-9));
        }

        /* JADX INFO: renamed from: g */
        public void m2208g(int i10) {
            View decorView = this.f2136e.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: h */
        public void m2209h(int i10) {
            View decorView = this.f2136e.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        public d(WindowInsetsController windowInsetsController, C0394l1 c0394l1, C0384i0 c0384i0) {
            this.f2135d = new C12405j<>();
            this.f2133b = windowInsetsController;
            this.f2132a = c0394l1;
            this.f2134c = c0384i0;
        }
    }

    public C0394l1(Window window, View view) {
        C0384i0 c0384i0 = new C0384i0(view);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            this.f2129a = new f(window, this, c0384i0);
        } else if (i10 >= 30) {
            this.f2129a = new d(window, this, c0384i0);
        } else {
            this.f2129a = new c(window, c0384i0);
        }
    }
}
