package p607z;

import p144g0.InterfaceC5588z2;
import p297n0.C8463e;

/* JADX INFO: renamed from: z.h6 */
/* JADX INFO: loaded from: classes.dex */
public class C13498h6 implements InterfaceC5588z2 {

    /* JADX INFO: renamed from: a */
    public float f49249a;

    /* JADX INFO: renamed from: b */
    public final float f49250b;

    /* JADX INFO: renamed from: c */
    public final float f49251c;

    /* JADX INFO: renamed from: d */
    public float f49252d;

    public C13498h6(float f10, float f11) {
        this.f49250b = f10;
        this.f49251c = f11;
    }

    @Override // p144g0.InterfaceC5588z2
    /* JADX INFO: renamed from: a */
    public float mo25488a() {
        return this.f49250b;
    }

    @Override // p144g0.InterfaceC5588z2
    /* JADX INFO: renamed from: b */
    public float mo25489b() {
        return this.f49252d;
    }

    @Override // p144g0.InterfaceC5588z2
    /* JADX INFO: renamed from: c */
    public float mo25490c() {
        return this.f49251c;
    }

    @Override // p144g0.InterfaceC5588z2
    /* JADX INFO: renamed from: d */
    public float mo25491d() {
        return this.f49249a;
    }

    /* JADX INFO: renamed from: e */
    public void m51438e(float f10) {
        if (f10 <= 1.0f && f10 >= 0.0f) {
            this.f49252d = f10;
            this.f49249a = C8463e.m34781F(f10, this.f49251c, this.f49250b);
        } else {
            throw new IllegalArgumentException("Requested linearZoom " + f10 + " is not within valid range [0..1]");
        }
    }

    /* JADX INFO: renamed from: f */
    public void m51439f(float f10) {
        float f11 = this.f49250b;
        if (f10 <= f11) {
            float f12 = this.f49251c;
            if (f10 >= f12) {
                this.f49249a = f10;
                this.f49252d = C8463e.m34780D(f10, f12, f11);
                return;
            }
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + this.f49251c + " , " + this.f49250b + "]");
    }
}
