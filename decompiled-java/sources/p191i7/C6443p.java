package p191i7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p151g7.C5731h0;
import p151g7.InterfaceC5745o0;
import p212j7.AbstractC6735a;
import p212j7.C6738d;
import p212j7.C6750p;
import p289m7.C7894e;
import p327o7.C9113m;
import p360p7.AbstractC9967b;
import p454t7.C11193b;
import p454t7.C11201j;
import p472u7.C11672c;

/* JADX INFO: renamed from: i7.p */
/* JADX INFO: loaded from: classes3.dex */
public class C6443p implements InterfaceC6432e, InterfaceC6440m, InterfaceC6437j, AbstractC6735a.b, InterfaceC6438k {

    /* JADX INFO: renamed from: a */
    public final Matrix f24994a = new Matrix();

    /* JADX INFO: renamed from: b */
    public final Path f24995b = new Path();

    /* JADX INFO: renamed from: c */
    public final C5731h0 f24996c;

    /* JADX INFO: renamed from: d */
    public final AbstractC9967b f24997d;

    /* JADX INFO: renamed from: e */
    public final String f24998e;

    /* JADX INFO: renamed from: f */
    public final boolean f24999f;

    /* JADX INFO: renamed from: g */
    public final AbstractC6735a<Float, Float> f25000g;

    /* JADX INFO: renamed from: h */
    public final AbstractC6735a<Float, Float> f25001h;

    /* JADX INFO: renamed from: i */
    public final C6750p f25002i;

    /* JADX INFO: renamed from: j */
    public C6431d f25003j;

    public C6443p(C5731h0 c5731h0, AbstractC9967b abstractC9967b, C9113m c9113m) {
        this.f24996c = c5731h0;
        this.f24997d = abstractC9967b;
        this.f24998e = c9113m.m37347c();
        this.f24999f = c9113m.m37350f();
        C6738d c6738dMo35562a = c9113m.m37346b().mo35562a();
        this.f25000g = c6738dMo35562a;
        abstractC9967b.m39809j(c6738dMo35562a);
        c6738dMo35562a.m28603a(this);
        C6738d c6738dMo35562a2 = c9113m.m37348d().mo35562a();
        this.f25001h = c6738dMo35562a2;
        abstractC9967b.m39809j(c6738dMo35562a2);
        c6738dMo35562a2.m28603a(this);
        C6750p c6750pM35572b = c9113m.m37349e().m35572b();
        this.f25002i = c6750pM35572b;
        c6750pM35572b.m28659a(abstractC9967b);
        c6750pM35572b.m28660b(this);
    }

    @Override // p212j7.AbstractC6735a.b
    /* JADX INFO: renamed from: a */
    public void mo27546a() {
        this.f24996c.invalidateSelf();
    }

    @Override // p191i7.InterfaceC6430c
    /* JADX INFO: renamed from: b */
    public void mo27547b(List<InterfaceC6430c> list, List<InterfaceC6430c> list2) {
        this.f25003j.mo27547b(list, list2);
    }

    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: c */
    public void mo27548c(C7894e c7894e, int i10, List<C7894e> list, C7894e c7894e2) {
        C11201j.m44096k(c7894e, i10, list, c7894e2, this);
        for (int i11 = 0; i11 < this.f25003j.m27560k().size(); i11++) {
            InterfaceC6430c interfaceC6430c = this.f25003j.m27560k().get(i11);
            if (interfaceC6430c instanceof InterfaceC6438k) {
                C11201j.m44096k(c7894e, i10, list, c7894e2, (InterfaceC6438k) interfaceC6430c);
            }
        }
    }

    @Override // p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: d */
    public void mo27549d(Canvas canvas, Matrix matrix, int i10, C11193b c11193b) {
        float fFloatValue = this.f25000g.mo28610h().floatValue();
        float fFloatValue2 = this.f25001h.mo28610h().floatValue();
        float fFloatValue3 = this.f25002i.m28667i().mo28610h().floatValue() / 100.0f;
        float fFloatValue4 = this.f25002i.m28663e().mo28610h().floatValue() / 100.0f;
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            this.f24994a.set(matrix);
            float f10 = i11;
            this.f24994a.preConcat(this.f25002i.m28665g(f10 + fFloatValue2));
            this.f25003j.mo27549d(canvas, this.f24994a, (int) (i10 * C11201j.m44094i(fFloatValue3, fFloatValue4, f10 / fFloatValue)), c11193b);
        }
    }

    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        if (this.f25002i.m28661c(t8, c11672c)) {
            return;
        }
        if (t8 == InterfaceC5745o0.f22737u) {
            this.f25000g.m28617o(c11672c);
        } else if (t8 == InterfaceC5745o0.f22738v) {
            this.f25001h.m28617o(c11672c);
        }
    }

    @Override // p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: g */
    public void mo27551g(RectF rectF, Matrix matrix, boolean z10) {
        this.f25003j.mo27551g(rectF, matrix, z10);
    }

    @Override // p191i7.InterfaceC6430c
    public String getName() {
        return this.f24998e;
    }

    @Override // p191i7.InterfaceC6437j
    /* JADX INFO: renamed from: h */
    public void mo27574h(ListIterator<InterfaceC6430c> listIterator) {
        if (this.f25003j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f25003j = new C6431d(this.f24996c, this.f24997d, "Repeater", this.f24999f, arrayList, null);
    }

    @Override // p191i7.InterfaceC6440m
    /* JADX INFO: renamed from: x */
    public Path mo27564x() {
        Path pathMo27564x = this.f25003j.mo27564x();
        this.f24995b.reset();
        float fFloatValue = this.f25000g.mo28610h().floatValue();
        float fFloatValue2 = this.f25001h.mo28610h().floatValue();
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            this.f24994a.set(this.f25002i.m28665g(i10 + fFloatValue2));
            this.f24995b.addPath(pathMo27564x, this.f24994a);
        }
        return this.f24995b;
    }
}
