package p128fb;

/* JADX INFO: renamed from: fb.o3 */
/* JADX INFO: loaded from: classes.dex */
public final class C5087o3 extends C5105r3 {

    /* JADX INFO: renamed from: b */
    public final byte[] f20313b;

    /* JADX INFO: renamed from: c */
    public int f20314c;

    /* JADX INFO: renamed from: d */
    public int f20315d;

    /* JADX INFO: renamed from: e */
    public int f20316e;

    public /* synthetic */ C5087o3(byte[] bArr, int i10, int i11, boolean z10, C5081n3 c5081n3) {
        super(null);
        this.f20316e = Integer.MAX_VALUE;
        this.f20313b = bArr;
        this.f20314c = 0;
    }

    /* JADX INFO: renamed from: a */
    public final int m24005a(int i10) {
        int i11 = this.f20316e;
        this.f20316e = 0;
        int i12 = this.f20314c + this.f20315d;
        this.f20314c = i12;
        if (i12 <= 0) {
            this.f20315d = 0;
            return i11;
        }
        this.f20315d = i12;
        this.f20314c = 0;
        return i11;
    }
}
