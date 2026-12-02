package p534wj;

import android.content.Context;
import bh.C1312u0;
import dj.C3856b;
import java.util.Map;
import p294mi.C8068c;
import p340ok.C9727w;
import p422rj.C10758r;
import p422rj.C10760t;
import p422rj.C10764x;
import p564xj.InterfaceC12874f;

/* JADX INFO: renamed from: wj.a */
/* JADX INFO: loaded from: classes2.dex */
public class C12598a {
    /* JADX INFO: renamed from: a */
    public String m48214a(Context context, String str, C10764x c10764x) {
        return c10764x.m42357a(context, str);
    }

    /* JADX INFO: renamed from: b */
    public final String m48215b(Context context) {
        return C9727w.m38985a(context);
    }

    /* JADX INFO: renamed from: c */
    public final C10764x m48216c() {
        return new C10764x();
    }

    /* JADX INFO: renamed from: d */
    public void m48217d(Context context, Map<String, String> map) {
        if (context == null || map == null || C10760t.m42340g().m42343i(context)) {
            return;
        }
        C3856b.m19640f().m19649k(context);
        C8068c.m32873e(context);
        String strM48214a = m48214a(context, C10758r.m42311k().m42325n(context), m48216c());
        String strM48215b = m48215b(context);
        InterfaceC12874f interfaceC12874fM48247a = new C12610m().m48247a(map);
        if (interfaceC12874fM48247a.mo49305k() && strM48215b.equals("foreground")) {
            return;
        }
        C1312u0.m6907t("v" + interfaceC12874fM48247a.mo49309o(), strM48214a, interfaceC12874fM48247a.mo49297c(), interfaceC12874fM48247a.getId(), strM48215b, interfaceC12874fM48247a.mo49309o(), interfaceC12874fM48247a.mo49296b());
        C1312u0.m6908u("v" + interfaceC12874fM48247a.mo49309o(), interfaceC12874fM48247a, null);
        InterfaceC12600c interfaceC12600cM48248a = new C12611n().m48248a(interfaceC12874fM48247a);
        if (interfaceC12600cM48248a != null) {
            interfaceC12600cM48248a.mo48226a(context, interfaceC12874fM48247a);
        }
    }
}
