package p200ik;

import android.content.Context;
import android.os.SystemClock;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.logging.LoggingProtocol;
import eu.InterfaceC4681b;
import fm.C5252j;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p340ok.C9730z;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import uk.C11748c;

/* JADX INFO: renamed from: ik.r0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000f"}, m29992d2 = {"Lik/r0;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;)V", "b", "c", "d", "Lav/p0;", "Lav/p0;", "workScope", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6588r0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6588r0 f25374a = new C6588r0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC1021p0 workScope = C1025q0.m5911a(C0979g1.m5662b());

    /* JADX INFO: renamed from: ik.r0$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.startup.LibLoadParallelWorkManager$warmSharedPreferences$1", m26366f = "LibLoadParallelWorkManager.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f25376t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f25377u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f25377u = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f25377u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f25376t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C9730z c9730zM38992e = C9730z.m38992e(this.f25377u);
            c9730zM38992e.m38993c("DeviceInstallPreferences");
            c9730zM38992e.m38993c("prefs");
            LoggingProtocol.m16520m("early_shared_prefs_end", null, 2, null);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m27944a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C6588r0 c6588r0 = f25374a;
        c6588r0.m27945b();
        c6588r0.m27946c(context);
        c6588r0.m27947d(context);
    }

    /* JADX INFO: renamed from: b */
    public final void m27945b() {
        if (C1336h.m7066a().mo7084C2()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C11748c.INSTANCE.m45491c().m45482q();
            LoggingProtocol.m16519l("early_asset_dir_setup_begin", Long.valueOf(jElapsedRealtime));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m27946c(Context context) {
        if (C1336h.m7066a().mo7296g1()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C5252j.m24312j().m24317i(context);
            LoggingProtocol.m16519l("early_play_integrity_begin", Long.valueOf(jElapsedRealtime));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m27947d(Context context) {
        if (C1336h.m7066a().mo7245Z4()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C0997k.m5804d(workScope, null, null, new a(context, null), 3, null);
            LoggingProtocol.m16519l("early_shared_prefs_begin", Long.valueOf(jElapsedRealtime));
        }
    }
}
