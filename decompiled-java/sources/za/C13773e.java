package za;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import p010a9.C0119g;
import p010a9.C0120h;
import p010a9.C0126n;
import p010a9.InterfaceC0115c;
import p268l9.AbstractC7486g;
import p268l9.C7480a;
import p291m9.AbstractC7966u;
import p291m9.InterfaceC7954q;
import p329o9.C9177s;
import p457tb.C11292k;

/* JADX INFO: renamed from: za.e */
/* JADX INFO: loaded from: classes.dex */
public final class C13773e extends AbstractC7486g implements InterfaceC0115c {

    /* JADX INFO: renamed from: l */
    public static final C7480a.g f50180l;

    /* JADX INFO: renamed from: m */
    public static final C7480a.a f50181m;

    /* JADX INFO: renamed from: n */
    public static final C7480a f50182n;

    /* JADX INFO: renamed from: k */
    public final String f50183k;

    static {
        C7480a.g gVar = new C7480a.g();
        f50180l = gVar;
        C13769c c13769c = new C13769c();
        f50181m = c13769c;
        f50182n = new C7480a("Auth.Api.Identity.CredentialSaving.API", c13769c, gVar);
    }

    public C13773e(@NonNull Context context, @NonNull C0126n c0126n) {
        super(context, (C7480a<C0126n>) f50182n, c0126n, AbstractC7486g.a.f28713c);
        this.f50183k = C13790r.m52310a();
    }

    @Override // p010a9.InterfaceC0115c
    /* JADX INFO: renamed from: l */
    public final Task<C0120h> mo386l(@NonNull C0119g c0119g) {
        C9177s.m37507l(c0119g);
        C0119g.a aVarM405C3 = C0119g.m405C3(c0119g);
        aVarM405C3.m409c(this.f50183k);
        final C0119g c0119gM407a = aVarM405C3.m407a();
        return m31222z(AbstractC7966u.m32592c().m32600d(C13789q.f50204e).m32598b(new InterfaceC7954q() { // from class: za.b
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                ((C13766a0) ((C13796x) obj).getService()).m52299t2(new BinderC13771d(this.f50177a, (C11292k) obj2), (C0119g) C9177s.m37507l(c0119gM407a));
            }
        }).m32599c(false).m32601e(1536).m32597a());
    }
}
