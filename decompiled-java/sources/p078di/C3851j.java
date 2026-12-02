package p078di;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bh.C1282k0;
import bh.C1291n0;
import bh.C1294o0;
import bh.C1303r0;
import bh.C1312u0;
import bh.C1328z1;
import bi.C1336h;
import cm.EnumC1675a;
import com.roblox.client.components.RobloxToolbar;
import dj.C3862h;
import lk.InterfaceC7599d;
import p104eh.C4271u0;
import p121f4.ActivityC4929v;
import p294mi.C8073h;
import p295mj.AbstractC8101p;
import p295mj.C8102q;
import p311nk.C8770c;

/* JADX INFO: renamed from: di.j */
/* JADX INFO: loaded from: classes2.dex */
public class C3851j extends C1328z1 {

    /* JADX INFO: renamed from: C0 */
    public boolean f16158C0 = false;

    /* JADX INFO: renamed from: D0 */
    public boolean f16159D0 = false;

    /* JADX INFO: renamed from: E0 */
    public boolean f16160E0 = false;

    /* JADX INFO: renamed from: F0 */
    public TextView f16161F0;

    /* JADX INFO: renamed from: G0 */
    public FrameLayout f16162G0;

    /* JADX INFO: renamed from: H0 */
    public ImageView f16163H0;

    /* JADX INFO: renamed from: I0 */
    public InterfaceC7599d f16164I0;

    /* JADX INFO: renamed from: J0 */
    public InterfaceC7599d f16165J0;

    /* JADX INFO: renamed from: K0 */
    public InterfaceC7599d f16166K0;

    /* JADX INFO: renamed from: L0 */
    public RobloxToolbar.C2949c f16167L0;

    /* JADX INFO: renamed from: di.j$a */
    public class a implements C3862h.d {
        public a() {
        }

        @Override // dj.C3862h.d
        /* JADX INFO: renamed from: a */
        public void mo15761a(boolean z10, int i10) {
            C3851j.this.m19632o3();
        }
    }

    /* JADX INFO: renamed from: di.j$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16169a;

        static {
            int[] iArr = new int[EnumC1675a.values().length];
            f16169a = iArr;
            try {
                iArr[EnumC1675a.DARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16169a[EnumC1675a.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: di.j$c */
    public static class c implements InterfaceC7599d {

        /* JADX INFO: renamed from: a */
        public final int f16170a;

        public c(Context context) {
            this.f16170a = context.getResources().getColor(C1282k0.f5192k);
        }

        @Override // lk.InterfaceC7599d
        /* JADX INFO: renamed from: a */
        public int mo19623a(EnumC1675a enumC1675a) {
            if (b.f16169a[enumC1675a.ordinal()] != 1) {
                return this.f16170a;
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: di.j$d */
    public static class d implements InterfaceC7599d {

        /* JADX INFO: renamed from: a */
        public final int f16171a;

        /* JADX INFO: renamed from: b */
        public final int f16172b;

        public d(Context context) {
            this.f16171a = context.getResources().getColor(C1282k0.f5191j);
            this.f16172b = context.getResources().getColor(C1282k0.f5189h);
        }

        @Override // lk.InterfaceC7599d
        /* JADX INFO: renamed from: a */
        public int mo19623a(EnumC1675a enumC1675a) {
            return b.f16169a[enumC1675a.ordinal()] != 1 ? this.f16171a : this.f16172b;
        }
    }

    /* JADX INFO: renamed from: di.j$e */
    public static class e implements InterfaceC7599d {

        /* JADX INFO: renamed from: a */
        public final int f16173a;

        /* JADX INFO: renamed from: b */
        public final int f16174b;

        public e(Context context) {
            this.f16173a = context.getResources().getColor(C1282k0.f5193l);
            this.f16174b = context.getResources().getColor(C1282k0.f5187f);
        }

        @Override // lk.InterfaceC7599d
        /* JADX INFO: renamed from: a */
        public int mo19623a(EnumC1675a enumC1675a) {
            return b.f16169a[enumC1675a.ordinal()] != 1 ? this.f16173a : this.f16174b;
        }
    }

    /* JADX INFO: renamed from: j3 */
    private void m19626j3() {
        m23516p().m23624l1().m23312a1();
    }

    /* JADX INFO: renamed from: m3 */
    private void m19627m3() {
        C3862h.m19727e().m19739m(new a(), new C8073h());
    }

    /* JADX INFO: renamed from: n3 */
    private void m19628n3(LayoutInflater layoutInflater) {
        FrameLayout frameLayout = (FrameLayout) layoutInflater.inflate(C1294o0.f5326F, this.f5693o0);
        frameLayout.setVisibility(0);
        ImageView imageView = (ImageView) frameLayout.findViewById(C1291n0.f5285k);
        this.f16163H0 = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: di.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f16157a.m19631l3(view);
            }
        });
        this.f16161F0 = (TextView) frameLayout.findViewById(C1291n0.f5299r);
        this.f16162G0 = (FrameLayout) frameLayout.findViewById(C1291n0.f5301s);
    }

