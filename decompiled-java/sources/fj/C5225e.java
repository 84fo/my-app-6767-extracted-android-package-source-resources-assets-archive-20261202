package fj;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import androidx.p637lifecycle.InterfaceC0714r;
import bh.C1250b1;
import bh.C1285l0;
import bh.C1288m0;
import bh.C1291n0;
import bh.C1297p0;
import bh.C1306s0;
import bh.C1312u0;
import bh.C1324y0;
import bi.C1336h;
import cm.EnumC1675a;
import com.github.luben.zstd.BuildConfig;
import dj.C3861g;
import lk.C7601f;
import lk.InterfaceC7598c;
import p078di.C3848g;
import p078di.C3851j;
import p121f4.AbstractC4908k0;
import p121f4.ActivityC4929v;
import p340ok.C9721q;
import p340ok.C9724t;

/* JADX INFO: renamed from: fj.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5225e extends AbstractC5221a {

    /* JADX INFO: renamed from: b */
    public String f20735b;

    /* JADX INFO: renamed from: c */
    public InterfaceC7598c f20736c;

    /* JADX INFO: renamed from: fj.e$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5225e.this.m24259f();
        }
    }

    /* JADX INFO: renamed from: fj.e$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20738a;

        static {
            int[] iArr = new int[EnumC1675a.values().length];
            f20738a = iArr;
            try {
                iArr[EnumC1675a.DARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20738a[EnumC1675a.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20738a[EnumC1675a.CLASSIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C5225e(C1324y0 c1324y0, String str) {
        super(c1324y0.m23516p());
        this.f20735b = str;
        this.f20736c = new C7601f();
    }

    /* JADX INFO: renamed from: c */
    public final int m24256c(EnumC1675a enumC1675a) {
        return b.f20738a[enumC1675a.ordinal()] != 1 ? C1306s0.f5521c : C1306s0.f5520b;
    }

    /* JADX INFO: renamed from: d */
    public final int m24257d(EnumC1675a enumC1675a) {
        return C1288m0.f5235y;
    }

    /* JADX INFO: renamed from: e */
    public MenuItem m24258e(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(C1297p0.f5359b, menu);
        MenuItem menuItemFindItem = menu.findItem(C1291n0.f5267b);
        View actionView = menuItemFindItem.getActionView();
        actionView.setOnClickListener(new a());
        ((ImageView) actionView.findViewById(C1291n0.f5246H)).setImageResource(m24257d(this.f20736c.getTheme()));
        return menuItemFindItem;
    }

    /* JADX INFO: renamed from: f */
    public void m24259f() {
        m24260g(null);
    }

    /* JADX INFO: renamed from: g */
    public void m24260g(InterfaceC0714r interfaceC0714r) {
        String strM6730F0;
        int iM24241b;
        if (m24240a()) {
            ActivityC4929v activityC4929v = this.f20721a;
            if (activityC4929v == null || activityC4929v.isFinishing() || this.f20721a.m23624l1().m23300U0()) {
                C3861g.m19667b().m19717q("robux_menuoption_attempt_after_state_save");
                return;
            }
            if (C9724t.m38980k() && C1336h.m7066a().mo7308i()) {
                iM24241b = this.f20721a.getResources().getDimensionPixelSize(C1285l0.f5205f);
                strM6730F0 = BuildConfig.FLAVOR;
            } else if (C1336h.m7066a().mo7124I0()) {
                strM6730F0 = C5228h.m24284a();
                iM24241b = m24241b();
            } else {
                strM6730F0 = C1250b1.m6730F0();
                iM24241b = m24241b();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("showRobux", true);
            if (C1336h.m7066a().mo7124I0()) {
                bundle.putBoolean("hideNativeHeader", true);
            }
            if (this.f20721a.findViewById(C1291n0.f5283j) == null) {
                C3861g.m19667b().m19717q("robux_menuoption_no_container_for_purchase");
            }
            AbstractC4908k0 abstractC4908k0M23624l1 = this.f20721a.m23624l1();
            if (this.f20721a.findViewById(C1291n0.f5283j) != null) {
                C3851j c3851j = new C3851j();
                c3851j.m23463O1(bundle);
                c3851j.m7023T2(strM6730F0);
                if (interfaceC0714r != null) {
                    c3851j.mo3649a().mo3678a(interfaceC0714r);
                }
                if (abstractC4908k0M23624l1.m23300U0()) {
                    C3861g.m19667b().m19717q("robux_menuoption_committed_after_state_save");
                    C9721q.m38945e("RobuxMenuOption", "State has already been saved. Attempting to show premium fragment, allowing state loss.");
                }
                abstractC4908k0M23624l1.m23348r().m23603f("robuxPurchase").m23599b(C1291n0.f5283j, c3851j, "dialog").mo23080h();
            } else {
                bundle.putInt("dialogHeight", iM24241b);
                C3848g c3848g = new C3848g();
                c3848g.m23463O1(bundle);
                c3848g.m15380q3(strM6730F0);
                c3848g.m23424r2(1, m24256c(this.f20736c.getTheme()));
                if (interfaceC0714r != null) {
                    c3848g.mo3649a().mo3678a(interfaceC0714r);
                }
                if (abstractC4908k0M23624l1.m23300U0()) {
                    C3861g.m19667b().m19717q("robux_menuoption_not_shown_after_state_save");
                    C9721q.m38945e("RobuxMenuOption", "State has already been saved. Do not show premium dialog fragment.");
                } else {
                    c3848g.mo23426t2(abstractC4908k0M23624l1, "dialog");
                }
            }
            C1312u0.m6892e("nativeMain", "robux", this.f20735b);
        }
    }
}
