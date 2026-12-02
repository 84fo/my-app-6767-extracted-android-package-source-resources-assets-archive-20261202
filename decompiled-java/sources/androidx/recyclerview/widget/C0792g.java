package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p551x4.C12790a;
import p551x4.InterfaceC12791b;

/* JADX INFO: renamed from: androidx.recyclerview.widget.g */
/* JADX INFO: loaded from: classes.dex */
public class C0792g {

    /* JADX INFO: renamed from: a */
    public static final Comparator<d> f3562a = new a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$a */
    public class a implements Comparator<d> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return dVar.f3565a - dVar2.f3565a;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$b */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo4612a(int i10, int i11);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo4613b(int i10, int i11);

        /* JADX INFO: renamed from: c */
        public Object mo4614c(int i10, int i11) {
            return null;
        }

        /* JADX INFO: renamed from: d */
        public abstract int mo4615d();

        /* JADX INFO: renamed from: e */
        public abstract int mo4616e();
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final int[] f3563a;

        /* JADX INFO: renamed from: b */
        public final int f3564b;

        public c(int i10) {
            int[] iArr = new int[i10];
            this.f3563a = iArr;
            this.f3564b = iArr.length / 2;
        }

        /* JADX INFO: renamed from: a */
        public int[] m4666a() {
            return this.f3563a;
        }

        /* JADX INFO: renamed from: b */
        public int m4667b(int i10) {
            return this.f3563a[i10 + this.f3564b];
        }

        /* JADX INFO: renamed from: c */
        public void m4668c(int i10, int i11) {
            this.f3563a[i10 + this.f3564b] = i11;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final int f3565a;

        /* JADX INFO: renamed from: b */
        public final int f3566b;

        /* JADX INFO: renamed from: c */
        public final int f3567c;

        public d(int i10, int i11, int i12) {
            this.f3565a = i10;
            this.f3566b = i11;
            this.f3567c = i12;
        }

        /* JADX INFO: renamed from: a */
        public int m4669a() {
            return this.f3565a + this.f3567c;
        }

        /* JADX INFO: renamed from: b */
        public int m4670b() {
            return this.f3566b + this.f3567c;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final List<d> f3568a;

        /* JADX INFO: renamed from: b */
        public final int[] f3569b;

        /* JADX INFO: renamed from: c */
        public final int[] f3570c;

        /* JADX INFO: renamed from: d */
        public final b f3571d;

        /* JADX INFO: renamed from: e */
        public final int f3572e;

        /* JADX INFO: renamed from: f */
        public final int f3573f;

        /* JADX INFO: renamed from: g */
        public final boolean f3574g;

        public e(b bVar, List<d> list, int[] iArr, int[] iArr2, boolean z10) {
            this.f3568a = list;
            this.f3569b = iArr;
            this.f3570c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f3571d = bVar;
            this.f3572e = bVar.mo4616e();
            this.f3573f = bVar.mo4615d();
            this.f3574g = z10;
            m4672a();
            m4676e();
        }

        /* JADX INFO: renamed from: g */
        public static g m4671g(Collection<g> collection, int i10, boolean z10) {
            g next;
            Iterator<g> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.f3575a == i10 && next.f3577c == z10) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g next2 = it.next();
                if (z10) {
                    next2.f3576b--;
                } else {
                    next2.f3576b++;
                }
            }
            return next;
        }

        /* JADX INFO: renamed from: a */
        public final void m4672a() {
            d dVar = this.f3568a.isEmpty() ? null : this.f3568a.get(0);
            if (dVar == null || dVar.f3565a != 0 || dVar.f3566b != 0) {
                this.f3568a.add(0, new d(0, 0, 0));
            }
            this.f3568a.add(new d(this.f3572e, this.f3573f, 0));
        }

        /* JADX INFO: renamed from: b */
        public void m4673b(@NonNull RecyclerView.AbstractC0761h abstractC0761h) {
            m4674c(new C0787b(abstractC0761h));
        }

