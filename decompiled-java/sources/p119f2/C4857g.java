package p119f2;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import p003a2.AbstractC0056a;
import p003a2.C0057b;
import p003a2.C0058c;
import p092e2.AbstractC4008b;
import p092e2.AbstractC4009c;
import p092e2.AbstractC4010d;
import p092e2.C4007a;

/* JADX INFO: renamed from: f2.g */
/* JADX INFO: loaded from: classes.dex */
public class C4857g {

    /* JADX INFO: renamed from: a */
    public boolean f19511a;

    /* JADX INFO: renamed from: b */
    public C4861k f19512b;

    /* JADX INFO: renamed from: c */
    public C4861k f19513c;

    /* JADX INFO: renamed from: d */
    public C4856f f19514d;

    /* JADX INFO: renamed from: e */
    public C4856f f19515e;

    /* JADX INFO: renamed from: f */
    public AbstractC0056a[] f19516f;

    /* JADX INFO: renamed from: g */
    public AbstractC0056a f19517g;

    /* JADX INFO: renamed from: h */
    public float f19518h;

    /* JADX INFO: renamed from: i */
    public float f19519i;

    /* JADX INFO: renamed from: j */
    public int[] f19520j;

    /* JADX INFO: renamed from: k */
    public double[] f19521k;

    /* JADX INFO: renamed from: l */
    public double[] f19522l;

    /* JADX INFO: renamed from: m */
    public String[] f19523m;

    /* JADX INFO: renamed from: n */
    public float[] f19524n;

    /* JADX INFO: renamed from: o */
    public ArrayList<C4861k> f19525o;

    /* JADX INFO: renamed from: p */
    public HashMap<String, AbstractC4010d> f19526p;

    /* JADX INFO: renamed from: q */
    public HashMap<String, AbstractC4009c> f19527q;

    /* JADX INFO: renamed from: r */
    public HashMap<String, AbstractC4008b> f19528r;

    /* JADX INFO: renamed from: s */
    public C4855e[] f19529s;

    /* JADX INFO: renamed from: t */
    public int f19530t;

    /* JADX INFO: renamed from: u */
    public View f19531u;

    /* JADX INFO: renamed from: v */
    public int f19532v;

    /* JADX INFO: renamed from: w */
    public float f19533w;

    /* JADX INFO: renamed from: x */
    public Interpolator f19534x;

    /* JADX INFO: renamed from: y */
    public boolean f19535y;

