package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;
import p549x2.C12776e;
import p549x2.InterfaceC12775d;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0786a implements C0798m.a {

    /* JADX INFO: renamed from: a */
    public InterfaceC12775d<b> f3466a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<b> f3467b;

    /* JADX INFO: renamed from: c */
    public final ArrayList<b> f3468c;

    /* JADX INFO: renamed from: d */
    public final a f3469d;

    /* JADX INFO: renamed from: e */
    public Runnable f3470e;

    /* JADX INFO: renamed from: f */
    public final boolean f3471f;

    /* JADX INFO: renamed from: g */
    public final C0798m f3472g;

    /* JADX INFO: renamed from: h */
    public int f3473h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo4162a(int i10, int i11);

        /* JADX INFO: renamed from: b */
        void mo4163b(b bVar);

        /* JADX INFO: renamed from: c */
        void mo4164c(b bVar);

        /* JADX INFO: renamed from: d */
        void mo4165d(int i10, int i11);

        /* JADX INFO: renamed from: e */
        void mo4166e(int i10, int i11, Object obj);

        /* JADX INFO: renamed from: f */
        RecyclerView.AbstractC0760g0 mo4167f(int i10);

        /* JADX INFO: renamed from: g */
        void mo4168g(int i10, int i11);

        /* JADX INFO: renamed from: h */
        void mo4169h(int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public int f3474a;

        /* JADX INFO: renamed from: b */
        public int f3475b;

        /* JADX INFO: renamed from: c */
        public Object f3476c;

        /* JADX INFO: renamed from: d */
        public int f3477d;

        public b(int i10, int i11, int i12, Object obj) {
            this.f3474a = i10;
            this.f3475b = i11;
            this.f3477d = i12;
            this.f3476c = obj;
        }

        /* JADX INFO: renamed from: a */
        public String m4598a() {
            int i10 = this.f3474a;
            if (i10 == 1) {
                return "add";
            }
            if (i10 == 2) {
                return "rm";
            }
            if (i10 != 4) {
                return i10 != 8 ? "??" : "mv";
            }
            return "up";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f3474a;
            if (i10 != bVar.f3474a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f3477d - this.f3475b) == 1 && this.f3477d == bVar.f3475b && this.f3475b == bVar.f3477d) {
                return true;
            }
            if (this.f3477d != bVar.f3477d || this.f3475b != bVar.f3475b) {
                return false;
            }
            Object obj2 = this.f3476c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f3476c)) {
                    return false;
                }
            } else if (bVar.f3476c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f3474a * 31) + this.f3475b) * 31) + this.f3477d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m4598a() + ",s:" + this.f3475b + "c:" + this.f3477d + ",p:" + this.f3476c + "]";
        }
    }

    public C0786a(a aVar) {
        this(aVar, false);
    }

    @Override // androidx.recyclerview.widget.C0798m.a
    /* JADX INFO: renamed from: a */
    public b mo4572a(int i10, int i11, int i12, Object obj) {
        b bVarMo48579b = this.f3466a.mo48579b();
        if (bVarMo48579b == null) {
            return new b(i10, i11, i12, obj);
        }
        bVarMo48579b.f3474a = i10;
        bVarMo48579b.f3475b = i11;
        bVarMo48579b.f3477d = i12;
        bVarMo48579b.f3476c = obj;
        return bVarMo48579b;
    }

    @Override // androidx.recyclerview.widget.C0798m.a
    /* JADX INFO: renamed from: b */
    public void mo4573b(b bVar) {
        if (this.f3471f) {
            return;
        }
        bVar.f3476c = null;
        this.f3466a.mo48578a(bVar);
    }

    /* JADX INFO: renamed from: c */
    public final void m4574c(b bVar) {
        m4593v(bVar);
    }

    /* JADX INFO: renamed from: d */
    public final void m4575d(b bVar) {
        m4593v(bVar);
    }

    /* JADX INFO: renamed from: e */
    public int m4576e(int i10) {
        int size = this.f3467b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f3467b.get(i11);
            int i12 = bVar.f3474a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f3475b;
                    if (i13 <= i10) {
                        int i14 = bVar.f3477d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f3475b;
                    if (i15 == i10) {
                        i10 = bVar.f3477d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f3477d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f3475b <= i10) {
                i10 += bVar.f3477d;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: f */
    public final void m4577f(b bVar) {
        boolean z10;
        byte b10;
        int i10 = bVar.f3475b;
        int i11 = bVar.f3477d + i10;
        byte b11 = -1;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f3469d.mo4167f(i12) != null || m4579h(i12)) {
                if (b11 == 0) {
                    m4582k(mo4572a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 1;
            } else {
                if (b11 == 1) {
                    m4593v(mo4572a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            b11 = b10;
        }
        if (i13 != bVar.f3477d) {
            mo4573b(bVar);
            bVar = mo4572a(2, i10, i13, null);
        }
        if (b11 == 0) {
            m4582k(bVar);
        } else {
            m4593v(bVar);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4578g(b bVar) {
        int i10 = bVar.f3475b;
        int i11 = bVar.f3477d + i10;
        int i12 = 0;
        byte b10 = -1;
        int i13 = i10;
        while (i10 < i11) {
            if (this.f3469d.mo4167f(i10) != null || m4579h(i10)) {
                if (b10 == 0) {
                    m4582k(mo4572a(4, i13, i12, bVar.f3476c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 1;
            } else {
                if (b10 == 1) {
                    m4593v(mo4572a(4, i13, i12, bVar.f3476c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 0;
            }
            i12++;
            i10++;
        }
        if (i12 != bVar.f3477d) {
            Object obj = bVar.f3476c;
            mo4573b(bVar);
            bVar = mo4572a(4, i13, i12, obj);
        }
        if (b10 == 0) {
            m4582k(bVar);
        } else {
            m4593v(bVar);
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m4579h(int i10) {
        int size = this.f3468c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f3468c.get(i11);
            int i12 = bVar.f3474a;
            if (i12 == 8) {
                if (m4585n(bVar.f3477d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f3475b;
                int i14 = bVar.f3477d + i13;
                while (i13 < i14) {
                    if (m4585n(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public void m4580i() {
        int size = this.f3468c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f3469d.mo4164c(this.f3468c.get(i10));
        }
        m4595x(this.f3468c);
        this.f3473h = 0;
    }

    /* JADX INFO: renamed from: j */
    public void m4581j() {
        m4580i();
        int size = this.f3467b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f3467b.get(i10);
            int i11 = bVar.f3474a;
            if (i11 == 1) {
                this.f3469d.mo4164c(bVar);
                this.f3469d.mo4168g(bVar.f3475b, bVar.f3477d);
            } else if (i11 == 2) {
                this.f3469d.mo4164c(bVar);
                this.f3469d.mo4169h(bVar.f3475b, bVar.f3477d);
            } else if (i11 == 4) {
                this.f3469d.mo4164c(bVar);
                this.f3469d.mo4166e(bVar.f3475b, bVar.f3477d, bVar.f3476c);
            } else if (i11 == 8) {
                this.f3469d.mo4164c(bVar);
                this.f3469d.mo4162a(bVar.f3475b, bVar.f3477d);
            }
            Runnable runnable = this.f3470e;
            if (runnable != null) {
                runnable.run();
            }
        }
        m4595x(this.f3467b);
        this.f3473h = 0;
    }

    /* JADX INFO: renamed from: k */
    public final void m4582k(b bVar) {
        int i10;
        int i11 = bVar.f3474a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM4597z = m4597z(bVar.f3475b, i11);
        int i12 = bVar.f3475b;
        int i13 = bVar.f3474a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f3477d; i15++) {
            int iM4597z2 = m4597z(bVar.f3475b + (i10 * i15), bVar.f3474a);
            int i16 = bVar.f3474a;
            if (i16 == 2 ? iM4597z2 != iM4597z : !(i16 == 4 && iM4597z2 == iM4597z + 1)) {
                b bVarMo4572a = mo4572a(i16, iM4597z, i14, bVar.f3476c);
                m4583l(bVarMo4572a, i12);
                mo4573b(bVarMo4572a);
                if (bVar.f3474a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                iM4597z = iM4597z2;
            } else {
                i14++;
            }
        }
        Object obj = bVar.f3476c;
        mo4573b(bVar);
        if (i14 > 0) {
            b bVarMo4572a2 = mo4572a(bVar.f3474a, iM4597z, i14, obj);
            m4583l(bVarMo4572a2, i12);
            mo4573b(bVarMo4572a2);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m4583l(b bVar, int i10) {
        this.f3469d.mo4163b(bVar);
        int i11 = bVar.f3474a;
        if (i11 == 2) {
            this.f3469d.mo4169h(i10, bVar.f3477d);
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f3469d.mo4166e(i10, bVar.f3477d, bVar.f3476c);
        }
    }

    /* JADX INFO: renamed from: m */
    public int m4584m(int i10) {
        return m4585n(i10, 0);
    }

    /* JADX INFO: renamed from: n */
    public int m4585n(int i10, int i11) {
        int size = this.f3468c.size();
        while (i11 < size) {
            b bVar = this.f3468c.get(i11);
            int i12 = bVar.f3474a;
            if (i12 == 8) {
                int i13 = bVar.f3475b;
                if (i13 == i10) {
                    i10 = bVar.f3477d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f3477d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f3475b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f3477d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f3477d;
                }
            }
            i11++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: o */
    public boolean m4586o(int i10) {
        return (i10 & this.f3473h) != 0;
    }

    /* JADX INFO: renamed from: p */
    public boolean m4587p() {
        return this.f3467b.size() > 0;
    }

    /* JADX INFO: renamed from: q */
    public boolean m4588q() {
        return (this.f3468c.isEmpty() || this.f3467b.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: r */
    public boolean m4589r(int i10, int i11, Object obj) {
        if (i11 < 1) {
            return false;
        }
        this.f3467b.add(mo4572a(4, i10, i11, obj));
        this.f3473h |= 4;
        return this.f3467b.size() == 1;
    }

    /* JADX INFO: renamed from: s */
    public boolean m4590s(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f3467b.add(mo4572a(1, i10, i11, null));
        this.f3473h |= 1;
        return this.f3467b.size() == 1;
    }

    /* JADX INFO: renamed from: t */
    public boolean m4591t(int i10, int i11, int i12) {
        if (i10 == i11) {
            return false;
        }
        if (i12 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f3467b.add(mo4572a(8, i10, i11, null));
        this.f3473h |= 8;
        return this.f3467b.size() == 1;
    }

    /* JADX INFO: renamed from: u */
    public boolean m4592u(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f3467b.add(mo4572a(2, i10, i11, null));
        this.f3473h |= 2;
        return this.f3467b.size() == 1;
    }

    /* JADX INFO: renamed from: v */
    public final void m4593v(b bVar) {
        this.f3468c.add(bVar);
        int i10 = bVar.f3474a;
        if (i10 == 1) {
            this.f3469d.mo4168g(bVar.f3475b, bVar.f3477d);
            return;
        }
        if (i10 == 2) {
            this.f3469d.mo4165d(bVar.f3475b, bVar.f3477d);
            return;
        }
        if (i10 == 4) {
            this.f3469d.mo4166e(bVar.f3475b, bVar.f3477d, bVar.f3476c);
        } else {
            if (i10 == 8) {
                this.f3469d.mo4162a(bVar.f3475b, bVar.f3477d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m4594w() {
        this.f3472g.m4742b(this.f3467b);
        int size = this.f3467b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f3467b.get(i10);
            int i11 = bVar.f3474a;
            if (i11 == 1) {
                m4574c(bVar);
            } else if (i11 == 2) {
                m4577f(bVar);
            } else if (i11 == 4) {
                m4578g(bVar);
            } else if (i11 == 8) {
                m4575d(bVar);
            }
            Runnable runnable = this.f3470e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f3467b.clear();
    }

    /* JADX INFO: renamed from: x */
    public void m4595x(List<b> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            mo4573b(list.get(i10));
        }
        list.clear();
    }

    /* JADX INFO: renamed from: y */
    public void m4596y() {
        m4595x(this.f3467b);
        m4595x(this.f3468c);
        this.f3473h = 0;
    }

    /* JADX INFO: renamed from: z */
    public final int m4597z(int i10, int i11) {
        int i12;
        int i13;
        for (int size = this.f3468c.size() - 1; size >= 0; size--) {
            b bVar = this.f3468c.get(size);
            int i14 = bVar.f3474a;
            if (i14 == 8) {
                int i15 = bVar.f3475b;
                int i16 = bVar.f3477d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            bVar.f3475b = i15 + 1;
                            bVar.f3477d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f3475b = i15 - 1;
                            bVar.f3477d = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        bVar.f3477d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f3477d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        bVar.f3475b = i15 + 1;
                    } else if (i11 == 2) {
                        bVar.f3475b = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = bVar.f3475b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= bVar.f3477d;
                    } else if (i14 == 2) {
                        i10 += bVar.f3477d;
                    }
                } else if (i11 == 1) {
                    bVar.f3475b = i17 + 1;
                } else if (i11 == 2) {
                    bVar.f3475b = i17 - 1;
                }
            }
        }
        for (int size2 = this.f3468c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f3468c.get(size2);
            if (bVar2.f3474a == 8) {
                int i18 = bVar2.f3477d;
                if (i18 == bVar2.f3475b || i18 < 0) {
                    this.f3468c.remove(size2);
                    mo4573b(bVar2);
                }
            } else if (bVar2.f3477d <= 0) {
                this.f3468c.remove(size2);
                mo4573b(bVar2);
            }
        }
        return i10;
    }

    public C0786a(a aVar, boolean z10) {
        this.f3466a = new C12776e(30);
        this.f3467b = new ArrayList<>();
        this.f3468c = new ArrayList<>();
        this.f3473h = 0;
        this.f3469d = aVar;
        this.f3471f = z10;
        this.f3472g = new C0798m(this);
    }
}
