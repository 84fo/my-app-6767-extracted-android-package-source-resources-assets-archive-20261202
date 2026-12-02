package bh;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.roblox.client.C2943c;
import mw.C8426c;
import mw.InterfaceC8433j;
import org.greenrobot.eventbus.ThreadMode;
import p104eh.C4271u0;
import p593yh.C13267f;
import p593yh.C13268g;

/* JADX INFO: renamed from: bh.f0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1265f0 extends C2943c {
    @Override // com.roblox.client.C2943c
    /* JADX INFO: renamed from: I3 */
    public C4271u0.b mo6839I3() {
        return C4271u0.b.NOTIFICATION_STREAM_WEB_FRAGMENT;
    }

    @Override // com.roblox.client.C2943c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(C1294o0.f5344r, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewGroup2.findViewById(C1291n0.f5243E);
        frameLayout.addView(super.mo6840J0(layoutInflater, frameLayout, bundle));
        return viewGroup2;
    }

    @Override // com.roblox.client.C2943c, bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: c1 */
    public void mo6835c1() {
        super.mo6835c1();
        C8426c.m34652d().m34663n(this);
        Dialog dialogM23413h2 = m23413h2();
        if (dialogM23413h2 != null) {
            Window window = dialogM23413h2.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            attributes.flags |= 2;
            window.setAttributes(attributes);
        }
    }

    @Override // com.roblox.client.C2943c, bh.C1324y0, p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: d1 */
    public void mo6836d1() {
        C8426c.m34652d().m34665p(this);
        super.mo6836d1();
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onNavigateToConversationEvent(C13267f c13267f) {
        if (m23414i2()) {
            m23413h2().dismiss();
        }
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    public void onNavigateToFeatureEvent(C13268g c13268g) {
        if (m23414i2()) {
            m23413h2().dismiss();
        }
    }
}
