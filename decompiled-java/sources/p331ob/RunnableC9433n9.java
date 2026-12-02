package p331ob;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: ob.n9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9433n9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f35714a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35715b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f35716c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Bundle f35717d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f35718e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f35719f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f35720g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f35721h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C9566va f35722i;

    public RunnableC9433n9(C9566va c9566va, String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        this.f35714a = str;
        this.f35715b = str2;
        this.f35716c = j10;
        this.f35717d = bundle;
        this.f35718e = z10;
        this.f35719f = z11;
        this.f35720g = z12;
        this.f35721h = str3;
        Objects.requireNonNull(c9566va);
        this.f35722i = c9566va;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35722i.m38292v(this.f35714a, this.f35715b, this.f35716c, this.f35717d, this.f35718e, this.f35719f, this.f35720g, this.f35721h);
    }
}
