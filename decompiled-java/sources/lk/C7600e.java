package lk;

import androidx.p637lifecycle.InterfaceC0688e0;
import androidx.p637lifecycle.InterfaceC0716s;
import cm.EnumC1675a;
import p311nk.C8770c;

/* JADX INFO: renamed from: lk.e */
/* JADX INFO: loaded from: classes2.dex */
public class C7600e {

    /* JADX INFO: renamed from: a */
    public b f29021a;

    /* JADX INFO: renamed from: lk.e$a */
    public class a implements InterfaceC0688e0<EnumC1675a> {
        public a() {
        }

        @Override // androidx.p637lifecycle.InterfaceC0688e0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3623a(EnumC1675a enumC1675a) {
            b bVar = C7600e.this.f29021a;
            if (enumC1675a == null) {
                enumC1675a = C8770c.f33469k;
            }
            bVar.mo6937g0(enumC1675a);
        }
    }

    /* JADX INFO: renamed from: lk.e$b */
    public interface b {
        /* JADX INFO: renamed from: g0 */
        void mo6937g0(EnumC1675a enumC1675a);
    }

    public C7600e(b bVar) {
        this.f29021a = bVar;
    }

    /* JADX INFO: renamed from: b */
    public void m31488b(InterfaceC0716s interfaceC0716s) {
        C8770c.m36077c().m36084h().m3595i(interfaceC0716s, new a());
    }
}
