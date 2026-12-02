package p421ri;

import al.AbstractC0201a;
import al.C0202b;
import android.text.TextUtils;
import mw.C8426c;
import p340ok.C9721q;
import p593yh.C13262a;
import p594yi.C13278f;

/* JADX INFO: renamed from: ri.g */
/* JADX INFO: loaded from: classes2.dex */
public class C10729g extends C0202b {

    /* JADX INFO: renamed from: ri.g$a */
    public class a implements C0202b.a {
        public a() {
        }

        @Override // al.C0202b.a
        /* JADX INFO: renamed from: a */
        public void mo674a(AbstractC0201a abstractC0201a) {
            m42211b(abstractC0201a, C8426c.m34652d());
        }

        /* JADX INFO: renamed from: b */
        public void m42211b(AbstractC0201a abstractC0201a, C8426c c8426c) {
            C9721q.m38949i("rbx.locale", "RBHybridModuleLocalization LanguageChangeTrigger.execute() " + abstractC0201a.m665f());
            String strOptString = abstractC0201a.m665f().optString("newRobloxLanguageValue");
            if (TextUtils.isEmpty(strOptString)) {
                abstractC0201a.mo660a(false, null);
                return;
            }
            C9721q.m38949i("rbx.locale", "newRobloxLocaleValue " + strOptString);
            C13278f c13278fM50743b = C13278f.m50743b(strOptString);
            if (c13278fM50743b != null) {
                c8426c.m34659j(new C13262a(c13278fM50743b));
            }
            abstractC0201a.mo660a(true, null);
        }
    }

    public C10729g() {
        super("Localization");
        m673d("languageChangeTrigger", new a());
    }
}
