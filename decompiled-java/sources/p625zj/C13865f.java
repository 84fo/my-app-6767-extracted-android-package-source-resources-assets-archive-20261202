package p625zj;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.roblox.engine.jni.NativeGLInterface;
import p089e.AbstractC3979m0;
import p121f4.AbstractC4908k0;
import p121f4.ActivityC4929v;
import p121f4.InterfaceC4918p0;
import p340ok.C9721q;
import p598ym.C13298g;

/* JADX INFO: renamed from: zj.f */
/* JADX INFO: loaded from: classes2.dex */
public class C13865f {

    /* JADX INFO: renamed from: zj.f$a */
    public class a extends AbstractC3979m0 {

        /* JADX INFO: renamed from: X */
        public final /* synthetic */ ActivityC4929v f50358X;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, ActivityC4929v activityC4929v) {
            super(z10);
            this.f50358X = activityC4929v;
        }

        @Override // p089e.AbstractC3979m0
        public void handleOnBackPressed() {
            C9721q.m38942b("QrCodeScanner", "handleOnBackPressed (Dispatcher): Return 'Cancel' using an empty Url.");
            this.f50358X.m23624l1().m23312a1();
            C13865f.m52473e(BuildConfig.FLAVOR);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m52469a(AbstractC4908k0 abstractC4908k0, String str, Bundle bundle) {
        boolean z10 = bundle.getBoolean("BundleKey_success");
        String string = bundle.getString("BundleKey_urlString");
        C9721q.m38942b("QrCodeScanner", "... (callback): success = " + z10 + ", urlString = " + string);
        abstractC4908k0.m23312a1();
        if (C1336h.m7066a().mo7303h1()) {
            C13298g.m50776G().m50797j(string, "android_qr_scanner", false);
        } else {
            C13298g.m50776G().m50795h(string, "android_qr_scanner", false);
        }
        m52473e(string);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m52470b(String str, boolean z10) {
        if (z10) {
            C13298g.m50776G().m50800m(str);
        } else {
            NativeGLInterface.nativeBroadcastEventWithNamespace("QrCodeScanResult", str, "InvalidQr");
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m52472d(@NonNull ActivityC4929v activityC4929v) {
        AbstractC4908k0 abstractC4908k0M23624l1 = activityC4929v.m23624l1();
        if (!(abstractC4908k0M23624l1.m23340n0("CustomCaptureFragment") instanceof C13862c)) {
            return false;
        }
        C9721q.m38942b("QrCodeScanner", "handleOnBackPressed: Return 'Cancel' using an empty Url.");
        abstractC4908k0M23624l1.m23312a1();
        m52473e(BuildConfig.FLAVOR);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static void m52473e(final String str) {
        C9721q.m38942b("QrCodeScanner", "handleUrlString: " + str);
        if (TextUtils.isEmpty(str)) {
            NativeGLInterface.nativeBroadcastEventWithNamespace("QrCodeScanResult", str, "Cancelled");
        } else {
            C13298g.m50776G().m50806s(str, new C13298g.k() { // from class: zj.e
                @Override // p598ym.C13298g.k
                /* JADX INFO: renamed from: a */
                public final void mo6828a(boolean z10) {
                    C13865f.m52470b(str, z10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m52474f(@NonNull ActivityC4929v activityC4929v, int i10) {
        C9721q.m38948h("QrCodeScanner", "showFragmentInActivity: containerViewId = " + i10);
        MlKitContext.initializeIfNeeded(activityC4929v.getApplicationContext());
        C13862c c13862cM52462d2 = C13862c.m52462d2("content/fonts/BuilderSans-Medium.otf");
        if (C1336h.m7066a().mo7174P1()) {
            activityC4929v.mo20180P().m20216d(c13862cM52462d2, new a(true, activityC4929v));
        }
        final AbstractC4908k0 abstractC4908k0M23624l1 = activityC4929v.m23624l1();
        abstractC4908k0M23624l1.m23348r().m23599b(i10, c13862cM52462d2, "CustomCaptureFragment").m23603f(null).mo23079g();
        abstractC4908k0M23624l1.m23356t1("QrCode_requestKey", activityC4929v, new InterfaceC4918p0() { // from class: zj.d
            @Override // p121f4.InterfaceC4918p0
            /* JADX INFO: renamed from: a */
            public final void mo23384a(String str, Bundle bundle) {
                C13865f.m52469a(abstractC4908k0M23624l1, str, bundle);
            }
        });
    }
}
