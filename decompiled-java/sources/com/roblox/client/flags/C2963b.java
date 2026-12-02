package com.roblox.client.flags;

import android.content.SharedPreferences;
import bi.C1334f;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p340ok.C9721q;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.roblox.client.flags.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010%\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b\u001e\u0010$R\u0011\u0010)\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, m29992d2 = {"Lcom/roblox/client/flags/b;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/SharedPreferences;", "preferences", BuildConfig.FLAVOR, "f", "(Landroid/content/SharedPreferences;)V", BuildConfig.FLAVOR, "name", "h", "(Ljava/lang/String;)V", "i", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "d", "()[Ljava/lang/String;", "Lav/l0;", "b", "Lav/l0;", "ioDispatcher", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "nativeFlagsInitialized", BuildConfig.FLAVOR, "Ljava/util/Set;", "flagsToRegister", "Lkv/a;", "e", "Lkv/a;", "flagsMutex", BuildConfig.FLAVOR, "value", "I", "()I", "nativeFlagProviderId", BuildConfig.FLAVOR, "g", "()Z", "isNativeFlagProviderInitialized", "flags_prodRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C2963b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C2963b f11693a = new C2963b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC1003l0 ioDispatcher = C0979g1.m5662b();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean nativeFlagsInitialized = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> flagsToRegister = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC7383a flagsMutex = C7389g.m30891b(false, 1, null);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static volatile int nativeFlagProviderId;

    /* JADX INFO: renamed from: com.roblox.client.flags.b$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.flags.FlagSettings$initializeNativeFlagsWithCache$1", m26366f = "FlagSettings.kt", m26367l = {59}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f11699t;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f11699t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C2963b c2963b = C2963b.f11693a;
                this.f11699t = 1;
                if (c2963b.m15496i(this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.flags.b$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.flags.FlagSettings$registerNativeFlag$1", m26366f = "FlagSettings.kt", m26367l = {116}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f11700t;

        /* JADX INFO: renamed from: u */
        public Object f11701u;

        /* JADX INFO: renamed from: v */
        public int f11702v;

        /* JADX INFO: renamed from: w */
        public int f11703w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ String f11704x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f11704x = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f11704x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC7383a interfaceC7383a;
            String str;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f11703w;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C2963b c2963b = C2963b.f11693a;
                    if (c2963b.m15494g()) {
                        FlagJniInterface.nativeRegisterFFlag(this.f11704x, c2963b.m15492e());
                    } else {
                        C9721q.m38942b("FlagSettings", "registerNativeFlag: " + this.f11704x + " called before initialization.");
                        interfaceC7383a = C2963b.flagsMutex;
                        String str2 = this.f11704x;
                        this.f11700t = interfaceC7383a;
                        this.f11701u = str2;
                        this.f11702v = 0;
                        this.f11703w = 1;
                        if (interfaceC7383a.mo221d(null, this) == objM24843e) {
                            return objM24843e;
                        }
                        str = str2;
                    }
                    return Unit.f28062a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.f11701u;
                interfaceC7383a = (InterfaceC7383a) this.f11700t;
                C13947o.m52701b(obj);
                C2963b.flagsToRegister.add(str);
                Unit unit = Unit.f28062a;
                return Unit.f28062a;
            } finally {
                interfaceC7383a.mo223f(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.flags.b$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.flags.FlagSettings$registerPendingNativeFlags$2", m26366f = "FlagSettings.kt", m26367l = {116}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f11705t;

        /* JADX INFO: renamed from: u */
        public int f11706u;

        /* JADX INFO: renamed from: v */
        public int f11707v;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC7383a interfaceC7383a;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f11707v;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC7383a interfaceC7383a2 = C2963b.flagsMutex;
                this.f11705t = interfaceC7383a2;
                this.f11706u = 0;
                this.f11707v = 1;
                if (interfaceC7383a2.mo221d(null, this) == objM24843e) {
                    return objM24843e;
                }
                interfaceC7383a = interfaceC7383a2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC7383a = (InterfaceC7383a) this.f11705t;
                C13947o.m52701b(obj);
            }
            try {
                Iterator it = C2963b.flagsToRegister.iterator();
                while (it.hasNext()) {
                    FlagJniInterface.nativeRegisterFFlag((String) it.next(), C2963b.f11693a.m15492e());
                }
                C2963b.flagsToRegister.clear();
                Unit unit = Unit.f28062a;
                return Unit.f28062a;
            } finally {
                interfaceC7383a.mo223f(null);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final String[] m15491d() {
        Set<Map.Entry<String, C2962a>> setMo7065Z3 = C1336h.m7066a().mo7065Z3();
        Intrinsics.checkNotNullExpressionValue(setMo7065Z3, "getEntrySet(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setMo7065Z3.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Intrinsics.checkNotNull(entry);
            String str = (String) entry.getKey();
            C2962a c2962a = (C2962a) entry.getValue();
            if (!(c2962a instanceof C2962a.d) || !((C2962a.d) c2962a).m15469a()) {
                str = null;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: e */
    public final int m15492e() {
        return nativeFlagProviderId;
    }

    /* JADX INFO: renamed from: f */
    public final void m15493f(@NotNull SharedPreferences preferences) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        C9721q.m38942b("FlagSettings", "initializeNativeFlagsWithCache:");
        if (nativeFlagsInitialized.getAndSet(true)) {
            C9721q.m38948h("FlagSettings", "initializeNativeFlagsWithCache called already, ignoring");
            return;
        }
        NativeFlagsInitResult nativeFlagsInitResultNativeInitializeNativeFlags = FlagJniInterface.nativeInitializeNativeFlags(m15491d());
        nativeFlagProviderId = nativeFlagsInitResultNativeInitializeNativeFlags.getNativeFlagProviderId();
        C1334f.m7053k(C1334f.f5715a, nativeFlagsInitResultNativeInitializeNativeFlags.getBooleanCachedMap(), preferences, false, 4, null);
        C9721q.m38942b("FlagSettings", "initializeNativeFlagsWithCache: returning providerId = " + nativeFlagProviderId);
        C0997k.m5804d(C1025q0.m5911a(ioDispatcher), null, null, new a(null), 3, null);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m15494g() {
        return nativeFlagsInitialized.get();
    }

    /* JADX INFO: renamed from: h */
    public final void m15495h(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C0997k.m5804d(C1025q0.m5911a(ioDispatcher), null, null, new b(name, null), 3, null);
    }

    /* JADX INFO: renamed from: i */
    public final Object m15496i(InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(ioDispatcher, new c(null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }
}
