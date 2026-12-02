package bb;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import p126f9.C4986c;
import p126f9.C4987d;
import p126f9.C4988e;
import p126f9.C4989f;
import p126f9.InterfaceC4985b;
import p268l9.AbstractC7486g;
import p268l9.C7480a;
import p291m9.AbstractC7966u;
import p291m9.InterfaceC7954q;
import p329o9.C9177s;
import p457tb.C11292k;

/* JADX INFO: renamed from: bb.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1162b extends AbstractC7486g implements InterfaceC4985b {

    /* JADX INFO: renamed from: k */
    public static final C7480a.g f4873k;

    /* JADX INFO: renamed from: l */
    public static final C7480a.a f4874l;

    /* JADX INFO: renamed from: m */
    public static final C7480a f4875m;

    static {
        C7480a.g gVar = new C7480a.g();
        f4873k = gVar;
        C1181u c1181u = new C1181u();
        f4874l = c1181u;
        f4875m = new C7480a("Blockstore.API", c1181u, gVar);
    }

    public C1162b(@NonNull Context context) {
        super(context, (C7480a<C7480a.d.c>) f4875m, C7480a.d.f28683Oo, AbstractC7486g.a.f28713c);
    }

    @Override // p126f9.InterfaceC4985b
    /* JADX INFO: renamed from: a */
    public final Task<Boolean> mo6451a(final C4986c c4986c) {
        C9177s.m37508m(c4986c, "DeleteBytesRequest cannot be null");
        return m31207D(AbstractC7966u.m32592c().m32600d(C1163c.f4882g).m32598b(new InterfaceC7954q() { // from class: bb.q
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                ((C1168h) ((C1167g) obj).getService()).m6463t2(new BinderC1184x(this.f4889a, (C11292k) obj2), c4986c);
            }
        }).m32599c(false).m32601e(1669).m32597a());
    }

    @Override // p126f9.InterfaceC4985b
    /* JADX INFO: renamed from: n */
    public final Task<Integer> mo6452n(final C4989f c4989f) {
        return m31207D(AbstractC7966u.m32592c().m32600d(C1163c.f4879d, C1163c.f4881f).m32598b(new InterfaceC7954q() { // from class: bb.r
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                ((C1168h) ((C1167g) obj).getService()).m6466w2(new BinderC1182v(this.f4891a, (C11292k) obj2), c4989f);
            }
        }).m32601e(1645).m32599c(false).m32597a());
    }

    @Override // p126f9.InterfaceC4985b
    /* JADX INFO: renamed from: r */
    public final Task<Boolean> mo6453r() {
        return m31222z(AbstractC7966u.m32592c().m32600d(C1163c.f4880e).m32598b(new InterfaceC7954q() { // from class: bb.s
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                ((C1168h) ((C1167g) obj).getService()).m6464u2(new BinderC1185y(this.f4893a, (C11292k) obj2));
            }
        }).m32599c(false).m32601e(1651).m32597a());
    }

    @Override // p126f9.InterfaceC4985b
    /* JADX INFO: renamed from: t */
    public final Task<C4988e> mo6454t(final C4987d c4987d) {
        C9177s.m37508m(c4987d, "RetrieveBytesRequest cannot be null");
        return m31222z(AbstractC7966u.m32592c().m32600d(C1163c.f4883h).m32598b(new InterfaceC7954q() { // from class: bb.t
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                ((C1168h) ((C1167g) obj).getService()).m6465v2(new BinderC1183w(this.f4894a, (C11292k) obj2), c4987d);
            }
        }).m32599c(false).m32601e(1668).m32597a());
    }
}
