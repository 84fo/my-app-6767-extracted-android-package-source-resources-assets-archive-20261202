package com.roblox.client.widgets;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import bh.C1250b1;
import bi.C1336h;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.roblox.client.RobloxApplication;
import com.roblox.client.shortcuts.PinShortcutHandler;
import com.roblox.client.widgets.RecentlyPlayedWidgetHandler;
import com.roblox.universalapp.messagebus.MessageBus;
import com.roblox.universalapp.widgets.JNIWidgetDataProtocol;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p104eh.C4258o;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p634zt.C13941i;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import tk.C11393b;
import tk.C11394c;
import tk.EnumC11397f;
import tk.EnumC11398g;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001<B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ+\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u0011H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0087@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0000@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010.\u001a\u00020'8\u0000@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R#\u0010;\u001a\n 7*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u0010:¨\u0006="}, m29992d2 = {"Lcom/roblox/client/widgets/RecentlyPlayedWidgetHandler;", "Landroidx/lifecycle/f;", "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "variant", BuildConfig.FLAVOR, "cacheWidgetVariant", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroidx/lifecycle/s;", "owner", "onCreate", "(Landroidx/lifecycle/s;)V", "onStop", "widgetDataJson", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "thumbnailURLs", "cacheRecentlyPlayedData", "(Ljava/lang/String;Ljava/util/Map;)V", "jsonString", "reformatData", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", BuildConfig.FLAVOR, "isRecentlyPlayedWidgetEnabled", "maybeToggleWidget", "(Landroid/content/Context;ZLeu/b;)Ljava/lang/Object;", "getCachedWidgetVariant", "(Landroid/content/Context;)Ljava/lang/String;", "Ltk/c;", "recentlyPlayedWidgetFileProvider", "Ltk/c;", "TAG", "Ljava/lang/String;", "Lkv/a;", "cacheMutex", "Lkv/a;", "Lav/l0;", "ioDispatcher", "Lav/l0;", "getIoDispatcher$NativeShell_googleProdRelease", "()Lav/l0;", "setIoDispatcher$NativeShell_googleProdRelease", "(Lav/l0;)V", "defaultDispatcher", "getDefaultDispatcher$NativeShell_googleProdRelease", "setDefaultDispatcher$NativeShell_googleProdRelease", "Landroid/content/ComponentName;", "componentName$delegate", "Lzt/h;", "getComponentName", "()Landroid/content/ComponentName;", "componentName", "kotlin.jvm.PlatformType", "recentlyPlayedRequestMessageId$delegate", "getRecentlyPlayedRequestMessageId", "()Ljava/lang/String;", "recentlyPlayedRequestMessageId", "a", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class RecentlyPlayedWidgetHandler implements InterfaceC0690f {

    @NotNull
    private static final String TAG = "RecentlyPlayedWidgetHandler";

    @NotNull
    public static final RecentlyPlayedWidgetHandler INSTANCE = new RecentlyPlayedWidgetHandler();

    @NotNull
    private static final C11394c recentlyPlayedWidgetFileProvider = new C11394c();

    @NotNull
    private static final InterfaceC7383a cacheMutex = C7389g.m30891b(false, 1, null);

    @NotNull
    private static AbstractC1003l0 ioDispatcher = C0979g1.m5662b();

    @NotNull
    private static AbstractC1003l0 defaultDispatcher = C0979g1.m5661a();

    /* JADX INFO: renamed from: componentName$delegate, reason: from kotlin metadata */
    @NotNull
    private static final InterfaceC13940h componentName = C13941i.m52686a(new Function0() { // from class: tk.d
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecentlyPlayedWidgetHandler.componentName_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: recentlyPlayedRequestMessageId$delegate, reason: from kotlin metadata */
    @NotNull
    private static final InterfaceC13940h recentlyPlayedRequestMessageId = C13941i.m52686a(new Function0() { // from class: tk.e
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecentlyPlayedWidgetHandler.recentlyPlayedRequestMessageId_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: com.roblox.client.widgets.RecentlyPlayedWidgetHandler$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m29992d2 = {"Lcom/roblox/client/widgets/RecentlyPlayedWidgetHandler$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum EnumC3058a {
        NO_WIDGET("no_widget"),
        V1("v1"),
        V2("v2");


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC6361a f12346f = C6362b.m27375a(m16141a());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String value;

        EnumC3058a(String str) {
            this.value = str;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.RecentlyPlayedWidgetHandler$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetHandler$cacheRecentlyPlayedData$1", m26366f = "RecentlyPlayedWidgetHandler.kt", m26367l = {216, 119}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3059b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ Map<Long, String> f12348A;

        /* JADX INFO: renamed from: t */
        public Object f12349t;

        /* JADX INFO: renamed from: u */
        public Object f12350u;

        /* JADX INFO: renamed from: v */
        public Object f12351v;

        /* JADX INFO: renamed from: w */
        public int f12352w;

        /* JADX INFO: renamed from: x */
        public int f12353x;

        /* JADX INFO: renamed from: y */
        public int f12354y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ String f12355z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3059b(String str, Map<Long, String> map, InterfaceC4681b<? super C3059b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12355z = str;
            this.f12348A = map;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3059b(this.f12355z, this.f12348A, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3059b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x008c A[Catch: all -> 0x0020, TRY_LEAVE, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001c, B:22:0x0084, B:24:0x008c, B:27:0x0092), top: B:34:0x001c }] */
        /* JADX WARN: Code duplicated, block: B:27:0x0092 A[Catch: all -> 0x0020, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001c, B:22:0x0084, B:24:0x008c, B:27:0x0092), top: B:34:0x001c }] */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC7383a interfaceC7383a;
            String str;
            Map<Long, String> map;
            int i10;
            InterfaceC7383a interfaceC7383a2;
            Throwable th2;
            String str2;
            Context context;
            Object objM24843e = C5447c.m24843e();
            int i11 = this.f12354y;
            try {
                if (i11 == 0) {
                    C13947o.m52701b(obj);
                    interfaceC7383a = RecentlyPlayedWidgetHandler.cacheMutex;
                    str = this.f12355z;
                    Map<Long, String> map2 = this.f12348A;
                    this.f12349t = interfaceC7383a;
                    this.f12350u = str;
                    this.f12351v = map2;
                    this.f12352w = 0;
                    this.f12354y = 1;
                    if (interfaceC7383a.mo221d(null, this) != objM24843e) {
                        map = map2;
                        i10 = 0;
                    }
                    return objM24843e;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = (String) this.f12351v;
                    context = (Context) this.f12350u;
                    interfaceC7383a2 = (InterfaceC7383a) this.f12349t;
                    try {
                        C13947o.m52701b(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            Unit unit = Unit.f28062a;
                            interfaceC7383a2.mo223f(null);
                            return unit;
                        }
                        RecentlyPlayedWidgetUpdateWorker.Companion c3065a = RecentlyPlayedWidgetUpdateWorker.INSTANCE;
                        Intrinsics.checkNotNull(context);
                        c3065a.m16148a(context, str2);
                        Unit unit2 = Unit.f28062a;
                        interfaceC7383a2.mo223f(null);
                        return Unit.f28062a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        interfaceC7383a2.mo223f(null);
                        throw th2;
                    }
                }
                i10 = this.f12352w;
                map = (Map) this.f12351v;
                str = (String) this.f12350u;
                InterfaceC7383a interfaceC7383a3 = (InterfaceC7383a) this.f12349t;
                C13947o.m52701b(obj);
                interfaceC7383a = interfaceC7383a3;
                Context contextM15178f = RobloxApplication.m15178f();
                String strReformatData = RecentlyPlayedWidgetHandler.INSTANCE.reformatData(str, map);
                C11394c c11394c = RecentlyPlayedWidgetHandler.recentlyPlayedWidgetFileProvider;
                Intrinsics.checkNotNull(contextM15178f);
                this.f12349t = interfaceC7383a;
                this.f12350u = contextM15178f;
                this.f12351v = strReformatData;
                this.f12352w = i10;
                this.f12353x = 0;
                this.f12354y = 2;
                Object objM44532b = c11394c.m44532b(contextM15178f, strReformatData, this);
                if (objM44532b != objM24843e) {
                    interfaceC7383a2 = interfaceC7383a;
                    obj = objM44532b;
                    str2 = strReformatData;
                    context = contextM15178f;
                    if (!((Boolean) obj).booleanValue()) {
                        Unit unit3 = Unit.f28062a;
                        interfaceC7383a2.mo223f(null);
                        return unit3;
                    }
                    RecentlyPlayedWidgetUpdateWorker.Companion c3065a2 = RecentlyPlayedWidgetUpdateWorker.INSTANCE;
                    Intrinsics.checkNotNull(context);
                    c3065a2.m16148a(context, str2);
                    Unit unit4 = Unit.f28062a;
                    interfaceC7383a2.mo223f(null);
                    return Unit.f28062a;
                }
                return objM24843e;
            } catch (Throwable th4) {
                interfaceC7383a2 = interfaceC7383a;
                th2 = th4;
                interfaceC7383a2.mo223f(null);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.RecentlyPlayedWidgetHandler$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetHandler", m26366f = "RecentlyPlayedWidgetHandler.kt", m26367l = {180}, m26368m = "maybeToggleWidget", m26369v = 1)
    public static final class C3060c extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f12356A;

        /* JADX INFO: renamed from: t */
        public Object f12357t;

        /* JADX INFO: renamed from: u */
        public Object f12358u;

        /* JADX INFO: renamed from: v */
        public boolean f12359v;

        /* JADX INFO: renamed from: w */
        public int f12360w;

        /* JADX INFO: renamed from: x */
        public int f12361x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f12362y;

        public C3060c(InterfaceC4681b<? super C3060c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12362y = obj;
            this.f12356A |= Integer.MIN_VALUE;
            return RecentlyPlayedWidgetHandler.this.maybeToggleWidget(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.RecentlyPlayedWidgetHandler$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetHandler$onCreate$1", m26366f = "RecentlyPlayedWidgetHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3061d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12364t;

        public C3061d(InterfaceC4681b<? super C3061d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3061d(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3061d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f12364t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            Context contextM15178f = RobloxApplication.m15178f();
            int[] appWidgetIds = AppWidgetManager.getInstance(contextM15178f).getAppWidgetIds(new ComponentName(contextM15178f, (Class<?>) RecentlyPlayedWidgetProvider.class));
            Intrinsics.checkNotNull(appWidgetIds);
            if (!(appWidgetIds.length == 0)) {
                C11393b.m44529d();
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.RecentlyPlayedWidgetHandler$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetHandler$onStop$1", m26366f = "RecentlyPlayedWidgetHandler.kt", m26367l = {77}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3062e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f12365t;

        /* JADX INFO: renamed from: u */
        public Object f12366u;

        /* JADX INFO: renamed from: v */
        public int f12367v;

        /* JADX INFO: renamed from: w */
        public int f12368w;

        public C3062e(InterfaceC4681b<? super C3062e> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3062e(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3062e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            String str;
            int i10;
            Context context;
            Object objM24843e = C5447c.m24843e();
            int i11 = this.f12368w;
            if (i11 == 0) {
                C13947o.m52701b(obj);
                String recentlyPlayedWidgetVariant = JNIWidgetDataProtocol.f12920a.getRecentlyPlayedWidgetVariant();
                boolean z10 = !Intrinsics.m30301c(recentlyPlayedWidgetVariant, EnumC3058a.NO_WIDGET.getValue());
                Context contextM15178f = RobloxApplication.m15178f();
                RecentlyPlayedWidgetHandler recentlyPlayedWidgetHandler = RecentlyPlayedWidgetHandler.INSTANCE;
                Intrinsics.checkNotNull(contextM15178f);
                recentlyPlayedWidgetHandler.cacheWidgetVariant(contextM15178f, recentlyPlayedWidgetVariant);
                this.f12365t = recentlyPlayedWidgetVariant;
                this.f12366u = contextM15178f;
                this.f12367v = z10 ? 1 : 0;
                this.f12368w = 1;
                if (recentlyPlayedWidgetHandler.maybeToggleWidget(contextM15178f, z10, this) == objM24843e) {
                    return objM24843e;
                }
                str = recentlyPlayedWidgetVariant;
                i10 = z10 ? 1 : 0;
                context = contextM15178f;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.f12367v;
                context = (Context) this.f12366u;
                str = (String) this.f12365t;
                C13947o.m52701b(obj);
            }
            if (i10 == 0) {
                return Unit.f28062a;
            }
            int[] appWidgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, (Class<?>) RecentlyPlayedWidgetProvider.class));
            Intrinsics.checkNotNull(appWidgetIds);
            if (appWidgetIds.length == 0) {
                return Unit.f28062a;
            }
            JNIWidgetDataProtocol.f12920a.initializeProtocol();
            MessageBus messageBus = MessageBus.getInstance();
            Intrinsics.checkNotNullExpressionValue(messageBus, "getInstance(...)");
            messageBus.publish(RecentlyPlayedWidgetHandler.INSTANCE.getRecentlyPlayedRequestMessageId(), Intrinsics.m30301c(str, EnumC3058a.V2.getValue()) ? new JSONObject().put(Payload.TYPE, "GameIcon").put("format", "webp").put("width", Barcode.FORMAT_QR_CODE).put("height", Barcode.FORMAT_QR_CODE) : new JSONObject());
            return Unit.f28062a;
        }
    }

    private RecentlyPlayedWidgetHandler() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cacheWidgetVariant(Context context, String variant) {
        SharedPreferences sharedPreferencesM6759U = C1250b1.m6759U(context);
        if (Intrinsics.m30301c(sharedPreferencesM6759U.getString("recently_played_widget_variant", null), variant)) {
            return;
        }
        Intrinsics.checkNotNull(sharedPreferencesM6759U);
        SharedPreferences.Editor editorEdit = sharedPreferencesM6759U.edit();
        editorEdit.putString("recently_played_widget_variant", variant);
        editorEdit.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComponentName componentName_delegate$lambda$0() {
        return new ComponentName(RobloxApplication.m15178f(), (Class<?>) RecentlyPlayedWidgetProvider.class);
    }

    private final ComponentName getComponentName() {
        return (ComponentName) componentName.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getRecentlyPlayedRequestMessageId() {
        return (String) recentlyPlayedRequestMessageId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String recentlyPlayedRequestMessageId_delegate$lambda$0() {
        JNIWidgetDataProtocol jNIWidgetDataProtocol = JNIWidgetDataProtocol.f12920a;
        return MessageBus.getMessageId(jNIWidgetDataProtocol.getProtocolName(), jNIWidgetDataProtocol.getRecentlyPlayedRequestMessage());
    }

    @Keep
    public final void cacheRecentlyPlayedData(@NotNull String widgetDataJson, @NotNull Map<Long, String> thumbnailURLs) {
        Intrinsics.checkNotNullParameter(widgetDataJson, "widgetDataJson");
        Intrinsics.checkNotNullParameter(thumbnailURLs, "thumbnailURLs");
        C0997k.m5804d(C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(defaultDispatcher)), null, null, new C3059b(widgetDataJson, thumbnailURLs, null), 3, null);
    }

    @NotNull
    public final String getCachedWidgetVariant(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = C1250b1.m6759U(context).getString("recently_played_widget_variant", null);
        return string == null ? EnumC3058a.V1.getValue() : string;
    }

    @NotNull
    public final AbstractC1003l0 getDefaultDispatcher$NativeShell_googleProdRelease() {
        return defaultDispatcher;
    }

    @NotNull
    public final AbstractC1003l0 getIoDispatcher$NativeShell_googleProdRelease() {
        return ioDispatcher;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public final Object maybeToggleWidget(@NotNull Context context, boolean z10, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        C3060c c3060c;
        RecentlyPlayedWidgetHandler recentlyPlayedWidgetHandler;
        if (interfaceC4681b instanceof C3060c) {
            c3060c = (C3060c) interfaceC4681b;
            int i10 = c3060c.f12356A;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3060c.f12356A = i10 - Integer.MIN_VALUE;
                recentlyPlayedWidgetHandler = this;
            } else {
                recentlyPlayedWidgetHandler = this;
                c3060c = recentlyPlayedWidgetHandler.new C3060c(interfaceC4681b);
            }
        } else {
            recentlyPlayedWidgetHandler = this;
            c3060c = recentlyPlayedWidgetHandler.new C3060c(interfaceC4681b);
        }
        Object objM44531a = c3060c.f12362y;
        Object objM24843e = C5447c.m24843e();
        int i11 = c3060c.f12356A;
        if (i11 == 0) {
            C13947o.m52701b(objM44531a);
            PackageManager packageManager = context.getPackageManager();
            int componentEnabledSetting = packageManager.getComponentEnabledSetting(recentlyPlayedWidgetHandler.getComponentName());
            int i12 = z10 ? 1 : 2;
            if (componentEnabledSetting == i12) {
                return Unit.f28062a;
            }
            packageManager.setComponentEnabledSetting(recentlyPlayedWidgetHandler.getComponentName(), i12, 1);
            if (z10) {
                C11393b.m44527b(C4258o.f17475a, "recents", EnumC11397f.Enable, BuildConfig.FLAVOR, EnumC11398g.Home, BuildConfig.FLAVOR);
            } else {
                C11393b.m44527b(C4258o.f17475a, "recents", EnumC11397f.Disable, BuildConfig.FLAVOR, EnumC11398g.Home, BuildConfig.FLAVOR);
                C11394c c11394c = new C11394c();
                c3060c.f12357t = C6015l.m26378a(context);
                c3060c.f12358u = C6015l.m26378a(packageManager);
                c3060c.f12359v = z10;
                c3060c.f12360w = componentEnabledSetting;
                c3060c.f12361x = i12;
                c3060c.f12356A = 1;
                objM44531a = c11394c.m44531a(context, c3060c);
                if (objM44531a == objM24843e) {
                    return objM24843e;
                }
            }
            return Unit.f28062a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C13947o.m52701b(objM44531a);
        if (!((Boolean) objM44531a).booleanValue()) {
            Log.e(TAG, "Recently Played Widget cache cleanup failed");
        }
        return Unit.f28062a;
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onCreate(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (C1336h.m7066a().mo7238Y3()) {
            C0997k.m5804d(C0718t.m3722a(owner), ioDispatcher, null, new C3061d(null), 2, null);
        }
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onDestroy(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onDestroy(interfaceC0716s);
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
    public void onStop(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C0997k.m5804d(C0718t.m3722a(owner), ioDispatcher, null, new C3062e(null), 2, null);
    }

    @NotNull
    public final String reformatData(@NotNull String jsonString, @NotNull Map<Long, String> thumbnailURLs) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(thumbnailURLs, "thumbnailURLs");
        JSONArray jSONArray = new JSONArray(jsonString);
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            String str = thumbnailURLs.get(Long.valueOf(jSONObject.optLong(PinShortcutHandler.EXTRA_PLACE_ID)));
            if (str != null) {
                jSONObject.put("thumbnailUrl", str);
            }
            jSONObject.remove("thumbnailPath");
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void setDefaultDispatcher$NativeShell_googleProdRelease(@NotNull AbstractC1003l0 abstractC1003l0) {
        Intrinsics.checkNotNullParameter(abstractC1003l0, "<set-?>");
        defaultDispatcher = abstractC1003l0;
    }

    public final void setIoDispatcher$NativeShell_googleProdRelease(@NotNull AbstractC1003l0 abstractC1003l0) {
        Intrinsics.checkNotNullParameter(abstractC1003l0, "<set-?>");
        ioDispatcher = abstractC1003l0;
    }
}
