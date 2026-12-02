package p609z1;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: renamed from: z1.i */
/* JADX INFO: loaded from: classes.dex */
public class C13647i implements Comparable<C13647i> {

    /* JADX INFO: renamed from: r */
    public static int f49840r = 1;

    /* JADX INFO: renamed from: a */
    public boolean f49841a;

    /* JADX INFO: renamed from: b */
    public String f49842b;

    /* JADX INFO: renamed from: f */
    public float f49846f;

    /* JADX INFO: renamed from: j */
    public a f49850j;

    /* JADX INFO: renamed from: c */
    public int f49843c = -1;

    /* JADX INFO: renamed from: d */
    public int f49844d = -1;

    /* JADX INFO: renamed from: e */
    public int f49845e = 0;

    /* JADX INFO: renamed from: g */
    public boolean f49847g = false;

    /* JADX INFO: renamed from: h */
    public float[] f49848h = new float[9];

    /* JADX INFO: renamed from: i */
    public float[] f49849i = new float[9];

    /* JADX INFO: renamed from: k */
    public C13640b[] f49851k = new C13640b[16];

    /* JADX INFO: renamed from: l */
    public int f49852l = 0;

    /* JADX INFO: renamed from: m */
    public int f49853m = 0;

    /* JADX INFO: renamed from: n */
    public boolean f49854n = false;

    /* JADX INFO: renamed from: o */
    public int f49855o = -1;

    /* JADX INFO: renamed from: p */
    public float f49856p = 0.0f;

    /* JADX INFO: renamed from: q */
    public HashSet<C13640b> f49857q = null;

    /* JADX INFO: renamed from: z1.i$a */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public C13647i(a aVar, String str) {
        this.f49850j = aVar;
    }

    /* JADX INFO: renamed from: c */
    public static void m51996c() {
        f49840r++;
    }

    /* JADX INFO: renamed from: a */
    public final void m51997a(C13640b c13640b) {
        int i10 = 0;
        while (true) {
            int i11 = this.f49852l;
            if (i10 >= i11) {
                C13640b[] c13640bArr = this.f49851k;
                if (i11 >= c13640bArr.length) {
                    this.f49851k = (C13640b[]) Arrays.copyOf(c13640bArr, c13640bArr.length * 2);
                }
                C13640b[] c13640bArr2 = this.f49851k;
                int i12 = this.f49852l;
                c13640bArr2[i12] = c13640b;
                this.f49852l = i12 + 1;
                return;
            }
            if (this.f49851k[i10] == c13640b) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C13647i c13647i) {
        return this.f49843c - c13647i.f49843c;
    }

    /* JADX INFO: renamed from: d */
    public final void m51999d(C13640b c13640b) {
        int i10 = this.f49852l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f49851k[i11] == c13640b) {
                while (i11 < i10 - 1) {
                    C13640b[] c13640bArr = this.f49851k;
                    int i12 = i11 + 1;
                    c13640bArr[i11] = c13640bArr[i12];
                    i11 = i12;
                }
                this.f49852l--;
                return;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m52000e() {
        this.f49842b = null;
        this.f49850j = a.UNKNOWN;
        this.f49845e = 0;
        this.f49843c = -1;
        this.f49844d = -1;
        this.f49846f = 0.0f;
        this.f49847g = false;
        this.f49854n = false;
        this.f49855o = -1;
        this.f49856p = 0.0f;
        int i10 = this.f49852l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f49851k[i11] = null;
        }
        this.f49852l = 0;
        this.f49853m = 0;
        this.f49841a = false;
        Arrays.fill(this.f49849i, 0.0f);
    }

    /* JADX INFO: renamed from: h */
    public void m52001h(C13642d c13642d, float f10) {
        this.f49846f = f10;
        this.f49847g = true;
        this.f49854n = false;
        this.f49855o = -1;
        this.f49856p = 0.0f;
        int i10 = this.f49852l;
        this.f49844d = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f49851k[i11].m51923A(c13642d, this, false);
        }
        this.f49852l = 0;
    }

    /* JADX INFO: renamed from: k */
    public void m52002k(a aVar, String str) {
        this.f49850j = aVar;
    }

    /* JADX INFO: renamed from: m */
    public final void m52003m(C13642d c13642d, C13640b c13640b) {
        int i10 = this.f49852l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f49851k[i11].mo51924B(c13642d, c13640b, false);
        }
        this.f49852l = 0;
    }

    public String toString() {
        if (this.f49842b != null) {
            return BuildConfig.FLAVOR + this.f49842b;
        }
        return BuildConfig.FLAVOR + this.f49843c;
    }
}