        /* JADX INFO: renamed from: c */
        public void m4674c(@NonNull InterfaceC12791b interfaceC12791b) {
            int i10;
            C12790a c12790a = interfaceC12791b instanceof C12790a ? (C12790a) interfaceC12791b : new C12790a(interfaceC12791b);
            int i11 = this.f3572e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i12 = this.f3572e;
            int i13 = this.f3573f;
            for (int size = this.f3568a.size() - 1; size >= 0; size--) {
                d dVar = this.f3568a.get(size);
                int iM4669a = dVar.m4669a();
                int iM4670b = dVar.m4670b();
                while (true) {
                    if (i12 <= iM4669a) {
                        break;
                    }
                    i12--;
                    int i14 = this.f3569b[i12];
                    if ((i14 & 12) != 0) {
                        int i15 = i14 >> 4;
                        g gVarM4671g = m4671g(arrayDeque, i15, false);
                        if (gVarM4671g != null) {
                            int i16 = (i11 - gVarM4671g.f3576b) - 1;
                            c12790a.mo4602d(i12, i16);
                            if ((i14 & 4) != 0) {
                                c12790a.mo4601c(i16, 1, this.f3571d.mo4614c(i12, i15));
                            }
                        } else {
                            arrayDeque.add(new g(i12, (i11 - i12) - 1, true));
                        }
                    } else {
                        c12790a.mo4600b(i12, 1);
                        i11--;
                    }
                }
                while (i13 > iM4670b) {
                    i13--;
                    int i17 = this.f3570c[i13];
                    if ((i17 & 12) != 0) {
                        int i18 = i17 >> 4;
                        g gVarM4671g2 = m4671g(arrayDeque, i18, true);
                        if (gVarM4671g2 == null) {
                            arrayDeque.add(new g(i13, i11 - i12, false));
                        } else {
                            c12790a.mo4602d((i11 - gVarM4671g2.f3576b) - 1, i12);
                            if ((i17 & 4) != 0) {
                                c12790a.mo4601c(i12, 1, this.f3571d.mo4614c(i18, i13));
                            }
                        }
                    } else {
                        c12790a.mo4599a(i12, 1);
                        i11++;
                    }
                }
                int i19 = dVar.f3565a;
                int i20 = dVar.f3566b;
                for (i10 = 0; i10 < dVar.f3567c; i10++) {
                    if ((this.f3569b[i19] & 15) == 2) {
                        c12790a.mo4601c(i19, 1, this.f3571d.mo4614c(i19, i20));
                    }
                    i19++;
                    i20++;
                }
                i12 = dVar.f3565a;
                i13 = dVar.f3566b;
            }
            c12790a.m48666e();
        }

