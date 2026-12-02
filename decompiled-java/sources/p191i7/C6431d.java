package p191i7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p151g7.C5731h0;
import p151g7.C5732i;
import p212j7.AbstractC6735a;
import p212j7.C6750p;
import p289m7.C7894e;
import p289m7.InterfaceC7895f;
import p304n7.C8647n;
import p327o7.C9117q;
import p327o7.InterfaceC9103c;
import p360p7.AbstractC9967b;
import p454t7.C11193b;
import p454t7.C11203l;
import p472u7.C11672c;

/* JADX INFO: renamed from: i7.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6431d implements InterfaceC6432e, InterfaceC6440m, AbstractC6735a.b, InterfaceC7895f {

    /* JADX INFO: renamed from: a */
    public final C11203l.a f24894a;

    /* JADX INFO: renamed from: b */
    public final RectF f24895b;

    /* JADX INFO: renamed from: c */
    public final C11203l f24896c;

    /* JADX INFO: renamed from: d */
    public final Matrix f24897d;

    /* JADX INFO: renamed from: e */
    public final Path f24898e;

    /* JADX INFO: renamed from: f */
    public final RectF f24899f;

    /* JADX INFO: renamed from: g */
    public final String f24900g;

    /* JADX INFO: renamed from: h */
    public final boolean f24901h;

    /* JADX INFO: renamed from: i */
    public final List<InterfaceC6430c> f24902i;

    /* JADX INFO: renamed from: j */
    public final C5731h0 f24903j;

    /* JADX INFO: renamed from: k */
    public List<InterfaceC6440m> f24904k;

    /* JADX INFO: renamed from: l */
    public C6750p f24905l;

    public C6431d(C5731h0 c5731h0, AbstractC9967b abstractC9967b, C9117q c9117q, C5732i c5732i) {
        this(c5731h0, abstractC9967b, c9117q.m37365c(), c9117q.m37366d(), m27558h(c5731h0, c5732i, abstractC9967b, c9117q.m37364b()), m27559j(c9117q.m37364b()));
    }

    /* JADX INFO: renamed from: h */
    public static List<InterfaceC6430c> m27558h(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b, List<InterfaceC9103c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC6430c interfaceC6430cMo35571a = list.get(i10).mo35571a(c5731h0, c5732i, abstractC9967b);
            if (interfaceC6430cMo35571a != null) {
                arrayList.add(interfaceC6430cMo35571a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static C8647n m27559j(List<InterfaceC9103c> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC9103c interfaceC9103c = list.get(i10);
            if (interfaceC9103c instanceof C8647n) {
                return (C8647n) interfaceC9103c;
            }
        }
        return null;
    }

    @Override // p212j7.AbstractC6735a.b
    /* JADX INFO: renamed from: a */
    public void mo27546a() {
        this.f24903j.invalidateSelf();
    }

    @Override // p191i7.InterfaceC6430c
    /* JADX INFO: renamed from: b */
    public void mo27547b(List<InterfaceC6430c> list, List<InterfaceC6430c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f24902i.size());
        arrayList.addAll(list);
        for (int size = this.f24902i.size() - 1; size >= 0; size--) {
            InterfaceC6430c interfaceC6430c = this.f24902i.get(size);
            interfaceC6430c.mo27547b(arrayList, this.f24902i.subList(0, size));
            arrayList.add(interfaceC6430c);
        }
    }

    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: c */
    public void mo27548c(C7894e c7894e, int i10, List<C7894e> list, C7894e c7894e2) {
        if (c7894e.m32394g(getName(), i10) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                c7894e2 = c7894e2.m32388a(getName());
                if (c7894e.m32390c(getName(), i10)) {
                    list.add(c7894e2.m32396i(this));
                }
            }
            if (c7894e.m32395h(getName(), i10)) {
                int iM32392e = i10 + c7894e.m32392e(getName(), i10);
                for (int i11 = 0; i11 < this.f24902i.size(); i11++) {
                    InterfaceC6430c interfaceC6430c = this.f24902i.get(i11);
                    if (interfaceC6430c instanceof InterfaceC7895f) {
                        ((InterfaceC7895f) interfaceC6430c).mo27548c(c7894e, iM32392e, list, c7894e2);
                    }
                }
            }
        }
    }

    @Override // p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: d */
    public void mo27549d(Canvas canvas, Matrix matrix, int i10, C11193b c11193b) {
        if (this.f24901h) {
            return;
        }
        this.f24897d.set(matrix);
        C6750p c6750p = this.f24905l;
        if (c6750p != null) {
            this.f24897d.preConcat(c6750p.m28664f());
            i10 = (int) (((((this.f24905l.m28666h() == null ? 100 : this.f24905l.m28666h().mo28610h().intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean z10 = (this.f24903j.m25823f0() && m27563n() && i10 != 255) || (c11193b != null && this.f24903j.m25824g0() && m27563n());
        int i11 = z10 ? 255 : i10;
        if (z10) {
            this.f24895b.set(0.0f, 0.0f, 0.0f, 0.0f);
            mo27551g(this.f24895b, matrix, true);
            C11203l.a aVar = this.f24894a;
            aVar.f41532a = i10;
            if (c11193b != null) {
                c11193b.m44040b(aVar);
                c11193b = null;
            } else {
                aVar.f41535d = null;
            }
            canvas = this.f24896c.m44107j(canvas, this.f24895b, this.f24894a);
        } else if (c11193b != null) {
            C11193b c11193b2 = new C11193b(c11193b);
            c11193b2.m44047i(i11);
            c11193b = c11193b2;
        }
        for (int size = this.f24902i.size() - 1; size >= 0; size--) {
            InterfaceC6430c interfaceC6430c = this.f24902i.get(size);
            if (interfaceC6430c instanceof InterfaceC6432e) {
                ((InterfaceC6432e) interfaceC6430c).mo27549d(canvas, this.f24897d, i11, c11193b);
            }
        }
        if (z10) {
            this.f24896c.m44102e();
        }
    }

    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        C6750p c6750p = this.f24905l;
        if (c6750p != null) {
            c6750p.m28661c(t8, c11672c);
        }
    }

    @Override // p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: g */
    public void mo27551g(RectF rectF, Matrix matrix, boolean z10) {
        this.f24897d.set(matrix);
        C6750p c6750p = this.f24905l;
        if (c6750p != null) {
            this.f24897d.preConcat(c6750p.m28664f());
        }
        this.f24899f.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f24902i.size() - 1; size >= 0; size--) {
            InterfaceC6430c interfaceC6430c = this.f24902i.get(size);
            if (interfaceC6430c instanceof InterfaceC6432e) {
                ((InterfaceC6432e) interfaceC6430c).mo27551g(this.f24899f, this.f24897d, z10);
                rectF.union(this.f24899f);
            }
        }
    }

    @Override // p191i7.InterfaceC6430c
    public String getName() {
        return this.f24900g;
    }

    /* JADX INFO: renamed from: k */
    public List<InterfaceC6430c> m27560k() {
        return this.f24902i;
    }

    /* JADX INFO: renamed from: l */
    public List<InterfaceC6440m> m27561l() {
        if (this.f24904k == null) {
            this.f24904k = new ArrayList();
            for (int i10 = 0; i10 < this.f24902i.size(); i10++) {
                InterfaceC6430c interfaceC6430c = this.f24902i.get(i10);
                if (interfaceC6430c instanceof InterfaceC6440m) {
                    this.f24904k.add((InterfaceC6440m) interfaceC6430c);
                }
            }
        }
        return this.f24904k;
    }

    /* JADX INFO: renamed from: m */
    public Matrix m27562m() {
        C6750p c6750p = this.f24905l;
        if (c6750p != null) {
            return c6750p.m28664f();
        }
        this.f24897d.reset();
        return this.f24897d;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m27563n() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f24902i.size(); i11++) {
            if ((this.f24902i.get(i11) instanceof InterfaceC6432e) && (i10 = i10 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // p191i7.InterfaceC6440m
    /* JADX INFO: renamed from: x */
    public Path mo27564x() {
        this.f24897d.reset();
        C6750p c6750p = this.f24905l;
        if (c6750p != null) {
            this.f24897d.set(c6750p.m28664f());
        }
        this.f24898e.reset();
        if (this.f24901h) {
            return this.f24898e;
        }
        for (int size = this.f24902i.size() - 1; size >= 0; size--) {
            InterfaceC6430c interfaceC6430c = this.f24902i.get(size);
            if (interfaceC6430c instanceof InterfaceC6440m) {
                this.f24898e.addPath(((InterfaceC6440m) interfaceC6430c).mo27564x(), this.f24897d);
            }
        }
        return this.f24898e;
    }

    public C6431d(C5731h0 c5731h0, AbstractC9967b abstractC9967b, String str, boolean z10, List<InterfaceC6430c> list, C8647n c8647n) {
        this.f24894a = new C11203l.a();
        this.f24895b = new RectF();
        this.f24896c = new C11203l();
        this.f24897d = new Matrix();
        this.f24898e = new Path();
        this.f24899f = new RectF();
        this.f24900g = str;
        this.f24903j = c5731h0;
        this.f24901h = z10;
        this.f24902i = list;
        if (c8647n != null) {
            C6750p c6750pM35572b = c8647n.m35572b();
            this.f24905l = c6750pM35572b;
            c6750pM35572b.m28659a(abstractC9967b);
            this.f24905l.m28660b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC6430c interfaceC6430c = list.get(size);
            if (interfaceC6430c instanceof InterfaceC6437j) {
                arrayList.add((InterfaceC6437j) interfaceC6430c);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((InterfaceC6437j) arrayList.get(size2)).mo27574h(list.listIterator(list.size()));
        }
    }
}
