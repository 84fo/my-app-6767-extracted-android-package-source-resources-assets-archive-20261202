package p479ui;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.C0400o0;
import androidx.core.view.InterfaceC0419y;
import androidx.core.view.WindowInsetsCompat;
import androidx.p637lifecycle.InterfaceC0688e0;
import androidx.p637lifecycle.InterfaceC0716s;
import bh.C1291n0;
import bh.C1294o0;
import bi.C1336h;
import com.roblox.client.AbstractActivityC2942b;
import com.roblox.client.startup.MainGameActivity;
import p105ei.EnumC4319u0;
import p121f4.ActivityC4929v;
import p121f4.ComponentCallbacksC4919q;
import p340ok.C9721q;

/* JADX INFO: renamed from: ui.c */
/* JADX INFO: loaded from: classes2.dex */
public class C11704c {

    /* JADX INFO: renamed from: g */
    public static final int f42885g = WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout();

    /* JADX INFO: renamed from: a */
    public ViewGroup f42886a;

    /* JADX INFO: renamed from: b */
    public View f42887b;

    /* JADX INFO: renamed from: c */
    public View f42888c;

    /* JADX INFO: renamed from: d */
    public View f42889d;

    /* JADX INFO: renamed from: e */
    public EnumC4319u0 f42890e = EnumC4319u0.APP;

    /* JADX INFO: renamed from: f */
    public Rect f42891f;

    /* JADX INFO: renamed from: ui.c$a */
    public class a implements InterfaceC0688e0<Rect> {
        public a() {
        }

        @Override // androidx.p637lifecycle.InterfaceC0688e0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3623a(Rect rect) {
            if (rect != null) {
                C11704c.this.f42891f = rect;
                C11704c.this.m45356d();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m45356d() {
        if (this.f42890e == EnumC4319u0.EXPERIENCE) {
            mo45357e(0, 0, 0, 0);
            return;
        }
        Rect rect = this.f42891f;
        if (rect != null) {
            mo45357e(rect.top, rect.left, rect.right, rect.bottom);
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo45357e(int i10, int i11, int i12, int i13) {
        if (this.f42886a == null) {
            return;
        }
        C9721q.m38942b("AppInsetViewAdapter", "Insets: " + i10 + ", " + i11 + ", " + i12 + ", " + i13 + ", mode: " + this.f42890e);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f42886a.getLayoutParams();
        boolean z10 = layoutParams.topMargin != i10;
        boolean z11 = layoutParams.rightMargin != i12;
        boolean z12 = layoutParams.bottomMargin != i13;
        if (z10 || z11 || z12) {
            layoutParams.topMargin = i10;
            layoutParams.rightMargin = i12;
            layoutParams.bottomMargin = i13;
            this.f42886a.setLayoutParams(layoutParams);
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f42887b.getLayoutParams();
        if (z10) {
            layoutParams2.height = i10;
            this.f42887b.setLayoutParams(layoutParams2);
        }
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f42888c.getLayoutParams();
        if (z11) {
            layoutParams3.width = i12;
            this.f42888c.setLayoutParams(layoutParams3);
        }
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f42889d.getLayoutParams();
        if (z12) {
            layoutParams4.height = i13;
            this.f42889d.setLayoutParams(layoutParams4);
        }
    }

    /* JADX INFO: renamed from: f */
    public Insets mo45358f(Insets insets) {
        return Insets.NONE;
    }

    /* JADX INFO: renamed from: g */
    public ViewGroup m45359g() {
        return this.f42886a;
    }

    /* JADX INFO: renamed from: h */
    public final View m45360h(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(C1294o0.f5342p, (ViewGroup) null);
        this.f42886a = (ViewGroup) viewInflate.findViewById(C1291n0.f5254P);
        this.f42887b = viewInflate.findViewById(C1291n0.f5256R);
        this.f42888c = viewInflate.findViewById(C1291n0.f5255Q);
        this.f42889d = viewInflate.findViewById(C1291n0.f5253O);
        return viewInflate;
    }

    /* JADX INFO: renamed from: i */
    public View m45361i(LayoutInflater layoutInflater, AbstractActivityC2942b abstractActivityC2942b) {
        C9721q.m38942b("AppInsetViewAdapter", "inflate: Activity = " + abstractActivityC2942b);
        View viewM45360h = m45360h(layoutInflater);
        if (abstractActivityC2942b != null) {
            m45366n(abstractActivityC2942b, abstractActivityC2942b.m15324G1());
        }
        return viewM45360h;
    }

    /* JADX INFO: renamed from: j */
    public View m45362j(LayoutInflater layoutInflater, ComponentCallbacksC4919q componentCallbacksC4919q) {
        C9721q.m38942b("AppInsetViewAdapter", "inflate: Fragment = " + componentCallbacksC4919q);
        View viewM45360h = m45360h(layoutInflater);
        if (componentCallbacksC4919q != null) {
            ActivityC4929v activityC4929vM23516p = componentCallbacksC4919q.m23516p();
            if (activityC4929vM23516p instanceof AbstractActivityC2942b) {
                m45366n(componentCallbacksC4919q, ((AbstractActivityC2942b) activityC4929vM23516p).m15324G1());
                return viewM45360h;
            }
            if (activityC4929vM23516p instanceof MainGameActivity) {
                m45366n(componentCallbacksC4919q, ((MainGameActivity) activityC4929vM23516p).getAppInsetManager());
            }
        }
        return viewM45360h;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ WindowInsetsCompat m45363k(View view, WindowInsetsCompat windowInsetsCompat) {
        int i10 = f42885g;
        Insets insets = windowInsetsCompat.getInsets(i10);
        this.f42891f = new Rect(insets.left, insets.top, insets.right, insets.bottom);
        m45356d();
        if (this.f42890e != EnumC4319u0.EXPERIENCE) {
            insets = mo45358f(insets);
        }
        return new WindowInsetsCompat.Builder(windowInsetsCompat).setInsets(i10, insets).build();
    }

    /* JADX INFO: renamed from: l */
    public void m45364l(int i10) {
        View view = this.f42887b;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m45365m() {
        ViewGroup viewGroup = this.f42886a;
        if (viewGroup == null) {
            return;
        }
        C0400o0.m2222A0(viewGroup, new InterfaceC0419y() { // from class: ui.b
            @Override // androidx.core.view.InterfaceC0419y
            /* JADX INFO: renamed from: J */
            public final WindowInsetsCompat mo1838J(View view, WindowInsetsCompat windowInsetsCompat) {
                return this.f42884a.m45363k(view, windowInsetsCompat);
            }
        });
        C0400o0.m2277j0(this.f42886a);
    }

    /* JADX INFO: renamed from: n */
    public final void m45366n(InterfaceC0716s interfaceC0716s, @NonNull C11702a c11702a) {
        if (C1336h.m7066a().mo7391t5()) {
            m45365m();
        } else {
            c11702a.m45348c().m3595i(interfaceC0716s, new a());
        }
    }

    /* JADX INFO: renamed from: o */
    public void m45367o(EnumC4319u0 enumC4319u0) {
        ViewGroup viewGroup;
        this.f42890e = enumC4319u0;
        m45356d();
        if (!C1336h.m7066a().mo7391t5() || (viewGroup = this.f42886a) == null) {
            return;
        }
        C0400o0.m2277j0(viewGroup);
    }
}
