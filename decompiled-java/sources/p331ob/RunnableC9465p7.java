package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.p7 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9465p7 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f35814a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35815b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f35816c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f35817d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ BinderC9432n8 f35818e;

    public RunnableC9465p7(BinderC9432n8 binderC9432n8, String str, String str2, String str3, long j10) {
        this.f35814a = str;
        this.f35815b = str2;
        this.f35816c = str3;
        this.f35817d = j10;
        Objects.requireNonNull(binderC9432n8);
        this.f35818e = binderC9432n8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f35814a;
        if (str == null) {
            BinderC9432n8 binderC9432n8 = this.f35818e;
            binderC9432n8.m38082z2().m38381t0(this.f35815b, null);
        } else {
            C9317gb c9317gb = new C9317gb(this.f35816c, str, this.f35817d);
            BinderC9432n8 binderC9432n9 = this.f35818e;
            binderC9432n9.m38082z2().m38381t0(this.f35815b, c9317gb);
        }
    }
}
