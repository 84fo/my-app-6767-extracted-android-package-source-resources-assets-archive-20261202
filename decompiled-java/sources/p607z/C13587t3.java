package p607z;

import p001a0.C0008c0;

/* JADX INFO: renamed from: z.t3 */
/* JADX INFO: loaded from: classes.dex */
public class C13587t3 {

    /* JADX INFO: renamed from: a */
    public final Object f49494a = new Object();

    /* JADX INFO: renamed from: b */
    public final C0008c0 f49495b;

    /* JADX INFO: renamed from: c */
    public int f49496c;

    public C13587t3(C0008c0 c0008c0, int i10) {
        this.f49495b = c0008c0;
        this.f49496c = i10;
    }

    /* JADX INFO: renamed from: a */
    public int m51614a() {
        int i10;
        synchronized (this.f49494a) {
            i10 = this.f49496c;
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public void m51615b(int i10) {
        synchronized (this.f49494a) {
            this.f49496c = i10;
        }
    }
}
