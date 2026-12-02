package p371q;

/* JADX INFO: renamed from: q.u0 */
/* JADX INFO: loaded from: classes.dex */
public class C10199u0 {

    /* JADX INFO: renamed from: a */
    public int f38395a = 0;

    /* JADX INFO: renamed from: b */
    public int f38396b = 0;

    /* JADX INFO: renamed from: c */
    public int f38397c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    public int f38398d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e */
    public int f38399e = 0;

    /* JADX INFO: renamed from: f */
    public int f38400f = 0;

    /* JADX INFO: renamed from: g */
    public boolean f38401g = false;

    /* JADX INFO: renamed from: h */
    public boolean f38402h = false;

    /* JADX INFO: renamed from: a */
    public int m40848a() {
        return this.f38401g ? this.f38395a : this.f38396b;
    }

    /* JADX INFO: renamed from: b */
    public int m40849b() {
        return this.f38395a;
    }

    /* JADX INFO: renamed from: c */
    public int m40850c() {
        return this.f38396b;
    }

    /* JADX INFO: renamed from: d */
    public int m40851d() {
        return this.f38401g ? this.f38396b : this.f38395a;
    }

    /* JADX INFO: renamed from: e */
    public void m40852e(int i10, int i11) {
        this.f38402h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f38399e = i10;
            this.f38395a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f38400f = i11;
            this.f38396b = i11;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m40853f(boolean z10) {
        if (z10 == this.f38401g) {
            return;
        }
        this.f38401g = z10;
        if (!this.f38402h) {
            this.f38395a = this.f38399e;
            this.f38396b = this.f38400f;
            return;
        }
        if (z10) {
            int i10 = this.f38398d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f38399e;
            }
            this.f38395a = i10;
            int i11 = this.f38397c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f38400f;
            }
            this.f38396b = i11;
            return;
        }
        int i12 = this.f38397c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f38399e;
        }
        this.f38395a = i12;
        int i13 = this.f38398d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f38400f;
        }
        this.f38396b = i13;
    }

    /* JADX INFO: renamed from: g */
    public void m40854g(int i10, int i11) {
        this.f38397c = i10;
        this.f38398d = i11;
        this.f38402h = true;
        if (this.f38401g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f38395a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f38396b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f38395a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f38396b = i11;
        }
    }
}
