package p331ob;

import android.content.SharedPreferences;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.o6 */
/* JADX INFO: loaded from: classes.dex */
public final class C9447o6 {

    /* JADX INFO: renamed from: a */
    public final String f35738a;

    /* JADX INFO: renamed from: b */
    public boolean f35739b;

    /* JADX INFO: renamed from: c */
    public String f35740c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9464p6 f35741d;

    public C9447o6(C9464p6 c9464p6, String str, String str2) {
        Objects.requireNonNull(c9464p6);
        this.f35741d = c9464p6;
        C9177s.m37501f(str);
        this.f35738a = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m38088a() {
        if (!this.f35739b) {
            this.f35739b = true;
            C9464p6 c9464p6 = this.f35741d;
            this.f35740c = c9464p6.m38131p().getString(this.f35738a, null);
        }
        return this.f35740c;
    }

    /* JADX INFO: renamed from: b */
    public final void m38089b(String str) {
        SharedPreferences.Editor editorEdit = this.f35741d.m38131p().edit();
        editorEdit.putString(this.f35738a, str);
        editorEdit.apply();
        this.f35740c = str;
    }
}
