package p601yp;

import androidx.p637lifecycle.AbstractC0727x0;
import androidx.p637lifecycle.C0685d0;
import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.internal.InterfaceC3253l;
import com.withpersona.sdk2.inquiry.internal.InterfaceC3254m;
import com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3923i0;
import p087dv.InterfaceC3909b0;
import p510vp.C12285e0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: yp.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001'B\u001b\b\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R*\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u0018\u0010&\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, m29992d2 = {"Lyp/f;", "Landroidx/lifecycle/x0;", "Landroidx/lifecycle/l0;", "savedStateHandle", "Lvp/e0$b;", "inquiryStateManagerFactory", "<init>", "(Landroidx/lifecycle/l0;Lvp/e0$b;)V", "Lcom/withpersona/sdk2/inquiry/internal/m;", "props", "Lvp/e0;", "e", "(Lcom/withpersona/sdk2/inquiry/internal/m;)Lvp/e0;", BuildConfig.FLAVOR, "d", "()V", "b", "Landroidx/lifecycle/l0;", "c", "Lvp/e0$b;", "Ldv/b0;", "Lcom/withpersona/sdk2/inquiry/internal/l;", "Ldv/b0;", "_result", "Landroidx/lifecycle/d0;", BuildConfig.FLAVOR, "Landroidx/lifecycle/d0;", "getInquiryId", "()Landroidx/lifecycle/d0;", "setInquiryId", "(Landroidx/lifecycle/d0;)V", "inquiryId", "f", "getSessionToken", "setSessionToken", "sessionToken", "g", "Lvp/e0;", "inquiryStateManager", "a", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13356f extends AbstractC0727x0 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0703l0 savedStateHandle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C12285e0.b inquiryStateManagerFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3909b0<InterfaceC3253l> _result;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public C0685d0<String> inquiryId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public C0685d0<String> sessionToken;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public C12285e0 inquiryStateManager;

    /* JADX INFO: renamed from: yp.f$a */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, m29992d2 = {"Lyp/f$a;", BuildConfig.FLAVOR, "Landroidx/lifecycle/l0;", "savedStateHandle", "Lyp/f;", "a", "(Landroidx/lifecycle/l0;)Lyp/f;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C13356f mo50964a(@NotNull C0703l0 savedStateHandle);
    }

    public C13356f(@NotNull C0703l0 savedStateHandle, @NotNull C12285e0.b inquiryStateManagerFactory) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(inquiryStateManagerFactory, "inquiryStateManagerFactory");
        this.savedStateHandle = savedStateHandle;
        this.inquiryStateManagerFactory = inquiryStateManagerFactory;
        this._result = C3923i0.m19973b(0, 0, null, 7, null);
        this.inquiryId = savedStateHandle.m3691c("inquiry_id", null);
        this.sessionToken = savedStateHandle.m3691c(RealTrackingEventsLogger.KEY_SESSION_TOKEN, null);
    }

    @Override // androidx.p637lifecycle.AbstractC0727x0
    /* JADX INFO: renamed from: d */
    public void mo3755d() {
        C12285e0 c12285e0 = this.inquiryStateManager;
        if (c12285e0 != null) {
            c12285e0.m47660L();
        }
        super.mo3755d();
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C12285e0 m50963e(@NotNull InterfaceC3254m props) {
        Intrinsics.checkNotNullParameter(props, "props");
        C12285e0 c12285e0 = this.inquiryStateManager;
        if (c12285e0 != null) {
            return c12285e0;
        }
        C12285e0 c12285e0Mo47680a = this.inquiryStateManagerFactory.mo47680a(props, this.savedStateHandle);
        this.inquiryStateManager = c12285e0Mo47680a;
        return c12285e0Mo47680a;
    }
}