    /* JADX INFO: renamed from: p3 */
    private void m19629p3(EnumC1675a enumC1675a) {
        if (!C1336h.m7066a().mo7124I0()) {
            this.f16162G0.setBackgroundColor(this.f16159D0 ? this.f16165J0.mo19623a(enumC1675a) : this.f16164I0.mo19623a(enumC1675a));
            this.f16161F0.setTextColor(this.f16166K0.mo19623a(enumC1675a));
            this.f16163H0.setImageResource(this.f16167L0.mo15430a(enumC1675a));
            return;
        }
        FrameLayout frameLayout = this.f16162G0;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(this.f16159D0 ? this.f16165J0.mo19623a(enumC1675a) : this.f16164I0.mo19623a(enumC1675a));
        }
        TextView textView = this.f16161F0;
        if (textView != null) {
            textView.setTextColor(this.f16166K0.mo19623a(enumC1675a));
        }
        ImageView imageView = this.f16163H0;
        if (imageView != null) {
            imageView.setImageResource(this.f16167L0.mo15430a(enumC1675a));
        }
    }

    @Override // bh.C1328z1
    /* JADX INFO: renamed from: F2 */
    public String mo7012F2() {
        if (this.f16159D0) {
            return "buildersClub";
        }
        return this.f16158C0 ? "robux" : super.mo7012F2();
    }

    @Override // bh.C1328z1, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TextView textView;
        View viewMo6840J0 = super.mo6840J0(layoutInflater, viewGroup, bundle);
        this.f16164I0 = new e(mo17065v());
        this.f16165J0 = new d(mo17065v());
        this.f16166K0 = new c(mo17065v());
        this.f16167L0 = new RobloxToolbar.C2949c();
        if (C1336h.m7066a().mo7124I0()) {
            Bundle bundleM23527t = m23527t();
            if (bundleM23527t != null) {
                this.f16158C0 = bundleM23527t.getBoolean("showRobux", false);
                this.f16159D0 = bundleM23527t.getBoolean("showPremium", false);
                this.f16160E0 = bundleM23527t.getBoolean("hideNativeHeader", false);
            }
            if (!this.f16160E0) {
                m19628n3(layoutInflater);
            }
            if (this.f16158C0) {
                m19632o3();
                m19627m3();
            } else if (this.f16159D0 && (textView = this.f16161F0) != null) {
                textView.setText(C1303r0.f5512z);
            }
        } else {
            m19628n3(layoutInflater);
            Bundle bundleM23527t2 = m23527t();
            if (bundleM23527t2 != null) {
                if (bundleM23527t2.getBoolean("showRobux", false)) {
                    this.f16158C0 = true;
                    m19632o3();
                    m19627m3();
                } else if (bundleM23527t2.getBoolean("showPremium", false)) {
                    this.f16159D0 = true;
                    this.f16161F0.setText(C1303r0.f5512z);
                }
            }
        }
        m19629p3(C8770c.m36077c().m36083g());
        return viewMo6840J0;
    }

    @Override // bh.C1328z1, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: M0 */
    public void mo7016M0() {
        if (!C3862h.m19727e().m19734f() && (this.f16159D0 || this.f16158C0)) {
            C1312u0.m6891d(mo7012F2(), "close");
        }
        super.mo7016M0();
    }

    @Override // bh.C1328z1
    /* JADX INFO: renamed from: g3 */
    public C4271u0.b mo7031g3() {
        return C4271u0.b.ROBUX_PREMIUM_FRAGMENT;
    }

    /* JADX INFO: renamed from: k3 */
    public final /* synthetic */ void m19630k3(ActivityC4929v activityC4929v) {
        if (activityC4929v == null || activityC4929v.isFinishing() || activityC4929v.isDestroyed()) {
            return;
        }
        if (this.f16159D0) {
            m19626j3();
        } else {
            m19627m3();
        }
    }

    /* JADX INFO: renamed from: l3 */
    public final /* synthetic */ void m19631l3(View view) {
        m19626j3();
    }

    /* JADX INFO: renamed from: o3 */
    public void m19632o3() {
        if (!C1336h.m7066a().mo7124I0()) {
            if (this.f16158C0 && m23517p0()) {
                this.f16161F0.setText(m23495f0(C1303r0.f5502v1, C8102q.m32938a(C8770c.m36077c().m36082f())));
                return;
            }
            return;
        }
        if (this.f16158C0 && m23517p0() && this.f16161F0 != null) {
            this.f16161F0.setText(m23495f0(C1303r0.f5502v1, C8102q.m32938a(C8770c.m36077c().m36082f())));
        }
    }

    @Override // bh.C1328z1
    /* JADX INFO: renamed from: x2 */
    public void mo7032x2(AbstractC8101p abstractC8101p) {
        super.mo7032x2(abstractC8101p);
        final ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p != null) {
            activityC4929vM23516p.runOnUiThread(new Runnable() { // from class: di.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16155a.m19630k3(activityC4929vM23516p);
                }
            });
        }
    }
}
