package p607z;

import android.content.Context;
import p297n0.C8455c3;
import p297n0.C8506l1;
import p297n0.C8523o3;
import p297n0.C8567x2;
import p297n0.InterfaceC8490i2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8516n1;

/* JADX INFO: renamed from: z.t2 */
/* JADX INFO: loaded from: classes.dex */
public final class C13586t2 implements InterfaceC8498j4 {

    /* JADX INFO: renamed from: b */
    public final C13566q3 f49493b;

    public C13586t2(Context context) {
        this.f49493b = C13566q3.m51579c(context);
    }

    @Override // p297n0.InterfaceC8498j4
    /* JADX INFO: renamed from: a */
    public InterfaceC8516n1 mo34942a(InterfaceC8498j4.b bVar, int i10) {
        C8567x2 c8567x2M35219k0 = C8567x2.m35219k0();
        C8523o3.b bVar2 = new C8523o3.b();
        bVar2.m35028B(C13589t5.m51628b(bVar, i10));
        c8567x2M35219k0.mo35187G(InterfaceC8492i4.f32469w, bVar2.m35045p());
        c8567x2M35219k0.mo35187G(InterfaceC8492i4.f32471y, C13579s2.f49476a);
        C8506l1.a aVar = new C8506l1.a();
        aVar.m34987v(C13589t5.m51627a(bVar, i10));
        c8567x2M35219k0.mo35187G(InterfaceC8492i4.f32470x, aVar.m34975h());
        c8567x2M35219k0.mo35187G(InterfaceC8492i4.f32472z, bVar == InterfaceC8498j4.b.IMAGE_CAPTURE ? C13544n4.f49369c : C13445b1.f49024a);
        if (bVar == InterfaceC8498j4.b.PREVIEW) {
            c8567x2M35219k0.mo35187G(InterfaceC8490i2.f32450s, this.f49493b.m51584f());
        }
        c8567x2M35219k0.mo35187G(InterfaceC8490i2.f32445n, Integer.valueOf(this.f49493b.m51582d(true).getRotation()));
        if (bVar == InterfaceC8498j4.b.VIDEO_CAPTURE || bVar == InterfaceC8498j4.b.STREAM_SHARING) {
            c8567x2M35219k0.mo35187G(InterfaceC8492i4.f32462E, Boolean.TRUE);
        }
        return C8455c3.m34736j0(c8567x2M35219k0);
    }
}
