package p331ob;

import android.content.SharedPreferences;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.k6 */
/* JADX INFO: loaded from: classes.dex */
public final class C9379k6 {

    /* JADX INFO: renamed from: a */
    public final String f35571a;

    /* JADX INFO: renamed from: b */
    public final boolean f35572b;

    /* JADX INFO: renamed from: c */
    public boolean f35573c;

    /* JADX INFO: renamed from: d */
    public boolean f35574d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9464p6 f35575e;

    public C9379k6(C9464p6 c9464p6, String str, boolean z10) {
        Objects.requireNonNull(c9464p6);
        this.f35575e = c9464p6;
        C9177s.m37501f(str);
        this.f35571a = str;
        this.f35572b = z10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m37976a() {
        if (!this.f35573c) {
            this.f35573c = true;
            C9464p6 c9464p6 = this.f35575e;
            this.f35574d = c9464p6.m38131p().getBoolean(this.f35571a, this.f35572b);
        }
        return this.f35574d;
    }

    /* JADX INFO: renamed from: b */
    public final void m37977b(boolean z10) {
        SharedPreferences.Editor editorEdit = this.f35575e.m38131p().edit();
        editorEdit.putBoolean(this.f35571a, z10);
        editorEdit.apply();
        this.f35574d = z10;
    }
}
