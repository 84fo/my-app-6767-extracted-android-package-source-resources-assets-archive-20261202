package p078di;

import android.content.Context;
import android.content.DialogInterface;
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
import cm.EnumC1675a;
import com.roblox.client.C2943c;
import com.roblox.client.components.RobloxToolbar;
import dj.C3862h;
import lk.InterfaceC7599d;
import p104eh.C4271u0;
import p121f4.ActivityC4929v;
import p294mi.C8073h;
import p295mj.AbstractC8101p;
import p295mj.C8102q;
import p311nk.C8770c;

/* JADX INFO: renamed from: di.g */
/* JADX INFO: loaded from: classes2.dex */
public class C3848g extends C2943c {

    /* JADX INFO: renamed from: g1 */
    public boolean f16139g1 = false;

    /* JADX INFO: renamed from: h1 */
    public boolean f16140h1 = false;

    /* JADX INFO: renamed from: i1 */
    public TextView f16141i1;

    /* JADX INFO: renamed from: j1 */
    public FrameLayout f16142j1;

    /* JADX INFO: renamed from: k1 */
    public ImageView f16143k1;

    /* JADX INFO: renamed from: l1 */
    public InterfaceC7599d f16144l1;

    /* JADX INFO: renamed from: m1 */
    public InterfaceC7599d f16145m1;

    /* JADX INFO: renamed from: n1 */
    public InterfaceC7599d f16146n1;

    /* JADX INFO: renamed from: o1 */
    public RobloxToolbar.C2949c f16147o1;

    /* JADX INFO: renamed from: di.g$a */
    public class a implements C3862h.d {
        public a() {
        }

        @Override // dj.C3862h.d
        /* JADX INFO: renamed from: a */
        public void mo15761a(boolean z10, int i10) {
            C3848g.this.m19621P3();
        }
    }

    /* JADX INFO: renamed from: di.g$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16149a;

        static {
            int[] iArr = new int[EnumC1675a.values().length];
            f16149a = iArr;
            try {
                iArr[EnumC1675a.DARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16149a[EnumC1675a.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: di.g$c */
    public static class c implements InterfaceC7599d {

        /* JADX INFO: renamed from: a */
        public final int f16150a;

        public c(Context context) {
            this.f16150a = context.getResources().getColor(C1282k0.f5192k);
        }

