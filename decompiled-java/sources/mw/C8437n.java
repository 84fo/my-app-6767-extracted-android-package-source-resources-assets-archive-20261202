package mw;

/* JADX INFO: renamed from: mw.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C8437n {

    /* JADX INFO: renamed from: a */
    public final Object f32290a;

    /* JADX INFO: renamed from: b */
    public final C8435l f32291b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f32292c = true;

    public C8437n(Object obj, C8435l c8435l) {
        this.f32290a = obj;
        this.f32291b = c8435l;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C8437n) {
            C8437n c8437n = (C8437n) obj;
            if (this.f32290a == c8437n.f32290a && this.f32291b.equals(c8437n.f32291b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f32290a.hashCode() + this.f32291b.f32277f.hashCode();
    }
}
