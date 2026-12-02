package com.roblox.client.ossearch;

import android.content.Context;
import androidx.work.AbstractC0839c;
import androidx.work.C0838b;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.roblox.client.shortcuts.PinShortcutHandler;
import com.roblox.platform.http.postbody.notifications.SearchResultRequestItem;
import com.roblox.platform.http.postbody.notifications.SingleOSSearchResultPostBody;
import com.roblox.platform.http.returntypes.ossearch.SearchIndexItem;
import com.roblox.platform.http.returntypes.ossearch.SearchResultIdentifier;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p176hj.ThumbnailResult;
import p340ok.C9721q;
import p583y5.AbstractC13121p0;
import p583y5.C13096d;
import p583y5.C13140z;
import p583y5.EnumC13108j;
import p583y5.EnumC13136x;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00182\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR(\u0010\u0017\u001a\u00020\u000e8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, m29992d2 = {"Lcom/roblox/client/ossearch/OSSearchSingleResultFetchWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", "Lcom/roblox/platform/http/postbody/notifications/SingleOSSearchResultPostBody;", "c", "()Lcom/roblox/platform/http/postbody/notifications/SingleOSSearchResultPostBody;", "Lav/l0;", "a", "Lav/l0;", "d", "()Lav/l0;", "setIoDispatcher$NativeShell_googleProdRelease", "(Lav/l0;)V", "getIoDispatcher$NativeShell_googleProdRelease$annotations", "()V", "ioDispatcher", "b", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class OSSearchSingleResultFetchWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public AbstractC1003l0 ioDispatcher;

    /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Lcom/roblox/client/ossearch/OSSearchSingleResultFetchWorker$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, PinShortcutHandler.EXTRA_PLACE_ID, BuildConfig.FLAVOR, "b", "(Landroid/content/Context;J)V", "a", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "WORK_NAME", "Ljava/lang/String;", "TAG", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m15642a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.m50143a(applicationContext).mo50137b("fetch_unique_search_result");
        }

        /* JADX INFO: renamed from: b */
        public final void m15643b(@NotNull Context context, long placeId) {
            Intrinsics.checkNotNullParameter(context, "context");
            C9721q.m38948h("OSSearchSingleResultFetchWorker", "Scheduling immediate OS search index sync");
            AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            AbstractC13121p0 abstractC13121p0M50143a = companion.m50143a(applicationContext);
            EnumC13108j enumC13108j = EnumC13108j.APPEND_OR_REPLACE;
            C13140z.a aVar = new C13140z.a(OSSearchSingleResultFetchWorker.class);
            Pair[] pairArr = {C13951s.m52708a("place_id", Long.valueOf(placeId))};
            C0838b.a aVar2 = new C0838b.a();
            Pair pair = pairArr[0];
            aVar2.m5041b((String) pair.m30000c(), pair.m30001d());
            abstractC13121p0M50143a.m50142g("fetch_unique_search_result", enumC13108j, aVar.m50162o(aVar2.m5040a()).m50158k(new C13096d(EnumC13136x.CONNECTED, false, false, true, 6, null)).m50151b());
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchSingleResultFetchWorker", m26366f = "OSSearchSingleResultFetchWorker.kt", m26367l = {Barcode.FORMAT_EAN_13, InputImage.IMAGE_FORMAT_YUV_420_888}, m26368m = "doWork", m26369v = 1)
    public static final class C2981b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f11814t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f11815u;

        /* JADX INFO: renamed from: w */
        public int f11817w;

        public C2981b(InterfaceC4681b<? super C2981b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11815u = obj;
            this.f11817w |= Integer.MIN_VALUE;
            return OSSearchSingleResultFetchWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Landroidx/work/c$a;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lav/p0;)Landroidx/work/c$a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$doWork$2", m26366f = "OSSearchSingleResultFetchWorker.kt", m26367l = {42, 44, 45}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C2982c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a>, Object> {

        /* JADX INFO: renamed from: A */
        public Object f11818A;

        /* JADX INFO: renamed from: B */
        public Object f11819B;

        /* JADX INFO: renamed from: C */
        public Object f11820C;

        /* JADX INFO: renamed from: D */
        public int f11821D;

        /* JADX INFO: renamed from: E */
        public int f11822E;

        /* JADX INFO: renamed from: F */
        public /* synthetic */ Object f11823F;

        /* JADX INFO: renamed from: H */
        public final /* synthetic */ C2988e f11825H;

        /* JADX INFO: renamed from: t */
        public Object f11826t;

        /* JADX INFO: renamed from: u */
        public Object f11827u;

        /* JADX INFO: renamed from: v */
        public Object f11828v;

        /* JADX INFO: renamed from: w */
        public Object f11829w;

        /* JADX INFO: renamed from: x */
        public Object f11830x;

        /* JADX INFO: renamed from: y */
        public Object f11831y;

        /* JADX INFO: renamed from: z */
        public Object f11832z;

        /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$doWork$2$1$1", m26366f = "OSSearchSingleResultFetchWorker.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f11833t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ OSSearchSingleResultFetchWorker f11834u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ SearchIndexItem f11835v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ ThumbnailResult f11836w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OSSearchSingleResultFetchWorker oSSearchSingleResultFetchWorker, SearchIndexItem searchIndexItem, ThumbnailResult thumbnailResult, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f11834u = oSSearchSingleResultFetchWorker;
                this.f11835v = searchIndexItem;
                this.f11836w = thumbnailResult;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f11834u, this.f11835v, this.f11836w, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f11833t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                InterfaceC2987d.Companion companion = InterfaceC2987d.INSTANCE;
                Context applicationContext = this.f11834u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                InterfaceC2987d interfaceC2987dM15678a = companion.m15678a(applicationContext);
                Context applicationContext2 = this.f11834u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                interfaceC2987dM15678a.mo15672d(applicationContext2, this.f11835v, this.f11836w.getBitmap());
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2982c(C2988e c2988e, InterfaceC4681b<? super C2982c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f11825H = c2988e;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            C2982c c2982c = OSSearchSingleResultFetchWorker.this.new C2982c(this.f11825H, interfaceC4681b);
            c2982c.f11823F = obj;
            return c2982c;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
            return ((C2982c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0125 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:8:0x0042, B:40:0x01b5, B:30:0x011f, B:32:0x0125, B:36:0x0170, B:41:0x01c8, B:15:0x0084, B:18:0x00b1, B:29:0x0115, B:25:0x00df), top: B:107:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x0166  */
        /* JADX WARN: Code duplicated, block: B:35:0x0167  */
        /* JADX WARN: Code duplicated, block: B:39:0x01ad  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x01ad -> B:40:0x01b5). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            /*
                Method dump skipped, instruction units count: 813
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.roblox.client.ossearch.OSSearchSingleResultFetchWorker.C2982c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Lcom/roblox/client/ossearch/e;", "<anonymous>", "(Lav/p0;)Lcom/roblox/client/ossearch/e;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$doWork$thumbnailCache$1", m26366f = "OSSearchSingleResultFetchWorker.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C2983d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C2988e>, Object> {

        /* JADX INFO: renamed from: t */
        public int f11837t;

        public C2983d(InterfaceC4681b<? super C2983d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C2983d(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C2988e> interfaceC4681b) {
            return ((C2983d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f11837t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return C2988e.INSTANCE.m15691a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OSSearchSingleResultFetchWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.ioDispatcher = C0979g1.m5662b();
    }

    /* JADX INFO: renamed from: c */
    public final SingleOSSearchResultPostBody m15640c() {
        Long lValueOf = Long.valueOf(getInputData().m5035f("place_id", -1L));
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return new SingleOSSearchResultPostBody(C7218o.m30201d(new SearchResultRequestItem(new SearchResultIdentifier(lValueOf))));
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final AbstractC1003l0 getIoDispatcher() {
        return this.ioDispatcher;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r7 == r1) goto L21;
     */
    @Override // androidx.work.CoroutineWorker
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
        C2981b c2981b;
        if (interfaceC4681b instanceof C2981b) {
            c2981b = (C2981b) interfaceC4681b;
            int i10 = c2981b.f11817w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2981b.f11817w = i10 - Integer.MIN_VALUE;
            } else {
                c2981b = new C2981b(interfaceC4681b);
            }
        } else {
            c2981b = new C2981b(interfaceC4681b);
        }
        Object objM5707g = c2981b.f11815u;
        Object objM24843e = C5447c.m24843e();
        int i11 = c2981b.f11817w;
        if (i11 != 0) {
            if (i11 == 1) {
                C13947o.m52701b(objM5707g);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(objM5707g);
            }
            Intrinsics.checkNotNullExpressionValue(objM5707g, "coroutineScope(...)");
            return objM5707g;
        }
        C13947o.m52701b(objM5707g);
        C9721q.m38948h("OSSearchSingleResultFetchWorker", "Starting OS search result fetch");
        AbstractC1003l0 abstractC1003l0 = this.ioDispatcher;
        C2983d c2983d = new C2983d(null);
        c2981b.f11817w = 1;
        objM5707g = C0987i.m5707g(abstractC1003l0, c2983d, c2981b);
        if (objM5707g != objM24843e) {
        }
        return objM24843e;
        C2988e c2988e = (C2988e) objM5707g;
        C2982c c2982c = new C2982c(c2988e, null);
        c2981b.f11814t = C6015l.m26378a(c2988e);
        c2981b.f11817w = 2;
        objM5707g = C1025q0.m5917g(c2982c, c2981b);
    }
}
