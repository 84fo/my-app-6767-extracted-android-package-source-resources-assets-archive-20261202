package p200ik;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import bh.C1273h0;
import bh.C1327z0;
import bi.C1336h;
import bm.C1345a;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.C2943c;
import com.roblox.protocols.webview.C3160a;
import com.roblox.protocols.webview.WebViewProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p078di.C3845d;
import p089e.AbstractC3979m0;
import p089e.C3987q0;
import p105ei.EnumC4319u0;
import p121f4.AbstractC4908k0;
import p121f4.AbstractC4926t0;
import p121f4.ComponentCallbacksC4919q;
import p133fh.C5217a;
import p133fh.C5218b;
import p154gj.C5934a;
import p204j.ActivityC6690b;
import p340ok.C9721q;
import p479ui.C11704c;
import p598ym.C13298g;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ik.a0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0002\u0018\u001aB+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 ¨\u0006#"}, m29992d2 = {"Lik/a0;", "Lfh/b$d;", "Lcom/roblox/protocols/webview/a$d;", "Lj/b;", "activity", BuildConfig.FLAVOR, "containerViewId", "Lym/g;", "linkingProtocol", "Lgj/a;", "nativeViewModel", "<init>", "(Lj/b;ILym/g;Lgj/a;)V", BuildConfig.FLAVOR, "i", "()Z", "Lbm/a;", "params", BuildConfig.FLAVOR, "d", "(Lbm/a;)V", "g", "e", "()V", "a", "Lj/b;", "b", "I", "c", "Lym/g;", "Lgj/a;", "Lcom/roblox/protocols/webview/WebViewProtocol;", "Lcom/roblox/protocols/webview/WebViewProtocol;", "webViewProtocol", "f", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6520a0 implements C5218b.d, C3160a.d {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ActivityC6690b activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int containerViewId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C13298g linkingProtocol;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C5934a nativeViewModel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final WebViewProtocol webViewProtocol;

    /* JADX INFO: renamed from: ik.a0$a */
    @Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lik/a0$a;", "Ldi/d;", "<init>", "()V", "Lui/c;", "w2", "()Lui/c;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "J0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", BuildConfig.FLAVOR, "u2", "()Z", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends C3845d {
        @Override // p078di.C3845d, com.roblox.client.C2943c, p121f4.ComponentCallbacksC4919q
        @NotNull
        /* JADX INFO: renamed from: J0 */
        public View mo6840J0(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            C11704c c11704c = this.f5667G0;
            Bundle bundleM23527t = m23527t();
            c11704c.m45367o(Intrinsics.m30301c(bundleM23527t != null ? Boolean.valueOf(bundleM23527t.getBoolean("KEY_APP_MODE")) : null, Boolean.TRUE) ? EnumC4319u0.EXPERIENCE : EnumC4319u0.APP);
            View viewM6941x2 = m6941x2(inflater, super.mo6840J0(inflater, container, savedInstanceState));
            Intrinsics.checkNotNullExpressionValue(viewM6941x2, "createInsetView(...)");
            return viewM6941x2;
        }

        @Override // bh.C1324y0
        /* JADX INFO: renamed from: u2 */
        public boolean mo6938u2() {
            return false;
        }

        @Override // bh.C1324y0
        @NotNull
        /* JADX INFO: renamed from: w2 */
        public C11704c mo6940w2() {
            return new C11704c();
        }
    }

    /* JADX INFO: renamed from: ik.a0$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, m29992d2 = {"Lik/a0$b;", BuildConfig.FLAVOR, "<init>", "()V", "Lbm/a;", "params", BuildConfig.FLAVOR, "isInExperience", "Landroid/os/Bundle;", "a", "(Lbm/a;Z)Landroid/os/Bundle;", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "FRAGMENT_TAG", "APP_MODE", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Bundle m27869a(@NotNull C1345a params, boolean isInExperience) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(params, "params");
            Bundle bundle = new Bundle();
            boolean zMo7078B3 = C1336h.m7066a().mo7078B3();
            bundle.putString("DEFAULT_URL", params.f5755a);
            bundle.putBoolean("USE_APP_HYBRID", true);
            Boolean boolValueOf2 = params.f5757c;
            if (zMo7078B3) {
                boolValueOf2 = Boolean.valueOf(boolValueOf2 != null ? boolValueOf2.booleanValue() : true);
            }
            Intrinsics.checkNotNull(boolValueOf2);
            bundle.putBoolean("VISIBLE", boolValueOf2.booleanValue());
            Boolean boolValueOf3 = params.f5759e;
            if (zMo7078B3) {
                boolValueOf3 = Boolean.valueOf(boolValueOf3 != null ? boolValueOf3.booleanValue() : false);
            }
            Intrinsics.checkNotNull(boolValueOf3);
            bundle.putBoolean("BACK_NAVIGATION_DISABLED", boolValueOf3.booleanValue());
            bundle.putString("TITLE_STRING", params.f5756b);
            bundle.putBoolean("HAS_PARENT", true);
            bundle.putBoolean("HIDE_ACCESSORY_BUTTONS", true);
            if (zMo7078B3) {
                Boolean bool = params.f5760f;
                boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
            } else {
                boolValueOf = params.f5760f;
            }
            Intrinsics.checkNotNull(boolValueOf);
            bundle.putBoolean("SHOW_DOMAIN_AS_TITLE", boolValueOf.booleanValue());
            bundle.putBoolean("CLOSE_FRAGMENT_ON_RESTORED", true);
            Boolean bool2 = params.f5761g;
            bundle.putBoolean("hideNativeHeader", bool2 != null ? bool2.booleanValue() : false);
            bundle.putBoolean("KEY_APP_MODE", isInExperience);
            return bundle;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: ik.a0$c */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"ik/a0$c", "Lcom/roblox/client/c$j;", BuildConfig.FLAVOR, "url", BuildConfig.FLAVOR, "b", "(Ljava/lang/String;)V", "deeplinkId", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements C2943c.j {
        public c() {
        }

        @Override // com.roblox.client.C2943c.j
        /* JADX INFO: renamed from: b */
        public void mo15392b(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            C6520a0.this.mo15113e();
            if (C1336h.m7066a().mo7413x() && C1336h.m7066a().mo7335l5()) {
                C6520a0.this.linkingProtocol.m50793f(url, "android_webview");
            }
            C6520a0.this.linkingProtocol.m50800m(url);
        }

        @Override // com.roblox.client.C2943c.j
        /* JADX INFO: renamed from: c */
        public void mo15393c(String url, String deeplinkId) {
            Intrinsics.checkNotNullParameter(url, "url");
            C6520a0.this.mo15113e();
            C6520a0.this.linkingProtocol.m50799l(deeplinkId);
        }
    }

    public C6520a0(@NotNull ActivityC6690b activity, int i10, @NotNull C13298g linkingProtocol, @NotNull C5934a nativeViewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(linkingProtocol, "linkingProtocol");
        Intrinsics.checkNotNullParameter(nativeViewModel, "nativeViewModel");
        this.activity = activity;
        this.containerViewId = i10;
        this.linkingProtocol = linkingProtocol;
        this.nativeViewModel = nativeViewModel;
        this.webViewProtocol = new WebViewProtocol(this);
    }

    /* JADX INFO: renamed from: f */
    public static final void m27866f(C6520a0 c6520a0, String str) {
        c6520a0.webViewProtocol.m16439s(str);
    }

    /* JADX INFO: renamed from: h */
    public static final Unit m27867h(C2943c c2943c, C6520a0 c6520a0, AbstractC3979m0 addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        C9721q.m38942b("BrowserServiceAdapter", "handleOnBackPressed: ... (1) It is RobloxWebDialogFragment:");
        if (c2943c.m15371h3() || !c2943c.mo15368e3()) {
            c6520a0.webViewProtocol.m16440t();
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i */
    private final boolean m27868i() {
        AbstractC4908k0 abstractC4908k0M23624l1 = this.activity.m23624l1();
        Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23624l1, "getSupportFragmentManager(...)");
        if (abstractC4908k0M23624l1.m23300U0() || abstractC4908k0M23624l1.m23358u0() == 0) {
            return false;
        }
        abstractC4908k0M23624l1.m23316c1(null, 1);
        return true;
    }

    @Override // p133fh.C5218b.d, com.roblox.protocols.webview.C3160a.d
    /* JADX INFO: renamed from: d */
    public void mo15112d(@NotNull C1345a params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C9721q.m38942b("BrowserServiceAdapter", "openWebView: params = " + params);
        boolean zM30301c = Intrinsics.m30301c(params.f5758d, Boolean.TRUE);
        final C2943c c1327z0 = zM30301c ? new C1327z0() : new a();
        c1327z0.mo3649a().mo3678a(new C5217a());
        c1327z0.m23463O1(INSTANCE.m27869a(params, this.nativeViewModel.m26184a().getValue().booleanValue()));
        c1327z0.m15356B3(new C2943c.i() { // from class: ik.y
            @Override // com.roblox.client.C2943c.i
            /* JADX INFO: renamed from: a */
            public final void mo15138a(String str) {
                C6520a0.m27866f(this.f25434a, str);
            }
        });
        C3987q0.m20225b(this.activity.mo20180P(), c1327z0, false, new Function1() { // from class: ik.z
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6520a0.m27867h(c1327z0, this, (AbstractC3979m0) obj);
            }
        }, 2, null);
        c1327z0.m15357C3(new c());
        AbstractC4908k0 abstractC4908k0M23624l1 = this.activity.m23624l1();
        Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23624l1, "getSupportFragmentManager(...)");
        AbstractC4926t0 abstractC4926t0M23348r = abstractC4908k0M23624l1.m23348r();
        if (!zM30301c) {
            abstractC4926t0M23348r.m23608q(C1273h0.f5171b, C1273h0.f5170a);
        }
        abstractC4926t0M23348r.m23606o(this.containerViewId, c1327z0, "WebDialogFragment_BrowserService");
        abstractC4926t0M23348r.m23603f(null);
        abstractC4926t0M23348r.mo23080h();
    }

    @Override // p133fh.C5218b.d, com.roblox.protocols.webview.C3160a.d
    /* JADX INFO: renamed from: e */
    public void mo15113e() {
        C9721q.m38948h("BrowserServiceAdapter", "closeWebView:");
        if (m27868i()) {
            this.webViewProtocol.m16440t();
        }
    }

    @Override // p133fh.C5218b.d, com.roblox.protocols.webview.C3160a.d
    /* JADX INFO: renamed from: g */
    public void mo15116g(@NotNull C1345a params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ComponentCallbacksC4919q componentCallbacksC4919qM23340n0 = this.activity.m23624l1().m23340n0("WebDialogFragment_BrowserService");
        C2943c c2943c = componentCallbacksC4919qM23340n0 instanceof C2943c ? (C2943c) componentCallbacksC4919qM23340n0 : null;
        if (c2943c != null) {
            C9721q.m38948h("BrowserServiceAdapter", "updateWebView: Found the fragment. Updating...");
            c2943c.mo6965H3(params);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C6520a0(ActivityC6690b activityC6690b, int i10, C13298g c13298g, C5934a c5934a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 4) != 0) {
            c13298g = C13298g.m50776G();
            Intrinsics.checkNotNullExpressionValue(c13298g, "sharedInstance(...)");
        }
        this(activityC6690b, i10, c13298g, (i11 & 8) != 0 ? C5934a.f23032a : c5934a);
    }
}
