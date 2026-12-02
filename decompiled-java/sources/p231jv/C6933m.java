package p231jv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p019av.InterfaceC1012n;
import p157gv.C6026e0;
import p369pu.InterfaceC10125n;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: jv.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\b\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00010\u00002\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\"6\u0010\u0011\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002j\u0002`\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010\"\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014\"\u0014\u0010\u0019\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014\"\u0014\u0010\u001b\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014\"\u001a\u0010\u001f\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u001e*H\b\u0007\u0010!\" \u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030 \u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00010\u00022 \u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030 \u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00010\u0002*H\b\u0007\u0010\"\" \u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022 \u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002*\u0080\u0001\b\u0007\u0010#\"<\u0012\b\u0012\u0006\u0012\u0002\b\u00030 \u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00020\u00022<\u0012\b\u0012\u0006\u0012\u0002\b\u00030 \u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00020\u0002¨\u0006$"}, m29992d2 = {"Lav/n;", BuildConfig.FLAVOR, "Lkotlin/Function3;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lkotlin/coroutines/CoroutineContext;", "onCancellation", BuildConfig.FLAVOR, "j", "(Lav/n;Lpu/n;)Z", BuildConfig.FLAVOR, "trySelectInternalResult", "Ljv/o;", "a", "(I)Ljv/o;", "Lkotlinx/coroutines/selects/ProcessResultFunction;", "Lpu/n;", "DUMMY_PROCESS_RESULT_FUNCTION", "Lgv/e0;", "b", "Lgv/e0;", "STATE_REG", "c", "STATE_COMPLETED", "d", "STATE_CANCELLED", "e", "NO_RESULT", "f", "i", "()Lgv/e0;", "PARAM_CLAUSE_0", "Ljv/l;", "RegistrationFunction", "ProcessResultFunction", "OnCancellationConstructor", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6933m {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final InterfaceC10125n<Object, Object, Object, Object> f27351a = a.f27357a;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C6026e0 f27352b = new C6026e0("STATE_REG");

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C6026e0 f27353c = new C6026e0("STATE_COMPLETED");

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final C6026e0 f27354d = new C6026e0("STATE_CANCELLED");

    /* JADX INFO: renamed from: e */
    @NotNull
    public static final C6026e0 f27355e = new C6026e0("NO_RESULT");

    /* JADX INFO: renamed from: f */
    @NotNull
    public static final C6026e0 f27356f = new C6026e0("PARAM_CLAUSE_0");

    /* JADX INFO: renamed from: jv.m$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a implements InterfaceC10125n {

        /* JADX INFO: renamed from: a */
        public static final a f27357a = new a();

        @Override // p369pu.InterfaceC10125n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Object obj, Object obj2, Object obj3) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final EnumC6935o m29078a(int i10) {
        if (i10 == 0) {
            return EnumC6935o.SUCCESSFUL;
        }
        if (i10 == 1) {
            return EnumC6935o.REREGISTER;
        }
        if (i10 == 2) {
            return EnumC6935o.CANCELLED;
        }
        if (i10 == 3) {
            return EnumC6935o.ALREADY_SELECTED;
        }
        throw new IllegalStateException(("Unexpected internal result: " + i10).toString());
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final C6026e0 m29086i() {
        return f27356f;
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m29087j(InterfaceC1012n<? super Unit> interfaceC1012n, InterfaceC10125n<? super Throwable, Object, ? super CoroutineContext, Unit> interfaceC10125n) {
        Object objMo5837J = interfaceC1012n.mo5837J(Unit.f28062a, null, interfaceC10125n);
        if (objMo5837J == null) {
            return false;
        }
        interfaceC1012n.mo5838L(objMo5837J);
        return true;
    }
}
