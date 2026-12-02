package p291m9;

import p415rb.C10652l;

/* JADX INFO: renamed from: m9.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7917d1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10652l f29904a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC7923f1 f29905b;

    public RunnableC7917d1(BinderC7923f1 binderC7923f1, C10652l c10652l) {
        this.f29905b = binderC7923f1;
        this.f29904a = c10652l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC7923f1.m32477t2(this.f29905b, this.f29904a);
    }
}
