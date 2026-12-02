package com.roblox.client;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import bh.C1250b1;
import bh.C1267f2;
import bh.C1273h0;
import bh.C1288m0;
import bh.C1291n0;
import bh.C1294o0;
import bh.C1299q;
import bh.C1303r0;
import bh.C1326z;
import cm.EnumC1675a;
import com.roblox.client.components.RobloxToolbar;
import com.roblox.engine.jni.NativeGLInterface;
import dj.C3856b;
import dj.C3859e;
import mw.C8426c;
import mw.InterfaceC8433j;
import org.greenrobot.eventbus.ThreadMode;
import p104eh.C4271u0;
import p107ek.C4333c;
import p121f4.AbstractC4926t0;
import p121f4.ComponentCallbacksC4919q;
import p340ok.C9721q;
import p535wk.C12612a;
import p593yh.C13265d;
import p593yh.C13267f;
import p593yh.C13268g;
import p593yh.C13269h;
import p593yh.C13272k;

/* JADX INFO: loaded from: classes2.dex */
public class RobloxWebActivity extends AbstractActivityC2931a implements C3859e.e {

    /* JADX INFO: renamed from: S */
    public int f11506S;

    /* JADX INFO: renamed from: T */
    public int f11507T;

    /* JADX INFO: renamed from: U */
    public Toolbar f11508U;

    /* JADX INFO: renamed from: V */
    public C2930b f11509V = new C2930b();

    /* JADX INFO: renamed from: com.roblox.client.RobloxWebActivity$a */
    public class ViewOnClickListenerC2929a implements View.OnClickListener {
        public ViewOnClickListenerC2929a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RobloxWebActivity.this.finish();
            RobloxWebActivity robloxWebActivity = RobloxWebActivity.this;
            robloxWebActivity.overridePendingTransition(robloxWebActivity.f11506S, robloxWebActivity.f11507T);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.RobloxWebActivity$b */
    public static class C2930b implements InterfaceC0690f {
        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onCreate(@NonNull InterfaceC0716s interfaceC0716s) {
            C9721q.m38942b("RobloxActivity", "onFragmentCreated");
            C12612a c12612a = new C12612a(false);
            NativeGLInterface.nativeBroadcastEventWithNamespace(c12612a.f46094a, c12612a.f46095b, c12612a.f46096c);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onDestroy(@NonNull InterfaceC0716s interfaceC0716s) {
            C9721q.m38942b("RobloxActivity", "onFragmentDestroyed");
            C12612a c12612a = new C12612a(true);
            NativeGLInterface.nativeBroadcastEventWithNamespace(c12612a.f46094a, c12612a.f46095b, c12612a.f46096c);
        }
    }

    @Override // dj.C3859e.e
    /* JADX INFO: renamed from: R */
    public void mo15097R(int i10, Bundle bundle) {
        if (i10 == 2) {
            C9721q.m38948h("RobloxActivity", "(RobloxWebActivity) handleNotification() Logout event...");
            Toast.makeText(this, C1303r0.f5458h, 0).show();
            if (C4333c.m21259a()) {
                C3856b.m19643p();
            }
            m15196X1(C3856b.m19641g(bundle));
            return;
        }
        if (i10 != 101) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("FEATURE_EXTRA", "LAUNCH_GAME");
        intent.putExtra("game_init_params", bundle.getBundle("game_init_params"));
        setResult(-1, intent);
        finish();
    }

    @Override // com.roblox.client.AbstractActivityC2931a, lk.C7600e.b
    /* JADX INFO: renamed from: g0 */
    public void mo6937g0(EnumC1675a enumC1675a) {
        ((RobloxToolbar) this.f11508U).mo6937g0(enumC1675a);
        super.mo6937g0(enumC1675a);
    }

