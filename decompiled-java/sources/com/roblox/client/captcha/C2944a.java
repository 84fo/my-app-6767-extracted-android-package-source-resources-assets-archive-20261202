package com.roblox.client.captcha;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import bh.C1312u0;
import bh.C1327z0;
import mw.C8426c;
import mw.InterfaceC8433j;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import p273lh.InterfaceC7569a;
import p340ok.C9721q;
import p593yh.C13268g;

/* JADX INFO: renamed from: com.roblox.client.captcha.a */
/* JADX INFO: loaded from: classes2.dex */
public class C2944a extends C1327z0 {

    /* JADX INFO: renamed from: h1 */
    public a f11625h1;

    /* JADX INFO: renamed from: i1 */
    public boolean f11626i1;

    /* JADX INFO: renamed from: j1 */
    public boolean f11627j1;

    /* JADX INFO: renamed from: k1 */
    public InterfaceC7569a f11628k1;

    /* JADX INFO: renamed from: com.roblox.client.captcha.a$a */
    public interface a {
        /* JADX INFO: renamed from: X */
        void mo15402X();

        /* JADX INFO: renamed from: b0 */
        void mo15403b0(String str, String str2);

        void dismiss();
    }

    /* JADX INFO: renamed from: K3 */
    public static C2944a m15405K3(InterfaceC7569a interfaceC7569a) {
        C2944a c2944a = new C2944a();
        Bundle bundle = new Bundle();
        bundle.putParcelable("captchaConfig", interfaceC7569a);
        c2944a.m23463O1(bundle);
        return c2944a;
    }

    @Override // bh.C1327z0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: C0 */
    public void mo6963C0(Context context) {
        super.mo6963C0(context);
        C9721q.m38942b("FragmentFunCaptcha", "onAttach.");
        if (m23516p() instanceof a) {
            this.f11625h1 = (a) m23516p();
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnFragmentInteractionListener");
    }

    @Override // bh.C1327z0, com.roblox.client.C2943c, bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(Bundle bundle) {
        super.mo6933F0(bundle);
        C9721q.m38942b("FragmentFunCaptcha", "onCreate.");
        if (m23527t() != null) {
            this.f11628k1 = (InterfaceC7569a) m23527t().getParcelable("captchaConfig");
        }
    }

    @Override // bh.C1327z0, com.roblox.client.C2943c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.mo6840J0(layoutInflater, viewGroup, bundle);
    }

    /* JADX INFO: renamed from: L3 */
    public final void m15406L3() {
        if (m23502j0() == null) {
            return;
        }
        this.f11625h1.mo15402X();
        mo6964D3(true);
    }

    @Override // bh.C1327z0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: N0 */
    public void mo6967N0() {
        super.mo6967N0();
        C9721q.m38942b("FragmentFunCaptcha", "onDetach.");
        if (!this.f11627j1) {
            this.f11625h1.dismiss();
            C1312u0.m6891d("captcha", "close");
        }
        this.f11625h1 = null;
    }

    @Override // bh.C1327z0, com.roblox.client.C2943c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: V0 */
    public void mo6968V0() {
        super.mo6968V0();
        C9721q.m38942b("FragmentFunCaptcha", "onPause.");
        C8426c.m34652d().m34665p(this);
        mo6964D3(false);
    }

    @Override // bh.C1327z0, com.roblox.client.C2943c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: a1 */
    public void mo6969a1() {
        super.mo6969a1();
        C9721q.m38942b("FragmentFunCaptcha", "onResume.");
        C8426c.m34652d().m34663n(this);
        if (this.f11626i1) {
            m15406L3();
        }
    }

    @Override // bh.C1327z0, com.roblox.client.C2943c, bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: c1 */
    public void mo6835c1() {
        super.mo6835c1();
        C1312u0.m6909v("captcha");
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onNavigateToFeatureEvent(C13268g c13268g) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        C9721q.m38942b("FragmentFunCaptcha", "NavigateToFeature: " + c13268g.f48553a);
        if ("CAPTCHA_SUCCESS_TAG".equals(c13268g.f48553a)) {
            this.f11627j1 = true;
            JSONObject jSONObjectM50698e = c13268g.m50698e();
            String str = null;
            if (jSONObjectM50698e == null || (jSONObjectOptJSONObject = jSONObjectM50698e.optJSONObject("captchaData")) == null) {
                strOptString = null;
            } else {
                String strOptString2 = jSONObjectOptJSONObject.optString("captchaToken", null);
                strOptString = jSONObjectOptJSONObject.optString("captchaProvider", null);
                str = strOptString2;
            }
            this.f11625h1.mo15403b0(str, strOptString);
            return;
        }
        if ("CAPTCHA_SHOWN_TAG".equals(c13268g.f48553a)) {
            C9721q.m38948h("FragmentFunCaptcha", "isCaptchaShown: " + this.f11626i1);
            if (this.f11626i1) {
                return;
            }
            this.f11626i1 = true;
            m15406L3();
        }
    }

    @Override // bh.C1327z0, bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: z0 */
    public void mo6943z0(Bundle bundle) {
        super.mo6943z0(bundle);
        C9721q.m38942b("FragmentFunCaptcha", "onActivityCreated.");
        this.f11591K0 = this.f11628k1.getUrl();
        C9721q.m38942b("FragmentFunCaptcha", "Load captcha url: " + this.f11591K0);
        m15380q3(this.f11591K0);
    }
}
