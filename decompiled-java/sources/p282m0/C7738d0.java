package p282m0;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import androidx.camera.core.AbstractC0296b;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p144g0.AbstractC5537n;
import p144g0.C5514h0;
import p297n0.AbstractC8551u1;
import p297n0.C8478g2;
import p297n0.C8506l1;
import p297n0.C8523o3;
import p297n0.InterfaceC8484h2;
import p297n0.InterfaceC8501k1;
import p297n0.InterfaceC8511m1;
import p353p0.C9819a0;
import p353p0.C9844z;
import p372q0.C10212c;
import p493v0.C11954b;
import p518w0.C12391b;
import p547x0.C12764y;
import p549x2.C12774c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: m0.d0 */
/* JADX INFO: loaded from: classes.dex */
public class C7738d0 {

    /* JADX INFO: renamed from: f */
    public static int f29398f;

    /* JADX INFO: renamed from: g */
    public static final C11954b f29399g = new C11954b();

    /* JADX INFO: renamed from: a */
    public final C8478g2 f29400a;

    /* JADX INFO: renamed from: b */
    public final C8506l1 f29401b;

    /* JADX INFO: renamed from: c */
    public final C7786x f29402c;

    /* JADX INFO: renamed from: d */
    public final C7781u0 f29403d;

    /* JADX INFO: renamed from: e */
    public final C7786x.c f29404e;

    public C7738d0(C8478g2 c8478g2, Size size, CameraCharacteristics cameraCharacteristics, AbstractC5537n abstractC5537n, boolean z10, AbstractC7759k0 abstractC7759k0) {
        C9844z.m39373b();
        this.f29400a = c8478g2;
        this.f29401b = C8506l1.a.m34966j(c8478g2).m34975h();
        C7786x c7786x = new C7786x();
        this.f29402c = c7786x;
        Executor executorM34842m0 = c8478g2.m34842m0(C10212c.m40917d());
        Objects.requireNonNull(executorM34842m0);
        C7781u0 c7781u0 = new C7781u0(executorM34842m0, cameraCharacteristics, abstractC5537n != null ? new C12764y(abstractC5537n) : null);
        this.f29403d = c7781u0;
        ArrayList arrayList = new ArrayList();
        if (c8478g2.m34859Z() != 0) {
            arrayList.add(32);
            arrayList.add(Integer.valueOf(Barcode.FORMAT_QR_CODE));
        } else {
            arrayList.add(Integer.valueOf(m31941i()));
        }
        C7786x.c cVarM32082n = C7786x.c.m32082n(size, c8478g2.mo25495p(), arrayList, z10, c8478g2.m34841l0(), abstractC7759k0);
        this.f29404e = cVarM32082n;
        c7781u0.m32036r(c7786x.m32078s(cVarM32082n));
    }

    /* JADX INFO: renamed from: a */
    public void m31933a() {
        C9844z.m39373b();
        this.f29402c.m32073n();
        this.f29403d.m32032n();
    }

