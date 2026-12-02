package p128fb;

/* JADX INFO: renamed from: fb.g4 */
/* JADX INFO: loaded from: classes.dex */
public final class C5040g4 {

    /* JADX INFO: renamed from: a */
    public final byte f20254a;

    /* JADX INFO: renamed from: b */
    public final byte f20255b;

    public C5040g4(int i10) {
        this.f20254a = (byte) (i10 & 224);
        this.f20255b = (byte) (i10 & 31);
    }

    /* JADX INFO: renamed from: a */
    public final byte m23922a() {
        return this.f20255b;
    }

    /* JADX INFO: renamed from: b */
    public final byte m23923b() {
        return this.f20254a;
    }

    /* JADX INFO: renamed from: c */
    public final int m23924c() {
        return (this.f20254a >> 5) & 7;
    }
}
