package com.roblox.client.ossearch;

import android.content.Context;
import androidx.work.AbstractC0839c;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import cl.C1672g;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.roblox.platform.http.interfaces.NotificationsInterface;
import com.roblox.platform.http.returntypes.ossearch.SearchIndexItem;
import com.roblox.platform.http.returntypes.ossearch.SearchIndexItemsResult;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0972f;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p176hj.C6203c;
import p176hj.ThumbnailResult;
import p340ok.C9721q;
import p583y5.AbstractC13121p0;
import p583y5.C13096d;
import p583y5.C13103g0;
import p583y5.C13140z;
import p583y5.EnumC13106i;
import p583y5.EnumC13108j;
import p583y5.EnumC13136x;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 \u000e2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR(\u0010\u0014\u001a\u00020\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\f\u0010\r\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R.\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m29992d2 = {"Lcom/roblox/client/ossearch/OSSearchIndexSyncWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", "Lav/l0;", "a", "Lav/l0;", "c", "()Lav/l0;", "setIoDispatcher$NativeShell_googleProdRelease", "(Lav/l0;)V", "getIoDispatcher$NativeShell_googleProdRelease$annotations", "()V", "ioDispatcher", "Lkotlin/Function0;", BuildConfig.FLAVOR, "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "setClock$NativeShell_googleProdRelease", "(Lkotlin/jvm/functions/Function0;)V", "getClock$NativeShell_googleProdRelease$annotations", "clock", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class OSSearchIndexSyncWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public AbstractC1003l0 ioDispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Function0<Long> clock;

    /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchIndexSyncWorker$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m29992d2 = {"Lcom/roblox/client/ossearch/OSSearchIndexSyncWorker$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "c", "(Landroid/content/Context;)V", "d", "b", "a", BuildConfig.FLAVOR, "PERIODIC_SYNC_WORK_NAME", "Ljava/lang/String;", "IMMEDIATE_SYNC_WORK_NAME", "TAG", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m15634a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.m50143a(applicationContext).mo50137b("fetch_search_results");
        }

        /* JADX INFO: renamed from: b */
        public final void m15635b(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.m50143a(applicationContext).mo50137b("periodic_fetch_search_results");
        }

        /* JADX INFO: renamed from: c */
        public final void m15636c(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C9721q.m38948h("OSSearchIndexSyncWorker", "Scheduling immediate OS search index sync");
            AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.m50143a(applicationContext).m50142g("fetch_search_results", EnumC13108j.KEEP, new C13140z.a(OSSearchIndexSyncWorker.class).m50158k(new C13096d(EnumC13136x.CONNECTED, false, true, true, 2, null)).m50151b());
        }

        /* JADX INFO: renamed from: d */
        public final void m15637d(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C9721q.m38948h("OSSearchIndexSyncWorker", "Scheduling periodic OS search index sync");
            Duration durationOfDays = Duration.ofDays(1L);
            AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            AbstractC13121p0 abstractC13121p0M50143a = companion.m50143a(applicationContext);
            EnumC13106i enumC13106i = EnumC13106i.KEEP;
            Intrinsics.checkNotNull(durationOfDays);
            abstractC13121p0M50143a.mo50140e("periodic_fetch_search_results", enumC13106i, new C13103g0.a(OSSearchIndexSyncWorker.class, durationOfDays).m50158k(new C13096d(EnumC13136x.CONNECTED, false, true, true, 2, null)).m50151b());
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchIndexSyncWorker$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class C2975b extends C7265k implements Function0<Long> {

        /* JADX INFO: renamed from: a */
        public static final C2975b f11781a = new C2975b();

        public C2975b() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchIndexSyncWorker$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker", m26366f = "OSSearchIndexSyncWorker.kt", m26367l = {34, 42, 45}, m26368m = "doWork", m26369v = 1)
    public static final class C2976c extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public long f11782t;

        /* JADX INFO: renamed from: u */
        public Object f11783u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f11784v;

        /* JADX INFO: renamed from: x */
        public int f11786x;

        public C2976c(InterfaceC4681b<? super C2976c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11784v = obj;
            this.f11786x |= Integer.MIN_VALUE;
            return OSSearchIndexSyncWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchIndexSyncWorker$d */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Landroidx/work/c$a;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lav/p0;)Landroidx/work/c$a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$2", m26366f = "OSSearchIndexSyncWorker.kt", m26367l = {48, 49, 52, 63, Barcode.FORMAT_EAN_8}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C2977d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a>, Object> {

        /* JADX INFO: renamed from: A */
        public /* synthetic */ Object f11787A;

        /* JADX INFO: renamed from: C */
        public final /* synthetic */ C2988e f11789C;

        /* JADX INFO: renamed from: t */
        public Object f11790t;

        /* JADX INFO: renamed from: u */
        public Object f11791u;

        /* JADX INFO: renamed from: v */
        public Object f11792v;

        /* JADX INFO: renamed from: w */
        public Object f11793w;

        /* JADX INFO: renamed from: x */
        public int f11794x;

        /* JADX INFO: renamed from: y */
        public int f11795y;

        /* JADX INFO: renamed from: z */
        public int f11796z;

        /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchIndexSyncWorker$d$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$2$1$1", m26366f = "OSSearchIndexSyncWorker.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f11797t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ OSSearchIndexSyncWorker f11798u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OSSearchIndexSyncWorker oSSearchIndexSyncWorker, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f11798u = oSSearchIndexSyncWorker;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f11798u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f11797t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                InterfaceC2987d.Companion companion = InterfaceC2987d.INSTANCE;
                Context applicationContext = this.f11798u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                InterfaceC2987d interfaceC2987dM15678a = companion.m15678a(applicationContext);
                Context applicationContext2 = this.f11798u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                interfaceC2987dM15678a.mo15670b(applicationContext2);
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchIndexSyncWorker$d$b */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$2$1$2", m26366f = "OSSearchIndexSyncWorker.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f11799t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ OSSearchIndexSyncWorker f11800u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ List<Pair<SearchIndexItem, ThumbnailResult>> f11801v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ SearchIndexItemsResult f11802w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OSSearchIndexSyncWorker oSSearchIndexSyncWorker, List<Pair<SearchIndexItem, ThumbnailResult>> list, SearchIndexItemsResult searchIndexItemsResult, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f11800u = oSSearchIndexSyncWorker;
                this.f11801v = list;
                this.f11802w = searchIndexItemsResult;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f11800u, this.f11801v, this.f11802w, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f11799t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                InterfaceC2987d.Companion companion = InterfaceC2987d.INSTANCE;
                Context applicationContext = this.f11800u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                InterfaceC2987d interfaceC2987dM15678a = companion.m15678a(applicationContext);
                Context applicationContext2 = this.f11800u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                List<Pair<SearchIndexItem, ThumbnailResult>> list = this.f11801v;
                ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    arrayList.add(C13951s.m52708a((SearchIndexItem) pair.m29998a(), ((ThumbnailResult) pair.m29999b()).getBitmap()));
                }
                interfaceC2987dM15678a.mo15671c(applicationContext2, arrayList);
                C2985b c2985b = C2985b.f11845a;
                Context applicationContext3 = this.f11800u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                c2985b.m15666e(applicationContext3, this.f11800u.m15632b().invoke().longValue() + (((long) this.f11802w.getRefreshIntervalSeconds()) * 1000));
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchIndexSyncWorker$d$c */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)I"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$2$1$availableShortcuts$1", m26366f = "OSSearchIndexSyncWorker.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Integer>, Object> {

            /* JADX INFO: renamed from: t */
            public int f11803t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ OSSearchIndexSyncWorker f11804u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(OSSearchIndexSyncWorker oSSearchIndexSyncWorker, InterfaceC4681b<? super c> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f11804u = oSSearchIndexSyncWorker;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new c(this.f11804u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Integer> interfaceC4681b) {
                return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f11803t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                Context applicationContext = this.f11804u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return C6005b.m26363c(C6203c.m26886b(applicationContext));
            }
        }

        /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchIndexSyncWorker$d$d */
        @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"Lav/p0;", "Lkotlin/Pair;", "Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;", "Lhj/h;", "<anonymous>", "(Lav/p0;)Lkotlin/Pair;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$2$1$indexResults$1$1", m26366f = "OSSearchIndexSyncWorker.kt", m26367l = {59}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Pair<? extends SearchIndexItem, ? extends ThumbnailResult>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f11805t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ SearchIndexItem f11806u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C2988e f11807v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ OSSearchIndexSyncWorker f11808w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(SearchIndexItem searchIndexItem, C2988e c2988e, OSSearchIndexSyncWorker oSSearchIndexSyncWorker, InterfaceC4681b<? super d> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f11806u = searchIndexItem;
                this.f11807v = c2988e;
                this.f11808w = oSSearchIndexSyncWorker;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new d(this.f11806u, this.f11807v, this.f11808w, interfaceC4681b);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Pair<SearchIndexItem, ThumbnailResult>> interfaceC4681b) {
                return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f11805t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    SearchIndexItem searchIndexItem = this.f11806u;
                    C2988e c2988e = this.f11807v;
                    AbstractC1003l0 ioDispatcher = this.f11808w.getIoDispatcher();
                    Context applicationContext = this.f11808w.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    this.f11805t = 1;
                    obj = C6203c.m26888d(searchIndexItem, c2988e, ioDispatcher, applicationContext, this);
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return C13951s.m52708a(this.f11806u, (ThumbnailResult) obj);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Pair<? extends SearchIndexItem, ? extends ThumbnailResult>> interfaceC4681b) {
                return invoke2(interfaceC1021p0, (InterfaceC4681b<? super Pair<SearchIndexItem, ThumbnailResult>>) interfaceC4681b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2977d(C2988e c2988e, InterfaceC4681b<? super C2977d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f11789C = c2988e;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            C2977d c2977d = OSSearchIndexSyncWorker.this.new C2977d(this.f11789C, interfaceC4681b);
            c2977d.f11787A = obj;
            return c2977d;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
            return ((C2977d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:105:0x02d6  */
        /* JADX WARN: Code duplicated, block: B:108:0x02e1  */
        /* JADX WARN: Code duplicated, block: B:114:0x031a  */
        /* JADX WARN: Code duplicated, block: B:116:0x031e  */
        /* JADX WARN: Code duplicated, block: B:117:0x0328  */
        /* JADX WARN: Code duplicated, block: B:122:0x02f3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:125:0x02db A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:128:0x02bd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:132:0x02a5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:135:0x026f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:140:0x0257 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:145:0x0237 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:148:0x0221 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:39:0x0119  */
        /* JADX WARN: Code duplicated, block: B:40:0x011b  */
        /* JADX WARN: Code duplicated, block: B:44:0x0144 A[Catch: all -> 0x0030, LOOP:4: B:42:0x013e->B:44:0x0144, LOOP_END, TryCatch #0 {all -> 0x0030, blocks: (B:10:0x002b, B:53:0x01b7, B:17:0x004b, B:49:0x018c, B:20:0x0064, B:41:0x011d, B:42:0x013e, B:44:0x0144, B:45:0x0167, B:23:0x0081, B:37:0x00f8, B:26:0x0094, B:33:0x00cf, B:29:0x00a9), top: B:119:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0186  */
        /* JADX WARN: Code duplicated, block: B:48:0x0187  */
        /* JADX WARN: Code duplicated, block: B:52:0x01b5  */
        /* JADX WARN: Code duplicated, block: B:58:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:63:0x021c  */
        /* JADX WARN: Code duplicated, block: B:66:0x0227  */
        /* JADX WARN: Code duplicated, block: B:77:0x0252  */
        /* JADX WARN: Code duplicated, block: B:80:0x025d  */
        /* JADX WARN: Code duplicated, block: B:92:0x02a0  */
        /* JADX WARN: Code duplicated, block: B:95:0x02ab  */
        /* JADX WARN: Instruction removed from duplicated block: B:117:0x0328, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:58:0x01d2, please report this as an issue */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM52691b;
            Throwable thM52694e;
            List<SearchIndexItem> searchIndexItems;
            Iterator<T> it;
            int i10;
            List<Pair> list;
            boolean z10;
            int i11;
            Iterator it2;
            int i12;
            Iterator it3;
            int i13;
            Object objFetchOSSearchResults;
            OSSearchIndexSyncWorker oSSearchIndexSyncWorker;
            int i14;
            C2988e c2988e;
            InterfaceC1021p0 interfaceC1021p0;
            SearchIndexItemsResult searchIndexItemsResult;
            InterfaceC1021p0 interfaceC1021p1;
            C2988e c2988e2;
            OSSearchIndexSyncWorker oSSearchIndexSyncWorker2;
            Object objM5707g;
            C2988e c2988e3;
            OSSearchIndexSyncWorker oSSearchIndexSyncWorker3;
            int iIntValue;
            ArrayList arrayList;
            Iterator it4;
            Object objM5650a;
            int i15;
            int i16;
            SearchIndexItemsResult searchIndexItemsResult2;
            InterfaceC1021p0 interfaceC1021p2;
            OSSearchIndexSyncWorker oSSearchIndexSyncWorker4;
            List list2;
            AbstractC1003l0 ioDispatcher;
            b bVar;
            List list3;
            SearchIndexItemsResult searchIndexItemsResult3;
            InterfaceC1021p0 interfaceC1021p3 = (InterfaceC1021p0) this.f11787A;
            Object objM24843e = C5447c.m24843e();
            int i17 = this.f11796z;
            try {
                if (i17 == 0) {
                    C13947o.m52701b(obj);
                    C2984a.f11838a.m15648e();
                    OSSearchIndexSyncWorker oSSearchIndexSyncWorker5 = OSSearchIndexSyncWorker.this;
                    C2988e c2988e4 = this.f11789C;
                    C13946n.Companion companion = C13946n.INSTANCE;
                    NotificationsInterface notificationsInterfaceMo9080g = C1672g.m9085d().mo9080g();
                    this.f11787A = C6015l.m26378a(interfaceC1021p3);
                    this.f11790t = oSSearchIndexSyncWorker5;
                    this.f11791u = c2988e4;
                    this.f11792v = interfaceC1021p3;
                    this.f11794x = 0;
                    this.f11796z = 1;
                    objFetchOSSearchResults = notificationsInterfaceMo9080g.fetchOSSearchResults(this);
                    if (objFetchOSSearchResults != objM24843e) {
                        oSSearchIndexSyncWorker = oSSearchIndexSyncWorker5;
                        i14 = 0;
                        c2988e = c2988e4;
                        interfaceC1021p0 = interfaceC1021p3;
                    }
                    return objM24843e;
                }
                if (i17 == 1) {
                    i14 = this.f11794x;
                    InterfaceC1021p0 interfaceC1021p4 = (InterfaceC1021p0) this.f11792v;
                    C2988e c2988e5 = (C2988e) this.f11791u;
                    OSSearchIndexSyncWorker oSSearchIndexSyncWorker6 = (OSSearchIndexSyncWorker) this.f11790t;
                    C13947o.m52701b(obj);
                    oSSearchIndexSyncWorker = oSSearchIndexSyncWorker6;
                    c2988e = c2988e5;
                    interfaceC1021p0 = interfaceC1021p4;
                    objFetchOSSearchResults = obj;
                } else {
                    if (i17 == 2) {
                        i14 = this.f11794x;
                        searchIndexItemsResult = (SearchIndexItemsResult) this.f11793w;
                        interfaceC1021p1 = (InterfaceC1021p0) this.f11792v;
                        c2988e2 = (C2988e) this.f11791u;
                        oSSearchIndexSyncWorker2 = (OSSearchIndexSyncWorker) this.f11790t;
                        C13947o.m52701b(obj);
                        AbstractC1003l0 ioDispatcher2 = oSSearchIndexSyncWorker2.getIoDispatcher();
                        c cVar = new c(oSSearchIndexSyncWorker2, null);
                        this.f11787A = C6015l.m26378a(interfaceC1021p3);
                        this.f11790t = oSSearchIndexSyncWorker2;
                        this.f11791u = c2988e2;
                        this.f11792v = interfaceC1021p1;
                        this.f11793w = searchIndexItemsResult;
                        this.f11794x = i14;
                        this.f11796z = 3;
                        objM5707g = C0987i.m5707g(ioDispatcher2, cVar, this);
                        if (objM5707g == objM24843e) {
                            c2988e3 = c2988e2;
                            oSSearchIndexSyncWorker3 = oSSearchIndexSyncWorker2;
                            iIntValue = ((Number) objM5707g).intValue();
                            List listH0 = CollectionsKt.m30009H0(searchIndexItemsResult.getSearchIndexItems(), iIntValue);
                            arrayList = new ArrayList(C7222q.m30228u(listH0, 10));
                            it4 = listH0.iterator();
                            while (it4.hasNext()) {
                                ArrayList arrayList2 = arrayList;
                                arrayList2.add(C0997k.m5802b(interfaceC1021p1, null, null, new d((SearchIndexItem) it4.next(), c2988e3, oSSearchIndexSyncWorker3, null), 3, null));
                                arrayList = arrayList2;
                                c2988e3 = c2988e3;
                            }
                            this.f11787A = C6015l.m26378a(interfaceC1021p3);
                            this.f11790t = oSSearchIndexSyncWorker3;
                            this.f11791u = C6015l.m26378a(interfaceC1021p1);
                            this.f11792v = searchIndexItemsResult;
                            this.f11793w = null;
                            this.f11794x = i14;
                            this.f11795y = iIntValue;
                            this.f11796z = 4;
                            objM5650a = C0972f.m5650a(arrayList, this);
                            if (objM5650a != objM24843e) {
                                i15 = i14;
                                i16 = iIntValue;
                                searchIndexItemsResult2 = searchIndexItemsResult;
                                interfaceC1021p2 = interfaceC1021p1;
                                oSSearchIndexSyncWorker4 = oSSearchIndexSyncWorker3;
                                list2 = (List) objM5650a;
                                ioDispatcher = oSSearchIndexSyncWorker4.getIoDispatcher();
                                bVar = new b(oSSearchIndexSyncWorker4, list2, searchIndexItemsResult2, null);
                                this.f11787A = C6015l.m26378a(interfaceC1021p3);
                                this.f11790t = C6015l.m26378a(interfaceC1021p2);
                                this.f11791u = searchIndexItemsResult2;
                                this.f11792v = list2;
                                this.f11794x = i15;
                                this.f11795y = i16;
                                this.f11796z = 5;
                                if (C0987i.m5707g(ioDispatcher, bVar, this) != objM24843e) {
                                    list3 = list2;
                                    searchIndexItemsResult3 = searchIndexItemsResult2;
                                }
                            }
                        }
                        return objM24843e;
                    }
                    if (i17 == 3) {
                        i14 = this.f11794x;
                        SearchIndexItemsResult searchIndexItemsResult4 = (SearchIndexItemsResult) this.f11793w;
                        InterfaceC1021p0 interfaceC1021p5 = (InterfaceC1021p0) this.f11792v;
                        C2988e c2988e6 = (C2988e) this.f11791u;
                        OSSearchIndexSyncWorker oSSearchIndexSyncWorker7 = (OSSearchIndexSyncWorker) this.f11790t;
                        C13947o.m52701b(obj);
                        c2988e3 = c2988e6;
                        oSSearchIndexSyncWorker3 = oSSearchIndexSyncWorker7;
                        interfaceC1021p1 = interfaceC1021p5;
                        searchIndexItemsResult = searchIndexItemsResult4;
                        objM5707g = obj;
                        iIntValue = ((Number) objM5707g).intValue();
                        List listH1 = CollectionsKt.m30009H0(searchIndexItemsResult.getSearchIndexItems(), iIntValue);
                        arrayList = new ArrayList(C7222q.m30228u(listH1, 10));
                        it4 = listH1.iterator();
                        while (it4.hasNext()) {
                            ArrayList arrayList3 = arrayList;
                            arrayList3.add(C0997k.m5802b(interfaceC1021p1, null, null, new d((SearchIndexItem) it4.next(), c2988e3, oSSearchIndexSyncWorker3, null), 3, null));
                            arrayList = arrayList3;
                            c2988e3 = c2988e3;
                        }
                        this.f11787A = C6015l.m26378a(interfaceC1021p3);
                        this.f11790t = oSSearchIndexSyncWorker3;
                        this.f11791u = C6015l.m26378a(interfaceC1021p1);
                        this.f11792v = searchIndexItemsResult;
                        this.f11793w = null;
                        this.f11794x = i14;
                        this.f11795y = iIntValue;
                        this.f11796z = 4;
                        objM5650a = C0972f.m5650a(arrayList, this);
                        if (objM5650a != objM24843e) {
                            i15 = i14;
                            i16 = iIntValue;
                            searchIndexItemsResult2 = searchIndexItemsResult;
                            interfaceC1021p2 = interfaceC1021p1;
                            oSSearchIndexSyncWorker4 = oSSearchIndexSyncWorker3;
                            list2 = (List) objM5650a;
                            ioDispatcher = oSSearchIndexSyncWorker4.getIoDispatcher();
                            bVar = new b(oSSearchIndexSyncWorker4, list2, searchIndexItemsResult2, null);
                            this.f11787A = C6015l.m26378a(interfaceC1021p3);
                            this.f11790t = C6015l.m26378a(interfaceC1021p2);
                            this.f11791u = searchIndexItemsResult2;
                            this.f11792v = list2;
                            this.f11794x = i15;
                            this.f11795y = i16;
                            this.f11796z = 5;
                            if (C0987i.m5707g(ioDispatcher, bVar, this) != objM24843e) {
                                list3 = list2;
                                searchIndexItemsResult3 = searchIndexItemsResult2;
                            }
                        }
                        return objM24843e;
                    }
                    if (i17 == 4) {
                        i16 = this.f11795y;
                        i15 = this.f11794x;
                        searchIndexItemsResult2 = (SearchIndexItemsResult) this.f11792v;
                        interfaceC1021p2 = (InterfaceC1021p0) this.f11791u;
                        oSSearchIndexSyncWorker4 = (OSSearchIndexSyncWorker) this.f11790t;
                        C13947o.m52701b(obj);
                        objM5650a = obj;
                        list2 = (List) objM5650a;
                        ioDispatcher = oSSearchIndexSyncWorker4.getIoDispatcher();
                        bVar = new b(oSSearchIndexSyncWorker4, list2, searchIndexItemsResult2, null);
                        this.f11787A = C6015l.m26378a(interfaceC1021p3);
                        this.f11790t = C6015l.m26378a(interfaceC1021p2);
                        this.f11791u = searchIndexItemsResult2;
                        this.f11792v = list2;
                        this.f11794x = i15;
                        this.f11795y = i16;
                        this.f11796z = 5;
                        if (C0987i.m5707g(ioDispatcher, bVar, this) != objM24843e) {
                            list3 = list2;
                            searchIndexItemsResult3 = searchIndexItemsResult2;
                        }
                        return objM24843e;
                    }
                    if (i17 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list3 = (List) this.f11792v;
                    searchIndexItemsResult3 = (SearchIndexItemsResult) this.f11791u;
                    C13947o.m52701b(obj);
                }
                objM52691b = C13946n.m52691b(C13951s.m52708a(searchIndexItemsResult3, list3));
                thM52694e = C13946n.m52694e(objM52691b);
                if (thM52694e == null) {
                    if (thM52694e instanceof CancellationException) {
                        AbstractC0839c.a aVarM5057a = AbstractC0839c.a.m5057a();
                        Intrinsics.checkNotNullExpressionValue(aVarM5057a, "failure(...)");
                        return aVarM5057a;
                    }
                    C9721q.m38945e("OSSearchIndexSyncWorker", "Error syncing OS search results: " + thM52694e.getMessage());
                    AbstractC0839c.a aVarM5059c = AbstractC0839c.a.m5059c();
                    Intrinsics.checkNotNullExpressionValue(aVarM5059c, "retry(...)");
                    return aVarM5059c;
                }
                Pair pair = (Pair) objM52691b;
                SearchIndexItemsResult searchIndexItemsResult5 = (SearchIndexItemsResult) pair.m29998a();
                List list4 = (List) pair.m29999b();
                C9721q.m38948h("OSSearchIndexSyncWorker", "OS search index sync completed. Set " + list4.size() + " shortcuts.");
                C2984a c2984a = C2984a.f11838a;
                int size = searchIndexItemsResult5.getSearchIndexItems().size();
                searchIndexItems = searchIndexItemsResult5.getSearchIndexItems();
                if ((searchIndexItems instanceof Collection) || !searchIndexItems.isEmpty()) {
                    it = searchIndexItems.iterator();
                    int i18 = 0;
                    while (it.hasNext()) {
                        if (((SearchIndexItem) it.next()).getThumbnailUrl().length() <= 0 && (i18 = i18 + 1) < 0) {
                            C7220p.m30223s();
                        }
                    }
                    i10 = i18;
                } else {
                    i10 = 0;
                }
                list = list4;
                z10 = list instanceof Collection;
                if (z10 || !list.isEmpty()) {
                    i11 = 0;
                    for (Pair pair2 : list) {
                        if (((ThumbnailResult) pair2.m30001d()).getFromCache() && ((ThumbnailResult) pair2.m30001d()).getBitmap() != null && (i11 = i11 + 1) < 0) {
                            C7220p.m30223s();
                        }
                    }
                } else {
                    i11 = 0;
                }
                C2984a.SyncMetrics syncMetrics = new C2984a.SyncMetrics(size, i10, i11, null, null, list4.size(), 24, null);
                if (z10 || !list.isEmpty()) {
                    it2 = list.iterator();
                    i12 = 0;
                    while (it2.hasNext()) {
                        if (!((ThumbnailResult) ((Pair) it2.next()).m30001d()).getFromCache() && (i12 = i12 + 1) < 0) {
                            C7220p.m30223s();
                        }
                    }
                } else {
                    i12 = 0;
                }
                Integer numM26363c = C6005b.m26363c(i12);
                if (z10 || !list.isEmpty()) {
                    it3 = list.iterator();
                    i13 = 0;
                    while (it3.hasNext()) {
                        if (((ThumbnailResult) ((Pair) it3.next()).m30001d()).getBitmap() != null && (i13 = i13 + 1) < 0) {
                            C7220p.m30223s();
                        }
                    }
                } else {
                    i13 = 0;
                }
                c2984a.m15647d(C2984a.SyncMetrics.m15651b(syncMetrics, 0, 0, 0, numM26363c, C6005b.m26363c(i13), 0, 39, null));
                AbstractC0839c.a aVarM5060d = AbstractC0839c.a.m5060d();
                Intrinsics.checkNotNull(aVarM5060d);
                return aVarM5060d;
                SearchIndexItemsResult searchIndexItemsResult6 = (SearchIndexItemsResult) objFetchOSSearchResults;
                AbstractC1003l0 ioDispatcher3 = oSSearchIndexSyncWorker.getIoDispatcher();
                a aVar = new a(oSSearchIndexSyncWorker, null);
                this.f11787A = C6015l.m26378a(interfaceC1021p3);
                this.f11790t = oSSearchIndexSyncWorker;
                this.f11791u = c2988e;
                this.f11792v = interfaceC1021p0;
                this.f11793w = searchIndexItemsResult6;
                this.f11794x = i14;
                this.f11796z = 2;
                if (C0987i.m5707g(ioDispatcher3, aVar, this) != objM24843e) {
                    searchIndexItemsResult = searchIndexItemsResult6;
                    interfaceC1021p1 = interfaceC1021p0;
                    c2988e2 = c2988e;
                    oSSearchIndexSyncWorker2 = oSSearchIndexSyncWorker;
                    AbstractC1003l0 ioDispatcher4 = oSSearchIndexSyncWorker2.getIoDispatcher();
                    c cVar2 = new c(oSSearchIndexSyncWorker2, null);
                    this.f11787A = C6015l.m26378a(interfaceC1021p3);
                    this.f11790t = oSSearchIndexSyncWorker2;
                    this.f11791u = c2988e2;
                    this.f11792v = interfaceC1021p1;
                    this.f11793w = searchIndexItemsResult;
                    this.f11794x = i14;
                    this.f11796z = 3;
                    objM5707g = C0987i.m5707g(ioDispatcher4, cVar2, this);
                    if (objM5707g == objM24843e) {
                        c2988e3 = c2988e2;
                        oSSearchIndexSyncWorker3 = oSSearchIndexSyncWorker2;
                        iIntValue = ((Number) objM5707g).intValue();
                        List listH2 = CollectionsKt.m30009H0(searchIndexItemsResult.getSearchIndexItems(), iIntValue);
                        arrayList = new ArrayList(C7222q.m30228u(listH2, 10));
                        it4 = listH2.iterator();
                        while (it4.hasNext()) {
                            ArrayList arrayList4 = arrayList;
                            arrayList4.add(C0997k.m5802b(interfaceC1021p1, null, null, new d((SearchIndexItem) it4.next(), c2988e3, oSSearchIndexSyncWorker3, null), 3, null));
                            arrayList = arrayList4;
                            c2988e3 = c2988e3;
                        }
                        this.f11787A = C6015l.m26378a(interfaceC1021p3);
                        this.f11790t = oSSearchIndexSyncWorker3;
                        this.f11791u = C6015l.m26378a(interfaceC1021p1);
                        this.f11792v = searchIndexItemsResult;
                        this.f11793w = null;
                        this.f11794x = i14;
                        this.f11795y = iIntValue;
                        this.f11796z = 4;
                        objM5650a = C0972f.m5650a(arrayList, this);
                        if (objM5650a != objM24843e) {
                            i15 = i14;
                            i16 = iIntValue;
                            searchIndexItemsResult2 = searchIndexItemsResult;
                            interfaceC1021p2 = interfaceC1021p1;
                            oSSearchIndexSyncWorker4 = oSSearchIndexSyncWorker3;
                            list2 = (List) objM5650a;
                            ioDispatcher = oSSearchIndexSyncWorker4.getIoDispatcher();
                            bVar = new b(oSSearchIndexSyncWorker4, list2, searchIndexItemsResult2, null);
                            this.f11787A = C6015l.m26378a(interfaceC1021p3);
                            this.f11790t = C6015l.m26378a(interfaceC1021p2);
                            this.f11791u = searchIndexItemsResult2;
                            this.f11792v = list2;
                            this.f11794x = i15;
                            this.f11795y = i16;
                            this.f11796z = 5;
                            if (C0987i.m5707g(ioDispatcher, bVar, this) != objM24843e) {
                                list3 = list2;
                                searchIndexItemsResult3 = searchIndexItemsResult2;
                                objM52691b = C13946n.m52691b(C13951s.m52708a(searchIndexItemsResult3, list3));
                                thM52694e = C13946n.m52694e(objM52691b);
                                if (thM52694e == null) {
                                    if (thM52694e instanceof CancellationException) {
                                        AbstractC0839c.a aVarM5057a2 = AbstractC0839c.a.m5057a();
                                        Intrinsics.checkNotNullExpressionValue(aVarM5057a2, "failure(...)");
                                        return aVarM5057a2;
                                    }
                                    C9721q.m38945e("OSSearchIndexSyncWorker", "Error syncing OS search results: " + thM52694e.getMessage());
                                    AbstractC0839c.a aVarM5059c2 = AbstractC0839c.a.m5059c();
                                    Intrinsics.checkNotNullExpressionValue(aVarM5059c2, "retry(...)");
                                    return aVarM5059c2;
                                }
                                Pair pair3 = (Pair) objM52691b;
                                SearchIndexItemsResult searchIndexItemsResult7 = (SearchIndexItemsResult) pair3.m29998a();
                                List list5 = (List) pair3.m29999b();
                                C9721q.m38948h("OSSearchIndexSyncWorker", "OS search index sync completed. Set " + list5.size() + " shortcuts.");
                                C2984a c2984a2 = C2984a.f11838a;
                                int size2 = searchIndexItemsResult7.getSearchIndexItems().size();
                                searchIndexItems = searchIndexItemsResult7.getSearchIndexItems();
                                if (searchIndexItems instanceof Collection) {
                                    it = searchIndexItems.iterator();
                                    int i19 = 0;
                                    while (it.hasNext()) {
                                        if (((SearchIndexItem) it.next()).getThumbnailUrl().length() <= 0) {
                                        }
                                    }
                                    i10 = i19;
                                } else {
                                    it = searchIndexItems.iterator();
                                    int i110 = 0;
                                    while (it.hasNext()) {
                                        if (((SearchIndexItem) it.next()).getThumbnailUrl().length() <= 0) {
                                        }
                                    }
                                    i10 = i110;
                                }
                                list = list5;
                                z10 = list instanceof Collection;
                                if (z10) {
                                    i11 = 0;
                                    while (r5.hasNext()) {
                                        if (((ThumbnailResult) pair2.m30001d()).getFromCache()) {
                                        }
                                    }
                                } else {
                                    i11 = 0;
                                    while (r5.hasNext()) {
                                        if (((ThumbnailResult) pair2.m30001d()).getFromCache()) {
                                        }
                                    }
                                }
                                C2984a.SyncMetrics syncMetrics2 = new C2984a.SyncMetrics(size2, i10, i11, null, null, list5.size(), 24, null);
                                if (z10) {
                                    it2 = list.iterator();
                                    i12 = 0;
                                    while (it2.hasNext()) {
                                        if (!((ThumbnailResult) ((Pair) it2.next()).m30001d()).getFromCache()) {
                                        }
                                    }
                                } else {
                                    it2 = list.iterator();
                                    i12 = 0;
                                    while (it2.hasNext()) {
                                        if (!((ThumbnailResult) ((Pair) it2.next()).m30001d()).getFromCache()) {
                                        }
                                    }
                                }
                                Integer numM26363c2 = C6005b.m26363c(i12);
                                if (z10) {
                                    it3 = list.iterator();
                                    i13 = 0;
                                    while (it3.hasNext()) {
                                        if (((ThumbnailResult) ((Pair) it3.next()).m30001d()).getBitmap() != null) {
                                        }
                                    }
                                } else {
                                    it3 = list.iterator();
                                    i13 = 0;
                                    while (it3.hasNext()) {
                                        if (((ThumbnailResult) ((Pair) it3.next()).m30001d()).getBitmap() != null) {
                                        }
                                    }
                                }
                                c2984a2.m15647d(C2984a.SyncMetrics.m15651b(syncMetrics2, 0, 0, 0, numM26363c2, C6005b.m26363c(i13), 0, 39, null));
                                AbstractC0839c.a aVarM5060d2 = AbstractC0839c.a.m5060d();
                                Intrinsics.checkNotNull(aVarM5060d2);
                                return aVarM5060d2;
                            }
                        }
                    }
                }
                return objM24843e;
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchIndexSyncWorker$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)J"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$nextAllowedSync$1", m26366f = "OSSearchIndexSyncWorker.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C2978e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Long>, Object> {

        /* JADX INFO: renamed from: t */
        public int f11809t;

        public C2978e(InterfaceC4681b<? super C2978e> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return OSSearchIndexSyncWorker.this.new C2978e(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Long> interfaceC4681b) {
            return ((C2978e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f11809t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C2985b c2985b = C2985b.f11845a;
            Context applicationContext = OSSearchIndexSyncWorker.this.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return C6005b.m26364d(c2985b.m15665d(applicationContext));
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchIndexSyncWorker$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Lcom/roblox/client/ossearch/e;", "<anonymous>", "(Lav/p0;)Lcom/roblox/client/ossearch/e;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$thumbnailCache$1", m26366f = "OSSearchIndexSyncWorker.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C2979f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C2988e>, Object> {

        /* JADX INFO: renamed from: t */
        public int f11811t;

        public C2979f(InterfaceC4681b<? super C2979f> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C2979f(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C2988e> interfaceC4681b) {
            return ((C2979f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f11811t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return C2988e.INSTANCE.m15691a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OSSearchIndexSyncWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.ioDispatcher = C0979g1.m5662b();
        this.clock = C2975b.f11781a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Function0<Long> m15632b() {
        return this.clock;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final AbstractC1003l0 getIoDispatcher() {
        return this.ioDispatcher;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ae, code lost:
    
        if (r12 == r1) goto L31;
     */
    @Override // androidx.work.CoroutineWorker
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
        C2976c c2976c;
        long j10;
        if (interfaceC4681b instanceof C2976c) {
            c2976c = (C2976c) interfaceC4681b;
            int i10 = c2976c.f11786x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2976c.f11786x = i10 - Integer.MIN_VALUE;
            } else {
                c2976c = new C2976c(interfaceC4681b);
            }
        } else {
            c2976c = new C2976c(interfaceC4681b);
        }
        Object objM5707g = c2976c.f11784v;
        Object objM24843e = C5447c.m24843e();
        int i11 = c2976c.f11786x;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            AbstractC1003l0 abstractC1003l0 = this.ioDispatcher;
            C2978e c2978e = new C2978e(null);
            c2976c.f11786x = 1;
            objM5707g = C0987i.m5707g(abstractC1003l0, c2978e, c2976c);
            if (objM5707g != objM24843e) {
            }
            return objM24843e;
        }
        if (i11 == 1) {
            C13947o.m52701b(objM5707g);
        } else if (i11 == 2) {
            j10 = c2976c.f11782t;
            C13947o.m52701b(objM5707g);
            C2988e c2988e = (C2988e) objM5707g;
            C2977d c2977d = new C2977d(c2988e, null);
            c2976c.f11783u = C6015l.m26378a(c2988e);
            c2976c.f11782t = j10;
            c2976c.f11786x = 3;
            objM5707g = C1025q0.m5917g(c2977d, c2976c);
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM5707g);
        }
        Intrinsics.checkNotNullExpressionValue(objM5707g, "coroutineScope(...)");
        return objM5707g;
        long jLongValue = ((Number) objM5707g).longValue();
        if (this.clock.invoke().longValue() < jLongValue) {
            C9721q.m38948h("OSSearchIndexSyncWorker", "Skipping OS search sync, not yet due");
            AbstractC0839c.a aVarM5060d = AbstractC0839c.a.m5060d();
            Intrinsics.checkNotNullExpressionValue(aVarM5060d, "success(...)");
            return aVarM5060d;
        }
        C9721q.m38948h("OSSearchIndexSyncWorker", "Starting OS search index sync");
        AbstractC1003l0 abstractC1003l1 = this.ioDispatcher;
        C2979f c2979f = new C2979f(null);
        c2976c.f11782t = jLongValue;
        c2976c.f11786x = 2;
        objM5707g = C0987i.m5707g(abstractC1003l1, c2979f, c2976c);
        if (objM5707g != objM24843e) {
            j10 = jLongValue;
            C2988e c2988e2 = (C2988e) objM5707g;
            C2977d c2977d2 = new C2977d(c2988e2, null);
            c2976c.f11783u = C6015l.m26378a(c2988e2);
            c2976c.f11782t = j10;
            c2976c.f11786x = 3;
            objM5707g = C1025q0.m5917g(c2977d2, c2976c);
        }
        return objM24843e;
    }
}
