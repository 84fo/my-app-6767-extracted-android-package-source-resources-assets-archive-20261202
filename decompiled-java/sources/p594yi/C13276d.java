package p594yi;

import android.content.Context;
import android.content.SharedPreferences;
import p340ok.C9730z;

/* JADX INFO: renamed from: yi.d */
/* JADX INFO: loaded from: classes2.dex */
public class C13276d implements InterfaceC13275c {

    /* JADX INFO: renamed from: a */
    public final Context f48579a;

    public C13276d(Context context) {
        this.f48579a = context.getApplicationContext();
    }

    @Override // p594yi.InterfaceC13275c
    /* JADX INFO: renamed from: a */
    public void mo50731a(String str) {
        m50739i("PREF_NAME_UGC_LOCALE", str);
    }

    @Override // p594yi.InterfaceC13275c
    /* JADX INFO: renamed from: b */
    public C13278f mo50732b() {
        return C13278f.m50743b(m50737g().getString("DEFAULT_LOCALE_VALUE", null));
    }

    @Override // p594yi.InterfaceC13275c
    /* JADX INFO: renamed from: c */
    public void mo50733c(C13278f c13278f) {
        if (c13278f == null) {
            return;
        }
        m50738h(c13278f.m50745d());
    }

    @Override // p594yi.InterfaceC13275c
    /* JADX INFO: renamed from: d */
    public C13278f mo50734d() {
        return C13278f.m50743b(m50737g().getString("PREF_NAME_UGC_LOCALE", null));
    }

    @Override // p594yi.InterfaceC13275c
    /* JADX INFO: renamed from: e */
    public C13278f mo50735e() {
        return C13278f.m50743b(m50737g().getString("PREF_NAME_SELECTED_LOCALE", null));
    }

    @Override // p594yi.InterfaceC13275c
    /* JADX INFO: renamed from: f */
    public void mo50736f(C13278f c13278f) {
        if (c13278f == null) {
            return;
        }
        m50740j(c13278f.m50745d());
    }

    /* JADX INFO: renamed from: g */
    public final SharedPreferences m50737g() {
        return C9730z.m38990a(this.f48579a, "LocaleSettingsPreferences");
    }

    /* JADX INFO: renamed from: h */
    public void m50738h(String str) {
        m50739i("DEFAULT_LOCALE_VALUE", str);
    }

    /* JADX INFO: renamed from: i */
    public final void m50739i(String str, String str2) {
        if (str2 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = m50737g().edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: j */
    public void m50740j(String str) {
        m50739i("PREF_NAME_SELECTED_LOCALE", str);
    }
}
