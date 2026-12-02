package p331ob;

import android.content.SharedPreferences;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.m6 */
/* JADX INFO: loaded from: classes.dex */
public final class C9413m6 {

    /* JADX INFO: renamed from: a */
    public final String f35666a;

    /* JADX INFO: renamed from: b */
    public final long f35667b;

    /* JADX INFO: renamed from: c */
    public boolean f35668c;

    /* JADX INFO: renamed from: d */
    public long f35669d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9464p6 f35670e;

    public C9413m6(C9464p6 c9464p6, String str, long j10) {
        Objects.requireNonNull(c9464p6);
        this.f35670e = c9464p6;
        C9177s.m37501f(str);
        this.f35666a = str;
        this.f35667b = j10;
    }

    /* JADX INFO: renamed from: a */
    public final long m38061a() {
        if (!this.f35668c) {
            this.f35668c = true;
            C9464p6 c9464p6 = this.f35670e;
            this.f35669d = c9464p6.m38131p().getLong(this.f35666a, this.f35667b);
        }
        return this.f35669d;
    }

    /* JADX INFO: renamed from: b */
    public final void m38062b(long j10) {
        SharedPreferences.Editor editorEdit = this.f35670e.m38131p().edit();
        editorEdit.putLong(this.f35666a, j10);
        editorEdit.apply();
        this.f35669d = j10;
    }
}
