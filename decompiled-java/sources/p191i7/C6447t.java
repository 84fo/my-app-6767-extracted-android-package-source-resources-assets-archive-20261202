package p191i7;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import p151g7.C5731h0;
import p151g7.InterfaceC5745o0;
import p212j7.AbstractC6735a;
import p212j7.C6736b;
import p212j7.C6751q;
import p327o7.C9119s;
import p360p7.AbstractC9967b;
import p454t7.C11193b;
import p472u7.C11672c;

/* JADX INFO: renamed from: i7.t */
/* JADX INFO: loaded from: classes3.dex */
public class C6447t extends AbstractC6428a {

    /* JADX INFO: renamed from: q */
    public final AbstractC9967b f25015q;

    /* JADX INFO: renamed from: r */
    public final String f25016r;

    /* JADX INFO: renamed from: s */
    public final boolean f25017s;

    /* JADX INFO: renamed from: t */
    public final AbstractC6735a<Integer, Integer> f25018t;

    /* JADX INFO: renamed from: u */
    public AbstractC6735a<ColorFilter, ColorFilter> f25019u;

    public C6447t(C5731h0 c5731h0, AbstractC9967b abstractC9967b, C9119s c9119s) {
        super(c5731h0, abstractC9967b, c9119s.m37370b().m37381b(), c9119s.m37373e().m37383b(), c9119s.m37375g(), c9119s.m37377i(), c9119s.m37378j(), c9119s.m37374f(), c9119s.m37372d());
        this.f25015q = abstractC9967b;
        this.f25016r = c9119s.m37376h();
        this.f25017s = c9119s.m37379k();
        AbstractC6735a<Integer, Integer> abstractC6735aMo35562a = c9119s.m37371c().mo35562a();
        this.f25018t = abstractC6735aMo35562a;
        abstractC6735aMo35562a.m28603a(this);
        abstractC9967b.m39809j(abstractC6735aMo35562a);
    }

    @Override // p191i7.AbstractC6428a, p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: d */
    public void mo27549d(Canvas canvas, Matrix matrix, int i10, C11193b c11193b) {
        if (this.f25017s) {
            return;
        }
        this.f24883i.setColor(((C6736b) this.f25018t).m28625r());
        AbstractC6735a<ColorFilter, ColorFilter> abstractC6735a = this.f25019u;
        if (abstractC6735a != null) {
            this.f24883i.setColorFilter(abstractC6735a.mo28610h());
        }
        super.mo27549d(canvas, matrix, i10, c11193b);
    }

    @Override // p191i7.AbstractC6428a, p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        super.mo27550e(t8, c11672c);
        if (t8 == InterfaceC5745o0.f22718b) {
            this.f25018t.m28617o(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22711K) {
            AbstractC6735a<ColorFilter, ColorFilter> abstractC6735a = this.f25019u;
            if (abstractC6735a != null) {
                this.f25015q.m39801I(abstractC6735a);
            }
            if (c11672c == null) {
                this.f25019u = null;
                return;
            }
            C6751q c6751q = new C6751q(c11672c);
            this.f25019u = c6751q;
            c6751q.m28603a(this);
            this.f25015q.m39809j(this.f25018t);
        }
    }

    @Override // p191i7.InterfaceC6430c
    public String getName() {
        return this.f25016r;
    }
}
