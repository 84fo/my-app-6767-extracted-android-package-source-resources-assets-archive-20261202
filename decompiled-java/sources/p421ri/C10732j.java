package p421ri;

import al.AbstractC0201a;
import al.C0202b;
import mw.C8426c;
import p340ok.C9721q;
import p593yh.C13265d;

/* JADX INFO: renamed from: ri.j */
/* JADX INFO: loaded from: classes2.dex */
public class C10732j extends C0202b {

    /* JADX INFO: renamed from: ri.j$a */
    public class a implements C0202b.a {
        @Override // al.C0202b.a
        /* JADX INFO: renamed from: a */
        public void mo674a(AbstractC0201a abstractC0201a) {
            C9721q.m38949i("RBHybridModuleOverlay", "RBHybridModuleOverlay CloseOverlay.execute() " + abstractC0201a.m665f());
            C8426c.m34652d().m34659j(new C13265d());
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: ri.j$b */
    public class b implements C0202b.a {
        @Override // al.C0202b.a
        /* JADX INFO: renamed from: a */
        public void mo674a(AbstractC0201a abstractC0201a) {
            C9721q.m38949i("RBHybridModuleOverlay", "RBHybridModuleOverlay SetSubmitState.execute() " + abstractC0201a.m665f());
        }

        public b() {
        }
    }

    public C10732j() {
        super("Overlay");
        m673d("close", new a());
        m673d("setSubmitState", new b());
    }
}
