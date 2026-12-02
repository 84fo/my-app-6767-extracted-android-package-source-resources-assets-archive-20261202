package com.roblox.client.widgets;

import android.content.Context;
import androidx.work.AbstractC0839c;
import androidx.work.C0838b;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.shortcuts.PinShortcutHandler;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p019av.AbstractC1003l0;
import p019av.C0972f;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p265l6.C7447d0;
import p265l6.InterfaceC7468s;
import p340ok.C9721q;
import p583y5.AbstractC13121p0;
import p583y5.C13140z;
import p583y5.EnumC13108j;
import p584y6.EnumC13144c;
import p584y6.ErrorResult;
import p584y6.ImageRequest;
import p584y6.InterfaceC13152k;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import tk.C11394c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00182\u00020\u0001:\u0001\u0014B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u000e\u0010\fJ \u0010\u0012\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m29992d2 = {"Lcom/roblox/client/widgets/RecentlyPlayedWidgetUpdateWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "Lav/l0;", "ioDispatcher", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lav/l0;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "f", "context", BuildConfig.FLAVOR, "widgetDataJson", "d", "(Landroid/content/Context;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "a", "Lav/l0;", "e", "()Lav/l0;", "b", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class RecentlyPlayedWidgetUpdateWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 ioDispatcher;

    /* JADX INFO: renamed from: com.roblox.client.widgets.RecentlyPlayedWidgetUpdateWorker$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lcom/roblox/client/widgets/RecentlyPlayedWidgetUpdateWorker$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "recentlyPlayedData", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", BuildConfig.FLAVOR, "MAX_THREADS", "I", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m16148a(@NotNull Context context, @NotNull String recentlyPlayedData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(recentlyPlayedData, "recentlyPlayedData");
            Pair[] pairArr = {C13951s.m52708a("recently_played_json_list", recentlyPlayedData)};
            C0838b.a aVar = new C0838b.a();
            Pair pair = pairArr[0];
            aVar.m5041b((String) pair.m30000c(), pair.m30001d());
            C0838b c0838bM5040a = aVar.m5040a();
            int length = c0838bM5040a.m5039j().length;
            if (length <= 10240) {
                AbstractC13121p0.INSTANCE.m50143a(context).m50142g("RecentlyPlayedUpdateWork", EnumC13108j.REPLACE, new C13140z.a(RecentlyPlayedWidgetUpdateWorker.class).m50162o(c0838bM5040a).m50151b());
                return;
            }
            C9721q.m38945e("RecentlyPlayedWidgetUpdateWorker", "Worker failed to start. Recently played data size (" + length + ") exceeds 10KB limit");
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.RecentlyPlayedWidgetUpdateWorker$b */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Ljava/util/List;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetUpdateWorker$cacheThumbnails$2", m26366f = "RecentlyPlayedWidgetUpdateWorker.kt", m26367l = {104}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3066b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super List<? extends Unit>>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ Context f12396A;

        /* JADX INFO: renamed from: B */
        public final /* synthetic */ InterfaceC7468s f12397B;

        /* JADX INFO: renamed from: t */
        public Object f12398t;

        /* JADX INFO: renamed from: u */
        public Object f12399u;

        /* JADX INFO: renamed from: v */
        public int f12400v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f12401w;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ JSONArray f12403y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ String f12404z;

        /* JADX INFO: renamed from: com.roblox.client.widgets.RecentlyPlayedWidgetUpdateWorker$b$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetUpdateWorker$cacheThumbnails$2$1", m26366f = "RecentlyPlayedWidgetUpdateWorker.kt", m26367l = {98}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: A */
            public final /* synthetic */ InterfaceC7468s f12405A;

            /* JADX INFO: renamed from: t */
            public Object f12406t;

            /* JADX INFO: renamed from: u */
            public Object f12407u;

            /* JADX INFO: renamed from: v */
            public int f12408v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ String f12409w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ String f12410x;

            /* JADX INFO: renamed from: y */
            public final /* synthetic */ String f12411y;

            /* JADX INFO: renamed from: z */
            public final /* synthetic */ Context f12412z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, String str3, Context context, InterfaceC7468s interfaceC7468s, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f12409w = str;
                this.f12410x = str2;
                this.f12411y = str3;
                this.f12412z = context;
                this.f12405A = interfaceC7468s;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f12409w, this.f12410x, this.f12411y, this.f12412z, this.f12405A, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f12408v;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C3070a c3070a = C3070a.f12436a;
                    String str = this.f12409w;
                    Intrinsics.checkNotNull(str);
                    String str2 = this.f12410x;
                    Intrinsics.checkNotNull(str2);
                    String strM16158j = c3070a.m16158j(str, str2, this.f12411y);
                    ImageRequest imageRequestM50266b = new ImageRequest.a(this.f12412z).m50267c(this.f12410x).m50270f(strM16158j).m50274j(strM16158j).m50271g(EnumC13144c.ENABLED).m50266b();
                    InterfaceC7468s interfaceC7468s = this.f12405A;
                    this.f12406t = C6015l.m26378a(strM16158j);
                    this.f12407u = C6015l.m26378a(imageRequestM50266b);
                    this.f12408v = 1;
                    obj = interfaceC7468s.mo31122a(imageRequestM50266b, this);
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                InterfaceC13152k interfaceC13152k = (InterfaceC13152k) obj;
                if (interfaceC13152k instanceof ErrorResult) {
                    C9721q.m38946f("RecentlyPlayedWidgetUpdateWorker", "Failed to cache thumbnail for " + this.f12409w, ((ErrorResult) interfaceC13152k).getThrowable());
                }
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3066b(JSONArray jSONArray, String str, Context context, InterfaceC7468s interfaceC7468s, InterfaceC4681b<? super C3066b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12403y = jSONArray;
            this.f12404z = str;
            this.f12396A = context;
            this.f12397B = interfaceC7468s;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            C3066b c3066b = RecentlyPlayedWidgetUpdateWorker.this.new C3066b(this.f12403y, this.f12404z, this.f12396A, this.f12397B, interfaceC4681b);
            c3066b.f12401w = obj;
            return c3066b;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super List<Unit>> interfaceC4681b) {
            return ((C3066b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws JSONException {
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f12401w;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12400v;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            AbstractC1003l0 abstractC1003l0M5815T = AbstractC1003l0.m5815T(RecentlyPlayedWidgetUpdateWorker.this.getIoDispatcher(), 3, null, 2, null);
            ArrayList arrayList = new ArrayList();
            int length = this.f12403y.length();
            for (int i11 = 0; i11 < length; i11++) {
                JSONObject jSONObject = this.f12403y.getJSONObject(i11);
                String strOptString = jSONObject.optString("thumbnailUrl");
                String strOptString2 = jSONObject.optString(PinShortcutHandler.EXTRA_PLACE_ID);
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() != 0) {
                    arrayList.add(C0997k.m5802b(interfaceC1021p0, abstractC1003l0M5815T, null, new a(strOptString2, strOptString, this.f12404z, this.f12396A, this.f12397B, null), 2, null));
                }
            }
            this.f12401w = C6015l.m26378a(interfaceC1021p0);
            this.f12398t = C6015l.m26378a(abstractC1003l0M5815T);
            this.f12399u = C6015l.m26378a(arrayList);
            this.f12400v = 1;
            Object objM5650a = C0972f.m5650a(arrayList, this);
            return objM5650a == objM24843e ? objM24843e : objM5650a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super List<? extends Unit>> interfaceC4681b) {
            return invoke2(interfaceC1021p0, (InterfaceC4681b<? super List<Unit>>) interfaceC4681b);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.RecentlyPlayedWidgetUpdateWorker$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetUpdateWorker", m26366f = "RecentlyPlayedWidgetUpdateWorker.kt", m26367l = {38}, m26368m = "doWork", m26369v = 1)
    public static final class C3067c extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f12413t;

        /* JADX INFO: renamed from: v */
        public int f12415v;

        public C3067c(InterfaceC4681b<? super C3067c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12413t = obj;
            this.f12415v |= Integer.MIN_VALUE;
            return RecentlyPlayedWidgetUpdateWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.RecentlyPlayedWidgetUpdateWorker$d */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Landroidx/work/c$a;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lav/p0;)Landroidx/work/c$a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetUpdateWorker$doWork$2", m26366f = "RecentlyPlayedWidgetUpdateWorker.kt", m26367l = {43, RequestError.RESPONSE_CODE_FAILURE, 51}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3068d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f12416t;

        /* JADX INFO: renamed from: u */
        public Object f12417u;

        /* JADX INFO: renamed from: v */
        public int f12418v;

        public C3068d(InterfaceC4681b<? super C3068d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return RecentlyPlayedWidgetUpdateWorker.this.new C3068d(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
            return ((C3068d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
        
            if (r10.m16147f(r9) == r0) goto L30;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C11394c c11394c;
            String str;
            String str2;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12418v;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                String strM5036g = RecentlyPlayedWidgetUpdateWorker.this.getInputData().m5036g("recently_played_json_list");
                if (strM5036g == null) {
                    return AbstractC0839c.a.m5057a();
                }
                c11394c = new C11394c();
                Context applicationContext = RecentlyPlayedWidgetUpdateWorker.this.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                this.f12416t = strM5036g;
                this.f12417u = C6015l.m26378a(c11394c);
                this.f12418v = 1;
                Object objM44535e = c11394c.m44535e(applicationContext, strM5036g, this);
                if (objM44535e != objM24843e) {
                    str = strM5036g;
                    obj = objM44535e;
                }
                return objM24843e;
            }
            if (i10 == 1) {
                c11394c = (C11394c) this.f12417u;
                str = (String) this.f12416t;
                C13947o.m52701b(obj);
            } else if (i10 == 2) {
                c11394c = (C11394c) this.f12417u;
                str2 = (String) this.f12416t;
                C13947o.m52701b(obj);
                RecentlyPlayedWidgetUpdateWorker recentlyPlayedWidgetUpdateWorker = RecentlyPlayedWidgetUpdateWorker.this;
                this.f12416t = C6015l.m26378a(str2);
                this.f12417u = C6015l.m26378a(c11394c);
                this.f12418v = 3;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return AbstractC0839c.a.m5060d();
            if (!((Boolean) obj).booleanValue()) {
                return AbstractC0839c.a.m5057a();
            }
            RecentlyPlayedWidgetUpdateWorker recentlyPlayedWidgetUpdateWorker2 = RecentlyPlayedWidgetUpdateWorker.this;
            Context applicationContext2 = recentlyPlayedWidgetUpdateWorker2.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            this.f12416t = C6015l.m26378a(str);
            this.f12417u = C6015l.m26378a(c11394c);
            this.f12418v = 2;
            if (recentlyPlayedWidgetUpdateWorker2.m16145d(applicationContext2, str, this) != objM24843e) {
                str2 = str;
                RecentlyPlayedWidgetUpdateWorker recentlyPlayedWidgetUpdateWorker3 = RecentlyPlayedWidgetUpdateWorker.this;
                this.f12416t = C6015l.m26378a(str2);
                this.f12417u = C6015l.m26378a(c11394c);
                this.f12418v = 3;
            }
            return objM24843e;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.RecentlyPlayedWidgetUpdateWorker$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetUpdateWorker", m26366f = "RecentlyPlayedWidgetUpdateWorker.kt", m26367l = {65}, m26368m = "requestWidgetUpdate", m26369v = 1)
    public static final class C3069e extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f12420A;

        /* JADX INFO: renamed from: B */
        public int f12421B;

        /* JADX INFO: renamed from: C */
        public int f12422C;

        /* JADX INFO: renamed from: D */
        public int f12423D;

        /* JADX INFO: renamed from: E */
        public int f12424E;

        /* JADX INFO: renamed from: F */
        public int f12425F;

        /* JADX INFO: renamed from: G */
        public /* synthetic */ Object f12426G;

        /* JADX INFO: renamed from: I */
        public int f12428I;

        /* JADX INFO: renamed from: t */
        public Object f12429t;

        /* JADX INFO: renamed from: u */
        public Object f12430u;

        /* JADX INFO: renamed from: v */
        public Object f12431v;

        /* JADX INFO: renamed from: w */
        public Object f12432w;

        /* JADX INFO: renamed from: x */
        public Object f12433x;

        /* JADX INFO: renamed from: y */
        public Object f12434y;

        /* JADX INFO: renamed from: z */
        public Object f12435z;

        public C3069e(InterfaceC4681b<? super C3069e> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12426G = obj;
            this.f12428I |= Integer.MIN_VALUE;
            return RecentlyPlayedWidgetUpdateWorker.this.m16147f(this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecentlyPlayedWidgetUpdateWorker(@NotNull Context appContext, @NotNull WorkerParameters workerParams) {
        this(appContext, workerParams, null, 4, null);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
    }

    /* JADX INFO: renamed from: d */
    public final Object m16145d(Context context, String str, InterfaceC4681b<? super Unit> interfaceC4681b) {
        JSONArray jSONArray = new JSONArray(str);
        InterfaceC7468s interfaceC7468sM31035a = C7447d0.m31035a(context);
        RecentlyPlayedWidgetHandler recentlyPlayedWidgetHandler = RecentlyPlayedWidgetHandler.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Object objM5917g = C1025q0.m5917g(new C3066b(jSONArray, recentlyPlayedWidgetHandler.getCachedWidgetVariant(applicationContext), context, interfaceC7468sM31035a, null), interfaceC4681b);
        return objM5917g == C5447c.m24843e() ? objM5917g : Unit.f28062a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
        C3067c c3067c;
        if (interfaceC4681b instanceof C3067c) {
            c3067c = (C3067c) interfaceC4681b;
            int i10 = c3067c.f12415v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3067c.f12415v = i10 - Integer.MIN_VALUE;
            } else {
                c3067c = new C3067c(interfaceC4681b);
            }
        } else {
            c3067c = new C3067c(interfaceC4681b);
        }
        Object objM5707g = c3067c.f12413t;
        Object objM24843e = C5447c.m24843e();
        int i11 = c3067c.f12415v;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            AbstractC1003l0 abstractC1003l0 = this.ioDispatcher;
            C3068d c3068d = new C3068d(null);
            c3067c.f12415v = 1;
            objM5707g = C0987i.m5707g(abstractC1003l0, c3068d, c3067c);
            if (objM5707g == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM5707g);
        }
        Intrinsics.checkNotNullExpressionValue(objM5707g, "withContext(...)");
        return objM5707g;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final AbstractC1003l0 getIoDispatcher() {
        return this.ioDispatcher;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x009b  */
    /* JADX WARN: Code duplicated, block: B:18:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:21:0x00f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:24:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00f8 -> B:23:0x00fa). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: f */
    public final java.lang.Object m16147f(eu.InterfaceC4681b<? super p638kotlin.Unit> r20) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.roblox.client.widgets.RecentlyPlayedWidgetUpdateWorker.m16147f(eu.b):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentlyPlayedWidgetUpdateWorker(@NotNull Context appContext, @NotNull WorkerParameters workerParams, @NotNull AbstractC1003l0 ioDispatcher) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.ioDispatcher = ioDispatcher;
    }

    public /* synthetic */ RecentlyPlayedWidgetUpdateWorker(Context context, WorkerParameters workerParameters, AbstractC1003l0 abstractC1003l0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, workerParameters, (i10 & 4) != 0 ? C0979g1.m5662b() : abstractC1003l0);
    }
}
