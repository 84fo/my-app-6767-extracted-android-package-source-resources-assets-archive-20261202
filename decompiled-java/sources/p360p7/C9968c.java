package p360p7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p151g7.C5724e;
import p151g7.C5731h0;
import p151g7.C5732i;
import p151g7.InterfaceC5745o0;
import p212j7.AbstractC6735a;
import p212j7.C6737c;
import p212j7.C6738d;
import p212j7.C6751q;
import p289m7.C7894e;
import p304n7.C8635b;
import p454t7.C11193b;
import p454t7.C11203l;
import p472u7.C11672c;
import p519w1.C12402g;

/* JADX INFO: renamed from: p7.c */
/* JADX INFO: loaded from: classes3.dex */
public class C9968c extends AbstractC9967b {

    /* JADX INFO: renamed from: E */
    public AbstractC6735a<Float, Float> f37522E;

    /* JADX INFO: renamed from: F */
    public final List<AbstractC9967b> f37523F;

    /* JADX INFO: renamed from: G */
    public final RectF f37524G;

    /* JADX INFO: renamed from: H */
    public final RectF f37525H;

    /* JADX INFO: renamed from: I */
    public final RectF f37526I;

    /* JADX INFO: renamed from: J */
    public final C11203l f37527J;

    /* JADX INFO: renamed from: K */
    public final C11203l.a f37528K;

    /* JADX INFO: renamed from: L */
    public float f37529L;

    /* JADX INFO: renamed from: M */
    public boolean f37530M;

    /* JADX INFO: renamed from: N */
    public C6737c f37531N;

    /* JADX INFO: renamed from: p7.c$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37532a;

        static {
            int[] iArr = new int[C9970e.b.values().length];
            f37532a = iArr;
            try {
                iArr[C9970e.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37532a[C9970e.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C9968c(C5731h0 c5731h0, C9970e c9970e, List<C9970e> list, C5732i c5732i) {
        int i10;
        AbstractC9967b abstractC9967b;
        super(c5731h0, c9970e);
        this.f37523F = new ArrayList();
        this.f37524G = new RectF();
        this.f37525H = new RectF();
        this.f37526I = new RectF();
        this.f37527J = new C11203l();
        this.f37528K = new C11203l.a();
        this.f37530M = true;
        C8635b c8635bM39848v = c9970e.m39848v();
        if (c8635bM39848v != null) {
            C6738d c6738dMo35562a = c8635bM39848v.mo35562a();
            this.f37522E = c6738dMo35562a;
            m39809j(c6738dMo35562a);
            this.f37522E.m28603a(this);
        } else {
            this.f37522E = null;
        }
        C12402g c12402g = new C12402g(c5732i.m25865k().size());
        int size = list.size() - 1;
        AbstractC9967b abstractC9967b2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            C9970e c9970e2 = list.get(size);
            AbstractC9967b abstractC9967bM39792v = AbstractC9967b.m39792v(this, c9970e2, c5731h0, c5732i);
            if (abstractC9967bM39792v != null) {
                c12402g.m47884k(abstractC9967bM39792v.m39794B().m39831e(), abstractC9967bM39792v);
                if (abstractC9967b2 != null) {
                    abstractC9967b2.m39803K(abstractC9967bM39792v);
                    abstractC9967b2 = null;
                } else {
                    this.f37523F.add(0, abstractC9967bM39792v);
                    int i11 = a.f37532a[c9970e2.m39835i().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        abstractC9967b2 = abstractC9967bM39792v;
                    }
                }
            }
            size--;
        }
        for (i10 = 0; i10 < c12402g.m47887p(); i10++) {
            AbstractC9967b abstractC9967b3 = (AbstractC9967b) c12402g.m47881e(c12402g.m47883i(i10));
            if (abstractC9967b3 != null && (abstractC9967b = (AbstractC9967b) c12402g.m47881e(abstractC9967b3.m39794B().m39837k())) != null) {
                abstractC9967b3.m39805M(abstractC9967b);
            }
        }
        if (m39793A() != null) {
            this.f37531N = new C6737c(this, this, m39793A());
        }
    }

    @Override // p360p7.AbstractC9967b
    /* JADX INFO: renamed from: J */
    public void mo39802J(C7894e c7894e, int i10, List<C7894e> list, C7894e c7894e2) {
        for (int i11 = 0; i11 < this.f37523F.size(); i11++) {
            this.f37523F.get(i11).mo27548c(c7894e, i10, list, c7894e2);
        }
    }

    @Override // p360p7.AbstractC9967b
    /* JADX INFO: renamed from: L */
    public void mo39804L(boolean z10) {
        super.mo39804L(z10);
        Iterator<AbstractC9967b> it = this.f37523F.iterator();
        while (it.hasNext()) {
            it.next().mo39804L(z10);
        }
    }

