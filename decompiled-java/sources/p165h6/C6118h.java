package p165h6;

import androidx.work.impl.WorkDatabase;
import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import p150g6.InterfaceC5645b;
import p150g6.InterfaceC5673k0;
import p190i6.InterfaceExecutorC6425a;
import p583y5.C13099e0;
import p583y5.C13119o0;
import p583y5.InterfaceC13091a0;
import p583y5.InterfaceC13113l0;
import p613z5.C13677f1;
import p613z5.C13714s;
import p613z5.C13725x;
import p613z5.InterfaceC13719u;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7229u;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h6.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u001d\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m29992d2 = {"Lz5/f1;", "workManagerImpl", BuildConfig.FLAVOR, "workSpecId", BuildConfig.FLAVOR, "g", "(Lz5/f1;Ljava/lang/String;)V", "s", "(Lz5/f1;)V", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "r", "(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)V", "Ljava/util/UUID;", "id", "Ly5/a0;", "h", "(Ljava/util/UUID;Lz5/f1;)Ly5/a0;", "tag", "o", "(Ljava/lang/String;Lz5/f1;)Ly5/a0;", "name", "k", "m", "(Ljava/lang/String;Lz5/f1;)V", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6118h {
    /* JADX INFO: renamed from: g */
    public static final void m26651g(C13677f1 c13677f1, String str) {
        WorkDatabase workDatabaseM52142u = c13677f1.m52142u();
        Intrinsics.checkNotNullExpressionValue(workDatabaseM52142u, "getWorkDatabase(...)");
        m26662r(workDatabaseM52142u, str);
        C13714s c13714sM52139r = c13677f1.m52139r();
        Intrinsics.checkNotNullExpressionValue(c13714sM52139r, "getProcessor(...)");
        c13714sM52139r.m52226p(str, 1);
        Iterator<InterfaceC13719u> it = c13677f1.m52140s().iterator();
        while (it.hasNext()) {
            it.next().mo274b(str);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static final InterfaceC13091a0 m26652h(@NotNull final UUID id2, @NotNull final C13677f1 workManagerImpl) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(workManagerImpl, "workManagerImpl");
        InterfaceC13113l0 tracer = workManagerImpl.m52137n().getTracer();
        InterfaceExecutorC6425a interfaceExecutorC6425aMo27543c = workManagerImpl.m52143v().mo27543c();
        Intrinsics.checkNotNullExpressionValue(interfaceExecutorC6425aMo27543c, "getSerialTaskExecutor(...)");
        return C13099e0.m50097c(tracer, "CancelWorkById", interfaceExecutorC6425aMo27543c, new Function0() { // from class: h6.b
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6118h.m26653i(workManagerImpl, id2);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m26653i(final C13677f1 c13677f1, final UUID uuid) {
        WorkDatabase workDatabaseM52142u = c13677f1.m52142u();
        Intrinsics.checkNotNullExpressionValue(workDatabaseM52142u, "getWorkDatabase(...)");
        workDatabaseM52142u.m50008R(new Runnable() { // from class: h6.e
            @Override // java.lang.Runnable
            public final void run() {
                C6118h.m26654j(c13677f1, uuid);
            }
        });
        m26663s(c13677f1);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static final void m26654j(C13677f1 c13677f1, UUID uuid) {
        String string = uuid.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        m26651g(c13677f1, string);
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public static final InterfaceC13091a0 m26655k(@NotNull final String name, @NotNull final C13677f1 workManagerImpl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(workManagerImpl, "workManagerImpl");
        InterfaceC13113l0 tracer = workManagerImpl.m52137n().getTracer();
        String str = "CancelWorkByName_" + name;
        InterfaceExecutorC6425a interfaceExecutorC6425aMo27543c = workManagerImpl.m52143v().mo27543c();
        Intrinsics.checkNotNullExpressionValue(interfaceExecutorC6425aMo27543c, "getSerialTaskExecutor(...)");
        return C13099e0.m50097c(tracer, str, interfaceExecutorC6425aMo27543c, new Function0() { // from class: h6.g
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6118h.m26656l(name, workManagerImpl);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m26656l(String str, C13677f1 c13677f1) {
        m26657m(str, c13677f1);
        m26663s(c13677f1);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m */
    public static final void m26657m(@NotNull final String name, @NotNull final C13677f1 workManagerImpl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(workManagerImpl, "workManagerImpl");
        final WorkDatabase workDatabaseM52142u = workManagerImpl.m52142u();
        Intrinsics.checkNotNullExpressionValue(workDatabaseM52142u, "getWorkDatabase(...)");
        workDatabaseM52142u.m50008R(new Runnable() { // from class: h6.c
            @Override // java.lang.Runnable
            public final void run() {
                C6118h.m26658n(workDatabaseM52142u, name, workManagerImpl);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public static final void m26658n(WorkDatabase workDatabase, String str, C13677f1 c13677f1) {
        Iterator<String> it = workDatabase.mo5068c0().mo25602f(str).iterator();
        while (it.hasNext()) {
            m26651g(c13677f1, it.next());
        }
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public static final InterfaceC13091a0 m26659o(@NotNull final String tag, @NotNull final C13677f1 workManagerImpl) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(workManagerImpl, "workManagerImpl");
        InterfaceC13113l0 tracer = workManagerImpl.m52137n().getTracer();
        String str = "CancelWorkByTag_" + tag;
        InterfaceExecutorC6425a interfaceExecutorC6425aMo27543c = workManagerImpl.m52143v().mo27543c();
        Intrinsics.checkNotNullExpressionValue(interfaceExecutorC6425aMo27543c, "getSerialTaskExecutor(...)");
        return C13099e0.m50097c(tracer, str, interfaceExecutorC6425aMo27543c, new Function0() { // from class: h6.d
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6118h.m26660p(workManagerImpl, tag);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public static final Unit m26660p(final C13677f1 c13677f1, final String str) {
        final WorkDatabase workDatabaseM52142u = c13677f1.m52142u();
        Intrinsics.checkNotNullExpressionValue(workDatabaseM52142u, "getWorkDatabase(...)");
        workDatabaseM52142u.m50008R(new Runnable() { // from class: h6.f
            @Override // java.lang.Runnable
            public final void run() {
                C6118h.m26661q(workDatabaseM52142u, str, c13677f1);
            }
        });
        m26663s(c13677f1);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q */
    public static final void m26661q(WorkDatabase workDatabase, String str, C13677f1 c13677f1) {
        Iterator<String> it = workDatabase.mo5068c0().mo25607k(str).iterator();
        while (it.hasNext()) {
            m26651g(c13677f1, it.next());
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m26662r(WorkDatabase workDatabase, String str) {
        InterfaceC5673k0 interfaceC5673k0Mo5068c0 = workDatabase.mo5068c0();
        InterfaceC5645b interfaceC5645bMo5063X = workDatabase.mo5063X();
        List listM30220p = C7220p.m30220p(str);
        while (!listM30220p.isEmpty()) {
            String str2 = (String) C7229u.m30250H(listM30220p);
            C13119o0.c cVarMo25603g = interfaceC5673k0Mo5068c0.mo25603g(str2);
            if (cVarMo25603g != C13119o0.c.SUCCEEDED && cVarMo25603g != C13119o0.c.FAILED) {
                interfaceC5673k0Mo5068c0.mo25605i(str2);
            }
            listM30220p.addAll(interfaceC5645bMo5063X.mo25529a(str2));
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m26663s(C13677f1 c13677f1) {
        C13725x.m52242f(c13677f1.m52137n(), c13677f1.m52142u(), c13677f1.m52140s());
    }
}
