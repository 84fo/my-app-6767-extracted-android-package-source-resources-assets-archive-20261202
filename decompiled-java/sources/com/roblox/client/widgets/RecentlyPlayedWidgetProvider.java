package com.roblox.client.widgets;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p104eh.C4258o;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import tk.C11393b;
import tk.EnumC11397f;
import tk.EnumC11398g;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m29992d2 = {"Lcom/roblox/client/widgets/RecentlyPlayedWidgetProvider;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", BuildConfig.FLAVOR, "appWidgetIds", BuildConfig.FLAVOR, "onUpdate", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V", BuildConfig.FLAVOR, "appWidgetId", "Landroid/os/Bundle;", "newOptions", "onAppWidgetOptionsChanged", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;ILandroid/os/Bundle;)V", "onDeleted", "(Landroid/content/Context;[I)V", "Lav/p0;", "a", "Lav/p0;", "scope", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class RecentlyPlayedWidgetProvider extends AppWidgetProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 scope = C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(C0979g1.m5662b()));

    /* JADX INFO: renamed from: com.roblox.client.widgets.RecentlyPlayedWidgetProvider$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetProvider$onAppWidgetOptionsChanged$1", m26366f = "RecentlyPlayedWidgetProvider.kt", m26367l = {76}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3063a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f12370t;

        /* JADX INFO: renamed from: u */
        public int f12371u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Context f12372v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Bundle f12373w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ AppWidgetManager f12374x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ int f12375y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ BroadcastReceiver.PendingResult f12376z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3063a(Context context, Bundle bundle, AppWidgetManager appWidgetManager, int i10, BroadcastReceiver.PendingResult pendingResult, InterfaceC4681b<? super C3063a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12372v = context;
            this.f12373w = bundle;
            this.f12374x = appWidgetManager;
            this.f12375y = i10;
            this.f12376z = pendingResult;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3063a(this.f12372v, this.f12373w, this.f12374x, this.f12375y, this.f12376z, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3063a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C3063a c3063a;
            C3070a.WidgetLayoutConfig widgetLayoutConfig;
            Throwable th2;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12371u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                try {
                    C3070a c3070a = C3070a.f12436a;
                    Context context = this.f12372v;
                    C3070a.WidgetLayoutConfig widgetLayoutConfigM16157i = c3070a.m16157i(context, this.f12373w, RecentlyPlayedWidgetHandler.INSTANCE.getCachedWidgetVariant(context));
                    AppWidgetManager appWidgetManager = this.f12374x;
                    Context context2 = this.f12372v;
                    int i11 = this.f12375y;
                    this.f12370t = widgetLayoutConfigM16157i;
                    this.f12371u = 1;
                    c3063a = this;
                    try {
                        if (c3070a.m16163o(appWidgetManager, context2, i11, widgetLayoutConfigM16157i, c3063a) == objM24843e) {
                            return objM24843e;
                        }
                        widgetLayoutConfig = widgetLayoutConfigM16157i;
                    } catch (Throwable th3) {
                        th = th3;
                        th2 = th;
                        c3063a.f12376z.finish();
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    c3063a = this;
                    th2 = th;
                    c3063a.f12376z.finish();
                    throw th2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                widgetLayoutConfig = (C3070a.WidgetLayoutConfig) this.f12370t;
                try {
                    C13947o.m52701b(obj);
                    c3063a = this;
                } catch (Throwable th5) {
                    th2 = th5;
                    c3063a = this;
                    c3063a.f12376z.finish();
                    throw th2;
                }
            }
            C11393b.m44527b(C4258o.f17475a, "recents", EnumC11397f.SizeChange, widgetLayoutConfig.getTypeName(), EnumC11398g.Home, String.valueOf(c3063a.f12375y));
            c3063a.f12376z.finish();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.RecentlyPlayedWidgetProvider$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetProvider$onUpdate$1", m26366f = "RecentlyPlayedWidgetProvider.kt", m26367l = {38}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3064b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public int f12377A;

        /* JADX INFO: renamed from: B */
        public int f12378B;

        /* JADX INFO: renamed from: C */
        public int f12379C;

        /* JADX INFO: renamed from: D */
        public int f12380D;

        /* JADX INFO: renamed from: E */
        public int f12381E;

        /* JADX INFO: renamed from: F */
        public int f12382F;

        /* JADX INFO: renamed from: G */
        public final /* synthetic */ Context f12383G;

        /* JADX INFO: renamed from: H */
        public final /* synthetic */ int[] f12384H;

        /* JADX INFO: renamed from: I */
        public final /* synthetic */ BroadcastReceiver.PendingResult f12385I;

        /* JADX INFO: renamed from: J */
        public final /* synthetic */ AppWidgetManager f12386J;

        /* JADX INFO: renamed from: t */
        public Object f12387t;

        /* JADX INFO: renamed from: u */
        public Object f12388u;

        /* JADX INFO: renamed from: v */
        public Object f12389v;

        /* JADX INFO: renamed from: w */
        public Object f12390w;

        /* JADX INFO: renamed from: x */
        public Object f12391x;

        /* JADX INFO: renamed from: y */
        public Object f12392y;

        /* JADX INFO: renamed from: z */
        public int f12393z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3064b(Context context, int[] iArr, BroadcastReceiver.PendingResult pendingResult, AppWidgetManager appWidgetManager, InterfaceC4681b<? super C3064b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12383G = context;
            this.f12384H = iArr;
            this.f12385I = pendingResult;
            this.f12386J = appWidgetManager;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3064b(this.f12383G, this.f12384H, this.f12385I, this.f12386J, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3064b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x005e A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:6:0x002e, B:22:0x009c, B:15:0x005e, B:17:0x0066, B:18:0x0068, B:13:0x0046), top: B:28:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:17:0x0066 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:6:0x002e, B:22:0x009c, B:15:0x005e, B:17:0x0066, B:18:0x0068, B:13:0x0046), top: B:28:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:20:0x0097 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0098  */
        /* JADX WARN: Code duplicated, block: B:24:0x00b4  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0098 -> B:22:0x009c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                r20 = this;
                r5 = r20
                java.lang.Object r6 = p140fu.C5447c.m24843e()
                int r0 = r5.f12382F
                r7 = 0
                r8 = 1
                if (r0 == 0) goto L43
                if (r0 != r8) goto L3b
                int r0 = r5.f12380D
                int r1 = r5.f12378B
                int r2 = r5.f12377A
                int r3 = r5.f12393z
                java.lang.Object r4 = r5.f12392y
                android.os.Bundle r4 = (android.os.Bundle) r4
                java.lang.Object r4 = r5.f12391x
                com.roblox.client.widgets.a$b r4 = (com.roblox.client.widgets.C3070a.WidgetLayoutConfig) r4
                java.lang.Object r9 = r5.f12390w
                android.content.Context r9 = (android.content.Context) r9
                java.lang.Object r10 = r5.f12389v
                android.appwidget.AppWidgetManager r10 = (android.appwidget.AppWidgetManager) r10
                java.lang.Object r11 = r5.f12388u
                int[] r11 = (int[]) r11
                java.lang.Object r12 = r5.f12387t
                java.lang.String r12 = (java.lang.String) r12
                p634zt.C13947o.m52701b(r21)     // Catch: java.lang.Throwable -> L38
                r13 = r12
                r12 = r11
                r11 = r3
                r3 = r1
                r1 = r10
                goto L9c
            L38:
                r0 = move-exception
                goto Lbc
            L3b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L43:
                p634zt.C13947o.m52701b(r21)
                com.roblox.client.widgets.RecentlyPlayedWidgetHandler r0 = com.roblox.client.widgets.RecentlyPlayedWidgetHandler.INSTANCE     // Catch: java.lang.Throwable -> L38
                android.content.Context r1 = r5.f12383G     // Catch: java.lang.Throwable -> L38
                java.lang.String r0 = r0.getCachedWidgetVariant(r1)     // Catch: java.lang.Throwable -> L38
                int[] r1 = r5.f12384H     // Catch: java.lang.Throwable -> L38
                android.appwidget.AppWidgetManager r2 = r5.f12386J     // Catch: java.lang.Throwable -> L38
                android.content.Context r3 = r5.f12383G     // Catch: java.lang.Throwable -> L38
                int r4 = r1.length     // Catch: java.lang.Throwable -> L38
                r13 = r0
                r12 = r1
                r1 = r2
                r2 = r3
                r9 = r4
                r10 = r7
                r11 = r10
            L5c:
                if (r10 >= r9) goto Lb4
                r3 = r12[r10]     // Catch: java.lang.Throwable -> L38
                android.os.Bundle r0 = r1.getAppWidgetOptions(r3)     // Catch: java.lang.Throwable -> L38
                if (r0 != 0) goto L68
                android.os.Bundle r0 = android.os.Bundle.EMPTY     // Catch: java.lang.Throwable -> L38
            L68:
                com.roblox.client.widgets.a r4 = com.roblox.client.widgets.C3070a.f12436a     // Catch: java.lang.Throwable -> L38
                p638kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L38
                r14 = r4
                com.roblox.client.widgets.a$b r4 = r14.m16157i(r2, r0, r13)     // Catch: java.lang.Throwable -> L38
                r5.f12387t = r13     // Catch: java.lang.Throwable -> L38
                r5.f12388u = r12     // Catch: java.lang.Throwable -> L38
                r5.f12389v = r1     // Catch: java.lang.Throwable -> L38
                r5.f12390w = r2     // Catch: java.lang.Throwable -> L38
                r5.f12391x = r4     // Catch: java.lang.Throwable -> L38
                java.lang.Object r0 = gu.C6015l.m26378a(r0)     // Catch: java.lang.Throwable -> L38
                r5.f12392y = r0     // Catch: java.lang.Throwable -> L38
                r5.f12393z = r11     // Catch: java.lang.Throwable -> L38
                r5.f12377A = r10     // Catch: java.lang.Throwable -> L38
                r5.f12378B = r9     // Catch: java.lang.Throwable -> L38
                r5.f12379C = r3     // Catch: java.lang.Throwable -> L38
                r5.f12380D = r3     // Catch: java.lang.Throwable -> L38
                r5.f12381E = r7     // Catch: java.lang.Throwable -> L38
                r5.f12382F = r8     // Catch: java.lang.Throwable -> L38
                r0 = r14
                java.lang.Object r0 = r0.m16163o(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L38
                if (r0 != r6) goto L98
                return r6
            L98:
                r0 = r3
                r3 = r9
                r9 = r2
                r2 = r10
            L9c:
                eh.o r14 = p104eh.C4258o.f17475a     // Catch: java.lang.Throwable -> L38
                java.lang.String r15 = "recents"
                tk.f r16 = tk.EnumC11397f.Update     // Catch: java.lang.Throwable -> L38
                java.lang.String r17 = r4.getTypeName()     // Catch: java.lang.Throwable -> L38
                tk.g r18 = tk.EnumC11398g.Home     // Catch: java.lang.Throwable -> L38
                java.lang.String r19 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L38
                tk.C11393b.m44527b(r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Throwable -> L38
                int r10 = r2 + 1
                r2 = r9
                r9 = r3
                goto L5c
            Lb4:
                android.content.BroadcastReceiver$PendingResult r0 = r5.f12385I
                r0.finish()
                kotlin.Unit r0 = p638kotlin.Unit.f28062a
                return r0
            Lbc:
                android.content.BroadcastReceiver$PendingResult r1 = r5.f12385I
                r1.finish()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.roblox.client.widgets.RecentlyPlayedWidgetProvider.C3064b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onAppWidgetOptionsChanged(@NotNull Context context, @NotNull AppWidgetManager appWidgetManager, int appWidgetId, @NotNull Bundle newOptions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appWidgetManager, "appWidgetManager");
        Intrinsics.checkNotNullParameter(newOptions, "newOptions");
        C0997k.m5804d(this.scope, null, null, new C3063a(context, newOptions, appWidgetManager, appWidgetId, goAsync(), null), 3, null);
        super.onAppWidgetOptionsChanged(context, appWidgetManager, appWidgetId, newOptions);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDeleted(@NotNull Context context, @NotNull int[] appWidgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appWidgetIds, "appWidgetIds");
        super.onDeleted(context, appWidgetIds);
        for (int i10 : appWidgetIds) {
            C11393b.m44527b(C4258o.f17475a, "recents", EnumC11397f.Remove, RecentlyPlayedWidgetHandler.EnumC3058a.V1.getValue(), EnumC11398g.Home, String.valueOf(i10));
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(@NotNull Context context, @NotNull AppWidgetManager appWidgetManager, @NotNull int[] appWidgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appWidgetManager, "appWidgetManager");
        Intrinsics.checkNotNullParameter(appWidgetIds, "appWidgetIds");
        C0997k.m5804d(this.scope, null, null, new C3064b(context, appWidgetIds, goAsync(), appWidgetManager, null), 3, null);
    }
}
