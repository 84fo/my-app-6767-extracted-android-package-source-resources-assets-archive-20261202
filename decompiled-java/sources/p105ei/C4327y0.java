package p105ei;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.C0400o0;
import androidx.core.view.WindowInsetsCompat;
import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.InterfaceC0688e0;
import androidx.p637lifecycle.InterfaceC0716s;
import bh.C1250b1;
import bi.C1336h;
import com.roblox.client.AbstractActivityC2942b;
import com.roblox.platform.util.DeviceUtils;
import p080dn.C3876a;
import p340ok.C9721q;

/* JADX INFO: renamed from: ei.y0 */
/* JADX INFO: loaded from: classes2.dex */
public class C4327y0 {

    /* JADX INFO: renamed from: a */
    public final Context f17786a;

    /* JADX INFO: renamed from: b */
    public Rect f17787b;

    /* JADX INFO: renamed from: c */
    public Rect f17788c;

    /* JADX INFO: renamed from: ei.y0$a */
    public class a implements InterfaceC0688e0<Rect> {
        public a() {
        }

        @Override // androidx.p637lifecycle.InterfaceC0688e0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3623a(Rect rect) {
            C9721q.m38942b("SafeAreaInsetsObserver", String.format("New cutout insets: %s", String.valueOf(rect)));
            C4327y0.this.f17787b = rect;
            C4327y0.this.m21234h();
        }
    }

    /* JADX INFO: renamed from: ei.y0$b */
    public class b implements InterfaceC0688e0<Rect> {
        public b() {
        }

        @Override // androidx.p637lifecycle.InterfaceC0688e0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3623a(Rect rect) {
            C4327y0.this.f17788c = rect;
            C4327y0.this.m21234h();
        }
    }

    /* JADX INFO: renamed from: ei.y0$c */
    public class c implements InterfaceC0688e0<Rect> {
        public c() {
        }

        @Override // androidx.p637lifecycle.InterfaceC0688e0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3623a(Rect rect) {
            C9721q.m38942b("SafeAreaInsetsObserver", String.format("New cutout insets: %s", String.valueOf(rect)));
            if (rect == null) {
                C3876a.m19818b().m19819a(0.0f, 0.0f, 0.0f, 0.0f);
                return;
            }
            Rect rectM21233g = C4327y0.this.m21233g(new RectF(rect), DeviceUtils.getScreenDensity(C4327y0.this.f17786a));
            C3876a.m19818b().m19819a(rectM21233g.left, rectM21233g.top, rectM21233g.right, rectM21233g.bottom);
        }
    }

    public C4327y0(Context context) {
        this.f17786a = context;
    }

    /* JADX INFO: renamed from: f */
    public final int m21232f(float f10, float f11) {
        return (int) (((double) (f10 / f11)) + 0.5d);
    }

    /* JADX INFO: renamed from: g */
    public final Rect m21233g(RectF rectF, float f10) {
        return new Rect(m21232f(rectF.left, f10), m21232f(rectF.top, f10), m21232f(rectF.right, f10), m21232f(rectF.bottom, f10));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a1  */
    /* JADX INFO: renamed from: h */
    public final void m21234h() {
        int iM21232f;
        boolean z10;
        float screenDensity = DeviceUtils.getScreenDensity(this.f17786a);
        int iM21232f2 = 0;
        if (this.f17788c != null) {
            Context context = this.f17786a;
            if (context instanceof Activity) {
                View decorView = ((Activity) context).getWindow().getDecorView();
                WindowInsetsCompat windowInsetsCompatM2231F = C0400o0.m2231F(decorView);
                boolean z11 = true;
                boolean z12 = (C1336h.m7066a().mo7192R5() && Build.VERSION.SDK_INT >= 30) || (C1250b1.m6799l0() && windowInsetsCompatM2231F != null);
                if (z12) {
                    z10 = (windowInsetsCompatM2231F == null || windowInsetsCompatM2231F.isVisible(WindowInsetsCompat.Type.statusBars())) ? false : true;
                    if (windowInsetsCompatM2231F == null || windowInsetsCompatM2231F.isVisible(WindowInsetsCompat.Type.navigationBars())) {
                        z11 = false;
                    }
                } else {
                    int systemUiVisibility = decorView.getSystemUiVisibility();
                    boolean z13 = (systemUiVisibility & 4) != 0;
                    z11 = (systemUiVisibility & 2) != 0;
                    z10 = z13;
                }
                Rect rect = this.f17788c;
                int i10 = rect.top;
                int i11 = rect.bottom;
                if (C1336h.m7066a().mo7192R5() && z12 && windowInsetsCompatM2231F != null) {
                    Insets insets = windowInsetsCompatM2231F.getInsets(WindowInsetsCompat.Type.systemBars());
                    i10 = insets.top;
                    i11 = insets.bottom;
                }
                iM21232f2 = !z10 ? m21232f(i10, screenDensity) : 0;
                iM21232f = z11 ? 0 : m21232f(i11, screenDensity);
            } else {
                iM21232f = 0;
            }
        } else {
            iM21232f = 0;
        }
        if (this.f17787b == null) {
            C3876a.m19818b().m19819a(0.0f, iM21232f2, 0.0f, iM21232f);
        } else {
            Rect rectM21233g = m21233g(new RectF(this.f17787b), screenDensity);
            C3876a.m19818b().m19819a(rectM21233g.left, Math.max(rectM21233g.top, iM21232f2), rectM21233g.right, Math.max(rectM21233g.bottom, iM21232f));
        }
    }

    /* JADX INFO: renamed from: i */
    public void m21235i(InterfaceC0716s interfaceC0716s, AbstractC0676a0<Rect> abstractC0676a0) {
        if (!C1336h.m7066a().mo7110G0()) {
            abstractC0676a0.m3595i(interfaceC0716s, new c());
            return;
        }
        abstractC0676a0.m3595i(interfaceC0716s, new a());
        if (interfaceC0716s instanceof AbstractActivityC2942b) {
            (C1336h.m7066a().mo7281e1() ? ((AbstractActivityC2942b) interfaceC0716s).m15324G1().m45350e() : ((AbstractActivityC2942b) interfaceC0716s).m15324G1().m45348c()).m3595i(interfaceC0716s, new b());
        }
    }
}
