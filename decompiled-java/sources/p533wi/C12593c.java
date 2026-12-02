package p533wi;

import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.common.InputImage;
import cv.C3470j;
import cv.InterfaceC3467g;
import cv.InterfaceC3469i;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1008m0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.AbstractC7238a;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: wi.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001a\u00020\u00072\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ3\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R<\u0010\u0016\u001a*\u0012\u0004\u0012\u00020\u000b\u0012 \u0012\u001e\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r0\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Lwi/c;", BuildConfig.FLAVOR, "<init>", "()V", "Lkotlin/Function2;", "Lav/p0;", "Leu/b;", BuildConfig.FLAVOR, "block", "f", "(Lkotlin/jvm/functions/Function2;)V", BuildConfig.FLAVOR, "conversationId", "Lkotlin/Function1;", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "b", "Lav/p0;", "scope", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcv/g;", "Ljava/util/concurrent/ConcurrentHashMap;", "conversationChannels", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12593c {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C12593c f46009a = new C12593c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC1021p0 scope = C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(C0979g1.m5662b()).plus(new b(InterfaceC1008m0.INSTANCE)));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, InterfaceC3467g<Function1<InterfaceC4681b<? super Unit>, Object>>> conversationChannels = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: wi.c$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.job.BackgroundJobDispatcher$enqueueOrdered$channel$1$1$1", m26366f = "BackgroundJobDispatcher.kt", m26367l = {InputImage.IMAGE_FORMAT_YUV_420_888, 37}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f46012t;

        /* JADX INFO: renamed from: u */
        public Object f46013u;

        /* JADX INFO: renamed from: v */
        public int f46014v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InterfaceC3467g<Function1<InterfaceC4681b<? super Unit>, Object>> f46015w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ String f46016x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC3467g<Function1<InterfaceC4681b<? super Unit>, Object>> interfaceC3467g, String str, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f46015w = interfaceC3467g;
            this.f46016x = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f46015w, this.f46016x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0043  */
        /* JADX WARN: Code duplicated, block: B:21:0x004e  */
        /* JADX WARN: Code duplicated, block: B:27:0x007f  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
        
            if (r9.invoke(r8) == r0) goto L24;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0062 -> B:26:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0065 -> B:26:0x007d). Please report as a decompilation issue!!! */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC3469i<Function1<InterfaceC4681b<? super Unit>, Object>> it;
            InterfaceC3469i<Function1<InterfaceC4681b<? super Unit>, Object>> interfaceC3469i;
            Object objMo18452a;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f46014v;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                it = this.f46015w.iterator();
                this.f46012t = it;
                this.f46013u = null;
                this.f46014v = 1;
                objMo18452a = it.mo18452a(this);
                if (objMo18452a != objM24843e) {
                    interfaceC3469i = it;
                    obj = objMo18452a;
                    if (!((Boolean) obj).booleanValue()) {
                        return Unit.f28062a;
                    }
                    Function1<InterfaceC4681b<? super Unit>, Object> next = interfaceC3469i.next();
                    this.f46012t = interfaceC3469i;
                    this.f46013u = C6015l.m26378a(next);
                    this.f46014v = 2;
                }
                return objM24843e;
            }
            if (i10 == 1) {
                interfaceC3469i = (InterfaceC3469i) this.f46012t;
                C13947o.m52701b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    return Unit.f28062a;
                }
                Function1<InterfaceC4681b<? super Unit>, Object> next2 = interfaceC3469i.next();
                this.f46012t = interfaceC3469i;
                this.f46013u = C6015l.m26378a(next2);
                this.f46014v = 2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC3469i = (InterfaceC3469i) this.f46012t;
                try {
                    C13947o.m52701b(obj);
                } catch (Exception e10) {
                    Log.e("BackgroundJobDispatcher", "Failed to execute ordered job for " + this.f46016x, e10);
                }
            }
            it = interfaceC3469i;
            this.f46012t = it;
            this.f46013u = null;
            this.f46014v = 1;
            objMo18452a = it.mo18452a(this);
            if (objMo18452a != objM24843e) {
                interfaceC3469i = it;
                obj = objMo18452a;
                if (!((Boolean) obj).booleanValue()) {
                    return Unit.f28062a;
                }
                Function1<InterfaceC4681b<? super Unit>, Object> next3 = interfaceC3469i.next();
                this.f46012t = interfaceC3469i;
                this.f46013u = C6015l.m26378a(next3);
                this.f46014v = 2;
            }
            return objM24843e;
        }
    }

    /* JADX INFO: renamed from: wi.c$b */
    @Metadata(m29991d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"wi/c$b", "Lkotlin/coroutines/a;", "Lav/m0;", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "exception", BuildConfig.FLAVOR, "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends AbstractC7238a implements InterfaceC1008m0 {
        public b(InterfaceC1008m0.Companion companion) {
            super(companion);
        }

        @Override // p019av.InterfaceC1008m0
        public void handleException(CoroutineContext context, Throwable exception) {
            Log.e("BackgroundJobDispatcher", "Uncaught exception in background job", exception);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC3467g m48198d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        InterfaceC3467g interfaceC3467gM18500b = C3470j.m18500b(Integer.MAX_VALUE, null, null, 6, null);
        C0997k.m5804d(scope, null, null, new a(interfaceC3467gM18500b, str, null), 3, null);
        return interfaceC3467gM18500b;
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC3467g m48199e(Function1 function1, Object obj) {
        return (InterfaceC3467g) function1.invoke(obj);
    }

    /* JADX INFO: renamed from: c */
    public final void m48200c(@NotNull final String conversationId, @NotNull Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(block, "block");
        ConcurrentHashMap<String, InterfaceC3467g<Function1<InterfaceC4681b<? super Unit>, Object>>> concurrentHashMap = conversationChannels;
        final Function1 function1 = new Function1() { // from class: wi.a
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12593c.m48198d(conversationId, (String) obj);
            }
        };
        InterfaceC3467g<Function1<InterfaceC4681b<? super Unit>, Object>> interfaceC3467gComputeIfAbsent = concurrentHashMap.computeIfAbsent(conversationId, new Function() { // from class: wi.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C12593c.m48199e(function1, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC3467gComputeIfAbsent, "computeIfAbsent(...)");
        interfaceC3467gComputeIfAbsent.mo18441v(block);
    }

    /* JADX INFO: renamed from: f */
    public final void m48201f(@NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C0997k.m5804d(scope, null, null, block, 3, null);
    }
}
