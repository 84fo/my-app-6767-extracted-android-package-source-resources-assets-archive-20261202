package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p427rp.InterfaceC10787a;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/a;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/c;", "params", "<init>", "(Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/c;)V", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/d;", "fallbackModeApiController", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/f$a;", "offlineModeApiController", "Lrp/a;", "a", "(Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/d;Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/f$a;)Lrp/a;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/c;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3238a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3240c params;

    public C3238a(@NotNull InterfaceC3240c params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC10787a m16977a(@NotNull C3241d fallbackModeApiController, @NotNull C3243f.a offlineModeApiController) {
        Intrinsics.checkNotNullParameter(fallbackModeApiController, "fallbackModeApiController");
        Intrinsics.checkNotNullParameter(offlineModeApiController, "offlineModeApiController");
        InterfaceC3240c interfaceC3240c = this.params;
        if (interfaceC3240c instanceof InterfaceC3240c.b) {
            return offlineModeApiController.mo16997a(((InterfaceC3240c.b) interfaceC3240c).getStaticTemplateResourceId());
        }
        if (interfaceC3240c instanceof InterfaceC3240c.a) {
            return fallbackModeApiController;
        }
        throw new C13944l();
    }
}
