package com.roblox.client.shortcuts;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.core.graphics.drawable.IconCompat;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import bh.C1300q0;
import bh.C1303r0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.RobloxApplication;
import com.roblox.client.shortcuts.PinShortcutHandler;
import com.roblox.protocols.pinshortcutplatforminterface.generated.IPinShortcutHandlerCore;
import com.roblox.protocols.pinshortcutplatforminterface.generated.IPlatformPinShortcut;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.Locale;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1015n2;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p155gk.C5936b;
import p155gk.C5940f;
import p265l6.C7447d0;
import p265l6.C7471v;
import p265l6.InterfaceC7463n;
import p265l6.InterfaceC7468s;
import p284m2.C7866c;
import p284m2.C7868e;
import p340ok.C9721q;
import p584y6.C13151j;
import p584y6.ImageRequest;
import p584y6.InterfaceC13152k;
import p605yu.C13422p;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m29991d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ'\u0010 \u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!J/\u0010#\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00078\u0000X\u0080T¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010+\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010,\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010)R\u0014\u0010-\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010)R\u0014\u0010.\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010)R\u0014\u0010/\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010)R\u0014\u00100\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010)R\u0014\u00101\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010)R\u0014\u00102\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010)R\u0014\u00103\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010)R\u0014\u00104\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010)R\"\u00106\u001a\u0002058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R(\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00070<8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00070C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, m29992d2 = {"Lcom/roblox/client/shortcuts/PinShortcutHandler;", "Landroidx/lifecycle/f;", "Lcom/roblox/protocols/pinshortcutplatforminterface/generated/IPlatformPinShortcut;", "<init>", "()V", BuildConfig.FLAVOR, "placeId", BuildConfig.FLAVOR, "thumbnailUrl", "experienceName", "shortcutId", "Landroid/net/Uri;", "deepLink", BuildConfig.FLAVOR, "requestPinShortcut", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;)V", "Landroid/content/Context;", PinShortcutHandler.PARAM_CONTEXT, "Landroidx/core/graphics/drawable/IconCompat;", "loadIcon", "(Landroid/content/Context;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "fallbackIcon", "(Landroid/content/Context;)Landroidx/core/graphics/drawable/IconCompat;", "Landroidx/lifecycle/s;", "owner", "onCreate", "(Landroidx/lifecycle/s;)V", "onDestroy", BuildConfig.FLAVOR, "isAvailable", "()Z", "isPinExperienceV2Available", "pinExperience", "(JLjava/lang/String;Ljava/lang/String;)V", "universeId", "pinExperienceV2", "(JJLjava/lang/String;Ljava/lang/String;)V", "onPinConfirmed$NativeShell_googleProdRelease", "(J)V", "onPinConfirmed", "TAG", "Ljava/lang/String;", "EXTRA_PLACE_ID", "DEEP_LINK_BASE", "PARAM_PLACE_ID", "PARAM_JOIN_ORIGIN", "JOIN_ORIGIN_PINNED_SHORTCUT", "EXPERIENCE_DETAILS_DEEP_LINK_BASE", "PARAM_GAME_ID", "PARAM_HOME_ROOT", "PARAM_CONTEXT", "CONTEXT_PINNED_SHORTCUT", "PARAM_FULL_VIEW", "Lav/p0;", "coroutineScope", "Lav/p0;", "getCoroutineScope$NativeShell_googleProdRelease", "()Lav/p0;", "setCoroutineScope$NativeShell_googleProdRelease", "(Lav/p0;)V", "Lkotlin/Function0;", "manufacturerProvider", "Lkotlin/jvm/functions/Function0;", "getManufacturerProvider$NativeShell_googleProdRelease", "()Lkotlin/jvm/functions/Function0;", "setManufacturerProvider$NativeShell_googleProdRelease", "(Lkotlin/jvm/functions/Function0;)V", BuildConfig.FLAVOR, "getSilentManufacturers", "()Ljava/util/Set;", "silentManufacturers", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class PinShortcutHandler extends IPlatformPinShortcut implements InterfaceC0690f {

    @NotNull
    private static final String CONTEXT_PINNED_SHORTCUT = "AndroidPinnedShortcut";

    @NotNull
    private static final String DEEP_LINK_BASE = "roblox://experiences/start";

    @NotNull
    private static final String EXPERIENCE_DETAILS_DEEP_LINK_BASE = "roblox://navigation/game_details";

    @NotNull
    public static final String EXTRA_PLACE_ID = "placeId";

    @NotNull
    private static final String JOIN_ORIGIN_PINNED_SHORTCUT = "PinnedShortcut";

    @NotNull
    private static final String PARAM_CONTEXT = "context";

    @NotNull
    private static final String PARAM_FULL_VIEW = "fullView";

    @NotNull
    private static final String PARAM_GAME_ID = "gameId";

    @NotNull
    private static final String PARAM_HOME_ROOT = "homeRoot";

    @NotNull
    private static final String PARAM_JOIN_ORIGIN = "joinAttemptOrigin";

    @NotNull
    private static final String PARAM_PLACE_ID = "placeId";

    @NotNull
    private static final String TAG = "PinShortcutHandler";

    @NotNull
    public static final PinShortcutHandler INSTANCE = new PinShortcutHandler();

    @NotNull
    private static InterfaceC1021p0 coroutineScope = C1025q0.m5911a(C0979g1.m5662b().plus(C1063z2.m5969b(null, 1, null)));

    @NotNull
    private static Function0<String> manufacturerProvider = new Function0() { // from class: gk.e
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Build.MANUFACTURER;
        }
    };

    /* JADX INFO: renamed from: com.roblox.client.shortcuts.PinShortcutHandler$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.shortcuts.PinShortcutHandler", m26366f = "PinShortcutHandler.kt", m26367l = {176}, m26368m = "loadIcon", m26369v = 1)
    public static final class C3037a extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f12185A;

        /* JADX INFO: renamed from: t */
        public Object f12186t;

        /* JADX INFO: renamed from: u */
        public Object f12187u;

        /* JADX INFO: renamed from: v */
        public Object f12188v;

        /* JADX INFO: renamed from: w */
        public Object f12189w;

        /* JADX INFO: renamed from: x */
        public int f12190x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f12191y;

        public C3037a(InterfaceC4681b<? super C3037a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12191y = obj;
            this.f12185A |= Integer.MIN_VALUE;
            return PinShortcutHandler.this.loadIcon(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.shortcuts.PinShortcutHandler$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.shortcuts.PinShortcutHandler$requestPinShortcut$1", m26366f = "PinShortcutHandler.kt", m26367l = {122, 157}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3038b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public /* synthetic */ Object f12193A;

        /* JADX INFO: renamed from: B */
        public final /* synthetic */ String f12194B;

        /* JADX INFO: renamed from: C */
        public final /* synthetic */ Uri f12195C;

        /* JADX INFO: renamed from: D */
        public final /* synthetic */ long f12196D;

        /* JADX INFO: renamed from: E */
        public final /* synthetic */ String f12197E;

        /* JADX INFO: renamed from: F */
        public final /* synthetic */ String f12198F;

        /* JADX INFO: renamed from: t */
        public Object f12199t;

        /* JADX INFO: renamed from: u */
        public Object f12200u;

        /* JADX INFO: renamed from: v */
        public Object f12201v;

        /* JADX INFO: renamed from: w */
        public Object f12202w;

        /* JADX INFO: renamed from: x */
        public Object f12203x;

        /* JADX INFO: renamed from: y */
        public boolean f12204y;

        /* JADX INFO: renamed from: z */
        public int f12205z;

        /* JADX INFO: renamed from: com.roblox.client.shortcuts.PinShortcutHandler$b$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.shortcuts.PinShortcutHandler$requestPinShortcut$1$1", m26366f = "PinShortcutHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f12206t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ Context f12207u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ String f12208v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, String str, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f12207u = context;
                this.f12208v = str;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f12207u, this.f12208v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f12206t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                Context context = this.f12207u;
                Toast.makeText(context, context.getString(C1303r0.f5404L0, this.f12208v), 0).show();
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3038b(String str, Uri uri, long j10, String str2, String str3, InterfaceC4681b<? super C3038b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12194B = str;
            this.f12195C = uri;
            this.f12196D = j10;
            this.f12197E = str2;
            this.f12198F = str3;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            C3038b c3038b = new C3038b(this.f12194B, this.f12195C, this.f12196D, this.f12197E, this.f12198F, interfaceC4681b);
            c3038b.f12193A = obj;
            return c3038b;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3038b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x014e, code lost:
        
            if (p019av.C0987i.m5707g(r8, r9, r12) == r1) goto L29;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Context contextM15178f;
            PendingIntent broadcast;
            C7866c c7866cM32321a;
            Object objM52691b;
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f12193A;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12205z;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    contextM15178f = RobloxApplication.m15178f();
                    PinShortcutHandler pinShortcutHandler = PinShortcutHandler.INSTANCE;
                    Intrinsics.checkNotNull(contextM15178f);
                    String str = this.f12194B;
                    this.f12193A = interfaceC1021p0;
                    this.f12199t = contextM15178f;
                    this.f12205z = 1;
                    obj = pinShortcutHandler.loadIcon(contextM15178f, str, this);
                    if (obj != objM24843e) {
                    }
                    return objM24843e;
                }
                if (i10 == 1) {
                    contextM15178f = (Context) this.f12199t;
                    C13947o.m52701b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
                C13946n.Companion companion = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C6005b.m26361a(C7868e.m32349n(contextM15178f, c7866cM32321a, broadcast.getIntentSender())));
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            IconCompat iconCompat = (IconCompat) obj;
            Intent intent = new Intent("android.intent.action.VIEW", this.f12195C).setPackage(contextM15178f.getPackageName());
            Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
            broadcast = PendingIntent.getBroadcast(contextM15178f, (int) this.f12196D, new Intent(contextM15178f, (Class<?>) PinShortcutConfirmationReceiver.class).putExtra("placeId", this.f12196D), 201326592);
            C7866c.b bVarM32324d = new C7866c.b(contextM15178f, this.f12197E).m32328h(this.f12198F).m32323c(iconCompat).m32324d(intent);
            if (C1336h.m7066a().mo7125I1()) {
                C5940f c5940f = C5940f.f23041a;
                Intrinsics.checkNotNull(contextM15178f);
                bVarM32324d.m32322b(c5940f.m26196b(contextM15178f));
            }
            c7866cM32321a = bVarM32324d.m32321a();
            Intrinsics.checkNotNullExpressionValue(c7866cM32321a, "build(...)");
            long j10 = this.f12196D;
            Throwable thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e != null) {
                C9721q.m38951k(PinShortcutHandler.TAG, "Pin request rejected for placeId=" + j10 + ": " + thM52694e);
                return Unit.f28062a;
            }
            boolean zBooleanValue = ((Boolean) objM52691b).booleanValue();
            C5936b.f23035a.m26189d(this.f12196D);
            if (zBooleanValue) {
                PinShortcutHandler pinShortcutHandler2 = PinShortcutHandler.INSTANCE;
                Set silentManufacturers = pinShortcutHandler2.getSilentManufacturers();
                String lowerCase = pinShortcutHandler2.getManufacturerProvider$NativeShell_googleProdRelease().invoke().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (silentManufacturers.contains(lowerCase)) {
                    pinShortcutHandler2.onPinConfirmed$NativeShell_googleProdRelease(this.f12196D);
                    AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
                    a aVar = new a(contextM15178f, this.f12198F, null);
                    this.f12193A = C6015l.m26378a(interfaceC1021p0);
                    this.f12199t = C6015l.m26378a(contextM15178f);
                    this.f12200u = C6015l.m26378a(iconCompat);
                    this.f12201v = C6015l.m26378a(intent);
                    this.f12202w = C6015l.m26378a(broadcast);
                    this.f12203x = C6015l.m26378a(c7866cM32321a);
                    this.f12204y = zBooleanValue;
                    this.f12205z = 2;
                }
            }
            return Unit.f28062a;
        }
    }

    private PinShortcutHandler() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_silentManufacturers_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String lowerCase = StringsKt.m30509n1(it).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _get_silentManufacturers_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > 0;
    }

    private final IconCompat fallbackIcon(Context context) {
        IconCompat iconCompatM1932d = IconCompat.m1932d(context, C1300q0.f5365a);
        Intrinsics.checkNotNullExpressionValue(iconCompatM1932d, "createWithResource(...)");
        return iconCompatM1932d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<String> getSilentManufacturers() {
        String strMo7115G5 = C1336h.m7066a().mo7115G5();
        Intrinsics.checkNotNullExpressionValue(strMo7115G5, "PinShortcutSilentManufacturers(...)");
        return C13422p.m51117A(C13422p.m51122p(C13422p.m51130x(StringsKt.m30465P0(strMo7115G5, new char[]{','}, false, 0, 6, null), new Function1() { // from class: gk.c
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PinShortcutHandler._get_silentManufacturers_$lambda$0((String) obj);
            }
        }), new Function1() { // from class: gk.d
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PinShortcutHandler._get_silentManufacturers_$lambda$1((String) obj));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadIcon(Context context, String str, InterfaceC4681b<? super IconCompat> interfaceC4681b) {
        C3037a c3037a;
        Object objM52691b;
        IconCompat iconCompatM1930b;
        if (interfaceC4681b instanceof C3037a) {
            c3037a = (C3037a) interfaceC4681b;
            int i10 = c3037a.f12185A;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3037a.f12185A = i10 - Integer.MIN_VALUE;
            } else {
                c3037a = new C3037a(interfaceC4681b);
            }
        } else {
            c3037a = new C3037a(interfaceC4681b);
        }
        Object objMo31122a = c3037a.f12191y;
        Object objM24843e = C5447c.m24843e();
        int i11 = c3037a.f12185A;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objMo31122a);
                if (str.length() == 0) {
                    return fallbackIcon(context);
                }
                C13946n.Companion companion = C13946n.INSTANCE;
                ImageRequest imageRequestM50266b = C13151j.m50326a(new ImageRequest.a(context).m50267c(str), false).m50266b();
                InterfaceC7468s interfaceC7468sM31035a = C7447d0.m31035a(context);
                c3037a.f12186t = context;
                c3037a.f12187u = C6015l.m26378a(str);
                c3037a.f12188v = C6015l.m26378a(this);
                c3037a.f12189w = C6015l.m26378a(imageRequestM50266b);
                c3037a.f12190x = 0;
                c3037a.f12185A = 1;
                objMo31122a = interfaceC7468sM31035a.mo31122a(imageRequestM50266b, c3037a);
                if (objMo31122a == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = (Context) c3037a.f12186t;
                C13947o.m52701b(objMo31122a);
            }
            InterfaceC7463n image = ((InterfaceC13152k) objMo31122a).getImage();
            objM52691b = C13946n.m52691b(image != null ? C7471v.m31149g(image, 0, 0, 3, null) : null);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Bitmap bitmap = (Bitmap) (C13946n.m52696g(objM52691b) ? null : objM52691b);
        return (bitmap == null || (iconCompatM1930b = IconCompat.m1930b(bitmap)) == null) ? fallbackIcon(context) : iconCompatM1930b;
    }

    private final void requestPinShortcut(long placeId, String thumbnailUrl, String experienceName, String shortcutId, Uri deepLink) {
        C0997k.m5804d(coroutineScope, null, null, new C3038b(thumbnailUrl, deepLink, placeId, shortcutId, experienceName, null), 3, null);
    }

    @NotNull
    public final InterfaceC1021p0 getCoroutineScope$NativeShell_googleProdRelease() {
        return coroutineScope;
    }

    @NotNull
    public final Function0<String> getManufacturerProvider$NativeShell_googleProdRelease() {
        return manufacturerProvider;
    }

    @Override // com.roblox.protocols.pinshortcutplatforminterface.generated.IPlatformPinShortcut
    public boolean isAvailable() {
        return C7868e.m32342g(RobloxApplication.m15178f());
    }

    @Override // com.roblox.protocols.pinshortcutplatforminterface.generated.IPlatformPinShortcut
    public boolean isPinExperienceV2Available() {
        return C1336h.m7066a().mo7249a1() && isAvailable();
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onCreate(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (C1336h.m7066a().mo7079B4() && !C1025q0.m5919i(coroutineScope)) {
            coroutineScope = C1025q0.m5911a(C0979g1.m5662b().plus(C1063z2.m5969b(null, 1, null)));
        }
        IPinShortcutHandlerCore.setPlatformImpl(this);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onDestroy(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C1025q0.m5916f(coroutineScope, null, 1, null);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onPause(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onPause(interfaceC0716s);
    }

    public final void onPinConfirmed$NativeShell_googleProdRelease(long placeId) {
        C9721q.m38948h(TAG, "Shortcut pinned for placeId=" + placeId);
        C5936b.f23035a.m26190e(placeId);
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

    @Override // com.roblox.protocols.pinshortcutplatforminterface.generated.IPlatformPinShortcut
    public void pinExperience(long placeId, @NotNull String thumbnailUrl, @NotNull String experienceName) {
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(experienceName, "experienceName");
        Uri uriBuild = Uri.parse(DEEP_LINK_BASE).buildUpon().appendQueryParameter("placeId", String.valueOf(placeId)).appendQueryParameter(PARAM_JOIN_ORIGIN, JOIN_ORIGIN_PINNED_SHORTCUT).build();
        String strM26193h = C5936b.f23035a.m26193h(placeId);
        Intrinsics.checkNotNull(uriBuild);
        requestPinShortcut(placeId, thumbnailUrl, experienceName, strM26193h, uriBuild);
    }

    @Override // com.roblox.protocols.pinshortcutplatforminterface.generated.IPlatformPinShortcut
    public void pinExperienceV2(long placeId, long universeId, @NotNull String thumbnailUrl, @NotNull String experienceName) {
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(experienceName, "experienceName");
        Uri uriBuild = Uri.parse(EXPERIENCE_DETAILS_DEEP_LINK_BASE).buildUpon().appendQueryParameter(PARAM_GAME_ID, String.valueOf(universeId)).appendQueryParameter(PARAM_HOME_ROOT, "true").appendQueryParameter(PARAM_CONTEXT, CONTEXT_PINNED_SHORTCUT).appendQueryParameter(PARAM_FULL_VIEW, "true").build();
        String strM26192g = C5936b.f23035a.m26192g(placeId);
        Intrinsics.checkNotNull(uriBuild);
        requestPinShortcut(placeId, thumbnailUrl, experienceName, strM26192g, uriBuild);
    }

    public final void setCoroutineScope$NativeShell_googleProdRelease(@NotNull InterfaceC1021p0 interfaceC1021p0) {
        Intrinsics.checkNotNullParameter(interfaceC1021p0, "<set-?>");
        coroutineScope = interfaceC1021p0;
    }

    public final void setManufacturerProvider$NativeShell_googleProdRelease(@NotNull Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        manufacturerProvider = function0;
    }
}