    /* JADX INFO: renamed from: i2 */
    public final void m15183i2(String str, String str2) {
        Intent intent = new Intent();
        intent.putExtra("FEATURE_EXTRA", str);
        intent.putExtra("PATH_EXTRA", str2);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: renamed from: j2 */
    public final void m15184j2(String str) {
        ComponentCallbacksC4919q componentCallbacksC4919qM23340n0 = m23624l1().m23340n0(C2943c.class.getName());
        if (componentCallbacksC4919qM23340n0 instanceof C2943c) {
            ((C2943c) componentCallbacksC4919qM23340n0).m15380q3(str);
        }
    }

    /* JADX INFO: renamed from: k2 */
    public void m15185k2(long j10, long j11) {
        Intent intent = new Intent();
        intent.putExtra("FEATURE_EXTRA", "CHAT_TAG");
        if (j10 != -1) {
            intent.putExtra("CONVERSATION_ID_EXTRA", j10);
        }
        if (j11 != -1) {
            intent.putExtra("USER_ID_EXTRA", j11);
        }
        if (j11 != -1 || j10 != -1) {
            setResult(-1, intent);
        }
        finish();
    }

    /* JADX INFO: renamed from: l2 */
    public final void m15186l2() {
        ComponentCallbacksC4919q componentCallbacksC4919qM23340n0 = m23624l1().m23340n0(C2943c.class.getName());
        if (componentCallbacksC4919qM23340n0 instanceof C2943c) {
            ((C2943c) componentCallbacksC4919qM23340n0).mo7029e();
        }
    }

    /* JADX INFO: renamed from: m2 */
    public C4271u0.b mo15165m2() {
        return C4271u0.b.WEB_ACTIVITY;
    }

    @Override // p089e.ActivityC3984p, android.app.Activity
    public void onBackPressed() {
        C2943c c2943c = (C2943c) m23624l1().m23340n0(C2943c.class.getName());
        if (c2943c == null || !c2943c.mo15368e3()) {
            super.onBackPressed();
            overridePendingTransition(this.f11506S, this.f11507T);
        }
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onCloseOverlayEvent(C13265d c13265d) {
        finish();
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra;
        boolean booleanExtra;
        boolean booleanExtra2;
        String string;
        ComponentCallbacksC4919q c2943c;
        super.onCreate(bundle);
        setContentView(C1294o0.f5332f);
        Intent intent = getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("URL_EXTRA");
            string = intent.getStringExtra("TITLE_EXTRA");
            booleanExtra = intent.getBooleanExtra("SEND_DATA_MODEL_FOCUS_EVENTS_EXTRA", false);
            booleanExtra2 = intent.getBooleanExtra("USE_GENERIC_WEB_FRAG_EXTRA", false);
        } else {
            stringExtra = null;
            booleanExtra = false;
            booleanExtra2 = false;
            string = null;
        }
        if (stringExtra == null) {
            finish();
            return;
        }
        C4271u0.m20976w(mo15165m2(), stringExtra);
        this.f11508U = (Toolbar) findViewById(C1291n0.f5292n0);
        Bundle bundle2 = new Bundle();
        if (booleanExtra2) {
            c2943c = C1326z.m6945h().m6947b();
            bundle2.putString("TITLE_STRING", string);
            bundle2.putBoolean("HAS_PARENT", true);
            bundle2.putBoolean("HIDE_ACCESSORY_BUTTONS", intent.getBooleanExtra("HIDE_ACCESSORY_BUTTONS_EXTRA", false));
            bundle2.putString("SEARCH_PARAMS", intent.getStringExtra("SEARCH_PARAMS"));
            this.f11508U.setVisibility(8);
            this.f11506S = 0;
            this.f11507T = 0;
        } else {
            c2943c = new C2943c();
            Toolbar toolbar = this.f11508U;
            if (string == null) {
                string = getString(C1303r0.f5506x);
            }
            toolbar.setTitle(string);
            Toolbar toolbar2 = this.f11508U;
            if (toolbar2 instanceof RobloxToolbar) {
                ((RobloxToolbar) toolbar2).setIconDelegate(new RobloxToolbar.C2949c());
            } else {
                toolbar2.setNavigationIcon(C1288m0.f5218h);
            }
            this.f11508U.setNavigationOnClickListener(new ViewOnClickListenerC2929a());
            if (NativeGLInterface.nativeUserGameSettingsGetReducedMotion()) {
                this.f11506S = 0;
                this.f11507T = 0;
            } else {
                this.f11506S = R.anim.fade_in;
                this.f11507T = C1273h0.f5170a;
            }
        }
        if (booleanExtra) {
            c2943c.mo3649a().mo3678a(this.f11509V);
        }
        AbstractC4926t0 abstractC4926t0M23348r = m23624l1().m23348r();
        bundle2.putString("DEFAULT_URL", stringExtra);
        bundle2.putBoolean("USING_LOGIN_WEB_URL", intent.getBooleanExtra("USING_LOGIN_WEB_URL", false));
        c2943c.m23463O1(bundle2);
        abstractC4926t0M23348r.m23599b(C1291n0.f5304t0, c2943c, C2943c.class.getName());
        abstractC4926t0M23348r.mo23079g();
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onNavigateToConversationEvent(C13267f c13267f) {
        C9721q.m38942b("RobloxActivity", "RWF.onNavigateToConversationEvent() " + c13267f.f48551a + " " + c13267f.f48552b);
        m15185k2(c13267f.f48551a, c13267f.f48552b);
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onNavigateToFeatureEvent(C13268g c13268g) {
        if ("ABUSE_REPORT_TAG".equals(c13268g.f48553a)) {
            C1299q.m6867d(this, c13268g.f48554b, false);
        } else if ("FRIEND_FINDER_TAG".equals(c13268g.f48553a) || "UNIVERSAL_FRIENDS_TAG".equals(c13268g.f48553a)) {
            C1299q.m6870g(this, C1250b1.m6753R(), getString(C1303r0.f5376C), "{\"searchType\":\"Players\"}");
        } else {
            m15183i2(c13268g.f48553a, c13268g.f48554b);
        }
    }

    @InterfaceC8433j
    public void onNavigateToLuaEvent(C2943c.h hVar) {
        finish();
    }

    @InterfaceC8433j
    public void onPushNotificationRegistrationFailedEvent(C13269h c13269h) {
        if (c13269h.m50704a().equals("PushNotificationRegistrationFailed")) {
            Toast.makeText(this, getString(C1303r0.f5454f1), 0).show();
            m15186l2();
        }
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStart() {
        super.onStart();
        C3859e.m19659c().m19660b(this);
        C8426c.m34652d().m34663n(this);
    }

    @Override // com.roblox.client.AbstractActivityC2931a, com.roblox.client.AbstractActivityC2942b, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStop() {
        C3859e.m19659c().m19664g(this);
        C8426c.m34652d().m34665p(this);
        super.onStop();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onWebSearchEvent(C13272k c13272k) {
        String strM6738J0;
        C9721q.m38948h("RobloxActivity", "RWA.onWebSearchEvent() " + c13272k.f48562b);
        int i10 = c13272k.f48561a;
        if (i10 == 1) {
            strM6738J0 = C1250b1.m6738J0(c13272k.f48562b);
        } else if (i10 == 2) {
            strM6738J0 = C1250b1.m6734H0(c13272k.f48562b);
        } else if (i10 == 3) {
            strM6738J0 = C1250b1.m6732G0(c13272k.f48562b);
        } else if (i10 != 4) {
            strM6738J0 = i10 != 5 ? null : C1250b1.m6736I0(c13272k.f48562b);
        } else {
            strM6738J0 = C1250b1.m6738J0(c13272k.f48562b);
        }
        if (strM6738J0 != null) {
            C1267f2.m6848h(this);
            m15184j2(strM6738J0);
        }
    }
}
