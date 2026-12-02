package p019av;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6011h;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p182hv.C6365b;
import p634zt.C13947o;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;

/* JADX INFO: renamed from: av.g3 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\b\u0010\t\u001aO\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u000b\u001a\u00020\n2\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\f\u0010\t\u001aD\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0086@¢\u0006\u0004\b\r\u0010\t\u001aD\u0010\u000e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u000b\u001a\u00020\n2\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0086@¢\u0006\u0004\b\u000e\u0010\t\u001aY\u0010\u0012\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u000f\"\b\b\u0001\u0010\u0000*\u00028\u00002\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00102\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"T", BuildConfig.FLAVOR, "timeMillis", "Lkotlin/Function2;", "Lav/p0;", "Leu/b;", BuildConfig.FLAVOR, "block", "c", "(JLkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "Lkotlin/time/a;", "timeout", "d", "e", "f", "U", "Lav/f3;", "coroutine", "b", "(Lav/f3;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "time", "Lav/y0;", "delay", "Lav/d2;", "Lav/e3;", "a", "(JLav/y0;Lav/d2;)Lav/e3;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0981g3 {

    /* JADX INFO: renamed from: av.g3$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.TimeoutKt", m26366f = "Timeout.kt", m26367l = {MlKitException.MODEL_HASH_MISMATCH}, m26368m = "withTimeoutOrNull")
    public static final class a<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public long f4352t;

        /* JADX INFO: renamed from: u */
        public Object f4353u;

        /* JADX INFO: renamed from: v */
        public Object f4354v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f4355w;

        /* JADX INFO: renamed from: x */
        public int f4356x;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f4355w = obj;
            this.f4356x |= Integer.MIN_VALUE;
            return C0981g3.m5682e(0L, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:9:0x0018, please report this as an issue */
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C0971e3 m5678a(long j10, @NotNull InterfaceC1057y0 interfaceC1057y0, @NotNull InterfaceC0965d2 interfaceC0965d2) {
        String strM5578p;
        InterfaceC0949a1 interfaceC0949a1 = interfaceC1057y0 instanceof InterfaceC0949a1 ? (InterfaceC0949a1) interfaceC1057y0 : null;
        if (interfaceC0949a1 != null) {
            C7321a.Companion companion = C7321a.INSTANCE;
            strM5578p = interfaceC0949a1.m5578p(C7322b.m30700q(j10, EnumC13960b.MILLISECONDS));
            if (strM5578p == null) {
                strM5578p = "Timed out waiting for " + j10 + " ms";
            }
        } else {
            strM5578p = "Timed out waiting for " + j10 + " ms";
        }
        return new C0971e3(strM5578p, interfaceC0965d2);
    }

    /* JADX INFO: renamed from: b */
    public static final <U, T extends U> Object m5679b(RunnableC0976f3<U, ? super T> runnableC0976f3, Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super T>, ? extends Object> function2) {
        C0980g2.m5671g(runnableC0976f3, C1061z0.m5966d(runnableC0976f3.uCont.getContext()).mo5867g(runnableC0976f3.time, runnableC0976f3, runnableC0976f3.getContext()));
        return C6365b.m27387e(runnableC0976f3, runnableC0976f3, function2);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final <T> Object m5680c(long j10, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super T>, ? extends Object> function2, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        if (j10 <= 0) {
            throw new C0971e3("Timed out immediately");
        }
        Object objM5679b = m5679b(new RunnableC0976f3(j10, interfaceC4681b), function2);
        if (objM5679b == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5679b;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static final <T> Object m5681d(long j10, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super T>, ? extends Object> function2, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        return m5680c(C1061z0.m5967e(j10), function2, interfaceC4681b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, av.f3] */
    @Nullable
    /* JADX INFO: renamed from: e */
    public static final <T> Object m5682e(long j10, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super T>, ? extends Object> function2, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        a aVar;
        C7250c0 c7250c0;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f4356x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f4356x = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f4355w;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f4356x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            if (j10 <= 0) {
                return null;
            }
            C7250c0 c7250c1 = new C7250c0();
            try {
                aVar.f4353u = function2;
                aVar.f4354v = c7250c1;
                aVar.f4352t = j10;
                aVar.f4356x = 1;
                ?? r10 = (T) new RunnableC0976f3(j10, aVar);
                c7250c1.f28156a = r10;
                Object objM5679b = m5679b(r10, function2);
                if (objM5679b == C5447c.m24843e()) {
                    C6011h.m26375c(aVar);
                }
                return objM5679b == objM24843e ? objM24843e : objM5679b;
            } catch (C0971e3 e10) {
                e = e10;
                c7250c0 = c7250c1;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7250c0 = (C7250c0) aVar.f4354v;
            try {
                C13947o.m52701b(obj);
                return obj;
            } catch (C0971e3 e11) {
                e = e11;
            }
        }
        if (e.coroutine == c7250c0.f28156a) {
            return null;
        }
        throw e;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public static final <T> Object m5683f(long j10, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super T>, ? extends Object> function2, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        return m5682e(C1061z0.m5967e(j10), function2, interfaceC4681b);
    }
}
