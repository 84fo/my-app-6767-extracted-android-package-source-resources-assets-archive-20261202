package p282m0;

import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.InterfaceC0298d;
import java.util.concurrent.Executor;
import p021b1.C1095l;
import p144g0.C5516h2;
import p297n0.C8578z3;
import p297n0.InterfaceC8496j2;
import p433s0.C10855c;
import p549x2.C12778g;

/* JADX INFO: renamed from: m0.j0 */
/* JADX INFO: loaded from: classes.dex */
public class C7756j0 implements InterfaceC8496j2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8496j2 f29448a;

    /* JADX INFO: renamed from: b */
    public C7783v0 f29449b;

    public C7756j0(InterfaceC8496j2 interfaceC8496j2) {
        this.f29448a = interfaceC8496j2;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m31983a(C7756j0 c7756j0, InterfaceC8496j2.a aVar, InterfaceC8496j2 interfaceC8496j2) {
        c7756j0.getClass();
        aVar.mo25052a(c7756j0);
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: b */
    public InterfaceC0298d mo1454b() {
        return m31986j(this.f29448a.mo1454b());
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: c */
    public int mo1455c() {
        return this.f29448a.mo1455c();
    }

    @Override // p297n0.InterfaceC8496j2
    public void close() {
        this.f29448a.close();
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: d */
    public void mo1456d() {
        this.f29448a.mo1456d();
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: e */
    public int mo1457e() {
        return this.f29448a.mo1457e();
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: f */
    public void mo1458f(final InterfaceC8496j2.a aVar, Executor executor) {
        this.f29448a.mo1458f(new InterfaceC8496j2.a() { // from class: m0.i0
            @Override // p297n0.InterfaceC8496j2.a
            /* JADX INFO: renamed from: a */
            public final void mo25052a(InterfaceC8496j2 interfaceC8496j2) {
                C7756j0.m31983a(this.f29432a, aVar, interfaceC8496j2);
            }
        }, executor);
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: g */
    public InterfaceC0298d mo1459g() {
        return m31986j(this.f29448a.mo1459g());
    }

    @Override // p297n0.InterfaceC8496j2
    public int getHeight() {
        return this.f29448a.getHeight();
    }

    @Override // p297n0.InterfaceC8496j2
    public Surface getSurface() {
        return this.f29448a.getSurface();
    }

    @Override // p297n0.InterfaceC8496j2
    public int getWidth() {
        return this.f29448a.getWidth();
    }

    /* JADX INFO: renamed from: h */
    public void m31984h(C7783v0 c7783v0) {
        C12778g.m48590j(this.f29449b == null, "Pending request should be null");
        this.f29449b = c7783v0;
    }

    /* JADX INFO: renamed from: i */
    public void m31985i() {
        this.f29449b = null;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC0298d m31986j(InterfaceC0298d interfaceC0298d) {
        if (interfaceC0298d == null) {
            return null;
        }
        C8578z3 c8578z3M35276b = this.f29449b == null ? C8578z3.m35276b() : C8578z3.m35275a(new Pair(this.f29449b.m32048j(), this.f29449b.m32047i().get(0)));
        this.f29449b = null;
        return new C5516h2(interfaceC0298d, new Size(interfaceC0298d.getWidth(), interfaceC0298d.getHeight()), new C10855c(new C1095l(c8578z3M35276b, interfaceC0298d.mo1438L2().getTimestamp())));
    }
}
