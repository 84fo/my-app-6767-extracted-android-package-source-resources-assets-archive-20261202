package p422rj;

import android.content.Context;
import bh.C1250b1;
import bh.C1312u0;
import bh.C1326z;
import bi.C1336h;
import bn.AbstractC1357k;
import com.roblox.client.fcm.C2960a;
import p077dh.C3841a;
import p340ok.C9724t;

/* JADX INFO: renamed from: rj.t */
/* JADX INFO: loaded from: classes2.dex */
public class C10760t implements AbstractC1357k.b, AbstractC1357k.a {

    /* JADX INFO: renamed from: rj.t$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C10760t f39816a = new C10760t();
    }

    /* JADX INFO: renamed from: g */
    public static C10760t m42340g() {
        return a.f39816a;
    }

    @Override // bn.AbstractC1357k.b
    /* JADX INFO: renamed from: a */
    public void mo7526a(Context context, boolean z10, boolean z11) {
        boolean z12;
        if (context == null) {
            return;
        }
        C10764x c10764x = new C10764x();
        if (c10764x.m42361e(context, "AndroidNotifShowRationalePrefKey")) {
            z12 = z10 != c10764x.m42358b(context, "AndroidNotifShowRationalePrefKey");
        } else {
            z12 = z10;
        }
        if (z10) {
            c10764x.m42362f(context, "AndroidNotifShowRationalePrefKey", true);
        }
        if (!z11 && !z12) {
            C1312u0.m6899l("sysPromptDismiss", false);
        } else {
            C1312u0.m6899l("sysPrompt", z11);
            c10764x.m42362f(context, "AndroidNotifUserInteractedPrefKey", true);
        }
    }

    @Override // bn.AbstractC1357k.b
    /* JADX INFO: renamed from: b */
    public boolean mo7527b(Context context) {
        if (context == null) {
            return false;
        }
        if (C1336h.m7066a().mo7176P3() || !m42343i(context)) {
            return m42341f(context, new C10764x());
        }
        return false;
    }

    @Override // bn.AbstractC1357k.b
    /* JADX INFO: renamed from: c */
    public boolean mo7528c(Context context, boolean z10) {
        if (context == null || (!C1336h.m7066a().mo7176P3() && m42343i(context))) {
            return false;
        }
        C10764x c10764x = new C10764x();
        if (!z10) {
            return m42341f(context, c10764x);
        }
        c10764x.m42362f(context, "AndroidNotifShowRationalePrefKey", true);
        return false;
    }

    @Override // bn.AbstractC1357k.b
    /* JADX INFO: renamed from: d */
    public boolean mo7529d(Context context) {
        if (context != null) {
            return C1336h.m7066a().mo7176P3() || !m42343i(context);
        }
        return false;
    }

    @Override // bn.AbstractC1357k.a
    /* JADX INFO: renamed from: e */
    public boolean mo7525e(Context context) {
        if (context == null) {
            return false;
        }
        C10764x c10764x = new C10764x();
        return c10764x.m42361e(context, "AndroidNotifUserInteractedPrefKey") && c10764x.m42358b(context, "AndroidNotifUserInteractedPrefKey");
    }

    /* JADX INFO: renamed from: f */
    public final boolean m42341f(Context context, C10764x c10764x) {
        return ((c10764x.m42361e(context, "AndroidNotifShowRationalePrefKey") && c10764x.m42358b(context, "AndroidNotifShowRationalePrefKey")) || (c10764x.m42361e(context, "AndroidNotifUserInteractedPrefKey") && c10764x.m42358b(context, "AndroidNotifUserInteractedPrefKey"))) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC10759s m42342h(Context context) {
        if (m42343i(context)) {
            return null;
        }
        InterfaceC10759s interfaceC10759sM6957m = C1326z.m6945h().m6957m();
        if (interfaceC10759sM6957m == null) {
            return C9724t.m38976g() ? new C3841a() : new C2960a();
        }
        return interfaceC10759sM6957m;
    }

    /* JADX INFO: renamed from: i */
    public boolean m42343i(Context context) {
        return C1250b1.m6810r(context);
    }
}
