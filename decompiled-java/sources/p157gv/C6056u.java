package p157gv;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p019av.AbstractC1015n2;
import p634zt.C13933d;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: gv.u */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lgv/s;", BuildConfig.FLAVOR, "factories", "Lav/n2;", "e", "(Lgv/s;Ljava/util/List;)Lav/n2;", BuildConfig.FLAVOR, "c", "(Lav/n2;)Z", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "errorHint", "Lgv/v;", "a", "(Ljava/lang/Throwable;Ljava/lang/String;)Lgv/v;", BuildConfig.FLAVOR, "d", "()Ljava/lang/Void;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6056u {
    /* JADX INFO: renamed from: a */
    public static final C6057v m26519a(Throwable th2, String str) throws Throwable {
        if (th2 != null) {
            throw th2;
        }
        m26522d();
        throw new C13933d();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C6057v m26520b(Throwable th2, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th2 = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        return m26519a(th2, str);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m26521c(@NotNull AbstractC1015n2 abstractC1015n2) {
        return abstractC1015n2.mo5873Y() instanceof C6057v;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final Void m26522d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final AbstractC1015n2 m26523e(@NotNull InterfaceC6053s interfaceC6053s, @NotNull List<? extends InterfaceC6053s> list) {
        try {
            return interfaceC6053s.mo7656b(list);
        } catch (Throwable th2) {
            return m26519a(th2, interfaceC6053s.mo7655a());
        }
    }
}