    /* JADX INFO: renamed from: b */
    public final C7766n m31934b(int i10, InterfaceC8501k1 interfaceC8501k1, AbstractC7763l1 abstractC7763l1, InterfaceC7730a1 interfaceC7730a1) {
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(interfaceC8501k1.hashCode());
        List<InterfaceC8511m1> listMo25216a = interfaceC8501k1.mo25216a();
        Objects.requireNonNull(listMo25216a);
        for (InterfaceC8511m1 interfaceC8511m1 : listMo25216a) {
            C8506l1.a aVar = new C8506l1.a();
            aVar.m34987v(this.f29401b.m34962k());
            aVar.m34972e(this.f29401b.m34958g());
            aVar.m34968a(abstractC7763l1.mo31981q());
            aVar.m34973f(this.f29404e.m32087l());
            if (this.f29404e.mo31910e().size() > 1 && this.f29404e.m32086j() != null) {
                aVar.m34973f(this.f29404e.m32086j());
            }
            boolean zM31944l = m31944l();
            if (zM31944l) {
                AbstractC8551u1 abstractC8551u1M32084g = this.f29404e.m32084g();
                Objects.requireNonNull(abstractC8551u1M32084g);
                aVar.m34973f(abstractC8551u1M32084g);
            }
            aVar.m34985t(zM31944l);
            if (C12391b.m47841j(this.f29404e.mo31909d()) || C12391b.m47842k(this.f29404e.mo31909d())) {
                if (f29399g.m46356a()) {
                    aVar.m34971d(C8506l1.f32505i, Integer.valueOf(abstractC7763l1.mo31978n()));
                }
                aVar.m34971d(C8506l1.f32506j, Integer.valueOf(m31939g(abstractC7763l1)));
            }
            aVar.m34972e(interfaceC8511m1.mo34994a().m34958g());
            aVar.m34974g(strValueOf, Integer.valueOf(interfaceC8511m1.getId()));
            aVar.m34983r(i10);
            aVar.m34970c(this.f29404e.m32083a());
            if (this.f29404e.mo31910e().size() > 1 && this.f29404e.m32085i() != null) {
                aVar.m34970c(this.f29404e.m32085i());
            }
            arrayList.add(aVar.m34975h());
        }
        return new C7766n(arrayList, interfaceC7730a1);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC8501k1 m31935c() {
        InterfaceC8501k1 interfaceC8501k1M34837h0 = this.f29400a.m34837h0(C5514h0.m25215b());
        Objects.requireNonNull(interfaceC8501k1M34837h0);
        return interfaceC8501k1M34837h0;
    }

    /* JADX INFO: renamed from: d */
    public final C7783v0 m31936d(int i10, InterfaceC8501k1 interfaceC8501k1, AbstractC7763l1 abstractC7763l1, InterfaceC7730a1 interfaceC7730a1, InterfaceFutureC10017x<Void> interfaceFutureC10017x) {
        return new C7783v0(interfaceC8501k1, abstractC7763l1, interfaceC7730a1, interfaceFutureC10017x, i10);
    }

    /* JADX INFO: renamed from: e */
    public C12774c<C7766n, C7783v0> m31937e(AbstractC7763l1 abstractC7763l1, InterfaceC7730a1 interfaceC7730a1, InterfaceFutureC10017x<Void> interfaceFutureC10017x) {
        C9844z.m39373b();
        InterfaceC8501k1 interfaceC8501k1M31935c = m31935c();
        int i10 = f29398f;
        f29398f = i10 + 1;
        return new C12774c<>(m31934b(i10, interfaceC8501k1M31935c, abstractC7763l1, interfaceC7730a1), m31936d(i10, interfaceC8501k1M31935c, abstractC7763l1, interfaceC7730a1, interfaceFutureC10017x));
    }

    /* JADX INFO: renamed from: f */
    public C8523o3.b m31938f(Size size) {
        C8523o3.b bVarM35026r = C8523o3.b.m35026r(this.f29400a, size);
        bVarM35026r.m35037h(this.f29404e.m32087l());
        if (this.f29404e.mo31910e().size() > 1 && this.f29404e.m32086j() != null) {
            bVarM35026r.m35037h(this.f29404e.m32086j());
        }
        if (this.f29404e.m32084g() != null) {
            bVarM35026r.m35053y(this.f29404e.m32084g());
        }
        return bVarM35026r;
    }

    /* JADX INFO: renamed from: g */
    public int m31939g(AbstractC7763l1 abstractC7763l1) {
        boolean z10 = abstractC7763l1.mo31976l() != null;
        boolean zM39245h = C9819a0.m39245h(abstractC7763l1.mo31973i(), this.f29404e.mo31913k());
        if (z10 && zM39245h) {
            return abstractC7763l1.mo31972h() == 0 ? 100 : 95;
        }
        return abstractC7763l1.mo31975k();
    }

    /* JADX INFO: renamed from: h */
    public int m31940h() {
        C9844z.m39373b();
        return this.f29402c.m32068i();
    }

    /* JADX INFO: renamed from: i */
    public final int m31941i() {
        Integer num = (Integer) this.f29400a.mo34744h(C8478g2.f32396T, null);
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = (Integer) this.f29400a.mo34744h(InterfaceC8484h2.f32425j, null);
        if (num2 != null && num2.intValue() == 4101) {
            return 4101;
        }
        if (num2 == null || num2.intValue() != 32) {
            return Barcode.FORMAT_QR_CODE;
        }
        return 32;
    }

    /* JADX INFO: renamed from: j */
    public void m31942j(InterfaceC7733b1.a aVar) {
        C9844z.m39373b();
        this.f29404e.mo31907b().accept(aVar);
    }

    /* JADX INFO: renamed from: k */
    public void m31943k(AbstractC0296b.a aVar) {
        C9844z.m39373b();
        this.f29402c.m32077r(aVar);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m31944l() {
        return this.f29404e.m32084g() != null;
    }

    /* JADX INFO: renamed from: m */
    public void m31945m(C7783v0 c7783v0) {
        C9844z.m39373b();
        this.f29404e.mo31912h().accept(c7783v0);
    }
}
