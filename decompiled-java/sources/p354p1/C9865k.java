package p354p1;

import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.C0679b0;
import androidx.p637lifecycle.InterfaceC0688e0;

/* JADX INFO: renamed from: p1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C9865k<T> extends C0679b0<T> {

    /* JADX INFO: renamed from: m */
    public AbstractC0676a0<T> f37127m;

    @Override // androidx.p637lifecycle.AbstractC0676a0
    /* JADX INFO: renamed from: f */
    public T mo3592f() {
        AbstractC0676a0<T> abstractC0676a0 = this.f37127m;
        if (abstractC0676a0 == null) {
            return null;
        }
        return abstractC0676a0.mo3592f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public void m39443r(AbstractC0676a0<T> abstractC0676a0) {
        AbstractC0676a0<T> abstractC0676a1 = this.f37127m;
        if (abstractC0676a1 != null) {
            super.m3622q(abstractC0676a1);
        }
        this.f37127m = abstractC0676a0;
        super.m3621p(abstractC0676a0, new InterfaceC0688e0() { // from class: p1.j
            @Override // androidx.p637lifecycle.InterfaceC0688e0
            /* JADX INFO: renamed from: a */
            public final void mo3623a(Object obj) {
                this.f37125a.mo3601o(obj);
            }
        });
    }
}
