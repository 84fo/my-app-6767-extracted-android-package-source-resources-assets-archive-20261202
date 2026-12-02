package lk;

import cm.EnumC1675a;
import mk.C8106a;
import p311nk.C8770c;

/* JADX INFO: renamed from: lk.b */
/* JADX INFO: loaded from: classes2.dex */
public class C7597b {

    /* JADX INFO: renamed from: a */
    public C8106a f29018a = new C8106a();

    /* JADX INFO: renamed from: b */
    public b f29019b;

    /* JADX INFO: renamed from: lk.b$a */
    public class a implements InterfaceC7596a {
        public a() {
        }

        @Override // lk.InterfaceC7596a
        /* JADX INFO: renamed from: a */
        public void mo31483a(String str) {
            EnumC1675a enumC1675aM9112b = EnumC1675a.m9112b(str);
            C8770c.m36077c().m36097u(enumC1675aM9112b);
            C7597b.this.m31486c(enumC1675aM9112b);
        }
    }

    /* JADX INFO: renamed from: lk.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo9069a(EnumC1675a enumC1675a);
    }

    /* JADX INFO: renamed from: b */
    public void m31485b(b bVar) {
        this.f29019b = bVar;
        this.f29018a.m32946d(C8770c.m36077c().m36086j(), new a());
    }

    /* JADX INFO: renamed from: c */
    public final void m31486c(EnumC1675a enumC1675a) {
        b bVar = this.f29019b;
        if (bVar != null) {
            bVar.mo9069a(enumC1675a);
        }
    }
}