    /* JADX INFO: renamed from: a */
    public final float m23028a(float f10, float[] fArr) {
        float f11 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f12 = this.f19519i;
            if (f12 != 1.0d) {
                float f13 = this.f19518h;
                if (f10 < f13) {
                    f10 = 0.0f;
                }
                if (f10 > f13 && f10 < 1.0d) {
                    f10 = Math.min((f10 - f13) * f12, 1.0f);
                }
            }
        }
        C0057b c0057b = this.f19512b.f19602a;
        ArrayList<C4861k> arrayList = this.f19525o;
        int size = arrayList.size();
        float f14 = Float.NaN;
        int i10 = 0;
        while (i10 < size) {
            C4861k c4861k = arrayList.get(i10);
            i10++;
            C4861k c4861k2 = c4861k;
            C0057b c0057b2 = c4861k2.f19602a;
            if (c0057b2 != null) {
                float f15 = c4861k2.f19604c;
                if (f15 < f10) {
                    c0057b = c0057b2;
                    f11 = f15;
                } else if (Float.isNaN(f14)) {
                    f14 = c4861k2.f19604c;
                }
            }
        }
        if (c0057b != null) {
            float f16 = (Float.isNaN(f14) ? 1.0f : f14) - f11;
            double d10 = (f10 - f11) / f16;
            f10 = (((float) c0057b.m126a(d10)) * f16) + f11;
            if (fArr != null) {
                fArr[0] = (float) c0057b.m127b(d10);
            }
        }
        return f10;
    }

    /* JADX INFO: renamed from: b */
    public void m23029b(double d10, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f19516f[0].m123a(d10, dArr);
        this.f19516f[0].m125c(d10, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f19512b.m23067b(d10, this.f19520j, dArr, fArr, dArr2, fArr2);
    }

    /* JADX INFO: renamed from: c */
    public boolean m23030c(View view, float f10, long j10, C0058c c0058c) {
        boolean z10;
        View view2;
        View view3 = view;
        float fM23028a = m23028a(f10, null);
        int i10 = this.f19532v;
        if (i10 != AbstractC4854d.f19508a) {
            float f11 = 1.0f / i10;
            float fFloor = ((float) Math.floor(fM23028a / f11)) * f11;
            float f12 = (fM23028a % f11) / f11;
            if (!Float.isNaN(this.f19533w)) {
                f12 = (f12 + this.f19533w) % 1.0f;
            }
            Interpolator interpolator = this.f19534x;
            fM23028a = ((interpolator != null ? interpolator.getInterpolation(f12) : ((double) f12) > 0.5d ? 1.0f : 0.0f) * f11) + fFloor;
        }
        float f13 = fM23028a;
        HashMap<String, AbstractC4009c> map = this.f19527q;
        if (map != null) {
            Iterator<AbstractC4009c> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().m20274a(view3, f13);
            }
        }
        HashMap<String, AbstractC4010d> map2 = this.f19526p;
        if (map2 != null) {
            boolean zM20276a = false;
            for (AbstractC4010d abstractC4010d : map2.values()) {
                if (!(abstractC4010d instanceof AbstractC4010d.a)) {
                    zM20276a |= abstractC4010d.m20276a(view3, f13, j10, c0058c);
                    view3 = view;
                }
            }
            z10 = zM20276a;
        } else {
            z10 = false;
        }
        AbstractC0056a[] abstractC0056aArr = this.f19516f;
        if (abstractC0056aArr != null) {
            double d10 = f13;
            abstractC0056aArr[0].m123a(d10, this.f19521k);
            this.f19516f[0].m125c(d10, this.f19522l);
            if (this.f19535y) {
                view2 = view;
            } else {
                this.f19512b.m23068c(f13, view, this.f19520j, this.f19521k, this.f19522l, null, this.f19511a);
                f13 = f13;
                view2 = view;
                this.f19511a = false;
            }
            if (this.f19530t != AbstractC4854d.f19508a) {
                if (this.f19531u == null) {
                    this.f19531u = ((View) view2.getParent()).findViewById(this.f19530t);
                }
                View view4 = this.f19531u;
                if (view4 != null) {
                    float top = (view4.getTop() + this.f19531u.getBottom()) / 2.0f;
                    float left = (this.f19531u.getLeft() + this.f19531u.getRight()) / 2.0f;
                    if (view2.getRight() - view2.getLeft() > 0 && view2.getBottom() - view2.getTop() > 0) {
                        float left2 = left - view2.getLeft();
                        float top2 = top - view2.getTop();
                        view2.setPivotX(left2);
                        view2.setPivotY(top2);
                    }
                }
            }
            HashMap<String, AbstractC4009c> map3 = this.f19527q;
            if (map3 != null) {
                for (AbstractC4009c abstractC4009c : map3.values()) {
                    if (abstractC4009c instanceof AbstractC4009c.a) {
                        double[] dArr = this.f19522l;
                        if (dArr.length > 1) {
                            ((AbstractC4009c.a) abstractC4009c).m20275b(view2, f13, dArr[0], dArr[1]);
                        }
                    }
                }
            }
            int i11 = 1;
            while (true) {
                AbstractC0056a[] abstractC0056aArr2 = this.f19516f;
                if (i11 >= abstractC0056aArr2.length) {
                    break;
                }
                abstractC0056aArr2[i11].m124b(d10, this.f19524n);
                C4007a.m20271b(this.f19512b.f19616o.get(this.f19523m[i11 - 1]), view2, this.f19524n);
                i11++;
            }
            C4856f c4856f = this.f19514d;
            if (c4856f.f19509a == 0) {
                if (f13 <= 0.0f) {
                    view2.setVisibility(c4856f.f19510b);
                } else if (f13 >= 1.0f) {
                    view2.setVisibility(this.f19515e.f19510b);
                } else if (this.f19515e.f19510b != c4856f.f19510b) {
                    view2.setVisibility(0);
                }
            }
            if (this.f19529s != null) {
                int i12 = 0;
                while (true) {
                    C4855e[] c4855eArr = this.f19529s;
                    if (i12 >= c4855eArr.length) {
                        break;
                    }
                    c4855eArr[i12].m23027a(f13, view2);
                    i12++;
                }
            }
        } else {
            view2 = view;
            C4861k c4861k = this.f19512b;
            float f14 = c4861k.f19606e;
            C4861k c4861k2 = this.f19513c;
            float f15 = f14 + ((c4861k2.f19606e - f14) * f13);
            float f16 = c4861k.f19607f;
            float f17 = f16 + ((c4861k2.f19607f - f16) * f13);
            float f18 = c4861k.f19608g;
            float f19 = c4861k2.f19608g;
            float f20 = c4861k.f19609h;
            float f21 = c4861k2.f19609h;
            float f22 = f15 + 0.5f;
            int i13 = (int) f22;
            float f23 = f17 + 0.5f;
            int i14 = (int) f23;
            int i15 = (int) (f22 + ((f19 - f18) * f13) + f18);
            int i16 = (int) (f23 + ((f21 - f20) * f13) + f20);
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            if (f19 != f18 || f21 != f20 || this.f19511a) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i17, 1073741824), View.MeasureSpec.makeMeasureSpec(i18, 1073741824));
                this.f19511a = false;
            }
            view2.layout(i13, i14, i15, i16);
        }
        HashMap<String, AbstractC4008b> map4 = this.f19528r;
        if (map4 != null) {
            for (AbstractC4008b abstractC4008b : map4.values()) {
                if (abstractC4008b instanceof AbstractC4008b.a) {
                    double[] dArr2 = this.f19522l;
                    ((AbstractC4008b.a) abstractC4008b).m20273b(view2, f13, dArr2[0], dArr2[1]);
                } else {
                    abstractC4008b.m20272a(view2, f13);
                }
            }
        }
        return z10;
    }

    public String toString() {
        return " start: x: " + this.f19512b.f19606e + " y: " + this.f19512b.f19607f + " end: x: " + this.f19513c.f19606e + " y: " + this.f19513c.f19607f;
    }
}
