package p165h6;

import android.content.Context;
import androidx.work.C0838b;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;
import p150g6.C5649c0;
import p150g6.C5670j0;
import p190i6.InterfaceC6426b;
import p583y5.AbstractC13134w;
import p583y5.C13119o0;
import p583y5.C13130u;
import p583y5.InterfaceC13105h0;
import p638kotlin.jvm.functions.Function0;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: h6.g0 */
/* JADX INFO: loaded from: classes.dex */
public class C6117g0 implements InterfaceC13105h0 {

    /* JADX INFO: renamed from: c */
    public static final String f23460c = AbstractC13134w.m50185i("WorkProgressUpdater");

    /* JADX INFO: renamed from: a */
    public final WorkDatabase f23461a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6426b f23462b;

    public C6117g0(WorkDatabase workDatabase, InterfaceC6426b interfaceC6426b) {
        this.f23461a = workDatabase;
        this.f23462b = interfaceC6426b;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Void m26643b(C6117g0 c6117g0, UUID uuid, C0838b c0838b) {
        c6117g0.getClass();
        String string = uuid.toString();
        AbstractC13134w abstractC13134wM50183e = AbstractC13134w.m50183e();
        String str = f23460c;
        abstractC13134wM50183e.mo50186a(str, "Updating progress for " + uuid + " (" + c0838b + ")");
        c6117g0.f23461a.m50014i();
        try {
            C5670j0 c5670j0Mo25604h = c6117g0.f23461a.mo5068c0().mo25604h(string);
            if (c5670j0Mo25604h == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (c5670j0Mo25604h.state == C13119o0.c.RUNNING) {
                c6117g0.f23461a.mo5067b0().mo25545c(new C5649c0(string, c0838b));
            } else {
                AbstractC13134w.m50183e().mo50193k(str, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
            }
            c6117g0.f23461a.m50009V();
            c6117g0.f23461a.m50017p();
            return null;
        } catch (Throwable th2) {
            try {
                AbstractC13134w.m50183e().mo50189d(f23460c, "Error updating Worker progress", th2);
                throw th2;
            } catch (Throwable th3) {
                c6117g0.f23461a.m50017p();
                throw th3;
            }
        }
    }

    @Override // p583y5.InterfaceC13105h0
    /* JADX INFO: renamed from: a */
    public InterfaceFutureC10017x<Void> mo26644a(Context context, final UUID uuid, final C0838b c0838b) {
        return C13130u.m50171f(this.f23462b.mo27543c(), "updateProgress", new Function0() { // from class: h6.f0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6117g0.m26643b(this.f23455a, uuid, c0838b);
            }
        });
    }
}
