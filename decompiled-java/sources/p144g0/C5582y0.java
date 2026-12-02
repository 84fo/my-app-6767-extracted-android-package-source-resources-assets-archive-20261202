package p144g0;

import androidx.camera.core.InterfaceC0298d;
import p297n0.InterfaceC8496j2;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;

/* JADX INFO: renamed from: g0.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5582y0 extends AbstractC5578x0 {

    /* JADX INFO: renamed from: g0.y0$a */
    public class a implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0298d f21867a;

        public a(InterfaceC0298d interfaceC0298d) {
            this.f21867a = interfaceC0298d;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            this.f21867a.close();
        }
    }

    @Override // p144g0.AbstractC5578x0
    /* JADX INFO: renamed from: d */
    public InterfaceC0298d mo1444d(InterfaceC8496j2 interfaceC8496j2) {
        return interfaceC8496j2.mo1459g();
    }

    @Override // p144g0.AbstractC5578x0
    /* JADX INFO: renamed from: f */
    public void mo1445f() {
    }

    @Override // p144g0.AbstractC5578x0
    /* JADX INFO: renamed from: l */
    public void mo1446l(InterfaceC0298d interfaceC0298d) {
        C10577n.m41839j(m25455e(interfaceC0298d), new a(interfaceC0298d), C10212c.m40915b());
    }
}
