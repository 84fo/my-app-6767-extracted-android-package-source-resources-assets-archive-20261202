package p117f0;

import android.hardware.camera2.CaptureRequest;
import p144g0.InterfaceC5530l0;
import p297n0.C8455c3;
import p297n0.C8567x2;
import p297n0.InterfaceC8508l3;
import p297n0.InterfaceC8516n1;
import p297n0.InterfaceC8562w2;
import p577y.C12985a;

/* JADX INFO: renamed from: f0.l */
/* JADX INFO: loaded from: classes.dex */
public class C4769l implements InterfaceC8508l3 {

    /* JADX INFO: renamed from: P */
    public final InterfaceC8516n1 f19115P;

    /* JADX INFO: renamed from: f0.l$a */
    public static final class a implements InterfaceC5530l0<C4769l> {

        /* JADX INFO: renamed from: a */
        public final C8567x2 f19116a = C8567x2.m35219k0();

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ boolean m22613b(a aVar, InterfaceC8516n1 interfaceC8516n1, InterfaceC8516n1.a aVar2) {
            aVar.mo6136a().mo35186D(aVar2, interfaceC8516n1.mo34743g(aVar2), interfaceC8516n1.mo34741e(aVar2));
            return true;
        }

        /* JADX INFO: renamed from: d */
        public static a m22614d(final InterfaceC8516n1 interfaceC8516n1) {
            final a aVar = new a();
            interfaceC8516n1.mo34740d("camera2.captureRequest.option.", new InterfaceC8516n1.b() { // from class: f0.k
                @Override // p297n0.InterfaceC8516n1.b
                /* JADX INFO: renamed from: a */
                public final boolean mo22612a(InterfaceC8516n1.a aVar2) {
                    return C4769l.a.m22613b(this.f19113a, interfaceC8516n1, aVar2);
                }
            });
            return aVar;
        }

        @Override // p144g0.InterfaceC5530l0
        /* JADX INFO: renamed from: a */
        public InterfaceC8562w2 mo6136a() {
            return this.f19116a;
        }

        /* JADX INFO: renamed from: c */
        public C4769l m22615c() {
            return new C4769l(C8455c3.m34736j0(this.f19116a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: f */
        public <ValueT> a m22616f(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f19116a.mo35187G(C12985a.m49576h0(key), valuet);
            return this;
        }
    }

    public C4769l(InterfaceC8516n1 interfaceC8516n1) {
        this.f19115P = interfaceC8516n1;
    }

    @Override // p297n0.InterfaceC8508l3
    /* JADX INFO: renamed from: n */
    public InterfaceC8516n1 mo6143n() {
        return this.f19115P;
    }
}
