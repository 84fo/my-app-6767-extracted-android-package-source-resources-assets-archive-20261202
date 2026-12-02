package p191i7;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p151g7.C5731h0;
import p151g7.InterfaceC5745o0;
import p212j7.AbstractC6735a;
import p212j7.C6747m;
import p289m7.C7894e;
import p327o7.C9118r;
import p327o7.C9120t;
import p360p7.AbstractC9967b;
import p454t7.C11201j;
import p472u7.C11672c;

/* JADX INFO: renamed from: i7.r */
/* JADX INFO: loaded from: classes3.dex */
public class C6445r implements InterfaceC6440m, AbstractC6735a.b, InterfaceC6438k {

    /* JADX INFO: renamed from: b */
    public final String f25009b;

    /* JADX INFO: renamed from: c */
    public final boolean f25010c;

    /* JADX INFO: renamed from: d */
    public final C5731h0 f25011d;

    /* JADX INFO: renamed from: e */
    public final C6747m f25012e;

    /* JADX INFO: renamed from: f */
    public boolean f25013f;

    /* JADX INFO: renamed from: a */
    public final Path f25008a = new Path();

    /* JADX INFO: renamed from: g */
    public final C6429b f25014g = new C6429b();

    public C6445r(C5731h0 c5731h0, AbstractC9967b abstractC9967b, C9118r c9118r) {
        this.f25009b = c9118r.m37367b();
        this.f25010c = c9118r.m37369d();
        this.f25011d = c5731h0;
        C6747m c6747mMo35562a = c9118r.m37368c().mo35562a();
        this.f25012e = c6747mMo35562a;
        abstractC9967b.m39809j(c6747mMo35562a);
        c6747mMo35562a.m28603a(this);
    }

    /* JADX INFO: renamed from: h */
    private void m27587h() {
        this.f25013f = false;
        this.f25011d.invalidateSelf();
    }

    @Override // p212j7.AbstractC6735a.b
    /* JADX INFO: renamed from: a */
    public void mo27546a() {
        m27587h();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0039 A[SYNTHETIC] */
    @Override // p191i7.InterfaceC6430c
    /* JADX INFO: renamed from: b */
    public void mo27547b(List<InterfaceC6430c> list, List<InterfaceC6430c> list2) {
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC6430c interfaceC6430c = list.get(i10);
            if (interfaceC6430c instanceof C6448u) {
                C6448u c6448u = (C6448u) interfaceC6430c;
                if (c6448u.m27592k() == C9120t.a.SIMULTANEOUSLY) {
                    this.f25014g.m27556a(c6448u);
                    c6448u.m27588c(this);
                } else if (!(interfaceC6430c instanceof InterfaceC6446s)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    InterfaceC6446s interfaceC6446s = (InterfaceC6446s) interfaceC6430c;
                    interfaceC6446s.mo27585i(this);
                    arrayList.add(interfaceC6446s);
                }
            } else if (!(interfaceC6430c instanceof InterfaceC6446s)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                InterfaceC6446s interfaceC6446s2 = (InterfaceC6446s) interfaceC6430c;
                interfaceC6446s2.mo27585i(this);
                arrayList.add(interfaceC6446s2);
            }
        }
        this.f25012e.m28651s(arrayList);
    }

    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: c */
    public void mo27548c(C7894e c7894e, int i10, List<C7894e> list, C7894e c7894e2) {
        C11201j.m44096k(c7894e, i10, list, c7894e2, this);
    }

    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        if (t8 == InterfaceC5745o0.f22716P) {
            this.f25012e.m28617o(c11672c);
        }
    }

    @Override // p191i7.InterfaceC6430c
    public String getName() {
        return this.f25009b;
    }

    @Override // p191i7.InterfaceC6440m
    /* JADX INFO: renamed from: x */
    public Path mo27564x() {
        if (this.f25013f && !this.f25012e.m28613k()) {
            return this.f25008a;
        }
        this.f25008a.reset();
        if (this.f25010c) {
            this.f25013f = true;
            return this.f25008a;
        }
        Path pathMo28610h = this.f25012e.mo28610h();
        if (pathMo28610h == null) {
            return this.f25008a;
        }
        this.f25008a.set(pathMo28610h);
        this.f25008a.setFillType(Path.FillType.EVEN_ODD);
        this.f25014g.m27557b(this.f25008a);
        this.f25013f = true;
        return this.f25008a;
    }
}
