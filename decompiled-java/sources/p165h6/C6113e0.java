package p165h6;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.C0848a;
import java.util.UUID;
import p123f6.InterfaceC4942a;
import p150g6.C5670j0;
import p150g6.C5686o1;
import p150g6.InterfaceC5673k0;
import p190i6.InterfaceC6426b;
import p583y5.AbstractC13134w;
import p583y5.C13110k;
import p583y5.C13130u;
import p583y5.InterfaceC13112l;
import p638kotlin.jvm.functions.Function0;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: h6.e0 */
/* JADX INFO: loaded from: classes.dex */
public class C6113e0 implements InterfaceC13112l {

    /* JADX INFO: renamed from: d */
    public static final String f23448d = AbstractC13134w.m50185i("WMFgUpdater");

    /* JADX INFO: renamed from: a */
    public final InterfaceC6426b f23449a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4942a f23450b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC5673k0 f23451c;

    @SuppressLint({"LambdaLast"})
    public C6113e0(WorkDatabase workDatabase, InterfaceC4942a interfaceC4942a, InterfaceC6426b interfaceC6426b) {
        this.f23450b = interfaceC4942a;
        this.f23449a = interfaceC6426b;
        this.f23451c = workDatabase.mo5068c0();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Void m26641b(C6113e0 c6113e0, UUID uuid, C13110k c13110k, Context context) {
        c6113e0.getClass();
        String string = uuid.toString();
        C5670j0 c5670j0Mo25604h = c6113e0.f23451c.mo25604h(string);
        if (c5670j0Mo25604h == null || c5670j0Mo25604h.state.m50133b()) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        c6113e0.f23450b.mo23705a(string, c13110k);
        context.startService(C0848a.m5128e(context, C5686o1.m25692a(c5670j0Mo25604h), c13110k));
        return null;
    }

    @Override // p583y5.InterfaceC13112l
    /* JADX INFO: renamed from: a */
    public InterfaceFutureC10017x<Void> mo26642a(final Context context, final UUID uuid, final C13110k c13110k) {
        return C13130u.m50171f(this.f23449a.mo27543c(), "setForegroundAsync", new Function0() { // from class: h6.d0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6113e0.m26641b(this.f23442a, uuid, c13110k, context);
            }
        });
    }
}
