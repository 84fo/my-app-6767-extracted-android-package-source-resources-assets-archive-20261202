package hn;

import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.C4739m0;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4737l0;

/* JADX INFO: renamed from: hn.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C6244r implements InterfaceC4737l0 {

    /* JADX INFO: renamed from: h */
    public static final C4728h f23798h = C4728h.m22441e("[]{}\"'/#");

    /* JADX INFO: renamed from: i */
    public static final C4728h f23799i = C4728h.m22441e("'\\");

    /* JADX INFO: renamed from: j */
    public static final C4728h f23800j = C4728h.m22441e("\"\\");

    /* JADX INFO: renamed from: k */
    public static final C4728h f23801k = C4728h.m22441e("\r\n");

    /* JADX INFO: renamed from: l */
    public static final C4728h f23802l = C4728h.m22441e("*");

    /* JADX INFO: renamed from: m */
    public static final C4728h f23803m = C4728h.f19031e;

    /* JADX INFO: renamed from: a */
    public final InterfaceC4726g f23804a;

    /* JADX INFO: renamed from: b */
    public final C4722e f23805b;

    /* JADX INFO: renamed from: c */
    public final C4722e f23806c;

    /* JADX INFO: renamed from: d */
    public C4728h f23807d;

    /* JADX INFO: renamed from: e */
    public int f23808e;

    /* JADX INFO: renamed from: f */
    public long f23809f = 0;

    /* JADX INFO: renamed from: g */
    public boolean f23810g = false;

    public C6244r(InterfaceC4726g interfaceC4726g, C4722e c4722e, C4728h c4728h, int i10) {
        this.f23804a = interfaceC4726g;
        this.f23805b = interfaceC4726g.mo22404l();
        this.f23806c = c4722e;
        this.f23807d = c4728h;
        this.f23808e = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m27022a(long j10) {
        while (true) {
            long j11 = this.f23809f;
            if (j11 >= j10) {
                return;
            }
            C4728h c4728h = this.f23807d;
            C4728h c4728h2 = f23803m;
            if (c4728h == c4728h2) {
                return;
            }
            if (j11 == this.f23805b.getSize()) {
                if (this.f23809f > 0) {
                    return;
                } else {
                    this.f23804a.mo22419w1(1L);
                }
            }
            long jM22414s = this.f23805b.m22414s(this.f23807d, this.f23809f);
            if (jM22414s == -1) {
                this.f23809f = this.f23805b.getSize();
            } else {
                byte bM22409o = this.f23805b.m22409o(jM22414s);
                C4728h c4728h3 = this.f23807d;
                C4728h c4728h4 = f23798h;
                if (c4728h3 == c4728h4) {
                    if (bM22409o == 34) {
                        this.f23807d = f23800j;
                        this.f23809f = jM22414s + 1;
                    } else if (bM22409o == 35) {
                        this.f23807d = f23801k;
                        this.f23809f = jM22414s + 1;
                    } else if (bM22409o == 39) {
                        this.f23807d = f23799i;
                        this.f23809f = jM22414s + 1;
                    } else if (bM22409o != 47) {
                        if (bM22409o != 91) {
                            if (bM22409o != 93) {
                                if (bM22409o != 123) {
                                    if (bM22409o != 125) {
                                    }
                                }
                            }
                            int i10 = this.f23808e - 1;
                            this.f23808e = i10;
                            if (i10 == 0) {
                                this.f23807d = c4728h2;
                            }
                            this.f23809f = jM22414s + 1;
                        }
                        this.f23808e++;
                        this.f23809f = jM22414s + 1;
                    } else {
                        long j12 = 2 + jM22414s;
                        this.f23804a.mo22419w1(j12);
                        long j13 = jM22414s + 1;
                        byte bM22409o2 = this.f23805b.m22409o(j13);
                        if (bM22409o2 == 47) {
                            this.f23807d = f23801k;
                            this.f23809f = j12;
                        } else if (bM22409o2 == 42) {
                            this.f23807d = f23802l;
                            this.f23809f = j12;
                        } else {
                            this.f23809f = j13;
                        }
                    }
                } else if (c4728h3 == f23799i || c4728h3 == f23800j) {
                    if (bM22409o == 92) {
                        long j14 = jM22414s + 2;
                        this.f23804a.mo22419w1(j14);
                        this.f23809f = j14;
                    } else {
                        if (this.f23808e > 0) {
                            c4728h2 = c4728h4;
                        }
                        this.f23807d = c4728h2;
                        this.f23809f = jM22414s + 1;
                    }
                } else if (c4728h3 == f23802l) {
                    long j15 = 2 + jM22414s;
                    this.f23804a.mo22419w1(j15);
                    long j16 = jM22414s + 1;
                    if (this.f23805b.m22409o(j16) == 47) {
                        this.f23809f = j15;
                        this.f23807d = c4728h4;
                    } else {
                        this.f23809f = j16;
                    }
                } else {
                    if (c4728h3 != f23801k) {
                        throw new AssertionError();
                    }
                    this.f23809f = jM22414s + 1;
                    this.f23807d = c4728h4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m27023b() {
        this.f23810g = true;
        while (this.f23807d != f23803m) {
            m27022a(8192L);
            this.f23804a.skip(this.f23809f);
        }
    }

    @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f23810g = true;
    }

    @Override // p115ew.InterfaceC4737l0
    /* JADX INFO: renamed from: f3 */
    public long mo22351f3(C4722e c4722e, long j10) {
        if (this.f23810g) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        if (!this.f23806c.mo22391c2()) {
            long jMo22351f3 = this.f23806c.mo22351f3(c4722e, j10);
            long j11 = j10 - jMo22351f3;
            if (!this.f23805b.mo22391c2()) {
                long jMo22351f4 = mo22351f3(c4722e, j11);
                if (jMo22351f4 != -1) {
                    return jMo22351f4 + jMo22351f3;
                }
            }
            return jMo22351f3;
        }
        m27022a(j10);
        long j12 = this.f23809f;
        if (j12 == 0) {
            if (this.f23807d == f23803m) {
                return -1L;
            }
            throw new AssertionError();
        }
        long jMin = Math.min(j10, j12);
        c4722e.mo22294R2(this.f23805b, jMin);
        this.f23809f -= jMin;
        return jMin;
    }

    @Override // p115ew.InterfaceC4737l0
    /* JADX INFO: renamed from: t */
    public C4739m0 getTimeout() {
        return this.f23804a.getTimeout();
    }
}
