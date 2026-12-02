package mc;

import androidx.annotation.NonNull;
import id.C6501f;
import id.C6508m;

/* JADX INFO: renamed from: mc.b */
/* JADX INFO: loaded from: classes2.dex */
public class C8018b extends C6501f implements Cloneable {

    /* JADX INFO: renamed from: a */
    public float f30081a;

    /* JADX INFO: renamed from: b */
    public float f30082b;

    /* JADX INFO: renamed from: c */
    public float f30083c;

    /* JADX INFO: renamed from: d */
    public float f30084d;

    /* JADX INFO: renamed from: e */
    public float f30085e;

    /* JADX INFO: renamed from: f */
    public float f30086f;

    @Override // id.C6501f
    /* JADX INFO: renamed from: b */
    public void mo27662b(float f10, float f11, float f12, @NonNull C6508m c6508m) {
        float f13;
        float f14;
        float f15 = this.f30083c;
        if (f15 == 0.0f) {
            c6508m.m27820m(f10, 0.0f);
            return;
        }
        float f16 = ((this.f30082b * 2.0f) + f15) / 2.0f;
        float f17 = f12 * this.f30081a;
        float f18 = f11 + this.f30085e;
        float f19 = (this.f30084d * f12) + ((1.0f - f12) * f16);
        if (f19 / f16 >= 1.0f) {
            c6508m.m27820m(f10, 0.0f);
            return;
        }
        float f20 = this.f30086f;
        float f21 = f20 * f12;
        boolean z10 = f20 == -1.0f || Math.abs((f20 * 2.0f) - f15) < 0.1f;
        if (z10) {
            f13 = f19;
            f14 = 0.0f;
        } else {
            f14 = 1.75f;
            f13 = 0.0f;
        }
        float f22 = f16 + f17;
        float f23 = f13 + f17;
        float fSqrt = (float) Math.sqrt((f22 * f22) - (f23 * f23));
        float f24 = f18 - fSqrt;
        float f25 = f18 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f23));
        float f26 = (90.0f - degrees) + f14;
        c6508m.m27820m(f24, 0.0f);
        float f27 = f24 - f17;
        float f28 = f24 + f17;
        float f29 = f17 * 2.0f;
        c6508m.m27808a(f27, 0.0f, f28, f29, 270.0f, degrees);
        if (z10) {
            c6508m.m27808a(f18 - f16, (-f16) - f13, f18 + f16, f16 - f13, 180.0f - f26, (f26 * 2.0f) - 180.0f);
        } else {
            float f30 = this.f30082b;
            float f31 = f21 * 2.0f;
            float f32 = f30 + f31;
            float f33 = f18 - f16;
            c6508m.m27808a(f33, -(f21 + f30), f32 + f33, f30 + f21, 180.0f - f26, ((f26 * 2.0f) - 180.0f) / 2.0f);
            float f34 = f18 + f16;
            float f35 = this.f30082b;
            c6508m.m27820m(f34 - ((f35 / 2.0f) + f21), f35 + f21);
            float f36 = this.f30082b;
            c6508m.m27808a(f34 - (f31 + f36), -(f21 + f36), f34, f36 + f21, 90.0f, f26 - 90.0f);
        }
        c6508m.m27808a(f25 - f17, 0.0f, f25 + f17, f29, 270.0f - degrees, degrees);
        c6508m.m27820m(f10, 0.0f);
    }

    /* JADX INFO: renamed from: c */
    public float m32642c() {
        return this.f30084d;
    }

    /* JADX INFO: renamed from: e */
    public float m32643e() {
        return this.f30086f;
    }

    /* JADX INFO: renamed from: f */
    public float m32644f() {
        return this.f30082b;
    }

    /* JADX INFO: renamed from: i */
    public float m32645i() {
        return this.f30081a;
    }

    /* JADX INFO: renamed from: k */
    public float m32646k() {
        return this.f30083c;
    }

    /* JADX INFO: renamed from: l */
    public void m32647l(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f30084d = f10;
    }

    /* JADX INFO: renamed from: o */
    public void m32648o(float f10) {
        this.f30086f = f10;
    }

    /* JADX INFO: renamed from: p */
    public void m32649p(float f10) {
        this.f30082b = f10;
    }

    /* JADX INFO: renamed from: q */
    public void m32650q(float f10) {
        this.f30081a = f10;
    }

    /* JADX INFO: renamed from: r */
    public void m32651r(float f10) {
        this.f30083c = f10;
    }

    /* JADX INFO: renamed from: s */
    public void m32652s(float f10) {
        this.f30085e = f10;
    }
}
