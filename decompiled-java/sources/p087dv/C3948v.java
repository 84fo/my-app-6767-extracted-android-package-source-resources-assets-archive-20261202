package p087dv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC0965d2;
import p140fu.C5447c;
import p369pu.InterfaceC10125n;
import p369pu.InterfaceC10126o;
import p634zt.C13927a;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.C7266l;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dv.v */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aS\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012.\u0010\b\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002¢\u0006\u0004\b\t\u0010\n\u001aY\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000124\u0010\u000e\u001a0\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0004\b\u000f\u0010\u0010\u001a0\u0010\u0012\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0080@¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0016\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u0019\u001a\u00020\r*\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"T", "Ldv/h;", "Lkotlin/Function3;", "Ldv/i;", BuildConfig.FLAVOR, "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "action", "a", "(Ldv/h;Lpu/n;)Ldv/h;", "Lkotlin/Function4;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "predicate", "e", "(Ldv/h;Lpu/o;)Ldv/h;", "collector", "b", "(Ldv/h;Ldv/i;Leu/b;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "c", "(Ljava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)Z", "other", "d", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Z", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3948v {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.v$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"dv/v$a", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a<T> implements InterfaceC3920h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f16661a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC10125n f16662b;

        /* JADX INFO: renamed from: dv.v$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", m26366f = "Errors.kt", m26367l = {109, 110}, m26368m = "collect")
        public static final class C14051a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public /* synthetic */ Object f16663t;

            /* JADX INFO: renamed from: u */
            public int f16664u;

            /* JADX INFO: renamed from: w */
            public Object f16666w;

            /* JADX INFO: renamed from: x */
            public Object f16667x;

            public C14051a(InterfaceC4681b interfaceC4681b) {
                super(interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16663t = obj;
                this.f16664u |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        public a(InterfaceC3920h interfaceC3920h, InterfaceC10125n interfaceC10125n) {
            this.f16661a = interfaceC3920h;
            this.f16662b = interfaceC10125n;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r6 == r1) goto L24;
         */
        @Override // p087dv.InterfaceC3920h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            C14051a c14051a;
            a<T> aVar;
            if (interfaceC4681b instanceof C14051a) {
                c14051a = (C14051a) interfaceC4681b;
                int i10 = c14051a.f16664u;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c14051a.f16664u = i10 - Integer.MIN_VALUE;
                } else {
                    c14051a = new C14051a(interfaceC4681b);
                }
            } else {
                c14051a = new C14051a(interfaceC4681b);
            }
            Object objM20006g = c14051a.f16663t;
            Object objM24843e = C5447c.m24843e();
            int i11 = c14051a.f16664u;
            if (i11 != 0) {
                if (i11 == 1) {
                    interfaceC3922i = (InterfaceC3922i) c14051a.f16667x;
                    aVar = (a) c14051a.f16666w;
                    C13947o.m52701b(objM20006g);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(objM20006g);
                }
                return Unit.f28062a;
            }
            C13947o.m52701b(objM20006g);
            InterfaceC3920h interfaceC3920h = this.f16661a;
            c14051a.f16666w = this;
            c14051a.f16667x = interfaceC3922i;
            c14051a.f16664u = 1;
            objM20006g = C3924j.m20006g(interfaceC3920h, interfaceC3922i, c14051a);
            if (objM20006g != objM24843e) {
                aVar = this;
            }
            return objM24843e;
            Throwable th2 = (Throwable) objM20006g;
            if (th2 != null) {
                InterfaceC10125n interfaceC10125n = aVar.f16662b;
                c14051a.f16666w = null;
                c14051a.f16667x = null;
                c14051a.f16664u = 2;
                C7266l.m30386c(6);
                Object objInvoke = interfaceC10125n.invoke(interfaceC3922i, th2, c14051a);
                C7266l.m30386c(7);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: dv.v$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", m26366f = "Errors.kt", m26367l = {152}, m26368m = "catchImpl")
    public static final class b<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f16668t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f16669u;

        /* JADX INFO: renamed from: v */
        public int f16670v;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16669u = obj;
            this.f16670v |= Integer.MIN_VALUE;
            return C3924j.m20006g(null, null, this);
        }
    }

    /* JADX INFO: renamed from: dv.v$c */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class c<T> implements InterfaceC3922i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3922i<T> f16671a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7250c0<Throwable> f16672b;

        /* JADX INFO: renamed from: dv.v$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", m26366f = "Errors.kt", m26367l = {154}, m26368m = "emit")
        public static final class a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public Object f16673t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f16674u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ c<T> f16675v;

            /* JADX INFO: renamed from: w */
            public int f16676w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(c<? super T> cVar, InterfaceC4681b<? super a> interfaceC4681b) {
                super(interfaceC4681b);
                this.f16675v = cVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16674u = obj;
                this.f16676w |= Integer.MIN_VALUE;
                return this.f16675v.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC3922i<? super T> interfaceC3922i, C7250c0<Throwable> c7250c0) {
            this.f16671a = interfaceC3922i;
            this.f16672b = c7250c0;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p087dv.InterfaceC3922i
        public final Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
            a aVar;
            c<T> cVar;
            if (interfaceC4681b instanceof a) {
                aVar = (a) interfaceC4681b;
                int i10 = aVar.f16676w;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16676w = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, interfaceC4681b);
                }
            } else {
                aVar = new a(this, interfaceC4681b);
            }
            Object obj = aVar.f16674u;
            Object objM24843e = C5447c.m24843e();
            int i11 = aVar.f16676w;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar = (c) aVar.f16673t;
                try {
                    C13947o.m52701b(obj);
                    return Unit.f28062a;
                } catch (Throwable 
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                    	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    */
                /*
                    this = this;
                    boolean r0 = r6 instanceof p087dv.C3948v.c.a
                    if (r0 == 0) goto L13
                    r0 = r6
                    dv.v$c$a r0 = (p087dv.C3948v.c.a) r0
                    int r1 = r0.f16676w
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f16676w = r1
                    goto L18
                L13:
                    dv.v$c$a r0 = new dv.v$c$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f16674u
                    java.lang.Object r1 = p140fu.C5447c.m24843e()
                    int r2 = r0.f16676w
                    r3 = 1
                    if (r2 == 0) goto L37
                    if (r2 != r3) goto L2f
                    java.lang.Object r5 = r0.f16673t
                    dv.v$c r5 = (p087dv.C3948v.c) r5
                    p634zt.C13947o.m52701b(r6)     // Catch: java.lang.Throwable -> L2d
                    goto L47
                L2d:
                    r6 = move-exception
                    goto L4c
                L2f:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L37:
                    p634zt.C13947o.m52701b(r6)
                    dv.i<T> r6 = r4.f16671a     // Catch: java.lang.Throwable -> L4a
                    r0.f16673t = r4     // Catch: java.lang.Throwable -> L4a
                    r0.f16676w = r3     // Catch: java.lang.Throwable -> L4a
                    java.lang.Object r5 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L4a
                    if (r5 != r1) goto L47
                    return r1
                L47:
                    kotlin.Unit r5 = p638kotlin.Unit.f28062a
                    return r5
                L4a:
                    r6 = move-exception
                    r5 = r4
                L4c:
                    kotlin.jvm.internal.c0<java.lang.Throwable> r5 = r5.f16672b
                    r5.f28156a = r6
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: p087dv.C3948v.c.emit(java.lang.Object, eu.b):java.lang.Object");
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: dv.v$d */
        @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"dv/v$d", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class d<T> implements InterfaceC3920h<T> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3920h f16677a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC10126o f16678b;

            /* JADX INFO: renamed from: dv.v$d$a */
            @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1", m26366f = "Errors.kt", m26367l = {113, 115}, m26368m = "collect")
            public static final class a extends AbstractC6007d {

                /* JADX INFO: renamed from: A */
                public int f16679A;

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f16680t;

                /* JADX INFO: renamed from: u */
                public int f16681u;

                /* JADX INFO: renamed from: w */
                public Object f16683w;

                /* JADX INFO: renamed from: x */
                public Object f16684x;

                /* JADX INFO: renamed from: y */
                public Object f16685y;

                /* JADX INFO: renamed from: z */
                public long f16686z;

                public a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f16680t = obj;
                    this.f16681u |= Integer.MIN_VALUE;
                    return d.this.collect(null, this);
                }
            }

            public d(InterfaceC3920h interfaceC3920h, InterfaceC10126o interfaceC10126o) {
                this.f16677a = interfaceC3920h;
                this.f16678b = interfaceC10126o;
            }

            /* JADX WARN: Code duplicated, block: B:20:0x006f  */
            /* JADX WARN: Code duplicated, block: B:23:0x0078  */
            /* JADX WARN: Code duplicated, block: B:26:0x0097  */
            /* JADX WARN: Code duplicated, block: B:30:0x00a6 A[PHI: r2 r5 r7 r12
              0x00a6: PHI (r2v5 dv.i<? super T>) = (r2v1 dv.i<? super T>), (r2v6 dv.i<? super T>) binds: [B:22:0x0076, B:29:0x00a2] A[DONT_GENERATE, DONT_INLINE]
              0x00a6: PHI (r5v3 long) = (r5v1 long), (r5v5 long) binds: [B:22:0x0076, B:29:0x00a2] A[DONT_GENERATE, DONT_INLINE]
              0x00a6: PHI (r7v4 dv.v$d<T>) = (r7v0 dv.v$d<T>), (r7v5 dv.v$d<T>) binds: [B:22:0x0076, B:29:0x00a2] A[DONT_GENERATE, DONT_INLINE]
              0x00a6: PHI (r12v7 int) = (r12v1 int), (r12v12 int) binds: [B:22:0x0076, B:29:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
            /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0076 -> B:30:0x00a6). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0097 -> B:27:0x009a). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // p087dv.InterfaceC3920h
            public java.lang.Object collect(p087dv.InterfaceC3922i<? super T> r12, eu.InterfaceC4681b<? super p638kotlin.Unit> r13) {
                /*
                    r11 = this;
                    boolean r0 = r13 instanceof p087dv.C3948v.d.a
                    if (r0 == 0) goto L13
                    r0 = r13
                    dv.v$d$a r0 = (p087dv.C3948v.d.a) r0
                    int r1 = r0.f16681u
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f16681u = r1
                    goto L18
                L13:
                    dv.v$d$a r0 = new dv.v$d$a
                    r0.<init>(r13)
                L18:
                    java.lang.Object r13 = r0.f16680t
                    java.lang.Object r1 = p140fu.C5447c.m24843e()
                    int r2 = r0.f16681u
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L52
                    if (r2 == r4) goto L42
                    if (r2 != r3) goto L3a
                    long r5 = r0.f16686z
                    java.lang.Object r12 = r0.f16685y
                    java.lang.Throwable r12 = (java.lang.Throwable) r12
                    java.lang.Object r2 = r0.f16684x
                    dv.i r2 = (p087dv.InterfaceC3922i) r2
                    java.lang.Object r7 = r0.f16683w
                    dv.v$d r7 = (p087dv.C3948v.d) r7
                    p634zt.C13947o.m52701b(r13)
                    goto L9a
                L3a:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r13)
                    throw r12
                L42:
                    int r12 = r0.f16679A
                    long r5 = r0.f16686z
                    java.lang.Object r2 = r0.f16684x
                    dv.i r2 = (p087dv.InterfaceC3922i) r2
                    java.lang.Object r7 = r0.f16683w
                    dv.v$d r7 = (p087dv.C3948v.d) r7
                    p634zt.C13947o.m52701b(r13)
                    goto L74
                L52:
                    p634zt.C13947o.m52701b(r13)
                    r5 = 0
                    r13 = r11
                L58:
                    dv.h r2 = r13.f16677a
                    r0.f16683w = r13
                    r0.f16684x = r12
                    r7 = 0
                    r0.f16685y = r7
                    r0.f16686z = r5
                    r7 = 0
                    r0.f16679A = r7
                    r0.f16681u = r4
                    java.lang.Object r2 = p087dv.C3924j.m20006g(r2, r12, r0)
                    if (r2 != r1) goto L6f
                    goto L96
                L6f:
                    r10 = r2
                    r2 = r12
                    r12 = r7
                    r7 = r13
                    r13 = r10
                L74:
                    java.lang.Throwable r13 = (java.lang.Throwable) r13
                    if (r13 == 0) goto La6
                    pu.o r12 = r7.f16678b
                    java.lang.Long r8 = gu.C6005b.m26364d(r5)
                    r0.f16683w = r7
                    r0.f16684x = r2
                    r0.f16685y = r13
                    r0.f16686z = r5
                    r0.f16681u = r3
                    r9 = 6
                    p638kotlin.jvm.internal.C7266l.m30386c(r9)
                    java.lang.Object r12 = r12.mo16603e(r2, r13, r8, r0)
                    r8 = 7
                    p638kotlin.jvm.internal.C7266l.m30386c(r8)
                    if (r12 != r1) goto L97
                L96:
                    return r1
                L97:
                    r10 = r13
                    r13 = r12
                    r12 = r10
                L9a:
                    java.lang.Boolean r13 = (java.lang.Boolean) r13
                    boolean r13 = r13.booleanValue()
                    if (r13 == 0) goto La8
                    r12 = 1
                    long r5 = r5 + r12
                    r12 = r4
                La6:
                    r13 = r7
                    goto La9
                La8:
                    throw r12
                La9:
                    if (r12 != 0) goto Lae
                    kotlin.Unit r12 = p638kotlin.Unit.f28062a
                    return r12
                Lae:
                    r12 = r2
                    goto L58
                */
                throw new UnsupportedOperationException("Method not decompiled: p087dv.C3948v.d.collect(dv.i, eu.b):java.lang.Object");
            }
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static final <T> InterfaceC3920h<T> m20097a(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC10125n<? super InterfaceC3922i<? super T>, ? super Throwable, ? super InterfaceC4681b<? super Unit>, ? extends Object> interfaceC10125n) {
            return new a(interfaceC3920h, interfaceC10125n);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        /* JADX INFO: renamed from: b */
        public static final <T> Object m20098b(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC4681b<? super Throwable> interfaceC4681b) throws Throwable {
            b bVar;
            C7250c0 c7250c0;
            if (interfaceC4681b instanceof b) {
                bVar = (b) interfaceC4681b;
                int i10 = bVar.f16670v;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f16670v = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(interfaceC4681b);
                }
            } else {
                bVar = new b(interfaceC4681b);
            }
            Object obj = bVar.f16669u;
            Object objM24843e = C5447c.m24843e();
            int i11 = bVar.f16670v;
            if (i11 == 0) {
                C13947o.m52701b(obj);
                C7250c0 c7250c1 = new C7250c0();
                try {
                    InterfaceC3922i<? super Object> cVar = new c<>(interfaceC3922i, c7250c1);
                    bVar.f16668t = c7250c1;
                    bVar.f16670v = 1;
                    if (interfaceC3920h.collect(cVar, bVar) == objM24843e) {
                        return objM24843e;
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    c7250c0 = c7250c1;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c7250c0 = (C7250c0) bVar.f16668t;
                try {
                    C13947o.m52701b(obj);
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            Throwable th4 = (Throwable) c7250c0.f28156a;
            if (m20100d(th, th4) || m20099c(th, bVar.getContext())) {
                throw th;
            }
            if (th4 == null) {
                return th;
            }
            if (th instanceof CancellationException) {
                C13927a.m52660a(th4, th);
                throw th4;
            }
            C13927a.m52660a(th, th4);
            throw th;
        }

        /* JADX INFO: renamed from: c */
        public static final boolean m20099c(Throwable th2, CoroutineContext coroutineContext) {
            InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) coroutineContext.get(InterfaceC0965d2.INSTANCE);
            if (interfaceC0965d2 == null || !interfaceC0965d2.isCancelled()) {
                return false;
            }
            return m20100d(th2, interfaceC0965d2.mo5618k());
        }

        /* JADX INFO: renamed from: d */
        public static final boolean m20100d(Throwable th2, Throwable th3) {
            return th3 != null && Intrinsics.m30301c(th3, th2);
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public static final <T> InterfaceC3920h<T> m20101e(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC10126o<? super InterfaceC3922i<? super T>, ? super Throwable, ? super Long, ? super InterfaceC4681b<? super Boolean>, ? extends Object> interfaceC10126o) {
            return new d(interfaceC3920h, interfaceC10126o);
        }
    }
