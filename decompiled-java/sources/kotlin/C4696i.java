package kotlin;

import backtraceio.library.services.BacktraceMetrics;
import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.EnumC1029r0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p369pu.InterfaceC10125n;
import p634zt.C13947o;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ev.i */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003Bc\u0012.\u0010\t\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0018\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0094@¢\u0006\u0004\b\u0018\u0010\u0019R<\u0010\t\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Lev/i;", "T", "R", "Lev/g;", "Lkotlin/Function3;", "Ldv/i;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "transform", "Ldv/h;", "flow", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "capacity", "Lcv/a;", "onBufferOverflow", "<init>", "(Lpu/n;Ldv/h;Lkotlin/coroutines/CoroutineContext;ILcv/a;)V", "Lev/e;", "e", "(Lkotlin/coroutines/CoroutineContext;ILcv/a;)Lev/e;", "collector", "q", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "Lpu/n;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4696i<T, R> extends AbstractC4694g<T, R> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10125n<InterfaceC3922i<? super R>, T, InterfaceC4681b<? super p638kotlin.Unit>, Object> transform;

    /* JADX INFO: renamed from: ev.i$a */
    @p638kotlin.Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", m26366f = "Merge.kt", m26367l = {23}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f18913t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f18914u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C4696i<T, R> f18915v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InterfaceC3922i<R> f18916w;

        /* JADX INFO: renamed from: ev.i$a$a, reason: collision with other inner class name */
        @p638kotlin.Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class C14073a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C7250c0<InterfaceC0965d2> f18917a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC1021p0 f18918b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C4696i<T, R> f18919c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC3922i<R> f18920d;

            /* JADX INFO: renamed from: ev.i$a$a$a, reason: collision with other inner class name */
            @p638kotlin.Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
            @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", m26366f = "Merge.kt", m26367l = {BacktraceMetrics.defaultTimeIntervalInMin}, m26368m = "invokeSuspend")
            public static final class C14074a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f18921t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ C4696i<T, R> f18922u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ InterfaceC3922i<R> f18923v;

                /* JADX INFO: renamed from: w */
                public final /* synthetic */ T f18924w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C14074a(C4696i<T, R> c4696i, InterfaceC3922i<? super R> interfaceC3922i, T t8, InterfaceC4681b<? super C14074a> interfaceC4681b) {
                    super(2, interfaceC4681b);
                    this.f18922u = c4696i;
                    this.f18923v = interfaceC3922i;
                    this.f18924w = t8;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<p638kotlin.Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                    return new C14074a(this.f18922u, this.f18923v, this.f18924w, interfaceC4681b);
                }

                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
                    return ((C14074a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(p638kotlin.Unit.f28062a);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    Object objM24843e = C5447c.m24843e();
                    int i10 = this.f18921t;
                    if (i10 == 0) {
                        C13947o.m52701b(obj);
                        InterfaceC10125n interfaceC10125n = this.f18922u.transform;
                        InterfaceC3922i<R> interfaceC3922i = this.f18923v;
                        T t8 = this.f18924w;
                        this.f18921t = 1;
                        if (interfaceC10125n.invoke(interfaceC3922i, t8, this) == objM24843e) {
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

            /* JADX INFO: renamed from: ev.i$a$a$b */
            @p638kotlin.Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", m26366f = "Merge.kt", m26367l = {26}, m26368m = "emit")
            public static final class b extends AbstractC6007d {

                /* JADX INFO: renamed from: t */
                public Object f18925t;

                /* JADX INFO: renamed from: u */
                public Object f18926u;

                /* JADX INFO: renamed from: v */
                public Object f18927v;

                /* JADX INFO: renamed from: w */
                public /* synthetic */ Object f18928w;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ C14073a<T> f18929x;

                /* JADX INFO: renamed from: y */
                public int f18930y;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(C14073a<? super T> c14073a, InterfaceC4681b<? super b> interfaceC4681b) {
                    super(interfaceC4681b);
                    this.f18929x = c14073a;
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f18928w = obj;
                    this.f18930y |= Integer.MIN_VALUE;
                    return this.f18929x.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C14073a(C7250c0<InterfaceC0965d2> c7250c0, InterfaceC1021p0 interfaceC1021p0, C4696i<T, R> c4696i, InterfaceC3922i<? super R> interfaceC3922i) {
                this.f18917a = c7250c0;
                this.f18918b = interfaceC1021p0;
                this.f18919c = c4696i;
                this.f18920d = interfaceC3922i;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p087dv.InterfaceC3922i
            public final Object emit(T t8, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
                b bVar;
                C14073a<T> c14073a;
                if (interfaceC4681b instanceof b) {
                    bVar = (b) interfaceC4681b;
                    int i10 = bVar.f18930y;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        bVar.f18930y = i10 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, interfaceC4681b);
                    }
                } else {
                    bVar = new b(this, interfaceC4681b);
                }
                Object obj = bVar.f18928w;
                Object objM24843e = C5447c.m24843e();
                int i11 = bVar.f18930y;
                if (i11 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC0965d2 interfaceC0965d2 = this.f18917a.f28156a;
                    if (interfaceC0965d2 != null) {
                        interfaceC0965d2.mo5615c(new C4698k());
                        bVar.f18925t = this;
                        bVar.f18926u = t8;
                        bVar.f18927v = interfaceC0965d2;
                        bVar.f18930y = 1;
                        if (interfaceC0965d2.mo5620z(bVar) == objM24843e) {
                            return objM24843e;
                        }
                    }
                    c14073a = this;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    t8 = (T) bVar.f18926u;
                    c14073a = (C14073a) bVar.f18925t;
                    C13947o.m52701b(obj);
                }
                c14073a.f18917a.f28156a = (T) C0997k.m5804d(c14073a.f18918b, null, EnumC1029r0.UNDISPATCHED, new C14074a(c14073a.f18919c, c14073a.f18920d, t8, null), 1, null);
                return p638kotlin.Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C4696i<T, R> c4696i, InterfaceC3922i<? super R> interfaceC3922i, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18915v = c4696i;
            this.f18916w = interfaceC3922i;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<p638kotlin.Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f18915v, this.f18916w, interfaceC4681b);
            aVar.f18914u = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(p638kotlin.Unit.f28062a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type eu.b to ev.i$a for r7v1 'this'  eu.b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r7.f18913t
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p634zt.C13947o.m52701b(r8)
                goto L37
            Lf:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L17:
                p634zt.C13947o.m52701b(r8)
                java.lang.Object r8 = r7.f18914u
                av.p0 r8 = (p019av.InterfaceC1021p0) r8
                kotlin.jvm.internal.c0 r1 = new kotlin.jvm.internal.c0
                r1.<init>()
                ev.i<T, R> r3 = r7.f18915v
                dv.h<S> r4 = r3.flow
                ev.i$a$a r5 = new ev.i$a$a
                dv.i<R> r6 = r7.f18916w
                r5.<init>(r1, r8, r3, r6)
                r7.f18913t = r2
                java.lang.Object r8 = r4.collect(r5, r7)
                if (r8 != r0) goto L37
                return r0
            L37:
                kotlin.Unit r8 = p638kotlin.Unit.f28062a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C4696i.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ C4696i(InterfaceC10125n interfaceC10125n, InterfaceC3920h interfaceC3920h, CoroutineContext coroutineContext, int i10, EnumC3461a enumC3461a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC10125n, interfaceC3920h, (i11 & 4) != 0 ? C7242e.f28124a : coroutineContext, (i11 & 8) != 0 ? -2 : i10, (i11 & 16) != 0 ? EnumC3461a.SUSPEND : enumC3461a);
    }

    @Override // kotlin.AbstractC4692e
    @NotNull
    /* JADX INFO: renamed from: e */
    public AbstractC4692e<R> mo19921e(@NotNull CoroutineContext context, int capacity, @NotNull EnumC3461a onBufferOverflow) {
        return new C4696i(this.transform, this.flow, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC4694g
    @Nullable
    /* JADX INFO: renamed from: q */
    public Object mo22272q(@NotNull InterfaceC3922i<? super R> interfaceC3922i, @NotNull InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        Object objM5917g = C1025q0.m5917g(new a(this, interfaceC3922i, null), interfaceC4681b);
        return objM5917g == C5447c.m24843e() ? objM5917g : p638kotlin.Unit.f28062a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4696i(@NotNull InterfaceC10125n<? super InterfaceC3922i<? super R>, ? super T, ? super InterfaceC4681b<? super p638kotlin.Unit>, ? extends Object> interfaceC10125n, @NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull CoroutineContext coroutineContext, int i10, @NotNull EnumC3461a enumC3461a) {
        super(interfaceC3920h, coroutineContext, i10, enumC3461a);
        this.transform = interfaceC10125n;
    }
}
