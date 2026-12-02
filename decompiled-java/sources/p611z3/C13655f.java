package p611z3;

/* JADX INFO: renamed from: z3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C13655f {

    /* JADX INFO: renamed from: a */
    public double f49925a;

    /* JADX INFO: renamed from: b */
    public double f49926b;

    /* JADX INFO: renamed from: c */
    public boolean f49927c;

    /* JADX INFO: renamed from: d */
    public double f49928d;

    /* JADX INFO: renamed from: e */
    public double f49929e;

    /* JADX INFO: renamed from: f */
    public double f49930f;

    /* JADX INFO: renamed from: g */
    public double f49931g;

    /* JADX INFO: renamed from: h */
    public double f49932h;

    /* JADX INFO: renamed from: i */
    public double f49933i;

    /* JADX INFO: renamed from: j */
    public final AbstractC13651b.p f49934j;

    public C13655f() {
        this.f49925a = Math.sqrt(1500.0d);
        this.f49926b = 0.5d;
        this.f49927c = false;
        this.f49933i = Double.MAX_VALUE;
        this.f49934j = new AbstractC13651b.p();
    }

    /* JADX INFO: renamed from: a */
    public float m52079a() {
        return (float) this.f49933i;
    }

    /* JADX INFO: renamed from: b */
    public final void m52080b() {
        if (this.f49927c) {
            return;
        }
        if (this.f49933i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d10 = this.f49926b;
        if (d10 > 1.0d) {
            double d11 = this.f49925a;
            this.f49930f = ((-d10) * d11) + (d11 * Math.sqrt((d10 * d10) - 1.0d));
            double d12 = this.f49926b;
            double d13 = this.f49925a;
            this.f49931g = ((-d12) * d13) - (d13 * Math.sqrt((d12 * d12) - 1.0d));
        } else if (d10 >= 0.0d && d10 < 1.0d) {
            this.f49932h = this.f49925a * Math.sqrt(1.0d - (d10 * d10));
        }
        this.f49927c = true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m52081c(float f10, float f11) {
        return ((double) Math.abs(f11)) < this.f49929e && ((double) Math.abs(f10 - m52079a())) < this.f49928d;
    }

    /* JADX INFO: renamed from: d */
    public C13655f m52082d(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f49926b = f10;
        this.f49927c = false;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C13655f m52083e(float f10) {
        this.f49933i = f10;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C13655f m52084f(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f49925a = Math.sqrt(f10);
        this.f49927c = false;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m52085g(double d10) {
        double dAbs = Math.abs(d10);
        this.f49928d = dAbs;
        this.f49929e = dAbs * 62.5d;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC13651b.p m52086h(double d10, double d11, long j10) {
        double dPow;
        double dCos;
        m52080b();
        double d12 = j10 / 1000.0d;
        double d13 = d10 - this.f49933i;
        double d14 = this.f49926b;
        if (d14 > 1.0d) {
            double d15 = this.f49931g;
            double d16 = this.f49930f;
            double d17 = d13 - (((d15 * d13) - d11) / (d15 - d16));
            double d18 = ((d13 * d15) - d11) / (d15 - d16);
            dPow = (Math.pow(2.718281828459045d, d15 * d12) * d17) + (Math.pow(2.718281828459045d, this.f49930f * d12) * d18);
            double d19 = this.f49931g;
            double dPow2 = d17 * d19 * Math.pow(2.718281828459045d, d19 * d12);
            double d20 = this.f49930f;
            dCos = dPow2 + (d18 * d20 * Math.pow(2.718281828459045d, d20 * d12));
        } else if (d14 == 1.0d) {
            double d21 = this.f49925a;
            double d22 = d11 + (d21 * d13);
            double d23 = d13 + (d22 * d12);
            dPow = Math.pow(2.718281828459045d, (-d21) * d12) * d23;
            double dPow3 = d23 * Math.pow(2.718281828459045d, (-this.f49925a) * d12);
            double d24 = this.f49925a;
            dCos = (d22 * Math.pow(2.718281828459045d, (-d24) * d12)) + (dPow3 * (-d24));
        } else {
            double d25 = 1.0d / this.f49932h;
            double d26 = this.f49925a;
            double d27 = d25 * ((d14 * d26 * d13) + d11);
            dPow = Math.pow(2.718281828459045d, (-d14) * d26 * d12) * ((Math.cos(this.f49932h * d12) * d13) + (Math.sin(this.f49932h * d12) * d27));
            double d28 = this.f49925a;
            double d29 = this.f49926b;
            double dPow4 = Math.pow(2.718281828459045d, (-d29) * d28 * d12);
            double d30 = this.f49932h;
            double dSin = (-d30) * d13 * Math.sin(d30 * d12);
            double d31 = this.f49932h;
            dCos = ((-d28) * dPow * d29) + (dPow4 * (dSin + (d27 * d31 * Math.cos(d31 * d12))));
        }
        AbstractC13651b.p pVar = this.f49934j;
        pVar.f49918a = (float) (dPow + this.f49933i);
        pVar.f49919b = (float) dCos;
        return pVar;
    }

    public C13655f(float f10) {
        this.f49925a = Math.sqrt(1500.0d);
        this.f49926b = 0.5d;
        this.f49927c = false;
        this.f49933i = Double.MAX_VALUE;
        this.f49934j = new AbstractC13651b.p();
        this.f49933i = f10;
    }
}