        /* JADX INFO: renamed from: d */
        public final void m4675d(int i10) {
            int size = this.f3568a.size();
            int iM4670b = 0;
            for (int i11 = 0; i11 < size; i11++) {
                d dVar = this.f3568a.get(i11);
                while (iM4670b < dVar.f3566b) {
                    if (this.f3570c[iM4670b] == 0 && this.f3571d.mo4613b(i10, iM4670b)) {
                        int i12 = this.f3571d.mo4612a(i10, iM4670b) ? 8 : 4;
                        this.f3569b[i10] = (iM4670b << 4) | i12;
                        this.f3570c[iM4670b] = (i10 << 4) | i12;
                        return;
                    }
                    iM4670b++;
                }
                iM4670b = dVar.m4670b();
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m4676e() {
            for (d dVar : this.f3568a) {
                for (int i10 = 0; i10 < dVar.f3567c; i10++) {
                    int i11 = dVar.f3565a + i10;
                    int i12 = dVar.f3566b + i10;
                    int i13 = this.f3571d.mo4612a(i11, i12) ? 1 : 2;
                    this.f3569b[i11] = (i12 << 4) | i13;
                    this.f3570c[i12] = (i11 << 4) | i13;
                }
            }
            if (this.f3574g) {
                m4677f();
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m4677f() {
            int iM4669a = 0;
            for (d dVar : this.f3568a) {
                while (iM4669a < dVar.f3565a) {
                    if (this.f3569b[iM4669a] == 0) {
                        m4675d(iM4669a);
                    }
                    iM4669a++;
                }
                iM4669a = dVar.m4669a();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$f */
    public static abstract class f<T> {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo4678a(@NonNull T t8, @NonNull T t10);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo4679b(@NonNull T t8, @NonNull T t10);

        /* JADX INFO: renamed from: c */
        public Object mo4680c(@NonNull T t8, @NonNull T t10) {
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$g */
    public static class g {

        /* JADX INFO: renamed from: a */
        public int f3575a;

        /* JADX INFO: renamed from: b */
        public int f3576b;

        /* JADX INFO: renamed from: c */
        public boolean f3577c;

        public g(int i10, int i11, boolean z10) {
            this.f3575a = i10;
            this.f3576b = i11;
            this.f3577c = z10;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$h */
    public static class h {

        /* JADX INFO: renamed from: a */
        public int f3578a;

        /* JADX INFO: renamed from: b */
        public int f3579b;

        /* JADX INFO: renamed from: c */
        public int f3580c;

        /* JADX INFO: renamed from: d */
        public int f3581d;

        public h() {
        }

        /* JADX INFO: renamed from: a */
        public int m4681a() {
            return this.f3581d - this.f3580c;
        }

        /* JADX INFO: renamed from: b */
        public int m4682b() {
            return this.f3579b - this.f3578a;
        }

        public h(int i10, int i11, int i12, int i13) {
            this.f3578a = i10;
            this.f3579b = i11;
            this.f3580c = i12;
            this.f3581d = i13;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$i */
    public static class i {

        /* JADX INFO: renamed from: a */
        public int f3582a;

        /* JADX INFO: renamed from: b */
        public int f3583b;

        /* JADX INFO: renamed from: c */
        public int f3584c;

        /* JADX INFO: renamed from: d */
        public int f3585d;

        /* JADX INFO: renamed from: e */
        public boolean f3586e;

        /* JADX INFO: renamed from: a */
        public int m4683a() {
            return Math.min(this.f3584c - this.f3582a, this.f3585d - this.f3583b);
        }

        /* JADX INFO: renamed from: b */
        public boolean m4684b() {
            return this.f3585d - this.f3583b != this.f3584c - this.f3582a;
        }

        /* JADX INFO: renamed from: c */
        public boolean m4685c() {
            return this.f3585d - this.f3583b > this.f3584c - this.f3582a;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public d m4686d() {
            if (!m4684b()) {
                int i10 = this.f3582a;
                return new d(i10, this.f3583b, this.f3584c - i10);
            }
            if (this.f3586e) {
                return new d(this.f3582a, this.f3583b, m4683a());
            }
            return m4685c() ? new d(this.f3582a, this.f3583b + 1, m4683a()) : new d(this.f3582a + 1, this.f3583b, m4683a());
        }
    }

    /* JADX INFO: renamed from: a */
    public static i m4660a(h hVar, b bVar, c cVar, c cVar2, int i10) {
        int iM4667b;
        int i11;
        int i12;
        boolean z10 = (hVar.m4682b() - hVar.m4681a()) % 2 == 0;
        int iM4682b = hVar.m4682b() - hVar.m4681a();
        int i13 = -i10;
        for (int i14 = i13; i14 <= i10; i14 += 2) {
            if (i14 == i13 || (i14 != i10 && cVar2.m4667b(i14 + 1) < cVar2.m4667b(i14 - 1))) {
                iM4667b = cVar2.m4667b(i14 + 1);
                i11 = iM4667b;
            } else {
                iM4667b = cVar2.m4667b(i14 - 1);
                i11 = iM4667b - 1;
            }
            int i15 = hVar.f3581d - ((hVar.f3579b - i11) - i14);
            int i16 = (i10 == 0 || i11 != iM4667b) ? i15 : i15 + 1;
            while (i11 > hVar.f3578a && i15 > hVar.f3580c && bVar.mo4613b(i11 - 1, i15 - 1)) {
                i11--;
                i15--;
            }
            cVar2.m4668c(i14, i11);
            if (z10 && (i12 = iM4682b - i14) >= i13 && i12 <= i10 && cVar.m4667b(i12) >= i11) {
                i iVar = new i();
                iVar.f3582a = i11;
                iVar.f3583b = i15;
                iVar.f3584c = iM4667b;
                iVar.f3585d = i16;
                iVar.f3586e = true;
                return iVar;
            }
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static e m4661b(@NonNull b bVar) {
        return m4662c(bVar, true);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static e m4662c(@NonNull b bVar, boolean z10) {
        int iMo4616e = bVar.mo4616e();
        int iMo4615d = bVar.mo4615d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new h(0, iMo4616e, 0, iMo4615d));
        int i10 = ((((iMo4616e + iMo4615d) + 1) / 2) * 2) + 1;
        c cVar = new c(i10);
        c cVar2 = new c(i10);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            h hVar = (h) arrayList2.remove(arrayList2.size() - 1);
            i iVarM4664e = m4664e(hVar, bVar, cVar, cVar2);
            if (iVarM4664e != null) {
                if (iVarM4664e.m4683a() > 0) {
                    arrayList.add(iVarM4664e.m4686d());
                }
                h hVar2 = arrayList3.isEmpty() ? new h() : (h) arrayList3.remove(arrayList3.size() - 1);
                hVar2.f3578a = hVar.f3578a;
                hVar2.f3580c = hVar.f3580c;
                hVar2.f3579b = iVarM4664e.f3582a;
                hVar2.f3581d = iVarM4664e.f3583b;
                arrayList2.add(hVar2);
                hVar.f3579b = hVar.f3579b;
                hVar.f3581d = hVar.f3581d;
                hVar.f3578a = iVarM4664e.f3584c;
                hVar.f3580c = iVarM4664e.f3585d;
                arrayList2.add(hVar);
            } else {
                arrayList3.add(hVar);
            }
        }
        Collections.sort(arrayList, f3562a);
        return new e(bVar, arrayList, cVar.m4666a(), cVar2.m4666a(), z10);
    }

    /* JADX INFO: renamed from: d */
    public static i m4663d(h hVar, b bVar, c cVar, c cVar2, int i10) {
        int iM4667b;
        int i11;
        int i12;
        boolean z10 = Math.abs(hVar.m4682b() - hVar.m4681a()) % 2 == 1;
        int iM4682b = hVar.m4682b() - hVar.m4681a();
        int i13 = -i10;
        for (int i14 = i13; i14 <= i10; i14 += 2) {
            if (i14 == i13 || (i14 != i10 && cVar.m4667b(i14 + 1) > cVar.m4667b(i14 - 1))) {
                iM4667b = cVar.m4667b(i14 + 1);
                i11 = iM4667b;
            } else {
                iM4667b = cVar.m4667b(i14 - 1);
                i11 = iM4667b + 1;
            }
            int i15 = (hVar.f3580c + (i11 - hVar.f3578a)) - i14;
            int i16 = (i10 == 0 || i11 != iM4667b) ? i15 : i15 - 1;
            while (i11 < hVar.f3579b && i15 < hVar.f3581d && bVar.mo4613b(i11, i15)) {
                i11++;
                i15++;
            }
            cVar.m4668c(i14, i11);
            if (z10 && (i12 = iM4682b - i14) >= i13 + 1 && i12 <= i10 - 1 && cVar2.m4667b(i12) <= i11) {
                i iVar = new i();
                iVar.f3582a = iM4667b;
                iVar.f3583b = i16;
                iVar.f3584c = i11;
                iVar.f3585d = i15;
                iVar.f3586e = false;
                return iVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static i m4664e(h hVar, b bVar, c cVar, c cVar2) {
        if (hVar.m4682b() >= 1 && hVar.m4681a() >= 1) {
            int iM4682b = ((hVar.m4682b() + hVar.m4681a()) + 1) / 2;
            cVar.m4668c(1, hVar.f3578a);
            cVar2.m4668c(1, hVar.f3579b);
            for (int i10 = 0; i10 < iM4682b; i10++) {
                i iVarM4663d = m4663d(hVar, bVar, cVar, cVar2, i10);
                if (iVarM4663d != null) {
                    return iVarM4663d;
                }
                i iVarM4660a = m4660a(hVar, bVar, cVar, cVar2, i10);
                if (iVarM4660a != null) {
                    return iVarM4660a;
                }
            }
        }
        return null;
    }
}
