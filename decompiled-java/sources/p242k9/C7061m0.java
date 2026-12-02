package p242k9;

import android.content.Context;
import p617z9.BinderC13763b;

/* JADX INFO: renamed from: k9.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7061m0 {

    /* JADX INFO: renamed from: a */
    public final String f27769a;

    /* JADX INFO: renamed from: b */
    public final boolean f27770b;

    /* JADX INFO: renamed from: c */
    public final boolean f27771c;

    public /* synthetic */ C7061m0(String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, byte[] bArr) {
        this.f27769a = str;
        this.f27770b = z10;
        this.f27771c = z13;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m29590a() {
        return this.f27771c;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [android.os.IBinder, z9.a] */
    /* JADX INFO: renamed from: b */
    public final C7047f0 m29591b(Context context) {
        return new C7047f0(this.f27769a, this.f27770b, false, BinderC13763b.m52296u2(context), false, true, false);
    }
}