    @Override // p360p7.AbstractC9967b
    /* JADX INFO: renamed from: N */
    public void mo39806N(float f10) {
        if (C5724e.m25749h()) {
            C5724e.m25743b("CompositionLayer#setProgress");
        }
        this.f37529L = f10;
        super.mo39806N(f10);
        if (this.f37522E != null) {
            f10 = ((this.f37522E.mo28610h().floatValue() * this.f37510q.m39829c().m25863i()) - this.f37510q.m39829c().m25870p()) / (this.f37509p.m25786J().m25859e() + 0.01f);
        }
        if (this.f37522E == null) {
            f10 -= this.f37510q.m39845s();
        }
        if (this.f37510q.m39849w() != 0.0f && !"__container".equals(this.f37510q.m39836j())) {
            f10 /= this.f37510q.m39849w();
        }
        for (int size = this.f37523F.size() - 1; size >= 0; size--) {
            this.f37523F.get(size).mo39806N(f10);
        }
        if (C5724e.m25749h()) {
            C5724e.m25744c("CompositionLayer#setProgress");
        }
    }

    /* JADX INFO: renamed from: Q */
    public float m39824Q() {
        return this.f37529L;
    }

    /* JADX INFO: renamed from: R */
    public void m39825R(boolean z10) {
        this.f37530M = z10;
    }

    @Override // p360p7.AbstractC9967b, p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        C6737c c6737c;
        C6737c c6737c2;
        C6737c c6737c3;
        C6737c c6737c4;
        C6737c c6737c5;
        super.mo27550e(t8, c11672c);
        if (t8 == InterfaceC5745o0.f22705E) {
            if (c11672c == null) {
                AbstractC6735a<Float, Float> abstractC6735a = this.f37522E;
                if (abstractC6735a != null) {
                    abstractC6735a.m28617o(null);
                    return;
                }
                return;
            }
            C6751q c6751q = new C6751q(c11672c);
            this.f37522E = c6751q;
            c6751q.m28603a(this);
            m39809j(this.f37522E);
            return;
        }
        if (t8 == InterfaceC5745o0.f22721e && (c6737c5 = this.f37531N) != null) {
            c6737c5.m28629c(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22707G && (c6737c4 = this.f37531N) != null) {
            c6737c4.m28632f(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22708H && (c6737c3 = this.f37531N) != null) {
            c6737c3.m28630d(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22709I && (c6737c2 = this.f37531N) != null) {
            c6737c2.m28631e(c11672c);
        } else {
            if (t8 != InterfaceC5745o0.f22710J || (c6737c = this.f37531N) == null) {
                return;
            }
            c6737c.m28633g(c11672c);
        }
    }

    @Override // p360p7.AbstractC9967b, p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: g */
    public void mo27551g(RectF rectF, Matrix matrix, boolean z10) {
        super.mo27551g(rectF, matrix, z10);
        for (int size = this.f37523F.size() - 1; size >= 0; size--) {
            this.f37524G.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f37523F.get(size).mo27551g(this.f37524G, this.f37508o, true);
            rectF.union(this.f37524G);
        }
    }

    @Override // p360p7.AbstractC9967b
    /* JADX INFO: renamed from: u */
    public void mo39820u(Canvas canvas, Matrix matrix, int i10, C11193b c11193b) {
        Canvas canvasM44107j;
        if (C5724e.m25749h()) {
            C5724e.m25743b("CompositionLayer#draw");
        }
        boolean z10 = false;
        boolean z11 = (c11193b == null && this.f37531N == null) ? false : true;
        if ((this.f37509p.m25823f0() && this.f37523F.size() > 1 && i10 != 255) || (z11 && this.f37509p.m25824g0())) {
            z10 = true;
        }
        int i11 = z10 ? 255 : i10;
        C6737c c6737c = this.f37531N;
        if (c6737c != null) {
            c11193b = c6737c.m28628b(matrix, i11);
        }
        if (this.f37530M || !"__container".equals(this.f37510q.m39836j())) {
            this.f37525H.set(0.0f, 0.0f, this.f37510q.m39839m(), this.f37510q.m39838l());
            matrix.mapRect(this.f37525H);
        } else {
            this.f37525H.setEmpty();
            Iterator<AbstractC9967b> it = this.f37523F.iterator();
            while (it.hasNext()) {
                it.next().mo27551g(this.f37526I, matrix, true);
                this.f37525H.union(this.f37526I);
            }
        }
        if (z10) {
            this.f37528K.m44113f();
            C11203l.a aVar = this.f37528K;
            aVar.f41532a = i10;
            if (c11193b != null) {
                c11193b.m44040b(aVar);
                c11193b = null;
            }
            canvasM44107j = this.f37527J.m44107j(canvas, this.f37525H, this.f37528K);
        } else {
            canvasM44107j = canvas;
        }
        canvas.save();
        if (canvas.clipRect(this.f37525H)) {
            for (int size = this.f37523F.size() - 1; size >= 0; size--) {
                this.f37523F.get(size).mo27549d(canvasM44107j, matrix, i11, c11193b);
            }
        }
        if (z10) {
            this.f37527J.m44102e();
        }
        canvas.restore();
        if (C5724e.m25749h()) {
            C5724e.m25744c("CompositionLayer#draw");
        }
    }
}
