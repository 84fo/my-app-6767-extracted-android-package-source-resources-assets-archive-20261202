package sl;

import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import com.roblox.protocols.appagesignalsplatforminterface.generated.AppAgeSignalsPlatformSuccess;
import com.roblox.protocols.appagesignalsplatforminterface.generated.AppAgeSignalsProvider;
import com.roblox.protocols.appagesignalsplatforminterface.generated.IAppAgeSignalsCore;
import com.roblox.protocols.appagesignalsplatforminterface.generated.IPlatformAppAgeSignals;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p340ok.C9721q;
import p417rd.AbstractC10666e;
import p417rd.C10665d;
import p457tb.InterfaceC11284g;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import td.C11317a;

/* JADX INFO: renamed from: sl.g */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m29992d2 = {"Lsl/g;", "Landroidx/lifecycle/f;", "Lcom/roblox/protocols/appagesignalsplatforminterface/generated/IPlatformAppAgeSignals;", "<init>", "()V", "Lrd/e;", "result", "Ljava/util/HashMap;", BuildConfig.FLAVOR, "c", "(Lrd/e;)Ljava/util/HashMap;", BuildConfig.FLAVOR, "status", "h", "(I)Ljava/lang/String;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onCreate", "(Landroidx/lifecycle/s;)V", "onDestroy", BuildConfig.FLAVOR, "getAgeSignal", "()Z", "isAgeSignalAvailable", "f", "(Ljava/lang/String;)I", "Lcom/roblox/protocols/appagesignalsplatforminterface/generated/IAppAgeSignalsCore;", "b", "Lcom/roblox/protocols/appagesignalsplatforminterface/generated/IAppAgeSignalsCore;", "appAgeSignalsCore", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11005g extends IPlatformAppAgeSignals implements InterfaceC0690f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11005g f40670a = new C11005g();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static IAppAgeSignalsCore appAgeSignalsCore;

    /* JADX INFO: renamed from: c */
    private final HashMap<String, String> m43327c(AbstractC10666e result) {
        HashMap<String, String> map = new HashMap<>();
        Integer numMo42075f = result.mo42075f();
        if (numMo42075f != null) {
            map.put("userStatus", f40670a.m43330h(numMo42075f.intValue()));
        }
        Integer numMo42071a = result.mo42071a();
        if (numMo42071a != null) {
            map.put("ageLower", String.valueOf(numMo42071a.intValue()));
        }
        Integer numMo42072b = result.mo42072b();
        if (numMo42072b != null) {
            map.put("ageUpper", String.valueOf(numMo42072b.intValue()));
        }
        String strMo42073d = result.mo42073d();
        if (strMo42073d != null) {
            map.put("installId", strMo42073d);
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Unit m43328d(IAppAgeSignalsCore iAppAgeSignalsCore, AbstractC10666e abstractC10666e) {
        C11005g c11005g = f40670a;
        Intrinsics.checkNotNull(abstractC10666e);
        iAppAgeSignalsCore.onGetAgeSignalSucceeded(new AppAgeSignalsPlatformSuccess(AppAgeSignalsProvider.GOOGLE, c11005g.m43327c(abstractC10666e)));
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m43329e(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: renamed from: h */
    private final String m43330h(int status) {
        if (status == 0) {
            return "VERIFIED";
        }
        if (status == 1) {
            return "SUPERVISED";
        }
        if (status == 2) {
            return "SUPERVISED_APPROVAL_PENDING";
        }
        if (status == 3) {
            return "SUPERVISED_APPROVAL_DENIED";
        }
        if (status == 4) {
            return "UNKNOWN";
        }
        return "UNRECOGNIZED_" + status;
    }

    /* JADX INFO: renamed from: f */
    public final int m43331f(String status) {
        String upperCase = status.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case -1212137948:
                return !upperCase.equals("SUPERVISED") ? 4 : 1;
            case -1211756856:
                return upperCase.equals("VERIFIED") ? 0 : 4;
            case -54865866:
                return !upperCase.equals("SUPERVISED_APPROVAL_PENDING") ? 4 : 2;
            case 1732894972:
                return !upperCase.equals("SUPERVISED_APPROVAL_DENIED") ? 4 : 3;
            default:
                return 4;
        }
    }

    @Override // com.roblox.protocols.appagesignalsplatforminterface.generated.IPlatformAppAgeSignals
    public boolean getAgeSignal() {
        final IAppAgeSignalsCore iAppAgeSignalsCore = appAgeSignalsCore;
        if (iAppAgeSignalsCore == null) {
            C9721q.m38945e("FakeAppAgeSignalsHandler", "getAgeSignal: protocol not yet initialized");
            return false;
        }
        String strMo7241Z = C1336h.m7066a().mo7241Z();
        int iMo7237Y2 = C1336h.m7066a().mo7237Y2();
        int iMo7304h2 = C1336h.m7066a().mo7304h2();
        Intrinsics.checkNotNull(strMo7241Z);
        AbstractC10666e abstractC10666eMo42076a = AbstractC10666e.m42068c().mo42081f(Integer.valueOf(m43331f(strMo7241Z))).mo42077b(Integer.valueOf(iMo7237Y2)).mo42078c(Integer.valueOf(iMo7304h2)).mo42079d(UUID.randomUUID().toString()).mo42076a();
        Intrinsics.checkNotNullExpressionValue(abstractC10666eMo42076a, "build(...)");
        C11317a c11317a = new C11317a();
        c11317a.m44308b(abstractC10666eMo42076a);
        Task<AbstractC10666e> taskMo42064a = c11317a.mo42064a(C10665d.m42066a().m42067a());
        final Function1 function1 = new Function1() { // from class: sl.e
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11005g.m43328d(iAppAgeSignalsCore, (AbstractC10666e) obj);
            }
        };
        taskMo42064a.mo12263g(new InterfaceC11284g() { // from class: sl.f
            @Override // p457tb.InterfaceC11284g
            public final void onSuccess(Object obj) {
                C11005g.m43329e(function1, obj);
            }
        });
        return true;
    }

    @Override // com.roblox.protocols.appagesignalsplatforminterface.generated.IPlatformAppAgeSignals
    public boolean isAgeSignalAvailable() {
        return true;
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onCreate(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        appAgeSignalsCore = IAppAgeSignalsCore.setPlatformImpl(this);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onDestroy(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        appAgeSignalsCore = null;
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onPause(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onPause(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onResume(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onResume(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onStart(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onStart(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onStop(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onStop(interfaceC0716s);
    }
}
