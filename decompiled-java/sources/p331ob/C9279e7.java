package p331ob;

import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.e7 */
/* JADX INFO: loaded from: classes.dex */
public final class C9279e7 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public final String f35287a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9330h7 f35288b;

    public C9279e7(C9330h7 c9330h7, String str) {
        Objects.requireNonNull(c9330h7);
        this.f35288b = c9330h7;
        C9177s.m37507l(str);
        this.f35287a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th2) {
        this.f35288b.f35744a.mo38001a().m37621o().m38562b(this.f35287a, th2);
    }
}
