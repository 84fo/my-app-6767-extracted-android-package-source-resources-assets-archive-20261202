package ch;

import ai.C0192h;
import bi.C1336h;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import hm.InterfaceC6223i;
import hu.C6362b;
import hu.InterfaceC6361a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1060z;
import p019av.InterfaceC1052x;
import p135fn.C5266c;
import p140fu.C5447c;
import p340ok.C9721q;
import p634zt.C13941i;
import p634zt.C13944l;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: ch.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R(\u0010 \u001a\u00020\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, m29992d2 = {"Lch/f;", "Lhm/i;", "<init>", "()V", BuildConfig.FLAVOR, Payload.INSTANT, BuildConfig.FLAVOR, "a", "(Z)V", "Lhm/i$a;", "mode", "b", "(Lhm/i$a;Leu/b;)Ljava/lang/Object;", "d", "(Leu/b;)Ljava/lang/Object;", "Lch/f$a;", "h", "(Lhm/i$a;)Lch/f$a;", "installState", "f", "(Lch/f$a;)V", "Lav/x;", "Lav/x;", "installStartedOrCompleted", "Lch/c;", "c", "Lch/c;", "getBackgroundInstallScheduler$NativeShell_googleProdRelease", "()Lch/c;", "setBackgroundInstallScheduler$NativeShell_googleProdRelease", "(Lch/c;)V", "getBackgroundInstallScheduler$NativeShell_googleProdRelease$annotations", "backgroundInstallScheduler", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "Lzt/h;", "e", "()Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "sdkInstallCounter", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1649f implements InterfaceC6223i {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C1649f f6650a = new C1649f();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC1052x<Unit> installStartedOrCompleted = C1060z.m5961c(null, 1, null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static C1646c backgroundInstallScheduler = new C1646c(null, 1, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h sdkInstallCounter = C13941i.m52686a(new Function0() { // from class: ch.e
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C1649f.m9009g();
        }
    });

    /* JADX INFO: renamed from: ch.f$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m29992d2 = {"Lch/f$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum a {
        ALREADY_INSTALLED,
        DEFER_INSTALL,
        START_INSTALLING,
        BACKGROUND_INSTALL;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC6361a f6659f = C6362b.m27375a(m9016a());
    }

    /* JADX INFO: renamed from: ch.f$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6660a;

        static {
            int[] iArr = new int[InterfaceC6223i.a.values().length];
            try {
                iArr[InterfaceC6223i.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC6223i.a.BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6660a = iArr;
        }
    }

    /* JADX INFO: renamed from: ch.f$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.GmaSdkInstaller", m26366f = "GmaSdkInstaller.kt", m26367l = {91, 92}, m26368m = "awaitInstalled", m26369v = 1)
    public static final class c extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f6661t;

        /* JADX INFO: renamed from: v */
        public int f6663v;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f6661t = obj;
            this.f6663v |= Integer.MIN_VALUE;
            return C1649f.this.m9012d(this);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final TelemetryConfig m9009g() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("GmaSdkInstallState", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2026, 6, 1);
        aVar.mo24357a("Counts the install state of the GMA SDK when install requested");
        return aVar.m24377d();
    }

    @Override // hm.InterfaceC6223i
    /* JADX INFO: renamed from: a */
    public void mo9010a(boolean instant) {
        if (C0192h.m625k("gmasdk")) {
            C9721q.m38948h("GmaAdsInstaller", "GMA SDK already installed");
            m9014f(a.ALREADY_INSTALLED);
            if (C1336h.m7066a().mo7316j0()) {
                installStartedOrCompleted.mo5956s(Unit.f28062a);
                return;
            }
            return;
        }
        if (C1336h.m7066a().mo7368q3() && !instant) {
            C9721q.m38948h("GmaAdsInstaller", "Defer GMA SDK install");
            m9014f(a.DEFER_INSTALL);
            C0192h.m626l("gmasdk");
        } else {
            C9721q.m38948h("GmaAdsInstaller", "Installing GMA SDK");
            m9014f(a.START_INSTALLING);
            if (C1336h.m7066a().mo7316j0()) {
                installStartedOrCompleted.mo5956s(Unit.f28062a);
            }
            C0192h.m627m("gmasdk");
        }
    }

    @Override // hm.InterfaceC6223i
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo9011b(@NotNull InterfaceC6223i.a aVar, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        if (C0192h.m625k("gmasdk")) {
            C9721q.m38948h("GmaAdsInstaller", "GMA SDK already installed");
            m9014f(a.ALREADY_INSTALLED);
        } else {
            C9721q.m38948h("GmaAdsInstaller", "Triggered Gmasdk install: " + aVar);
            m9014f(m9015h(aVar));
            int i10 = b.f6660a[aVar.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new C13944l();
                }
                Object objM9005d = backgroundInstallScheduler.m9005d(interfaceC4681b);
                return objM9005d == C5447c.m24843e() ? objM9005d : Unit.f28062a;
            }
            C0192h.m626l("gmasdk");
        }
        return Unit.f28062a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (r6.m637i("gmasdk", true, r0) == r1) goto L21;
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object m9012d(InterfaceC4681b interfaceC4681b) {
        c cVar;
        if (interfaceC4681b instanceof c) {
            cVar = (c) interfaceC4681b;
            int i10 = cVar.f6663v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f6663v = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC4681b);
            }
        } else {
            cVar = new c(interfaceC4681b);
        }
        Object obj = cVar.f6661t;
        Object objM24843e = C5447c.m24843e();
        int i11 = cVar.f6663v;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            InterfaceC1052x<Unit> interfaceC1052x = installStartedOrCompleted;
            cVar.f6663v = 1;
            if (interfaceC1052x.mo5954y(cVar) != objM24843e) {
            }
            return objM24843e;
        }
        if (i11 == 1) {
            C13947o.m52701b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
        }
        return Unit.f28062a;
        C0192h c0192h = C0192h.f579a;
        cVar.f6663v = 2;
    }

    /* JADX INFO: renamed from: e */
    public final TelemetryConfig m9013e() {
        return (TelemetryConfig) sdkInstallCounter.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final void m9014f(a installState) {
        TelemetryConfig telemetryConfigM9013e = m9013e();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("InstallState", installState.name());
        C5266c.m24374g(telemetryConfigM9013e, bVar.m24388l(), 0.0d, 4, null);
    }

    /* JADX INFO: renamed from: h */
    public final a m9015h(InterfaceC6223i.a aVar) {
        int i10 = b.f6660a[aVar.ordinal()];
        if (i10 == 1) {
            return a.DEFER_INSTALL;
        }
        if (i10 == 2) {
            return a.BACKGROUND_INSTALL;
        }
        throw new C13944l();
    }
}
