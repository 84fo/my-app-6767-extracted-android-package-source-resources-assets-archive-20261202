package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.AbstractC0839c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import com.google.mlkit.common.MlKitException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import p150g6.C5670j0;
import p150g6.InterfaceC5673k0;
import p150g6.InterfaceC5687p;
import p150g6.InterfaceC5692q1;
import p150g6.InterfaceC5712y;
import p211j6.C6734a;
import p583y5.AbstractC13134w;
import p613z5.C13677f1;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "d", "()Landroidx/work/c$a;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(@NotNull Context context, @NotNull WorkerParameters parameters) {
        super(context, parameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    @NotNull
    /* JADX INFO: renamed from: d */
    public AbstractC0839c.a mo4971d() {
        C13677f1 c13677f1M52133p = C13677f1.m52133p(getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(c13677f1M52133p, "getInstance(...)");
        WorkDatabase workDatabaseM52142u = c13677f1M52133p.m52142u();
        Intrinsics.checkNotNullExpressionValue(workDatabaseM52142u, "getWorkDatabase(...)");
        InterfaceC5673k0 interfaceC5673k0Mo5068c0 = workDatabaseM52142u.mo5068c0();
        InterfaceC5712y interfaceC5712yMo5066a0 = workDatabaseM52142u.mo5066a0();
        InterfaceC5692q1 interfaceC5692q1Mo5069d0 = workDatabaseM52142u.mo5069d0();
        InterfaceC5687p interfaceC5687pMo5065Z = workDatabaseM52142u.mo5065Z();
        List<C5670j0> listMo25599c = interfaceC5673k0Mo5068c0.mo25599c(c13677f1M52133p.m52137n().getClock().mo50065a() - TimeUnit.DAYS.toMillis(1L));
        List<C5670j0> listMo25619w = interfaceC5673k0Mo5068c0.mo25619w();
        List<C5670j0> listMo25609m = interfaceC5673k0Mo5068c0.mo25609m(MlKitException.CODE_SCANNER_UNAVAILABLE);
        if (!listMo25599c.isEmpty()) {
            AbstractC13134w.m50183e().mo50190f(C6734a.f26036a, "Recently completed work:\n\n");
            AbstractC13134w.m50183e().mo50190f(C6734a.f26036a, C6734a.m28601d(interfaceC5712yMo5066a0, interfaceC5692q1Mo5069d0, interfaceC5687pMo5065Z, listMo25599c));
        }
        if (!listMo25619w.isEmpty()) {
            AbstractC13134w.m50183e().mo50190f(C6734a.f26036a, "Running work:\n\n");
            AbstractC13134w.m50183e().mo50190f(C6734a.f26036a, C6734a.m28601d(interfaceC5712yMo5066a0, interfaceC5692q1Mo5069d0, interfaceC5687pMo5065Z, listMo25619w));
        }
        if (!listMo25609m.isEmpty()) {
            AbstractC13134w.m50183e().mo50190f(C6734a.f26036a, "Enqueued work:\n\n");
            AbstractC13134w.m50183e().mo50190f(C6734a.f26036a, C6734a.m28601d(interfaceC5712yMo5066a0, interfaceC5692q1Mo5069d0, interfaceC5687pMo5065Z, listMo25609m));
        }
        AbstractC0839c.a aVarM5060d = AbstractC0839c.a.m5060d();
        Intrinsics.checkNotNullExpressionValue(aVarM5060d, "success(...)");
        return aVarM5060d;
    }
}
