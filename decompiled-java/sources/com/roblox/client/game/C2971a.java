package com.roblox.client.game;

import android.text.TextUtils;
import bh.C1250b1;
import bh.C1303r0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.startup.C3054a;
import com.roblox.engine.jni.autovalue.NativePurchaseContext;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import org.json.JSONException;
import org.json.JSONObject;
import p105ei.AbstractC4298k;
import p105ei.InterfaceC4325x0;
import p200ik.C6594s2;
import p340ok.C9721q;

/* JADX INFO: renamed from: com.roblox.client.game.a */
/* JADX INFO: loaded from: classes2.dex */
public class C2971a extends AbstractC4298k {

    /* JADX INFO: renamed from: a */
    public final String f11738a = "rbx.game.callback";

    /* JADX INFO: renamed from: b */
    public final a f11739b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4325x0 f11740c;

    /* JADX INFO: renamed from: com.roblox.client.game.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo15529a(long j10, String str, NativePurchaseContext nativePurchaseContext);

        /* JADX INFO: renamed from: c */
        void mo15533c(int i10);

        /* JADX INFO: renamed from: d */
        void mo15535d(long j10, String str, String str2);

        /* JADX INFO: renamed from: f */
        void mo15539f(boolean z10);

        /* JADX INFO: renamed from: g */
        void mo15541g(String str, String str2, String str3);

        /* JADX INFO: renamed from: h */
        void mo15543h(long j10, String str, String str2);

        /* JADX INFO: renamed from: i */
        void mo15545i(long j10, String str, String str2);

        /* JADX INFO: renamed from: j */
        void mo15547j(long j10, String str, String str2, String str3);

        /* JADX INFO: renamed from: k */
        default void mo15549k() {
        }

        /* JADX INFO: renamed from: l */
        void mo15551l(long j10);

        /* JADX INFO: renamed from: m */
        void mo15553m(long j10, String str);

        /* JADX INFO: renamed from: n */
        void mo15554n(int i10);
    }

    public C2971a(a aVar, InterfaceC4325x0 interfaceC4325x0) {
        this.f11739b = aVar;
        this.f11740c = interfaceC4325x0;
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: a */
    public void mo15562a(int i10) {
        C9721q.m38948h("rbx.game.callback", "exitGameWithError: errorID = " + i10);
        this.f11739b.mo15554n(m15574w(i10));
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: b */
    public void mo15563b(long j10) {
        C9721q.m38948h("rbx.game.callback", "gameLoadedCallback() " + j10);
        this.f11739b.mo15551l(j10);
        C3054a.m16095n();
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: e */
    public void mo15564e(String str) {
        this.f11739b.mo15539f(true);
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: f */
    public void mo15565f(String str, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onDataModelNotification() type:");
        sb2.append(str);
        if (TextUtils.isEmpty(str2)) {
            str3 = BuildConfig.FLAVOR;
        } else {
            str3 = " data:" + str2;
        }
        sb2.append(str3);
        C9721q.m38948h("rbx.game.callback", sb2.toString());
        if (!"OPEN_CUSTOM_WEBVIEW".equals(str)) {
            if (C1336h.m7066a().mo7085C3() && "NATIVE_EXIT".equals(str) && C6594s2.m27952b()) {
                this.f11739b.mo15549k();
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String strOptString = jSONObject.optString("url");
            if (strOptString.isEmpty()) {
                C9721q.m38951k("rbx.game.callback", "URL must not be empty onNavigateToFeatureEvent OPEN_CUSTOM_WEBVIEW");
                return;
            }
            String strOptString2 = jSONObject.optString(Title.type);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("searchParams");
            this.f11739b.mo15541g(strOptString, strOptString2, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : null);
        } catch (JSONException unused) {
            C9721q.m38951k("rbx.game.callback", "Exception parsing data onNavigateToFeatureEvent OPEN_CUSTOM_WEBVIEW");
        }
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: j */
    public void mo15566j(long j10, String str) {
        this.f11739b.mo15553m(j10, str);
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: k */
    public void mo15567k(long j10, String str, String str2) {
        this.f11739b.mo15543h(j10, str, str2);
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: l */
    public void mo15568l(long j10, String str, NativePurchaseContext nativePurchaseContext) {
        this.f11739b.mo15529a(j10, str, nativePurchaseContext);
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: m */
    public void mo15569m(long j10, String str, String str2) {
        this.f11739b.mo15535d(j10, str, str2);
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: n */
    public void mo15570n(long j10, String str, String str2) {
        this.f11739b.mo15545i(j10, str, str2);
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: o */
    public void mo15571o(long j10, String str, String str2, String str3) {
        this.f11739b.mo15547j(j10, str, str2, str3);
    }

    @Override // com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: q */
    public void mo15572q(int i10) {
        if (C1250b1.m6809q0()) {
            C9721q.m38942b("rbx.game.orientation", "screenOrientationChanged: ignoring screen orientation change request on Quest");
            return;
        }
        if (i10 == 0) {
            C9721q.m38942b("rbx.game.orientation", "screenOrientationChanged: newOrientation = SCREEN_ORIENTATION_REVERSE_LANDSCAPE");
            this.f11739b.mo15533c(8);
            return;
        }
        if (i10 == 1) {
            C9721q.m38942b("rbx.game.orientation", "screenOrientationChanged: newOrientation = SCREEN_ORIENTATION_LANDSCAPE");
            this.f11739b.mo15533c(0);
            return;
        }
        if (i10 == 2) {
            C9721q.m38942b("rbx.game.orientation", "screenOrientationChanged: newOrientation = SCREEN_ORIENTATION_SENSOR_LANDSCAPE");
            this.f11739b.mo15533c(6);
            return;
        }
        if (i10 == 3) {
            C9721q.m38942b("rbx.game.orientation", "screenOrientationChanged: newOrientation = SCREEN_ORIENTATION_SENSOR_PORTRAIT");
            this.f11739b.mo15533c(7);
        } else if (i10 == 4) {
            C9721q.m38942b("rbx.game.orientation", "screenOrientationChanged: newOrientation = SCREEN_ORIENTATION_USER");
            this.f11739b.mo15533c(2);
        } else {
            C9721q.m38942b("rbx.game.orientation", "screenOrientationChanged: newOrientation =" + i10);
        }
    }

    @Override // p105ei.AbstractC4298k
    /* JADX INFO: renamed from: s */
    public InterfaceC4325x0 mo15573s() {
        return this.f11740c;
    }

    /* JADX INFO: renamed from: w */
    public final int m15574w(int i10) {
        if (i10 == 3) {
            return C1303r0.f5374B0;
        }
        if (i10 == 4) {
            return C1303r0.f5377C0;
        }
        if (i10 == 5) {
            return C1303r0.f5380D0;
        }
        if (i10 == 6) {
            return C1303r0.f5383E0;
        }
        switch (i10) {
            case 10:
                return C1303r0.f5395I0;
            case 11:
                return C1303r0.f5389G0;
            case 12:
                return C1303r0.f5386F0;
            default:
                C9721q.m38951k("rbx.game.callback", "(Game failed to start) Unexpected errorId=[" + i10 + "].");
                return C1303r0.f5392H0;
        }
    }
}
