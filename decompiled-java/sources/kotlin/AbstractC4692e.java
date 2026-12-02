package kotlin;

import com.github.luben.zstd.BuildConfig;
import cv.C3480t;
import cv.EnumC3461a;
import cv.InterfaceC3482v;
import cv.InterfaceC3484x;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1025q0;
import p019av.C1037t0;
import p019av.EnumC1029r0;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ev.e */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H¤@¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u0013\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001d\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010'R6\u0010-\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140)\u0012\u0006\u0012\u0004\u0018\u00010*0(8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00100\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, m29992d2 = {"Lev/e;", "T", "Lev/q;", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "<init>", "(Lkotlin/coroutines/CoroutineContext;ILcv/a;)V", "Ldv/h;", "i", "()Ldv/h;", "g", "(Lkotlin/coroutines/CoroutineContext;ILcv/a;)Ldv/h;", "e", "(Lkotlin/coroutines/CoroutineContext;ILcv/a;)Lev/e;", "Lcv/v;", "scope", BuildConfig.FLAVOR, "d", "(Lcv/v;Leu/b;)Ljava/lang/Object;", "Lav/p0;", "Lcv/x;", "m", "(Lav/p0;)Lcv/x;", "Ldv/i;", "collector", "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "toString", "a", "Lkotlin/coroutines/CoroutineContext;", "I", "c", "Lcv/a;", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "j", "()Lkotlin/jvm/functions/Function2;", "collectToFun", "l", "()I", "produceCapacity", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC4692e<T> implements InterfaceC4704q<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC3461a onBufferOverflow;

    /* JADX INFO: renamed from: ev.e$a */
    @p638kotlin.Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", m26366f = "ChannelFlow.kt", m26367l = {119}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f18901t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f18902u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC3922i<T> f18903v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC4692e<T> f18904w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3922i<? super T> interfaceC3922i, AbstractC4692e<T> abstractC4692e, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18903v = interfaceC3922i;
            this.f18904w = abstractC4692e;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<p638kotlin.Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f18903v, this.f18904w, interfaceC4681b);
            aVar.f18902u = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(p638kotlin.Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f18901t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f18902u;
                InterfaceC3922i<T> interfaceC3922i = this.f18903v;
                InterfaceC3484x<T> interfaceC3484xMo19930m = this.f18904w.mo19930m(interfaceC1021p0);
                this.f18901t = 1;
                if (C3924j.m20015p(interfaceC3922i, interfaceC3484xMo19930m, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return p638kotlin.Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: ev.e$b */
    @p638kotlin.Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "Lcv/v;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Lcv/v;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", m26366f = "ChannelFlow.kt", m26367l = {56}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC3482v<? super T>, InterfaceC4681b<? super p638kotlin.Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f18905t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f18906u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC4692e<T> f18907v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC4692e<T> abstractC4692e, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18907v = abstractC4692e;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<p638kotlin.Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            b bVar = new b(this.f18907v, interfaceC4681b);
            bVar.f18906u = obj;
            return bVar;
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f18905t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3482v<? super T> interfaceC3482v = (InterfaceC3482v) this.f18906u;
                AbstractC4692e<T> abstractC4692e = this.f18907v;
                this.f18905t = 1;
                if (abstractC4692e.mo19920d(interfaceC3482v, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return p638kotlin.Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3482v<? super T> interfaceC3482v, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
            return ((b) create(interfaceC3482v, interfaceC4681b)).invokeSuspend(p638kotlin.Unit.f28062a);
        }
    }

    public AbstractC4692e(@NotNull CoroutineContext coroutineContext, int i10, @NotNull EnumC3461a enumC3461a) {
        this.context = coroutineContext;
        this.capacity = i10;
        this.onBufferOverflow = enumC3461a;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ <T> Object m22260c(AbstractC4692e<T> abstractC4692e, InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        Object objM5917g = C1025q0.m5917g(new a(interfaceC3922i, abstractC4692e, null), interfaceC4681b);
        return objM5917g == C5447c.m24843e() ? objM5917g : p638kotlin.Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public String mo19928b() {
        return null;
    }

    @Override // p087dv.InterfaceC3920h
    @Nullable
    public Object collect(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        return m22260c(this, interfaceC3922i, interfaceC4681b);
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public abstract Object mo19920d(@NotNull InterfaceC3482v<? super T> interfaceC3482v, @NotNull InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b);

    @NotNull
    /* JADX INFO: renamed from: e */
    public abstract AbstractC4692e<T> mo19921e(@NotNull CoroutineContext context, int capacity, @NotNull EnumC3461a onBufferOverflow);

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // kotlin.InterfaceC4704q
    @NotNull
    /* JADX INFO: renamed from: g */
    public InterfaceC3920h<T> mo19926g(@NotNull CoroutineContext context, int capacity, @NotNull EnumC3461a onBufferOverflow) {
        CoroutineContext coroutineContextPlus = context.plus(this.context);
        if (onBufferOverflow == EnumC3461a.SUSPEND) {
            int i10 = this.capacity;
            if (i10 != -3) {
                if (capacity == -3) {
                    capacity = i10;
                } else if (i10 != -2) {
                    if (capacity == -2) {
                        capacity = i10;
                    } else {
                        capacity += i10;
                        if (capacity < 0) {
                            capacity = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            onBufferOverflow = this.onBufferOverflow;
        }
        return (Intrinsics.m30301c(coroutineContextPlus, this.context) && capacity == this.capacity && onBufferOverflow == this.onBufferOverflow) ? this : mo19921e(coroutineContextPlus, capacity, onBufferOverflow);
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public InterfaceC3920h<T> mo19929i() {
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final Function2<InterfaceC3482v<? super T>, InterfaceC4681b<? super p638kotlin.Unit>, Object> m22261j() {
        return new b(this, null);
    }

    /* JADX INFO: renamed from: l */
    public final int m22262l() {
        int i10 = this.capacity;
        if (i10 == -3) {
            return -2;
        }
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public InterfaceC3484x<T> mo19930m(@NotNull InterfaceC1021p0 scope) {
        return C3480t.m18540d(scope, this.context, m22262l(), this.onBufferOverflow, EnumC1029r0.ATOMIC, null, m22261j(), 16, null);
    }

    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strMo19928b = mo19928b();
        if (strMo19928b != null) {
            arrayList.add(strMo19928b);
        }
        if (this.context != C7242e.f28124a) {
            arrayList.add("context=" + this.context);
        }
        if (this.capacity != -3) {
            arrayList.add("capacity=" + this.capacity);
        }
        if (this.onBufferOverflow != EnumC3461a.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.onBufferOverflow);
        }
        return C1037t0.m5934a(this) + '[' + CollectionsKt.m30042m0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
