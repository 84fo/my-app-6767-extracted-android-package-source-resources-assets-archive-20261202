package com.roblox.client.scheduledwork;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import androidx.work.AbstractC0839c;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import bh.C1250b1;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.startup.FlagCacheUtils;
import com.roblox.universalapp.logging.LoggingProtocol;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6005b;
import gu.InterfaceC6009f;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p200ik.FetchFlagResult;
import p340ok.C9727w;
import p583y5.AbstractC13121p0;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lcom/roblox/client/scheduledwork/FlagFetchWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "c", "()Z", BuildConfig.FLAVOR, "b", "()V", "a", "Landroid/content/Context;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class FlagFetchWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: com.roblox.client.scheduledwork.FlagFetchWorker$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.scheduledwork.FlagFetchWorker", m26366f = "FlagFetchWorker.kt", m26367l = {63}, m26368m = "doWork", m26369v = 1)
    public static final class C3029b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public boolean f12120t;

        /* JADX INFO: renamed from: u */
        public int f12121u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f12122v;

        /* JADX INFO: renamed from: x */
        public int f12124x;

        public C3029b(InterfaceC4681b<? super C3029b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12122v = obj;
            this.f12124x |= Integer.MIN_VALUE;
            return FlagFetchWorker.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlagFetchWorker(@NotNull Context context, @NotNull WorkerParameters params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.context = context;
    }

    /* JADX INFO: renamed from: b */
    public final void m15860b() {
        AbstractC13121p0.INSTANCE.m50143a(this.context).mo50136a("fetch_flags");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m15861c() {
        return System.currentTimeMillis() - C1250b1.m6759U(this.context).getLong("last_startup_time", 0L) <= TimeUnit.DAYS.toMillis(8L);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f6 A[Catch: all -> 0x0038, Exception -> 0x003c, CancellationException -> 0x0040, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x0040, Exception -> 0x003c, all -> 0x0038, blocks: (B:12:0x0033, B:47:0x00ee, B:49:0x00f6, B:63:0x0136, B:65:0x0154, B:67:0x015a), top: B:96:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0101 A[Catch: all -> 0x0129, Exception -> 0x012c, CancellationException -> 0x012e, TryCatch #6 {all -> 0x0129, blocks: (B:50:0x00fb, B:52:0x0101, B:54:0x0125, B:61:0x0131, B:69:0x015f, B:75:0x016f, B:83:0x0191, B:84:0x0196), top: B:93:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0125 A[Catch: all -> 0x0129, Exception -> 0x012c, CancellationException -> 0x012e, TryCatch #6 {all -> 0x0129, blocks: (B:50:0x00fb, B:52:0x0101, B:54:0x0125, B:61:0x0131, B:69:0x015f, B:75:0x016f, B:83:0x0191, B:84:0x0196), top: B:93:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0136 A[Catch: all -> 0x0038, Exception -> 0x003c, CancellationException -> 0x0040, TRY_ENTER, TryCatch #7 {CancellationException -> 0x0040, Exception -> 0x003c, all -> 0x0038, blocks: (B:12:0x0033, B:47:0x00ee, B:49:0x00f6, B:63:0x0136, B:65:0x0154, B:67:0x015a), top: B:96:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0154 A[Catch: all -> 0x0038, Exception -> 0x003c, CancellationException -> 0x0040, TryCatch #7 {CancellationException -> 0x0040, Exception -> 0x003c, all -> 0x0038, blocks: (B:12:0x0033, B:47:0x00ee, B:49:0x00f6, B:63:0x0136, B:65:0x0154, B:67:0x015a), top: B:96:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x015a A[Catch: all -> 0x0038, Exception -> 0x003c, CancellationException -> 0x0040, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x0040, Exception -> 0x003c, all -> 0x0038, blocks: (B:12:0x0033, B:47:0x00ee, B:49:0x00f6, B:63:0x0136, B:65:0x0154, B:67:0x015a), top: B:96:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0180  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x0185  */
    /* JADX WARN: Code duplicated, block: B:86:0x0199 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x019c  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a1  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0136, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v7 */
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
    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) throws Throwable {
        C3029b c3029b;
        ?? r10;
        boolean z10;
        Exception e10;
        CancellationException e11;
        boolean z11;
        int i10;
        AbstractC0839c.a aVarM5059c;
        boolean z12;
        FetchFlagResult fetchFlagResult;
        String lowerCase;
        if (interfaceC4681b instanceof C3029b) {
            C3029b c3029b2 = (C3029b) interfaceC4681b;
            int i11 = c3029b2.f12124x;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3029b2.f12124x = i11 - Integer.MIN_VALUE;
                c3029b = c3029b2;
            } else {
                c3029b = new C3029b(interfaceC4681b);
            }
        } else {
            c3029b = new C3029b(interfaceC4681b);
        }
        Object obj = c3029b.f12122v;
        Object objM24843e = C5447c.m24843e();
        int i12 = c3029b.f12124x;
        int i13 = 1;
        try {
            if (i12 == 0) {
                C13947o.m52701b(obj);
                Log.i("FlagCacheFetchWorker", "Scheduled FlagFetchWorker started");
                if (C1336h.m7066a().mo7123I() && C9727w.m38985a(this.context).equals("foreground")) {
                    Log.i("FlagCacheFetchWorker", "FlagFetchWorker skipped for foreground app");
                    LoggingProtocol.m16520m("skip_flag_fetch_worker_app_foreground", null, 2, null);
                    AbstractC0839c.a aVarM5060d = AbstractC0839c.a.m5060d();
                    Intrinsics.checkNotNullExpressionValue(aVarM5060d, "success(...)");
                    return aVarM5060d;
                }
                boolean zMo7205T5 = C1336h.m7066a().mo7205T5();
                if (zMo7205T5) {
                    LoggingProtocol.m16520m("flag_fetch_worker_start", null, 2, null);
                } else {
                    LoggingProtocol.m16519l("flag_fetch_worker_start_origin", C6005b.m26364d(SystemClock.elapsedRealtime()));
                }
                LoggingProtocol.m16519l("flag_fetch_worker_start", C6005b.m26364d(SystemClock.elapsedRealtime()));
                try {
                    if (!m15861c()) {
                        Log.i("FlagCacheFetchWorker", "FlagFetchWorker: Inactivity detected, cancelling work");
                        m15860b();
                        AbstractC0839c.a aVarM5057a = AbstractC0839c.a.m5057a();
                        Intrinsics.checkNotNullExpressionValue(aVarM5057a, "failure(...)");
                        if (zMo7205T5) {
                            LoggingProtocol.m16520m("flag_fetch_worker_error", null, 2, null);
                            return aVarM5057a;
                        }
                        LoggingProtocol.m16519l("flag_fetch_worker_end_origin", C6005b.m26364d(SystemClock.elapsedRealtime()));
                        return aVarM5057a;
                    }
                    try {
                        FlagCacheUtils flagCacheUtils = FlagCacheUtils.INSTANCE;
                        Context context = this.context;
                        c3029b.f12120t = zMo7205T5;
                        c3029b.f12121u = 0;
                        c3029b.f12124x = 1;
                        Object objScheduledFetchFlag = flagCacheUtils.scheduledFetchFlag(context, c3029b);
                        if (objScheduledFetchFlag == objM24843e) {
                            return objM24843e;
                        }
                        z11 = zMo7205T5;
                        obj = objScheduledFetchFlag;
                        i10 = 0;
                        fetchFlagResult = (FetchFlagResult) obj;
                        if (fetchFlagResult.getSuccess()) {
                            Log.i("FlagCacheFetchWorker", "FlagFetchWorker successfully fetched and cached flags");
                            if (fetchFlagResult.getResponseJson() != null) {
                                String strOptString = fetchFlagResult.getResponseJson().optString("BeginScheduledFlagFetch5", BuildConfig.FLAVOR);
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                lowerCase = strOptString.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (!Intrinsics.m30301c(lowerCase, "true")) {
                                    m15860b();
                                }
                            }
                            aVarM5059c = AbstractC0839c.a.m5060d();
                        } else {
                            Log.e("FlagCacheFetchWorker", "FlagFetchWorker failed to fetch flags: " + fetchFlagResult.getErrorMessage());
                            if (fetchFlagResult.getRetryable()) {
                                aVarM5059c = AbstractC0839c.a.m5059c();
                            } else {
                                aVarM5059c = AbstractC0839c.a.m5057a();
                            }
                            i13 = i10;
                        }
                        Intrinsics.checkNotNull(aVarM5059c);
                        z12 = z11;
                    } catch (CancellationException e12) {
                        e11 = e12;
                        Log.i("FlagCacheFetchWorker", "FlagFetchWorker was cancelled.");
                        throw e11;
                    } catch (Exception e13) {
                        z10 = zMo7205T5;
                        e10 = e13;
                        i13 = 0;
                        Log.e("FlagCacheFetchWorker", "FlagFetchWorker encountered an unexpected error, retrying.", e10);
                        aVarM5059c = AbstractC0839c.a.m5059c();
                        Intrinsics.checkNotNull(aVarM5059c);
                        z12 = z10;
                        if (z12) {
                            LoggingProtocol.m16520m(i13 == 0 ? "flag_fetch_worker_error" : "flag_fetch_worker_end", null, 2, null);
                        } else {
                            LoggingProtocol.m16519l("flag_fetch_worker_end_origin", C6005b.m26364d(SystemClock.elapsedRealtime()));
                        }
                        return aVarM5059c;
                    }
                } catch (Throwable th2) {
                    r10 = zMo7205T5;
                    th = th2;
                    i13 = 0;
                    if (r10 != 0) {
                        LoggingProtocol.m16520m(i13 == 0 ? "flag_fetch_worker_error" : "flag_fetch_worker_end", null, 2, null);
                    } else {
                        LoggingProtocol.m16519l("flag_fetch_worker_end_origin", C6005b.m26364d(SystemClock.elapsedRealtime()));
                    }
                    throw th;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = c3029b.f12121u;
                boolean z13 = c3029b.f12120t;
                try {
                    C13947o.m52701b(obj);
                    z11 = z13;
                    fetchFlagResult = (FetchFlagResult) obj;
                    if (fetchFlagResult.getSuccess()) {
                        Log.i("FlagCacheFetchWorker", "FlagFetchWorker successfully fetched and cached flags");
                        try {
                            if (fetchFlagResult.getResponseJson() != null) {
                                String strOptString2 = fetchFlagResult.getResponseJson().optString("BeginScheduledFlagFetch5", BuildConfig.FLAVOR);
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                lowerCase = strOptString2.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (!Intrinsics.m30301c(lowerCase, "true")) {
                                    m15860b();
                                }
                            }
                            aVarM5059c = AbstractC0839c.a.m5060d();
                        } catch (CancellationException e14) {
                            e11 = e14;
                            Log.i("FlagCacheFetchWorker", "FlagFetchWorker was cancelled.");
                            throw e11;
                        } catch (Exception e15) {
                            e10 = e15;
                            z10 = z11;
                            Log.e("FlagCacheFetchWorker", "FlagFetchWorker encountered an unexpected error, retrying.", e10);
                            aVarM5059c = AbstractC0839c.a.m5059c();
                            Intrinsics.checkNotNull(aVarM5059c);
                            z12 = z10;
                        }
                    } else {
                        Log.e("FlagCacheFetchWorker", "FlagFetchWorker failed to fetch flags: " + fetchFlagResult.getErrorMessage());
                        if (fetchFlagResult.getRetryable()) {
                            aVarM5059c = AbstractC0839c.a.m5059c();
                        } else {
                            aVarM5059c = AbstractC0839c.a.m5057a();
                        }
                        i13 = i10;
                    }
                    Intrinsics.checkNotNull(aVarM5059c);
                    z12 = z11;
                } catch (CancellationException e16) {
                    e11 = e16;
                    Log.i("FlagCacheFetchWorker", "FlagFetchWorker was cancelled.");
                    throw e11;
                } catch (Exception e17) {
                    e10 = e17;
                    i13 = i10;
                    z10 = z13;
                    Log.e("FlagCacheFetchWorker", "FlagFetchWorker encountered an unexpected error, retrying.", e10);
                    aVarM5059c = AbstractC0839c.a.m5059c();
                    Intrinsics.checkNotNull(aVarM5059c);
                    z12 = z10;
                    if (z12) {
                        LoggingProtocol.m16520m(i13 == 0 ? "flag_fetch_worker_error" : "flag_fetch_worker_end", null, 2, null);
                    } else {
                        LoggingProtocol.m16519l("flag_fetch_worker_end_origin", C6005b.m26364d(SystemClock.elapsedRealtime()));
                    }
                    return aVarM5059c;
                } catch (Throwable th3) {
                    th = th3;
                    i13 = i10;
                    r10 = z13;
                    if (r10 != 0) {
                        LoggingProtocol.m16520m(i13 == 0 ? "flag_fetch_worker_error" : "flag_fetch_worker_end", null, 2, null);
                    } else {
                        LoggingProtocol.m16519l("flag_fetch_worker_end_origin", C6005b.m26364d(SystemClock.elapsedRealtime()));
                    }
                    throw th;
                }
            }
            if (z12) {
                LoggingProtocol.m16520m(i13 == 0 ? "flag_fetch_worker_error" : "flag_fetch_worker_end", null, 2, null);
            } else {
                LoggingProtocol.m16519l("flag_fetch_worker_end_origin", C6005b.m26364d(SystemClock.elapsedRealtime()));
            }
            return aVarM5059c;
        } catch (Throwable th4) {
            th = th4;
            r10 = c3029b;
        }
    }
}
