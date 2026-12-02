package p380q9;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import p046cb.C1526f;
import p268l9.AbstractC7486g;
import p268l9.C7480a;
import p291m9.AbstractC7966u;
import p291m9.InterfaceC7954q;
import p329o9.C9189w;
import p329o9.C9198z;
import p329o9.InterfaceC9195y;
import p457tb.C11292k;

/* JADX INFO: renamed from: q9.d */
/* JADX INFO: loaded from: classes.dex */
public final class C10250d extends AbstractC7486g implements InterfaceC9195y {

    /* JADX INFO: renamed from: k */
    public static final C7480a.g f38769k;

    /* JADX INFO: renamed from: l */
    public static final C7480a.a f38770l;

    /* JADX INFO: renamed from: m */
    public static final C7480a f38771m;

    static {
        C7480a.g gVar = new C7480a.g();
        f38769k = gVar;
        C10249c c10249c = new C10249c();
        f38770l = c10249c;
        f38771m = new C7480a("ClientTelemetry.API", c10249c, gVar);
    }

    public C10250d(Context context, C9198z c9198z) {
        super(context, (C7480a<C9198z>) f38771m, c9198z, AbstractC7486g.a.f28713c);
    }

    @Override // p329o9.InterfaceC9195y
    /* JADX INFO: renamed from: g */
    public final Task<Void> mo37543g(final C9189w c9189w) {
        AbstractC7966u.a aVarM32592c = AbstractC7966u.m32592c();
        aVarM32592c.m32600d(C1526f.f6414a);
        aVarM32592c.m32599c(false);
        aVarM32592c.m32598b(new InterfaceC7954q() { // from class: q9.b
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                C7480a.g gVar = C10250d.f38769k;
                ((C10247a) ((C10251e) obj).getService()).m41075u2(c9189w);
                ((C11292k) obj2).m44264c(null);
            }
        });
        return m31221y(aVarM32592c.m32597a());
    }
}
