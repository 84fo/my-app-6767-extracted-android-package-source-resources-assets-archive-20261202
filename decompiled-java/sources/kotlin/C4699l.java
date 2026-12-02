package kotlin;

import backtraceio.library.services.BacktraceMetrics;
import com.github.luben.zstd.BuildConfig;
import cv.InterfaceC3467g;
import cv.InterfaceC3485y;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p369pu.InterfaceC10125n;
import p634zt.C13947o;
import p638kotlin.collections.IndexedValue;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: ev.l */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u00004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u008a\u0001\u0010\r\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00032\u0016\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u00010\u00030\u000624\u0010\f\u001a0\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bH\u0081@¢\u0006\u0004\b\r\u0010\u000e*\u001c\b\u0002\u0010\u0010\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f2\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f¨\u0006\u0011"}, m29992d2 = {"R", "T", "Ldv/i;", BuildConfig.FLAVOR, "Ldv/h;", "flows", "Lkotlin/Function0;", "arrayFactory", "Lkotlin/Function3;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "transform", "a", "(Ldv/i;[Ldv/h;Lkotlin/jvm/functions/Function0;Lpu/n;Leu/b;)Ljava/lang/Object;", "Lkotlin/collections/IndexedValue;", "Update", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4699l {

    /* JADX INFO: renamed from: ev.l$a */
    @p638kotlin.Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", m26366f = "Combine.kt", m26367l = {51, 73, 76}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ Function0<T[]> f18935A;

        /* JADX INFO: renamed from: B */
        public final /* synthetic */ InterfaceC10125n<InterfaceC3922i<? super R>, T[], InterfaceC4681b<? super p638kotlin.Unit>, Object> f18936B;

        /* JADX INFO: renamed from: C */
        public final /* synthetic */ InterfaceC3922i<R> f18937C;

        /* JADX INFO: renamed from: t */
        public Object f18938t;

        /* JADX INFO: renamed from: u */
        public Object f18939u;

        /* JADX INFO: renamed from: v */
        public int f18940v;

        /* JADX INFO: renamed from: w */
        public int f18941w;

        /* JADX INFO: renamed from: x */
        public int f18942x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f18943y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ InterfaceC3920h<T>[] f18944z;

        /* JADX INFO: renamed from: ev.l$a$a, reason: collision with other inner class name */
        @p638kotlin.Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", m26366f = "Combine.kt", m26367l = {28}, m26368m = "invokeSuspend")
        public static final class C14075a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f18945t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ InterfaceC3920h<T>[] f18946u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ int f18947v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ AtomicInteger f18948w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ InterfaceC3467g<IndexedValue<Object>> f18949x;

            /* JADX INFO: renamed from: ev.l$a$a$a, reason: collision with other inner class name */
            @p638kotlin.Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
            public static final class C14076a<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC3467g<IndexedValue<Object>> f18950a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f18951b;

                /* JADX INFO: renamed from: ev.l$a$a$a$a, reason: collision with other inner class name */
                @p638kotlin.Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
                @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", m26366f = "Combine.kt", m26367l = {29, BacktraceMetrics.defaultTimeIntervalInMin}, m26368m = "emit")
                public static final class C14077a extends AbstractC6007d {

                    /* JADX INFO: renamed from: t */
                    public /* synthetic */ Object f18952t;

                    /* JADX INFO: renamed from: u */
                    public final /* synthetic */ C14076a<T> f18953u;

                    /* JADX INFO: renamed from: v */
                    public int f18954v;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C14077a(C14076a<? super T> c14076a, InterfaceC4681b<? super C14077a> interfaceC4681b) {
                        super(interfaceC4681b);
                        this.f18953u = c14076a;
                    }

                    @Override // gu.AbstractC6004a
                    public final Object invokeSuspend(Object obj) {
                        this.f18952t = obj;
                        this.f18954v |= Integer.MIN_VALUE;
                        return this.f18953u.emit(null, this);
                    }
                }

                public C14076a(InterfaceC3467g<IndexedValue<Object>> interfaceC3467g, int i10) {
                    this.f18950a = interfaceC3467g;
                    this.f18951b = i10;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
                
                    if (p019av.C1011m3.m5834a(r0) == r1) goto L21;
                 */
                @Override // p087dv.InterfaceC3922i
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(T t8, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
                    C14077a c14077a;
                    if (interfaceC4681b instanceof C14077a) {
                        c14077a = (C14077a) interfaceC4681b;
                        int i10 = c14077a.f18954v;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c14077a.f18954v = i10 - Integer.MIN_VALUE;
                        } else {
                            c14077a = new C14077a(this, interfaceC4681b);
                        }
                    } else {
                        c14077a = new C14077a(this, interfaceC4681b);
                    }
                    Object obj = c14077a.f18952t;
                    Object objM24843e = C5447c.m24843e();
                    int i11 = c14077a.f18954v;
                    if (i11 != 0) {
                        if (i11 == 1) {
                            C13947o.m52701b(obj);
                        } else {
                            if (i11 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C13947o.m52701b(obj);
                        }
                        return p638kotlin.Unit.f28062a;
                    }
                    C13947o.m52701b(obj);
                    InterfaceC3467g<IndexedValue<Object>> interfaceC3467g = this.f18950a;
                    IndexedValue<Object> indexedValue = new IndexedValue<>(this.f18951b, t8);
                    c14077a.f18954v = 1;
                    if (interfaceC3467g.mo18425m(indexedValue, c14077a) != objM24843e) {
                    }
                    return objM24843e;
                    c14077a.f18954v = 2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C14075a(InterfaceC3920h<? extends T>[] interfaceC3920hArr, int i10, AtomicInteger atomicInteger, InterfaceC3467g<IndexedValue<Object>> interfaceC3467g, InterfaceC4681b<? super C14075a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f18946u = interfaceC3920hArr;
                this.f18947v = i10;
                this.f18948w = atomicInteger;
                this.f18949x = interfaceC3467g;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<p638kotlin.Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new C14075a(this.f18946u, this.f18947v, this.f18948w, this.f18949x, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
                return ((C14075a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(p638kotlin.Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f18945t;
                try {
                    if (i10 == 0) {
                        C13947o.m52701b(obj);
                        InterfaceC3920h[] interfaceC3920hArr = this.f18946u;
                        int i11 = this.f18947v;
                        InterfaceC3920h interfaceC3920h = interfaceC3920hArr[i11];
                        C14076a c14076a = new C14076a(this.f18949x, i11);
                        this.f18945t = 1;
                        if (interfaceC3920h.collect(c14076a, this) == objM24843e) {
                            return objM24843e;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                    }
                    if (this.f18948w.decrementAndGet() == 0) {
                        InterfaceC3485y.a.m18545a(this.f18949x, null, 1, null);
                    }
                    return p638kotlin.Unit.f28062a;
                } catch (Throwable th2) {
                    if (this.f18948w.decrementAndGet() == 0) {
                        InterfaceC3485y.a.m18545a(this.f18949x, null, 1, null);
                    }
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3920h<? extends T>[] interfaceC3920hArr, Function0<T[]> function0, InterfaceC10125n<? super InterfaceC3922i<? super R>, ? super T[], ? super InterfaceC4681b<? super p638kotlin.Unit>, ? extends Object> interfaceC10125n, InterfaceC3922i<? super R> interfaceC3922i, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18944z = interfaceC3920hArr;
            this.f18935A = function0;
            this.f18936B = interfaceC10125n;
            this.f18937C = interfaceC3922i;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<p638kotlin.Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f18944z, this.f18935A, this.f18936B, this.f18937C, interfaceC4681b);
            aVar.f18943y = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(p638kotlin.Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:33:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:35:0x00e6 A[EDGE_INSN: B:35:0x00e6->B:44:0x0129 BREAK  A[LOOP:0: B:28:0x00c1->B:47:?]] */
        /* JADX WARN: Code duplicated, block: B:36:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:38:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:41:0x0109  */
        /* JADX WARN: Code duplicated, block: B:46:0x00e6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:47:? A[LOOP:0: B:28:0x00c1->B:47:?, LOOP_END, SYNTHETIC] */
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
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0106 -> B:44:0x0129). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0126 -> B:44:0x0129). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:41:0x0109
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 304
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C4699l.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final <R, T> Object m22275a(@NotNull InterfaceC3922i<? super R> interfaceC3922i, @NotNull InterfaceC3920h<? extends T>[] interfaceC3920hArr, @NotNull Function0<T[]> function0, @NotNull InterfaceC10125n<? super InterfaceC3922i<? super R>, ? super T[], ? super InterfaceC4681b<? super p638kotlin.Unit>, ? extends Object> interfaceC10125n, @NotNull InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        Object objM22276a = C4702o.m22276a(new a(interfaceC3920hArr, function0, interfaceC10125n, interfaceC3922i, null), interfaceC4681b);
        return objM22276a == C5447c.m24843e() ? objM22276a : p638kotlin.Unit.f28062a;
    }
}
