package bh;

import android.animation.LayoutTransition;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import bi.C1336h;
import bm.C1345a;
import com.roblox.client.C2943c;
import p104eh.C4271u0;
import p121f4.ActivityC4929v;
import p340ok.C9721q;

/* JADX INFO: renamed from: bh.z0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1327z0 extends C2943c {

    /* JADX INFO: renamed from: g1 */
    public View f5680g1;

    /* JADX INFO: renamed from: bh.z0$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityC4929v activityC4929vM23516p = C1327z0.this.m23516p();
            if (activityC4929vM23516p != null) {
                activityC4929vM23516p.m23624l1().m23312a1();
            }
        }
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: C0 */
    public void mo6963C0(Context context) {
        super.mo6963C0(context);
        C9721q.m38942b("RobloxModalWebFragment", "onAttach.");
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: D3 */
    public void mo6964D3(boolean z10) {
        super.mo6964D3(z10);
        View view = this.f5680g1;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // com.roblox.client.C2943c, bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(Bundle bundle) {
        super.mo6933F0(bundle);
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: H3 */
    public void mo6965H3(C1345a c1345a) {
        super.mo6965H3(c1345a);
        C9721q.m38942b("RobloxModalWebFragment", "updateWebView.");
    }

    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: I3 */
    public C4271u0.b mo6839I3() {
        return C4271u0.b.ROBLOX_MODAL_WEB_FRAGMENT;
    }

    @Override // com.roblox.client.C2943c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewMo6840J0 = super.mo6840J0(layoutInflater, viewGroup, bundle);
        C9721q.m38942b("RobloxModalWebFragment", "onCreate.");
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(2);
        layoutTransition.enableTransitionType(3);
        this.f5680g1 = viewMo6840J0;
        ((LinearLayout) viewMo6840J0).setLayoutTransition(layoutTransition);
        LinearLayout linearLayout = (LinearLayout) viewMo6840J0.findViewById(C1291n0.f5310w0);
        linearLayout.setVisibility(0);
        linearLayout.findViewById(C1291n0.f5308v0).setOnClickListener(new a());
        float f10 = m23471S().getDisplayMetrics().widthPixels;
        float f11 = m23471S().getDisplayMetrics().heightPixels;
        C9721q.m38942b("RobloxModalWebFragment", "widthInPixels: " + f10 + ". heightInPixels: " + f11 + ".");
        int iMo7194S1 = C1336h.m7066a().mo7194S1() + linearLayout.getHeight();
        int iMo7126I2 = C1336h.m7066a().mo7126I2();
        int iApplyDimension = (int) TypedValue.applyDimension(1, (float) iMo7194S1, m23471S().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, (float) iMo7126I2, m23471S().getDisplayMetrics());
        C9721q.m38942b("RobloxModalWebFragment", "minWidthInDip: " + iApplyDimension2 + ". minHeightInDip: " + iApplyDimension + ".");
        Point pointM6966J3 = m6966J3(f10, f11, iApplyDimension2, iApplyDimension, iMo7126I2, iMo7194S1);
        if (pointM6966J3 != null) {
            C9721q.m38942b("RobloxModalWebFragment", "width: " + pointM6966J3.x + ". height: " + pointM6966J3.y + ".");
            viewMo6840J0.setLayoutParams(new FrameLayout.LayoutParams(pointM6966J3.x, pointM6966J3.y, 17));
        }
        mo6964D3(this.f11604X0);
        return viewMo6840J0;
    }

    /* JADX INFO: renamed from: J3 */
    public final Point m6966J3(float f10, float f11, int i10, int i11, int i12, int i13) {
        if (f10 < i12 || f11 < i13) {
            return null;
        }
        int i14 = (int) (0.9f * f10);
        if (i14 > i12) {
            i12 = i14;
        }
        int i15 = (int) (0.8f * f11);
        if (i15 > i13) {
            i13 = i15;
        }
        if (i11 > f11) {
            i11 = i13;
        }
        if (i10 > f10) {
            i10 = i12;
        }
        return new Point(i10, i11);
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: N0 */
    public void mo6967N0() {
        super.mo6967N0();
        C9721q.m38942b("RobloxModalWebFragment", "onDetach.");
    }

    @Override // com.roblox.client.C2943c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: V0 */
    public void mo6968V0() {
        super.mo6968V0();
        C9721q.m38942b("RobloxModalWebFragment", "onPause.");
    }

    @Override // com.roblox.client.C2943c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: a1 */
    public void mo6969a1() {
        super.mo6969a1();
        C9721q.m38942b("RobloxModalWebFragment", "onResume.");
    }

    @Override // com.roblox.client.C2943c, bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: c1 */
    public void mo6835c1() {
        super.mo6835c1();
    }

    @Override // bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: z0 */
    public void mo6943z0(Bundle bundle) {
        super.mo6943z0(bundle);
        C9721q.m38942b("RobloxModalWebFragment", "onActivityCreated.");
    }
}
