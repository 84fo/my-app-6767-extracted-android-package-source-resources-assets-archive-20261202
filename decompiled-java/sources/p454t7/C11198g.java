package p454t7;

import p467u2.C11592o;

/* JADX INFO: renamed from: t7.g */
/* JADX INFO: loaded from: classes3.dex */
public class C11198g {

    /* JADX INFO: renamed from: a */
    public final String[] f41486a = new String[5];

    /* JADX INFO: renamed from: b */
    public final long[] f41487b = new long[5];

    /* JADX INFO: renamed from: c */
    public int f41488c = 0;

    /* JADX INFO: renamed from: d */
    public int f41489d = 0;

    /* JADX INFO: renamed from: a */
    public void m44058a(String str) {
        int i10 = this.f41488c;
        if (i10 == 5) {
            this.f41489d++;
            return;
        }
        this.f41486a[i10] = str;
        this.f41487b[i10] = System.nanoTime();
        C11592o.m45002a(str);
        this.f41488c++;
    }

    /* JADX INFO: renamed from: b */
    public float m44059b(String str) {
        int i10 = this.f41489d;
        if (i10 > 0) {
            this.f41489d = i10 - 1;
            return 0.0f;
        }
        int i11 = this.f41488c - 1;
        this.f41488c = i11;
        if (i11 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(this.f41486a[i11])) {
            C11592o.m45003b();
            return (System.nanoTime() - this.f41487b[this.f41488c]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + this.f41486a[this.f41488c] + ".");
    }
}
