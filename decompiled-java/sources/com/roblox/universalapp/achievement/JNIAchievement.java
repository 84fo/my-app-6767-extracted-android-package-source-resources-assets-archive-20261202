package com.roblox.universalapp.achievement;

import android.util.Log;
import androidx.annotation.Keep;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gm.Achievement;
import gm.EnumC5952k;
import gm.InterfaceC5943b;
import gm.LocalAchievement;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0082 ¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m29992d2 = {"Lcom/roblox/universalapp/achievement/JNIAchievement;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "init", "()Ljava/lang/String;", BuildConfig.FLAVOR, "handle", BuildConfig.FLAVOR, "result", "success", "(JZ)Z", "error", "failure", "(JLjava/lang/String;)Z", "codeName", "hasAchievedForNativeAsync", "(Ljava/lang/String;J)Z", "grantAchievementForNativeAsync", "c", "()Z", "Lav/p0;", "b", "Lav/p0;", "scope", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class JNIAchievement {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final JNIAchievement f12824a = new JNIAchievement();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC1021p0 scope = C1025q0.m5911a(C0979g1.m5662b().plus(C1063z2.m5969b(null, 1, null)));

    /* JADX INFO: renamed from: com.roblox.universalapp.achievement.JNIAchievement$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.universalapp.achievement.JNIAchievement$grantAchievementForNativeAsync$1", m26366f = "JNIAchievement.kt", m26367l = {55}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3163a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f12826t;

        /* JADX INFO: renamed from: u */
        public int f12827u;

        /* JADX INFO: renamed from: v */
        public int f12828v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f12829w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ String f12830x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ long f12831y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3163a(String str, long j10, InterfaceC4681b<? super C3163a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12830x = str;
            this.f12831y = j10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            C3163a c3163a = new C3163a(this.f12830x, this.f12831y, interfaceC4681b);
            c3163a.f12829w = obj;
            return c3163a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3163a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x006a  */
        /* JADX WARN: Code duplicated, block: B:27:0x0071  */
        /* JADX WARN: Code duplicated, block: B:31:0x007d  */
        /* JADX WARN: Code duplicated, block: B:33:0x0085  */
        /* JADX WARN: Code duplicated, block: B:36:0x008c  */
        /* JADX WARN: Code duplicated, block: B:38:0x008f  */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM52691b;
            long j10;
            long j11;
            Throwable thM52694e;
            String message;
            String name;
            Long l10;
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f12829w;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12828v;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    String str = this.f12830x;
                    C13946n.Companion companion = C13946n.INSTANCE;
                    InterfaceC5943b interfaceC5943bM16484a = C3166b.f12849a.m16484a();
                    if (interfaceC5943bM16484a != null) {
                        LocalAchievement localAchievement = new LocalAchievement(str, null, 2, null);
                        this.f12829w = C6015l.m26378a(interfaceC1021p0);
                        this.f12826t = C6015l.m26378a(interfaceC1021p0);
                        this.f12827u = 0;
                        this.f12828v = 1;
                        obj = interfaceC5943bM16484a.mo16471e(localAchievement, this);
                        if (obj == objM24843e) {
                            return objM24843e;
                        }
                    } else {
                        l10 = null;
                    }
                    objM52691b = C13946n.m52691b(l10);
                    j10 = this.f12831y;
                    if (C13946n.m52697h(objM52691b)) {
                        JNIAchievement.f12824a.success(j10, ((Long) objM52691b) != null);
                    }
                    j11 = this.f12831y;
                    thM52694e = C13946n.m52694e(objM52691b);
                    if (thM52694e != null) {
                        JNIAchievement jNIAchievement = JNIAchievement.f12824a;
                        message = thM52694e.getMessage();
                        if (message == null) {
                            name = thM52694e.getClass().getName();
                        } else {
                            name = StringsKt.m30512p0(message) ? null : message;
                            if (name == null) {
                                name = thM52694e.getClass().getName();
                            }
                        }
                        Intrinsics.checkNotNull(name);
                        jNIAchievement.failure(j11, name);
                    }
                    return Unit.f28062a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                l10 = (Long) obj;
                objM52691b = C13946n.m52691b(l10);
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            j10 = this.f12831y;
            if (C13946n.m52697h(objM52691b)) {
                JNIAchievement.f12824a.success(j10, ((Long) objM52691b) != null);
            }
            j11 = this.f12831y;
            thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e != null) {
                JNIAchievement jNIAchievement2 = JNIAchievement.f12824a;
                message = thM52694e.getMessage();
                if (message == null) {
                    name = thM52694e.getClass().getName();
                } else {
                    if (StringsKt.m30512p0(message)) {
                    }
                    if (name == null) {
                        name = thM52694e.getClass().getName();
                    }
                }
                Intrinsics.checkNotNull(name);
                jNIAchievement2.failure(j11, name);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.universalapp.achievement.JNIAchievement$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.universalapp.achievement.JNIAchievement$hasAchievedForNativeAsync$1", m26366f = "JNIAchievement.kt", m26367l = {RequestError.NETWORK_FAILURE}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3164b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f12832t;

        /* JADX INFO: renamed from: u */
        public int f12833u;

        /* JADX INFO: renamed from: v */
        public int f12834v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f12835w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ String f12836x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ long f12837y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3164b(String str, long j10, InterfaceC4681b<? super C3164b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12836x = str;
            this.f12837y = j10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            C3164b c3164b = new C3164b(this.f12836x, this.f12837y, interfaceC4681b);
            c3164b.f12835w = obj;
            return c3164b;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3164b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0064  */
        /* JADX WARN: Code duplicated, block: B:27:0x006b  */
        /* JADX WARN: Code duplicated, block: B:31:0x0077  */
        /* JADX WARN: Code duplicated, block: B:33:0x007f  */
        /* JADX WARN: Code duplicated, block: B:36:0x0086  */
        /* JADX WARN: Code duplicated, block: B:38:0x0089  */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM52691b;
            long j10;
            long j11;
            Throwable thM52694e;
            String message;
            String name;
            Achievement achievement;
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f12835w;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12834v;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    String str = this.f12836x;
                    C13946n.Companion companion = C13946n.INSTANCE;
                    InterfaceC5943b interfaceC5943bM16484a = C3166b.f12849a.m16484a();
                    if (interfaceC5943bM16484a != null) {
                        this.f12835w = C6015l.m26378a(interfaceC1021p0);
                        this.f12832t = C6015l.m26378a(interfaceC1021p0);
                        this.f12833u = 0;
                        this.f12834v = 1;
                        obj = interfaceC5943bM16484a.mo16474i(str, this);
                        if (obj == objM24843e) {
                            return objM24843e;
                        }
                    } else {
                        achievement = null;
                    }
                    objM52691b = C13946n.m52691b(achievement);
                    j10 = this.f12837y;
                    if (C13946n.m52697h(objM52691b)) {
                        JNIAchievement.f12824a.success(j10, ((Achievement) objM52691b) != null);
                    }
                    j11 = this.f12837y;
                    thM52694e = C13946n.m52694e(objM52691b);
                    if (thM52694e != null) {
                        JNIAchievement jNIAchievement = JNIAchievement.f12824a;
                        message = thM52694e.getMessage();
                        if (message == null) {
                            name = thM52694e.getClass().getName();
                        } else {
                            name = StringsKt.m30512p0(message) ? null : message;
                            if (name == null) {
                                name = thM52694e.getClass().getName();
                            }
                        }
                        Intrinsics.checkNotNull(name);
                        jNIAchievement.failure(j11, name);
                    }
                    return Unit.f28062a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                achievement = (Achievement) obj;
                objM52691b = C13946n.m52691b(achievement);
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            j10 = this.f12837y;
            if (C13946n.m52697h(objM52691b)) {
                JNIAchievement.f12824a.success(j10, ((Achievement) objM52691b) != null);
            }
            j11 = this.f12837y;
            thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e != null) {
                JNIAchievement jNIAchievement2 = JNIAchievement.f12824a;
                message = thM52694e.getMessage();
                if (message == null) {
                    name = thM52694e.getClass().getName();
                } else {
                    if (StringsKt.m30512p0(message)) {
                    }
                    if (name == null) {
                        name = thM52694e.getClass().getName();
                    }
                }
                Intrinsics.checkNotNull(name);
                jNIAchievement2.failure(j11, name);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean failure(long handle, String error);

    @Keep
    private static final boolean grantAchievementForNativeAsync(String codeName, long handle) {
        C0997k.m5804d(scope, null, null, new C3163a(codeName, handle, null), 3, null);
        return true;
    }

    @Keep
    private static final boolean hasAchievedForNativeAsync(String codeName, long handle) {
        C0997k.m5804d(scope, null, null, new C3164b(codeName, handle, null), 3, null);
        return true;
    }

    private final native String init();

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean success(long handle, boolean result);

    /* JADX INFO: renamed from: c */
    public final boolean m16452c() {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(EnumC5952k.valueOf(init()));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            Log.e("rbx.achievement.jni", "failed to register with JNI: " + thM52694e.getMessage(), thM52694e);
            objM52691b = C13946n.m52691b(EnumC5952k.INITIALIZE_FAILED);
        }
        if (C13946n.m52697h(objM52691b)) {
            Log.i("rbx.achievement.jni", "Init result: " + ((EnumC5952k) objM52691b));
        }
        C13947o.m52701b(objM52691b);
        return objM52691b != EnumC5952k.INITIALIZE_FAILED;
    }
}
