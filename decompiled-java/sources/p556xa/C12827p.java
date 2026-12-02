package p556xa;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import p242k9.C7046f;
import p268l9.AbstractC7486g;
import p268l9.C7480a;
import p268l9.C7481b;
import p291m9.AbstractC7966u;
import p291m9.InterfaceC7954q;
import p457tb.C11292k;
import p457tb.C11296m;
import p586y8.C13171c;
import p586y8.C13172d;
import p586y8.C13176h;
import p586y8.InterfaceC13170b;

/* JADX INFO: renamed from: xa.p */
/* JADX INFO: loaded from: classes.dex */
public final class C12827p extends AbstractC7486g<C7480a.d.c> implements InterfaceC13170b {

    /* JADX INFO: renamed from: m */
    public static final C7480a.g<C12815d> f47059m;

    /* JADX INFO: renamed from: n */
    public static final C7480a.a<C12815d, C7480a.d.c> f47060n;

    /* JADX INFO: renamed from: o */
    public static final C7480a<C7480a.d.c> f47061o;

    /* JADX INFO: renamed from: k */
    public final Context f47062k;

    /* JADX INFO: renamed from: l */
    public final C7046f f47063l;

    static {
        C7480a.g<C12815d> gVar = new C7480a.g<>();
        f47059m = gVar;
        C12825n c12825n = new C12825n();
        f47060n = c12825n;
        f47061o = new C7480a<>("AppSet.API", c12825n, gVar);
    }

    public C12827p(Context context, C7046f c7046f) {
        super(context, f47061o, C7480a.d.f28683Oo, AbstractC7486g.a.f28713c);
        this.f47062k = context;
        this.f47063l = c7046f;
    }

    @Override // p586y8.InterfaceC13170b
    /* JADX INFO: renamed from: j */
    public final Task<C13171c> mo49108j() {
        return this.f47063l.mo29541h(this.f47062k, 212800000) == 0 ? m31222z(AbstractC7966u.m32592c().m32600d(C13176h.f48334a).m32598b(new InterfaceC7954q() { // from class: xa.m
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                ((C12818g) ((C12815d) obj).getService()).m49100t2(new C13172d(null, null), new BinderC12826o(this.f47057a, (C11292k) obj2));
            }
        }).m32599c(false).m32601e(27601).m32597a()) : C11296m.m44271e(new C7481b(new Status(17)));
    }
}