        @Override // lk.InterfaceC7599d
        /* JADX INFO: renamed from: a */
        public int mo19623a(EnumC1675a enumC1675a) {
            if (b.f16149a[enumC1675a.ordinal()] != 1) {
                return this.f16150a;
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: di.g$d */
    public static class d implements InterfaceC7599d {

        /* JADX INFO: renamed from: a */
        public final int f16151a;

        /* JADX INFO: renamed from: b */
        public final int f16152b;

        public d(Context context) {
            this.f16151a = context.getResources().getColor(C1282k0.f5191j);
            this.f16152b = context.getResources().getColor(C1282k0.f5189h);
        }

        @Override // lk.InterfaceC7599d
        /* JADX INFO: renamed from: a */
        public int mo19623a(EnumC1675a enumC1675a) {
            return b.f16149a[enumC1675a.ordinal()] != 1 ? this.f16151a : this.f16152b;
        }
    }

    /* JADX INFO: renamed from: di.g$e */
    public static class e implements InterfaceC7599d {

        /* JADX INFO: renamed from: a */
        public final int f16153a;

        /* JADX INFO: renamed from: b */
        public final int f16154b;

        public e(Context context) {
            this.f16153a = context.getResources().getColor(C1282k0.f5193l);
            this.f16154b = context.getResources().getColor(C1282k0.f5187f);
        }

        @Override // lk.InterfaceC7599d
        /* JADX INFO: renamed from: a */
        public int mo19623a(EnumC1675a enumC1675a) {
            return b.f16149a[enumC1675a.ordinal()] != 1 ? this.f16153a : this.f16154b;
        }
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: I3 */
    public C4271u0.b mo6839I3() {
        return C4271u0.b.ROBUX_PREMIUM_DIALOG_FRAGMENT;
    }

    @Override // com.roblox.client.C2943c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewMo6840J0 = super.mo6840J0(layoutInflater, viewGroup, bundle);
        this.f16144l1 = new e(mo17065v());
        this.f16145m1 = new d(mo17065v());
        this.f16146n1 = new c(mo17065v());
        this.f16147o1 = new RobloxToolbar.C2949c();
        m19620O3(layoutInflater);
        Bundle bundleM23527t = m23527t();
        if (bundleM23527t != null) {
            if (bundleM23527t.getBoolean("showRobux", false)) {
                this.f16139g1 = true;
                m19621P3();
                m19619N3();
            } else if (bundleM23527t.getBoolean("showPremium", false)) {
                this.f16140h1 = true;
                this.f16141i1.setText(C1303r0.f5512z);
            }
        }
        m19622Q3(C8770c.m36077c().m36083g());
        return viewMo6840J0;
    }

    /* JADX INFO: renamed from: L3 */
    public final /* synthetic */ void m19617L3(ActivityC4929v activityC4929v) {
        if (activityC4929v == null || activityC4929v.isFinishing() || activityC4929v.isDestroyed()) {
            return;
        }
        if (this.f16140h1) {
            mo12564e2();
        } else {
            m19619N3();
        }
    }

    /* JADX INFO: renamed from: M3 */
    public final /* synthetic */ void m19618M3(View view) {
        mo12564e2();
    }

    /* JADX INFO: renamed from: N3 */
    public final void m19619N3() {
        C3862h.m19727e().m19739m(new a(), new C8073h());
    }

    /* JADX INFO: renamed from: O3 */
    public final void m19620O3(LayoutInflater layoutInflater) {
        FrameLayout frameLayout = (FrameLayout) layoutInflater.inflate(C1294o0.f5326F, this.f11597Q0);
        frameLayout.setVisibility(0);
        ImageView imageView = (ImageView) frameLayout.findViewById(C1291n0.f5285k);
        this.f16143k1 = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: di.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f16136a.m19618M3(view);
            }
        });
        this.f16141i1 = (TextView) frameLayout.findViewById(C1291n0.f5299r);
        this.f16142j1 = (FrameLayout) frameLayout.findViewById(C1291n0.f5301s);
    }

    /* JADX INFO: renamed from: P3 */
    public void m19621P3() {
        if (this.f16139g1 && m23517p0()) {
            this.f16141i1.setText(m23495f0(C1303r0.f5502v1, C8102q.m32938a(C8770c.m36077c().m36082f())));
        }
    }

    /* JADX INFO: renamed from: Q3 */
    public final void m19622Q3(EnumC1675a enumC1675a) {
        this.f16142j1.setBackgroundColor(this.f16140h1 ? this.f16145m1.mo19623a(enumC1675a) : this.f16144l1.mo19623a(enumC1675a));
        this.f16141i1.setTextColor(this.f16146n1.mo19623a(enumC1675a));
        this.f16143k1.setImageResource(this.f16147o1.mo15430a(enumC1675a));
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: Y2 */
    public void mo15362Y2(AbstractC8101p abstractC8101p) {
        super.mo15362Y2(abstractC8101p);
        final ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p != null) {
            activityC4929vM23516p.runOnUiThread(new Runnable() { // from class: di.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16137a.m19617L3(activityC4929vM23516p);
                }
            });
        }
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: c3 */
    public String mo15366c3() {
        if (this.f16140h1) {
            return "buildersClub";
        }
        return this.f16139g1 ? "robux" : super.mo15366c3();
    }

    @Override // com.roblox.client.C2943c, bh.C1324y0, lk.C7600e.b
    /* JADX INFO: renamed from: g0 */
    public void mo6937g0(EnumC1675a enumC1675a) {
        super.mo6937g0(enumC1675a);
        m19622Q3(enumC1675a);
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (C3862h.m19727e().m19734f()) {
            return;
        }
        if (this.f16140h1 || this.f16139g1) {
            C1312u0.m6891d(mo15366c3(), "close");
        }
    }
}
