package za;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import java.util.Iterator;
import p010a9.C0113a;
import p010a9.C0114b;
import p010a9.C0116d;
import p010a9.C0117e;
import p010a9.C0122j;
import p010a9.C0137y;
import p010a9.InterfaceC0121i;
import p242k9.C7042d;
import p268l9.AbstractC7486g;
import p268l9.AbstractC7487h;
import p268l9.C7480a;
import p268l9.C7481b;
import p291m9.AbstractC7966u;
import p291m9.C7921f;
import p291m9.InterfaceC7954q;
import p329o9.C9177s;
import p361p9.C9978d;
import p457tb.C11292k;

/* JADX INFO: renamed from: za.o */
/* JADX INFO: loaded from: classes.dex */
public final class C13787o extends AbstractC7486g implements InterfaceC0121i {

    /* JADX INFO: renamed from: l */
    public static final C7480a.g f50195l;

    /* JADX INFO: renamed from: m */
    public static final C7480a.a f50196m;

    /* JADX INFO: renamed from: n */
    public static final C7480a f50197n;

    /* JADX INFO: renamed from: k */
    public final String f50198k;

    static {
        C7480a.g gVar = new C7480a.g();
        f50195l = gVar;
        C13782j c13782j = new C13782j();
        f50196m = c13782j;
        f50197n = new C7480a("Auth.Api.Identity.SignIn.API", c13782j, gVar);
    }

    public C13787o(@NonNull Context context, @NonNull C0137y c0137y) {
        super(context, (C7480a<C0137y>) f50197n, c0137y, AbstractC7486g.a.f28713c);
        this.f50198k = C13790r.m52310a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    public final /* synthetic */ void m52308P(C0116d c0116d, C13788p c13788p, C11292k c11292k) {
        ((C13780h0) c13788p.getService()).m52304u2(new BinderC13786n(this, c11292k), c0116d, this.f50198k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ void m52309Q(C13788p c13788p, C11292k c11292k) {
        ((C13780h0) c13788p.getService()).m52306w2(new BinderC13784l(this, c11292k), this.f50198k);
    }

    @Override // p010a9.InterfaceC0121i
    /* JADX INFO: renamed from: b */
    public final C0122j mo412b(Intent intent) throws C7481b {
        if (intent == null) {
            throw new C7481b(Status.f7977m);
        }
        Status status = (Status) C9978d.m39939b(intent, "status", Status.CREATOR);
        if (status == null) {
            throw new C7481b(Status.f7979o);
        }
        if (!status.m9749F3()) {
            throw new C7481b(status);
        }
        C0122j c0122j = (C0122j) C9978d.m39939b(intent, "sign_in_credential", C0122j.CREATOR);
        if (c0122j != null) {
            return c0122j;
        }
        throw new C7481b(Status.f7977m);
    }

    @Override // p010a9.InterfaceC0121i
    /* JADX INFO: renamed from: d */
    public final Task<PendingIntent> mo413d(@NonNull final C0116d c0116d) {
        C9177s.m37507l(c0116d);
        return m31222z(AbstractC7966u.m32592c().m32600d(C13789q.f50207h).m32598b(new InterfaceC7954q() { // from class: za.f
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                this.f50184a.m52308P(c0116d, (C13788p) obj, (C11292k) obj2);
            }
        }).m32601e(1653).m32597a());
    }

    @Override // p010a9.InterfaceC0121i
    /* JADX INFO: renamed from: e */
    public final Task<C0114b> mo414e(@NonNull C0113a c0113a) {
        C9177s.m37507l(c0113a);
        C0113a.a aVarM336H3 = C0113a.m336H3(c0113a);
        aVarM336H3.m350h(this.f50198k);
        final C0113a c0113aM343a = aVarM336H3.m343a();
        return m31222z(AbstractC7966u.m32592c().m32600d(new C7042d("auth_api_credentials_begin_sign_in", 8L)).m32598b(new InterfaceC7954q() { // from class: za.h
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                ((C13780h0) ((C13788p) obj).getService()).m52303t2(new BinderC13783k(this.f50187a, (C11292k) obj2), (C0113a) C9177s.m37507l(c0113aM343a));
            }
        }).m32599c(false).m32601e(1553).m32597a());
    }

    @Override // p010a9.InterfaceC0121i
    /* JADX INFO: renamed from: p */
    public final String mo415p(Intent intent) throws C7481b {
        if (intent == null) {
            throw new C7481b(Status.f7977m);
        }
        Status status = (Status) C9978d.m39939b(intent, "status", Status.CREATOR);
        if (status == null) {
            throw new C7481b(Status.f7979o);
        }
        if (!status.m9749F3()) {
            throw new C7481b(status);
        }
        String stringExtra = intent.getStringExtra("phone_number_hint_result");
        if (stringExtra != null) {
            return stringExtra;
        }
        throw new C7481b(Status.f7977m);
    }

    @Override // p010a9.InterfaceC0121i
    /* JADX INFO: renamed from: s */
    public final Task<Void> mo416s() {
        m31210G().getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Iterator<AbstractC7487h> it = AbstractC7487h.m31225b().iterator();
        while (it.hasNext()) {
            it.next().m31229e();
        }
        C7921f.m32444a();
        return m31207D(AbstractC7966u.m32592c().m32600d(C13789q.f50201b).m32598b(new InterfaceC7954q() { // from class: za.g
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                this.f50186a.m52309Q((C13788p) obj, (C11292k) obj2);
            }
        }).m32599c(false).m32601e(1554).m32597a());
    }

    @Override // p010a9.InterfaceC0121i
    /* JADX INFO: renamed from: u */
    public final Task<PendingIntent> mo417u(@NonNull C0117e c0117e) {
        C9177s.m37507l(c0117e);
        C0117e.a aVarM390F3 = C0117e.m390F3(c0117e);
        aVarM390F3.m400f(this.f50198k);
        final C0117e c0117eM395a = aVarM390F3.m395a();
        return m31222z(AbstractC7966u.m32592c().m32600d(C13789q.f50205f).m32598b(new InterfaceC7954q() { // from class: za.i
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final void accept(Object obj, Object obj2) {
                ((C13780h0) ((C13788p) obj).getService()).m52305v2(new BinderC13785m(this.f50189a, (C11292k) obj2), (C0117e) C9177s.m37507l(c0117eM395a));
            }
        }).m32601e(1555).m32597a());
    }
}
