package p297n0;

import android.util.Range;
import p144g0.C5534m0;
import p144g0.C5538n0;
import p353p0.C9842x;
import p404r0.C10577n;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: n0.c */
/* JADX INFO: loaded from: classes.dex */
public class C8451c extends C8454c2 {

    /* JADX INFO: renamed from: c */
    public final InterfaceC8505l0 f32335c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8533q3 f32336d;

    public C8451c(InterfaceC8505l0 interfaceC8505l0, InterfaceC8533q3 interfaceC8533q3) {
        super(interfaceC8505l0);
        this.f32335c = interfaceC8505l0;
        this.f32336d = interfaceC8533q3;
    }

    @Override // p297n0.C8454c2, p144g0.InterfaceC5533m
    /* JADX INFO: renamed from: a */
    public InterfaceFutureC10017x<Void> mo25252a(boolean z10) {
        return !C9842x.m39371b(this.f32336d, 6) ? C10577n.m41843n(new IllegalStateException("Torch is not supported")) : this.f32335c.mo25252a(z10);
    }

    @Override // p297n0.C8454c2, p144g0.InterfaceC5533m
    /* JADX INFO: renamed from: e */
    public InterfaceFutureC10017x<Void> mo25253e(float f10) {
        Range<Float> rangeM35098j;
        if (!C9842x.m39371b(this.f32336d, 0)) {
            return C10577n.m41843n(new IllegalStateException("Zoom is not supported"));
        }
        InterfaceC8533q3 interfaceC8533q3 = this.f32336d;
        if (interfaceC8533q3 != null && (rangeM35098j = interfaceC8533q3.m35098j()) != null) {
            if (f10 <= 1.0f && f10 >= 0.0f) {
                return this.f32335c.mo25254g(C8463e.m34781F(f10, ((Float) rangeM35098j.getLower()).floatValue(), ((Float) rangeM35098j.getUpper()).floatValue()));
            }
            return C10577n.m41843n(new IllegalArgumentException("Requested linearZoom " + f10 + " is not within valid range [0..1]"));
        }
        return this.f32335c.mo25253e(f10);
    }

    @Override // p297n0.C8454c2, p144g0.InterfaceC5533m
    /* JADX INFO: renamed from: g */
    public InterfaceFutureC10017x<Void> mo25254g(float f10) {
        Range<Float> rangeM35098j;
        if (!C9842x.m39371b(this.f32336d, 0)) {
            return C10577n.m41843n(new IllegalStateException("Zoom is not supported"));
        }
        InterfaceC8533q3 interfaceC8533q3 = this.f32336d;
        if (interfaceC8533q3 == null || (rangeM35098j = interfaceC8533q3.m35098j()) == null || (f10 >= ((Float) rangeM35098j.getLower()).floatValue() && f10 <= ((Float) rangeM35098j.getUpper()).floatValue())) {
            return this.f32335c.mo25254g(f10);
        }
        return C10577n.m41843n(new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + rangeM35098j.getLower() + " , " + rangeM35098j.getUpper() + "]"));
    }

    @Override // p297n0.C8454c2, p144g0.InterfaceC5533m
    /* JADX INFO: renamed from: o */
    public InterfaceFutureC10017x<C5538n0> mo25255o(C5534m0 c5534m0) {
        C5534m0 c5534m0M39370a = C9842x.m39370a(this.f32336d, c5534m0);
        return c5534m0M39370a == null ? C10577n.m41843n(new IllegalStateException("FocusMetering is not supported")) : this.f32335c.mo25255o(c5534m0M39370a);
    }
}
