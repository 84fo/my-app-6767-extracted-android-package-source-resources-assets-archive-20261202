package gb;

import android.content.Context;
import p100ea.C4155x;
import p268l9.AbstractC7486g;
import p268l9.C7480a;
import p329o9.C9138f;

/* JADX INFO: renamed from: gb.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5849s0 extends AbstractC7486g {

    /* JADX INFO: renamed from: k */
    public static final C7480a.a f22922k;

    /* JADX INFO: renamed from: l */
    public static final C7480a.g f22923l;

    /* JADX INFO: renamed from: m */
    public static final C7480a f22924m;

    static {
        C5843q0 c5843q0 = new C5843q0();
        f22922k = c5843q0;
        C7480a.g gVar = new C7480a.g();
        f22923l = gVar;
        f22924m = new C7480a("Games.API", c5843q0, gVar);
    }

    public C5849s0(Context context, C4155x c4155x) {
        super(context, (C7480a<C4155x>) f22924m, c4155x, AbstractC7486g.a.f28713c);
    }

    @Override // p268l9.AbstractC7486g
    /* JADX INFO: renamed from: x */
    public final C9138f.a mo26051x() {
        C9138f.a aVarMo26051x = super.mo26051x();
        if (m31209F() != null) {
            String str = ((C4155x) m31209F()).f17175k;
        }
        return aVarMo26051x;
    }
}
