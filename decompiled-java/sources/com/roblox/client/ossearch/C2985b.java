package com.roblox.client.ossearch;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.shortcuts.PinShortcutHandler;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p284m2.C7868e;
import p340ok.C9721q;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.roblox.client.ossearch.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\bJ\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\rJ\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\bR(\u0010\u001f\u001a\u00020\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\f\u0010\u0019\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, m29992d2 = {"Lcom/roblox/client/ossearch/b;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "h", "(Landroid/content/Context;)V", "f", BuildConfig.FLAVOR, PinShortcutHandler.EXTRA_PLACE_ID, "b", "(Landroid/content/Context;J)V", "Landroid/content/Intent;", "intent", "c", "(Landroid/content/Context;Landroid/content/Intent;)V", "g", "d", "(Landroid/content/Context;)J", "timestampMs", "e", "a", "Lav/p0;", "Lav/p0;", "getCoroutineScope$NativeShell_googleProdRelease", "()Lav/p0;", "setCoroutineScope$NativeShell_googleProdRelease", "(Lav/p0;)V", "getCoroutineScope$NativeShell_googleProdRelease$annotations", "coroutineScope", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C2985b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C2985b f11845a = new C2985b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static InterfaceC1021p0 coroutineScope = C1025q0.m5911a(C0979g1.m5662b().plus(C1063z2.m5969b(null, 1, null)));

    /* JADX INFO: renamed from: com.roblox.client.ossearch.b$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchManager$onSearchShortcutLaunch$1", m26366f = "OSSearchManager.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f11847t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f11848u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Context f11849v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Intent f11850w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Intent intent, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f11849v = context;
            this.f11850w = intent;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f11849v, this.f11850w, interfaceC4681b);
            aVar.f11848u = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM52691b;
            C5447c.m24843e();
            if (this.f11847t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            Context context = this.f11849v;
            Intent intent = this.f11850w;
            try {
                C13946n.Companion companion = C13946n.INSTANCE;
                InterfaceC2987d.Companion companion2 = InterfaceC2987d.INSTANCE;
                Intrinsics.checkNotNull(context);
                companion2.m15678a(context).mo15669a(context, intent);
                objM52691b = C13946n.m52691b(Unit.f28062a);
            } catch (Throwable th2) {
                C13946n.Companion companion3 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            Throwable thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e != null) {
                C9721q.m38951k("OSSearchManager", "Could not replace used search shortcut: " + thM52694e.getMessage());
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ossearch.b$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchManager$stopSyncAndDeleteIndex$1", m26366f = "OSSearchManager.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f11851t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f11852u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f11852u = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f11852u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f11851t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C2988e.INSTANCE.m15691a().m15687f();
            C7868e.m32344i(this.f11852u);
            C2985b c2985b = C2985b.f11845a;
            Context context = this.f11852u;
            Intrinsics.checkNotNull(context);
            c2985b.m15664a(context);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m15659b(@NotNull Context context, long placeId) {
        Intrinsics.checkNotNullParameter(context, "context");
        C9721q.m38948h("OSSearchManager", "Scheduling search result fetch for placeId: " + placeId);
        OSSearchSingleResultFetchWorker.INSTANCE.m15643b(context, placeId);
    }

    /* JADX INFO: renamed from: c */
    public static final void m15660c(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        C0997k.m5804d(coroutineScope, null, null, new a(context.getApplicationContext(), new Intent(intent), null), 3, null);
    }

    /* JADX INFO: renamed from: f */
    public static final void m15661f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C9721q.m38948h("OSSearchManager", "Scheduling periodic OS search index sync");
        OSSearchIndexSyncWorker.INSTANCE.m15637d(context);
    }

    /* JADX INFO: renamed from: g */
    public static final void m15662g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C9721q.m38948h("OSSearchManager", "Stopping OS search sync and deleting index");
        OSSearchIndexSyncWorker.Companion c2974a = OSSearchIndexSyncWorker.INSTANCE;
        c2974a.m15634a(context);
        c2974a.m15635b(context);
        OSSearchSingleResultFetchWorker.INSTANCE.m15642a(context);
        C0997k.m5804d(coroutineScope, null, null, new b(context.getApplicationContext(), null), 3, null);
    }

    /* JADX INFO: renamed from: h */
    public static final void m15663h(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C9721q.m38948h("OSSearchManager", "Triggering OS search index sync on login");
        OSSearchIndexSyncWorker.INSTANCE.m15636c(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m15664a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("os_search_sync", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.remove("os_search_next_sync_timestamp_ms");
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: d */
    public final long m15665d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences("os_search_sync", 0).getLong("os_search_next_sync_timestamp_ms", 0L);
    }

    /* JADX INFO: renamed from: e */
    public final void m15666e(@NotNull Context context, long timestampMs) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("os_search_sync", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong("os_search_next_sync_timestamp_ms", timestampMs);
        editorEdit.apply();
    }
}
