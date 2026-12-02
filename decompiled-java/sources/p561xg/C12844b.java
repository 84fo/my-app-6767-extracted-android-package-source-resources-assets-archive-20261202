package p561xg;

/* JADX INFO: renamed from: xg.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C12844b {

    /* JADX INFO: renamed from: a */
    public final C12843a f47106a;

    /* JADX INFO: renamed from: b */
    public final int[] f47107b;

    public C12844b(C12843a c12843a, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f47106a = c12843a;
        int length = iArr.length;
        int i10 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f47107b = iArr;
            return;
        }
        while (i10 < length && iArr[i10] == 0) {
            i10++;
        }
        if (i10 == length) {
            this.f47107b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i10];
        this.f47107b = iArr2;
        System.arraycopy(iArr, i10, iArr2, 0, iArr2.length);
    }

    /* JADX INFO: renamed from: a */
    public C12844b m49168a(C12844b c12844b) {
        if (!this.f47106a.equals(c12844b.f47106a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m49173f()) {
            return c12844b;
        }
        if (c12844b.m49173f()) {
            return this;
        }
        int[] iArr = this.f47107b;
        int[] iArr2 = c12844b.f47107b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i10 = length; i10 < iArr.length; i10++) {
            iArr3[i10] = C12843a.m49160a(iArr2[i10 - length], iArr[i10]);
        }
        return new C12844b(this.f47106a, iArr3);
    }

    /* JADX INFO: renamed from: b */
    public C12844b[] m49169b(C12844b c12844b) {
        if (!this.f47106a.equals(c12844b.f47106a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (c12844b.m49173f()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        C12844b c12844bM49164e = this.f47106a.m49164e();
        int iM49165f = this.f47106a.m49165f(c12844b.m49170c(c12844b.m49172e()));
        C12844b c12844bM49168a = this;
        while (c12844bM49168a.m49172e() >= c12844b.m49172e() && !c12844bM49168a.m49173f()) {
            int iM49172e = c12844bM49168a.m49172e() - c12844b.m49172e();
            int iM49167h = this.f47106a.m49167h(c12844bM49168a.m49170c(c12844bM49168a.m49172e()), iM49165f);
            C12844b c12844bM49175h = c12844b.m49175h(iM49172e, iM49167h);
            c12844bM49164e = c12844bM49164e.m49168a(this.f47106a.m49161b(iM49172e, iM49167h));
            c12844bM49168a = c12844bM49168a.m49168a(c12844bM49175h);
        }
        return new C12844b[]{c12844bM49164e, c12844bM49168a};
    }

    /* JADX INFO: renamed from: c */
    public int m49170c(int i10) {
        int[] iArr = this.f47107b;
        return iArr[(iArr.length - 1) - i10];
    }

    /* JADX INFO: renamed from: d */
    public int[] m49171d() {
        return this.f47107b;
    }

    /* JADX INFO: renamed from: e */
    public int m49172e() {
        return this.f47107b.length - 1;
    }

    /* JADX INFO: renamed from: f */
    public boolean m49173f() {
        return this.f47107b[0] == 0;
    }

    /* JADX INFO: renamed from: g */
    public C12844b m49174g(C12844b c12844b) {
        if (!this.f47106a.equals(c12844b.f47106a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m49173f() || c12844b.m49173f()) {
            return this.f47106a.m49164e();
        }
        int[] iArr = this.f47107b;
        int length = iArr.length;
        int[] iArr2 = c12844b.f47107b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            for (int i12 = 0; i12 < length2; i12++) {
                int i13 = i10 + i12;
                iArr3[i13] = C12843a.m49160a(iArr3[i13], this.f47106a.m49167h(i11, iArr2[i12]));
            }
        }
        return new C12844b(this.f47106a, iArr3);
    }

    /* JADX INFO: renamed from: h */
    public C12844b m49175h(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.f47106a.m49164e();
        }
        int length = this.f47107b.length;
        int[] iArr = new int[i10 + length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = this.f47106a.m49167h(this.f47107b[i12], i11);
        }
        return new C12844b(this.f47106a, iArr);
    }

    public String toString() {
        if (m49173f()) {
            return "0";
        }
        StringBuilder sb2 = new StringBuilder(m49172e() * 8);
        for (int iM49172e = m49172e(); iM49172e >= 0; iM49172e--) {
            int iM49170c = m49170c(iM49172e);
            if (iM49170c != 0) {
                if (iM49170c < 0) {
                    if (iM49172e == m49172e()) {
                        sb2.append("-");
                    } else {
                        sb2.append(" - ");
                    }
                    iM49170c = -iM49170c;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iM49172e == 0 || iM49170c != 1) {
                    int iM49166g = this.f47106a.m49166g(iM49170c);
                    if (iM49166g == 0) {
                        sb2.append('1');
                    } else if (iM49166g == 1) {
                        sb2.append('a');
                    } else {
                        sb2.append("a^");
                        sb2.append(iM49166g);
                    }
                }
                if (iM49172e != 0) {
                    if (iM49172e == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iM49172e);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
