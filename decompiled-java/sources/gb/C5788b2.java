package gb;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import p268l9.AbstractC7486g;
import p268l9.C7480a;
import p291m9.AbstractC7966u;
import p291m9.InterfaceC7954q;
import p457tb.C11292k;

/* JADX INFO: renamed from: gb.b2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5788b2 extends AbstractC7486g implements InterfaceC5865x1 {

    /* JADX INFO: renamed from: k */
    public static final C7480a.g f22831k;

    /* JADX INFO: renamed from: l */
    public static final C7480a.a f22832l;

    /* JADX INFO: renamed from: m */
    public static final C7480a f22833m;

    static {
        C7480a.g gVar = new C7480a.g();
        f22831k = gVar;
        C5868y1 c5868y1 = new C5868y1();
        f22832l = c5868y1;
        f22833m = new C7480a("GamesConnect.API", c5868y1, gVar);
    }

    public C5788b2(Context context, C5844q1 c5844q1) {
        super(context, (C7480a<C5844q1>) f22833m, c5844q1, AbstractC7486g.a.f28713c);
    }

    @Override // gb.InterfaceC5865x1
    /* JADX INFO: renamed from: q */
    public final Task mo25983q(final C5796d2 c5796d2, boolean z10) {
        AbstractC7966u abstractC7966uM32597a = AbstractC7966u.m32592c().m32598b(new InterfaceC7954q() { // from class: gb.a2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                ((C5820j2) ((C5792c2) obj).getService()).m26028t2(new BinderC5871z1(this.f22825a, (C11292k) obj2), c5796d2);
            }
        }).m32601e(6737).m32599c(z10).m32597a();
        return z10 ? m31207D(abstractC7966uM32597a) : m31221y(abstractC7966uM32597a);
    }
}
