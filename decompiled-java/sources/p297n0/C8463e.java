package p297n0;

import android.util.Range;
import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.C0685d0;
import p144g0.InterfaceC5588z2;
import p353p0.C9831m;
import p353p0.C9842x;
import p433s0.AbstractC10860h;
import p435s2.C10875a;
import p446t.InterfaceC11160a;

/* JADX INFO: renamed from: n0.e */
/* JADX INFO: loaded from: classes.dex */
public class C8463e extends C8460d2 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC8520o0 f32364b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8533q3 f32365c;

    /* JADX INFO: renamed from: d */
    public boolean f32366d;

    /* JADX INFO: renamed from: e */
    public boolean f32367e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC8482h0 f32368f;

    /* JADX INFO: renamed from: g */
    public AbstractC0676a0<InterfaceC5588z2> f32369g;

    public C8463e(InterfaceC8520o0 interfaceC8520o0, InterfaceC8482h0 interfaceC8482h0) {
        super(interfaceC8520o0);
        this.f32366d = false;
        this.f32367e = false;
        this.f32369g = null;
        this.f32364b = interfaceC8520o0;
        this.f32368f = interfaceC8482h0;
        this.f32365c = interfaceC8482h0.m34853w(null);
        m34785H(interfaceC8482h0.m34848U());
        m34784G(interfaceC8482h0.m34850c0());
    }

    /* JADX INFO: renamed from: D */
    public static float m34780D(float f10, float f11, float f12) {
        if (f12 == f11) {
            return 0.0f;
        }
        if (f10 == f12) {
            return 1.0f;
        }
        if (f10 == f11) {
            return 0.0f;
        }
        float f13 = 1.0f / f11;
        return ((1.0f / f10) - f13) / ((1.0f / f12) - f13);
    }

    /* JADX INFO: renamed from: F */
    public static float m34781F(float f10, float f11, float f12) {
        if (f10 == 1.0f) {
            return f12;
        }
        if (f10 == 0.0f) {
            return f11;
        }
        double d10 = 1.0f / f11;
        return (float) C10875a.m42895a(1.0d / (d10 + ((((double) (1.0f / f12)) - d10) * ((double) f10))), f11, f12);
    }

    /* JADX INFO: renamed from: C */
    public InterfaceC8482h0 m34782C() {
        return this.f32368f;
    }

    /* JADX INFO: renamed from: E */
    public InterfaceC8533q3 m34783E() {
        return this.f32365c;
    }

    /* JADX INFO: renamed from: G */
    public void m34784G(boolean z10) {
        this.f32367e = z10;
    }

    /* JADX INFO: renamed from: H */
    public void m34785H(boolean z10) {
        this.f32366d = z10;
    }

    @Override // p297n0.C8460d2, p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: o */
    public boolean mo34766o() {
        int[] iArrM35101m;
        InterfaceC8533q3 interfaceC8533q3 = this.f32365c;
        if (interfaceC8533q3 == null || (iArrM35101m = interfaceC8533q3.m35101m()) == null) {
            return super.mo34766o();
        }
        for (int i10 : iArrM35101m) {
            if (i10 == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // p297n0.C8460d2, p144g0.InterfaceC5561t
    /* JADX INFO: renamed from: p */
    public AbstractC0676a0<Integer> mo25312p() {
        return !C9842x.m39371b(this.f32365c, 6) ? new C0685d0(0) : this.f32364b.mo25312p();
    }

    @Override // p297n0.C8460d2, p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: q */
    public InterfaceC8520o0 mo34767q() {
        return this.f32364b;
    }

    @Override // p297n0.C8460d2, p144g0.InterfaceC5561t
    /* JADX INFO: renamed from: z */
    public AbstractC0676a0<InterfaceC5588z2> mo25314z() {
        if (!C9842x.m39371b(this.f32365c, 0)) {
            return new C0685d0(AbstractC10860h.m42840e(1.0f, 1.0f, 1.0f, 0.0f));
        }
        if (this.f32365c != null) {
            InterfaceC5588z2 interfaceC5588z2Mo3592f = this.f32364b.mo25314z().mo3592f();
            final Range<Float> rangeM35098j = this.f32365c.m35098j();
            if (rangeM35098j != null && (((Float) rangeM35098j.getLower()).floatValue() != interfaceC5588z2Mo3592f.mo25490c() || ((Float) rangeM35098j.getUpper()).floatValue() != interfaceC5588z2Mo3592f.mo25488a())) {
                if (this.f32369g == null) {
                    this.f32369g = C9831m.m39352a(this.f32364b.mo25314z(), new InterfaceC11160a() { // from class: n0.d
                        @Override // p446t.InterfaceC11160a
                        public final Object apply(Object obj) {
                            Range range = rangeM35098j;
                            InterfaceC5588z2 interfaceC5588z2 = (InterfaceC5588z2) obj;
                            return AbstractC10860h.m42840e(interfaceC5588z2.mo25491d(), ((Float) range.getUpper()).floatValue(), ((Float) range.getLower()).floatValue(), C8463e.m34780D(interfaceC5588z2.mo25491d(), ((Float) range.getLower()).floatValue(), ((Float) range.getUpper()).floatValue()));
                        }
                    });
                }
                return this.f32369g;
            }
        }
        return this.f32364b.mo25314z();
    }
}
