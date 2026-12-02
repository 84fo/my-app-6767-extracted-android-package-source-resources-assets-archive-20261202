package vi;

import android.content.Context;
import com.roblox.client.RobloxApplication;
import p340ok.C9721q;
import p565xk.C12875a;
import p594yi.C13274b;

/* JADX INFO: renamed from: vi.a */
/* JADX INFO: loaded from: classes2.dex */
public class C12108a extends C12875a {
    /* JADX INFO: renamed from: d */
    public static Context m46689d() {
        return RobloxApplication.m15178f();
    }

    @Override // p565xk.C12875a
    /* JADX INFO: renamed from: a */
    public String mo46690a() {
        String strM50713i = C13274b.m50707f().m50713i(m46689d());
        if (strM50713i == null) {
            return mo46692c();
        }
        C9721q.m38949i("rbx.locale", "ugcLocaleCode : " + strM50713i);
        return strM50713i;
    }

    @Override // p565xk.C12875a
    /* JADX INFO: renamed from: b */
    public String mo46691b() {
        return m46689d().getResources().getConfiguration().getLocales().get(0).toString();
    }

    @Override // p565xk.C12875a
    /* JADX INFO: renamed from: c */
    public String mo46692c() {
        return C13274b.m50707f().m50714j().m50745d();
    }
}
