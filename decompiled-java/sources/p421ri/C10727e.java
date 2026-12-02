package p421ri;

import al.AbstractC0201a;
import al.C0202b;
import android.os.Bundle;
import com.google.mlkit.common.MlKitException;
import com.roblox.client.shortcuts.PinShortcutHandler;
import dj.C3859e;
import org.json.JSONObject;
import p105ei.C4299k0;
import p340ok.C9721q;

/* JADX INFO: renamed from: ri.e */
/* JADX INFO: loaded from: classes2.dex */
public class C10727e extends C0202b {

    /* JADX INFO: renamed from: ri.e$a */
    public class a implements C0202b.a {
        @Override // al.C0202b.a
        /* JADX INFO: renamed from: a */
        public void mo674a(AbstractC0201a abstractC0201a) {
            JSONObject jSONObjectM665f = abstractC0201a.m665f();
            if (jSONObjectM665f != null) {
                JSONObject jSONObjectOptJSONObject = jSONObjectM665f.optJSONObject("request");
                if ("RequestGame".equals(jSONObjectOptJSONObject.optString("requestType"))) {
                    try {
                        C4299k0 c4299k0M21147a = C4299k0.m21147a(Long.valueOf(Long.parseLong(jSONObjectOptJSONObject.optString(PinShortcutHandler.EXTRA_PLACE_ID))), null, null, null, null, null, null, null, "WebView", null, null, null, null, null, null, null, null);
                        Bundle bundle = new Bundle();
                        bundle.putBundle("game_init_params", C4299k0.m21146O(c4299k0M21147a));
                        C3859e.m19659c().m19663f(MlKitException.NOT_ENOUGH_SPACE, bundle);
                        abstractC0201a.mo660a(true, null);
                        return;
                    } catch (NumberFormatException unused) {
                        C9721q.m38951k("rbx.hybrid", "Unsupported launchGame request");
                    }
                }
            }
            C9721q.m38951k("rbx.hybrid", "launchGame request failed");
            abstractC0201a.mo660a(false, null);
        }

        public a() {
        }
    }

    public C10727e() {
        super("Game");
        m673d("launchGame", new a());
    }
}
