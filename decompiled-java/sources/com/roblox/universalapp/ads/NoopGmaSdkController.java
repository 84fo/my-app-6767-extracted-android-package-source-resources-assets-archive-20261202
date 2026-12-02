package com.roblox.universalapp.ads;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import hm.C6219e;
import hm.EnumC6215a;
import hm.EnumC6221g;
import hm.InterfaceC6217c;
import hm.InterfaceC6220f;
import hm.InterfaceC6224j;
import hm.InterfaceC6225k;
import im.GetQueryInfoError;
import java.util.function.BiConsumer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001'B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0017¢\u0006\u0004\b\u001d\u0010\u000eJX\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\"2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022(\u0010$\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\"0!\u0012\u0006\u0012\u0004\u0018\u00010#0 H\u0096@¢\u0006\u0004\b%\u0010&J \u0010'\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010)¨\u0006*"}, m29992d2 = {"Lcom/roblox/universalapp/ads/NoopGmaSdkController;", "Lhm/c;", BuildConfig.FLAVOR, "unavailableReason", "<init>", "(Ljava/lang/String;)V", "experimentVariant", "Ljava/util/function/BiConsumer;", BuildConfig.FLAVOR, "callback", BuildConfig.FLAVOR, "i", "(Ljava/lang/String;Ljava/util/function/BiConsumer;)V", "destroy", "()V", "adTracingId", "adUnitId", "Lhm/j;", "listener", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lhm/j;)V", "Lorg/json/JSONObject;", "params", "Lhm/f;", "j", "(Ljava/lang/String;Lorg/json/JSONObject;Lhm/f;)V", "Lhm/k;", "b", "(Ljava/lang/String;Lhm/k;)V", "f", "Lhm/a;", "adFormat", "Lkotlin/Function2;", "Leu/b;", "Lzt/n;", BuildConfig.FLAVOR, "serveAd", "g", "(Lhm/a;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "a", "(Lhm/a;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Ljava/lang/String;", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class NoopGmaSdkController implements InterfaceC6217c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String unavailableReason;

    /* JADX WARN: Multi-variable type inference failed */
    public NoopGmaSdkController() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // hm.InterfaceC6217c
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo16485a(@NotNull EnumC6215a enumC6215a, @NotNull String str, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return Unit.f28062a;
    }

    @Override // hm.InterfaceC6217c
    /* JADX INFO: renamed from: b */
    public void mo16486b(@NotNull String adTracingId, @NotNull InterfaceC6225k listener) {
        Intrinsics.checkNotNullParameter(adTracingId, "adTracingId");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // hm.InterfaceC6217c
    @Nullable
    /* JADX INFO: renamed from: c */
    public /* bridge */ Object mo16487c(@NotNull String str, @NotNull InterfaceC4681b<? super C13946n<Unit>> interfaceC4681b) {
        return super.mo16487c(str, interfaceC4681b);
    }

    @Override // hm.InterfaceC6217c
    /* JADX INFO: renamed from: d */
    public void mo16488d(@NotNull String adTracingId, @NotNull String adUnitId, @NotNull String experimentVariant, @NotNull InterfaceC6224j listener) {
        Intrinsics.checkNotNullParameter(adTracingId, "adTracingId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(experimentVariant, "experimentVariant");
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.mo9036a(new GetQueryInfoError(this.unavailableReason));
    }

    @Override // hm.InterfaceC6217c
    public void destroy() {
    }

    @Override // hm.InterfaceC6217c
    /* JADX INFO: renamed from: f */
    public void mo16489f() {
    }

    @Override // hm.InterfaceC6217c
    @Nullable
    /* JADX INFO: renamed from: g */
    public Object mo16490g(@NotNull EnumC6215a enumC6215a, @NotNull String str, @NotNull String str2, @NotNull Function2<? super String, ? super InterfaceC4681b<? super C13946n<String>>, ? extends Object> function2, @NotNull InterfaceC4681b<? super C13946n<Unit>> interfaceC4681b) {
        C13946n.Companion companion = C13946n.INSTANCE;
        return C13946n.m52691b(C13947o.m52700a(new C6219e(EnumC6221g.NOT_INSTALLED, new RuntimeException(this.unavailableReason))));
    }

    @Override // hm.InterfaceC6217c
    /* JADX INFO: renamed from: i */
    public void mo16491i(@NotNull String experimentVariant, @NotNull BiConsumer<Boolean, String> callback) {
        Intrinsics.checkNotNullParameter(experimentVariant, "experimentVariant");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.accept(Boolean.FALSE, "GMA SDK controller unavailable");
    }

    @Override // hm.InterfaceC6217c
    /* JADX INFO: renamed from: j */
    public void mo16492j(@NotNull String adTracingId, @NotNull JSONObject params, @NotNull InterfaceC6220f listener) {
        Intrinsics.checkNotNullParameter(adTracingId, "adTracingId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.onFailure("GMA SDK controller unavailable");
    }

    public NoopGmaSdkController(@NotNull String unavailableReason) {
        Intrinsics.checkNotNullParameter(unavailableReason, "unavailableReason");
        this.unavailableReason = unavailableReason;
    }

    public /* synthetic */ NoopGmaSdkController(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "MODULE_NOT_INSTALLED" : str);
    }
}
