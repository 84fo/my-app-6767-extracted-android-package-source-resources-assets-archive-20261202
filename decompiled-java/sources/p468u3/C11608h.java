package p468u3;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u0003*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, m29992d2 = {"Lu3/h;", "T", BuildConfig.FLAVOR, "a", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11608h<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u3.h$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\f\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005¢\u0006\u0004\b\f\u0010\rJ8\u0010\u000f\u001a\u00020\u000b\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lu3/h$a;", BuildConfig.FLAVOR, "<init>", "()V", "T", BuildConfig.FLAVOR, "Lu3/g;", "migrations", "Lkotlin/Function2;", "Lu3/s;", "Leu/b;", BuildConfig.FLAVOR, "b", "(Ljava/util/List;)Lkotlin/jvm/functions/Function2;", "api", "c", "(Ljava/util/List;Lu3/s;Leu/b;)Ljava/lang/Object;", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: u3.h$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "Lu3/s;", "api", BuildConfig.FLAVOR, "<anonymous>", "(Lu3/s;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", m26366f = "DataMigrationInitializer.kt", m26367l = {33}, m26368m = "invokeSuspend")
        public static final class C14227a extends AbstractC6016m implements Function2<InterfaceC11623s<T>, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f42444t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f42445u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ List<InterfaceC11606g<T>> f42446v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C14227a(List<? extends InterfaceC11606g<T>> list, InterfaceC4681b<? super C14227a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f42446v = list;
            }

            @Override // gu.AbstractC6004a
            @NotNull
            public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
                C14227a c14227a = new C14227a(this.f42446v, interfaceC4681b);
                c14227a.f42445u = obj;
                return c14227a;
            }

            @Override // gu.AbstractC6004a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f42444t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC11623s interfaceC11623s = (InterfaceC11623s) this.f42445u;
                    Companion companion = C11608h.INSTANCE;
                    List<InterfaceC11606g<T>> list = this.f42446v;
                    this.f42444t = 1;
                    if (companion.m45040c(list, interfaceC11623s, this) == objM24843e) {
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

            @Override // p638kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC11623s<T> interfaceC11623s, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((C14227a) create(interfaceC11623s, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: u3.h$a$b */
        @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "androidx.datastore.core.DataMigrationInitializer$Companion", m26366f = "DataMigrationInitializer.kt", m26367l = {42, 57}, m26368m = "runMigrations")
        public static final class b<T> extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public Object f42447t;

            /* JADX INFO: renamed from: u */
            public Object f42448u;

            /* JADX INFO: renamed from: v */
            public /* synthetic */ Object f42449v;

            /* JADX INFO: renamed from: x */
            public int f42451x;

            public b(InterfaceC4681b<? super b> interfaceC4681b) {
                super(interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f42449v = obj;
                this.f42451x |= Integer.MIN_VALUE;
                return Companion.this.m45040c(null, null, this);
            }
        }

        /* JADX INFO: renamed from: u3.h$a$c */
        @Metadata(m29991d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\u008a@"}, m29992d2 = {"<anonymous>", "T", "startingData"}, m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", m26366f = "DataMigrationInitializer.kt", m26367l = {44, 46}, m26368m = "invokeSuspend")
        public static final class c extends AbstractC6016m implements Function2<T, InterfaceC4681b<? super T>, Object> {

            /* JADX INFO: renamed from: t */
            public Object f42452t;

            /* JADX INFO: renamed from: u */
            public Object f42453u;

            /* JADX INFO: renamed from: v */
            public Object f42454v;

            /* JADX INFO: renamed from: w */
            public int f42455w;

            /* JADX INFO: renamed from: x */
            public /* synthetic */ Object f42456x;

            /* JADX INFO: renamed from: y */
            public final /* synthetic */ List<InterfaceC11606g<T>> f42457y;

            /* JADX INFO: renamed from: z */
            public final /* synthetic */ List<Function1<InterfaceC4681b<? super Unit>, Object>> f42458z;

            /* JADX INFO: renamed from: u3.h$a$c$a, reason: collision with other inner class name */
            @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0002H\u008a@"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "T"}, m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", m26366f = "DataMigrationInitializer.kt", m26367l = {45}, m26368m = "invokeSuspend")
            public static final class C14228a extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f42459t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ InterfaceC11606g<T> f42460u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C14228a(InterfaceC11606g<T> interfaceC11606g, InterfaceC4681b<? super C14228a> interfaceC4681b) {
                    super(1, interfaceC4681b);
                    this.f42460u = interfaceC11606g;
                }

                @Override // gu.AbstractC6004a
                @NotNull
                public final InterfaceC4681b<Unit> create(@NotNull InterfaceC4681b<?> interfaceC4681b) {
                    return new C14228a(this.f42460u, interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM24843e = C5447c.m24843e();
                    int i10 = this.f42459t;
                    if (i10 == 0) {
                        C13947o.m52701b(obj);
                        InterfaceC11606g<T> interfaceC11606g = this.f42460u;
                        this.f42459t = 1;
                        if (interfaceC11606g.mo45034b(this) == objM24843e) {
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

                @Override // p638kotlin.jvm.functions.Function1
                @Nullable
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(@Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((C14228a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(List<? extends InterfaceC11606g<T>> list, List<Function1<InterfaceC4681b<? super Unit>, Object>> list2, InterfaceC4681b<? super c> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f42457y = list;
                this.f42458z = list2;
            }

            @Override // gu.AbstractC6004a
            @NotNull
            public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
                c cVar = new c(this.f42457y, this.f42458z, interfaceC4681b);
                cVar.f42456x = obj;
                return cVar;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x004c  */
            /* JADX WARN: Code duplicated, block: B:16:0x0063  */
            /* JADX WARN: Code duplicated, block: B:19:0x0070  */
            /* JADX WARN: Code duplicated, block: B:22:0x008a  */
            /* JADX WARN: Code duplicated, block: B:23:0x008c  */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // gu.AbstractC6004a
            @org.jetbrains.annotations.Nullable
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = p140fu.C5447c.m24843e()
                    int r1 = r9.f42455w
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L37
                    if (r1 == r3) goto L22
                    if (r1 != r2) goto L1a
                    java.lang.Object r1 = r9.f42452t
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r4 = r9.f42456x
                    java.util.List r4 = (java.util.List) r4
                    p634zt.C13947o.m52701b(r10)
                    goto L46
                L1a:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r0)
                    throw r10
                L22:
                    java.lang.Object r1 = r9.f42454v
                    java.lang.Object r4 = r9.f42453u
                    u3.g r4 = (p468u3.InterfaceC11606g) r4
                    java.lang.Object r5 = r9.f42452t
                    java.util.Iterator r5 = (java.util.Iterator) r5
                    java.lang.Object r6 = r9.f42456x
                    java.util.List r6 = (java.util.List) r6
                    p634zt.C13947o.m52701b(r10)
                    r8 = r6
                    r6 = r4
                    r4 = r8
                    goto L68
                L37:
                    p634zt.C13947o.m52701b(r10)
                    java.lang.Object r10 = r9.f42456x
                    java.util.List<u3.g<T>> r1 = r9.f42457y
                    java.lang.Iterable r1 = (java.lang.Iterable) r1
                    java.util.List<kotlin.jvm.functions.Function1<eu.b<? super kotlin.Unit>, java.lang.Object>> r4 = r9.f42458z
                    java.util.Iterator r1 = r1.iterator()
                L46:
                    boolean r5 = r1.hasNext()
                    if (r5 == 0) goto L8e
                    java.lang.Object r5 = r1.next()
                    u3.g r5 = (p468u3.InterfaceC11606g) r5
                    r9.f42456x = r4
                    r9.f42452t = r1
                    r9.f42453u = r5
                    r9.f42454v = r10
                    r9.f42455w = r3
                    java.lang.Object r6 = r5.mo45033a(r10, r9)
                    if (r6 != r0) goto L63
                    goto L89
                L63:
                    r8 = r1
                    r1 = r10
                    r10 = r6
                    r6 = r5
                    r5 = r8
                L68:
                    java.lang.Boolean r10 = (java.lang.Boolean) r10
                    boolean r10 = r10.booleanValue()
                    if (r10 == 0) goto L8c
                    u3.h$a$c$a r10 = new u3.h$a$c$a
                    r7 = 0
                    r10.<init>(r6, r7)
                    r4.add(r10)
                    r9.f42456x = r4
                    r9.f42452t = r5
                    r9.f42453u = r7
                    r9.f42454v = r7
                    r9.f42455w = r2
                    java.lang.Object r10 = r6.mo45035c(r1, r9)
                    if (r10 != r0) goto L8a
                L89:
                    return r0
                L8a:
                    r1 = r5
                    goto L46
                L8c:
                    r10 = r1
                    goto L8a
                L8e:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: p468u3.C11608h.Companion.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // p638kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t8, @Nullable InterfaceC4681b<? super T> interfaceC4681b) {
                return ((c) create(t8, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final <T> Function2<InterfaceC11623s<T>, InterfaceC4681b<? super Unit>, Object> m45039b(@NotNull List<? extends InterfaceC11606g<T>> migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            return new C14227a(migrations, null);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0071  */
        /* JADX WARN: Code duplicated, block: B:37:0x009a  */
        /* JADX WARN: Code duplicated, block: B:39:0x009d  */
        /* JADX WARN: Code duplicated, block: B:43:0x0083 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x006b->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r9v3, types: [T, java.lang.Throwable] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0088 -> B:25:0x006b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008b -> B:25:0x006b). Please report as a decompilation issue!!! */
        /* JADX INFO: renamed from: c */
        public final <T> Object m45040c(List<? extends InterfaceC11606g<T>> list, InterfaceC11623s<T> interfaceC11623s, InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
            b bVar;
            List list2;
            C7250c0 c7250c0;
            Iterator<T> it;
            Throwable th2;
            Function1 function1;
            if (interfaceC4681b instanceof b) {
                bVar = (b) interfaceC4681b;
                int i10 = bVar.f42451x;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f42451x = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(interfaceC4681b);
                }
            } else {
                bVar = new b(interfaceC4681b);
            }
            Object obj = bVar.f42449v;
            Object objM24843e = C5447c.m24843e();
            int i11 = bVar.f42451x;
            if (i11 == 0) {
                C13947o.m52701b(obj);
                ArrayList arrayList = new ArrayList();
                Function2<? super T, ? super InterfaceC4681b<? super T>, ? extends Object> cVar = new c(list, arrayList, null);
                bVar.f42447t = arrayList;
                bVar.f42451x = 1;
                if (interfaceC11623s.mo45080a(cVar, bVar) != objM24843e) {
                    list2 = arrayList;
                }
                return objM24843e;
            }
            if (i11 == 1) {
                list2 = (List) bVar.f42447t;
                C13947o.m52701b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) bVar.f42448u;
                c7250c0 = (C7250c0) bVar.f42447t;
                try {
                    C13947o.m52701b(obj);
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
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                    boolean r0 = r9 instanceof p468u3.C11608h.Companion.b
                    if (r0 == 0) goto L13
                    r0 = r9
                    u3.h$a$b r0 = (p468u3.C11608h.Companion.b) r0
                    int r1 = r0.f42451x
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f42451x = r1
                    goto L18
                L13:
                    u3.h$a$b r0 = new u3.h$a$b
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.f42449v
                    java.lang.Object r1 = p140fu.C5447c.m24843e()
                    int r2 = r0.f42451x
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L46
                    if (r2 == r4) goto L3e
                    if (r2 != r3) goto L36
                    java.lang.Object r7 = r0.f42448u
                    java.util.Iterator r7 = (java.util.Iterator) r7
                    java.lang.Object r8 = r0.f42447t
                    kotlin.jvm.internal.c0 r8 = (p638kotlin.jvm.internal.C7250c0) r8
                    p634zt.C13947o.m52701b(r9)     // Catch: java.lang.Throwable -> L34
                    goto L6b
                L34:
                    r9 = move-exception
                    goto L84
                L36:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L3e:
                    java.lang.Object r7 = r0.f42447t
                    java.util.List r7 = (java.util.List) r7
                    p634zt.C13947o.m52701b(r9)
                    goto L60
                L46:
                    p634zt.C13947o.m52701b(r9)
                    java.util.ArrayList r9 = new java.util.ArrayList
                    r9.<init>()
                    u3.h$a$c r2 = new u3.h$a$c
                    r5 = 0
                    r2.<init>(r7, r9, r5)
                    r0.f42447t = r9
                    r0.f42451x = r4
                    java.lang.Object r7 = r8.mo45080a(r2, r0)
                    if (r7 != r1) goto L5f
                    goto L83
                L5f:
                    r7 = r9
                L60:
                    kotlin.jvm.internal.c0 r8 = new kotlin.jvm.internal.c0
                    r8.<init>()
                    java.lang.Iterable r7 = (java.lang.Iterable) r7
                    java.util.Iterator r7 = r7.iterator()
                L6b:
                    boolean r9 = r7.hasNext()
                    if (r9 == 0) goto L94
                    java.lang.Object r9 = r7.next()
                    kotlin.jvm.functions.Function1 r9 = (p638kotlin.jvm.functions.Function1) r9
                    r0.f42447t = r8     // Catch: java.lang.Throwable -> L34
                    r0.f42448u = r7     // Catch: java.lang.Throwable -> L34
                    r0.f42451x = r3     // Catch: java.lang.Throwable -> L34
                    java.lang.Object r9 = r9.invoke(r0)     // Catch: java.lang.Throwable -> L34
                    if (r9 != r1) goto L6b
                L83:
                    return r1
                L84:
                    T r2 = r8.f28156a
                    if (r2 != 0) goto L8b
                    r8.f28156a = r9
                    goto L6b
                L8b:
                    p638kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                    java.lang.Throwable r2 = (java.lang.Throwable) r2
                    p634zt.C13927a.m52660a(r2, r9)
                    goto L6b
                L94:
                    T r7 = r8.f28156a
                    java.lang.Throwable r7 = (java.lang.Throwable) r7
                    if (r7 != 0) goto L9d
                    kotlin.Unit r7 = p638kotlin.Unit.f28062a
                    return r7
                L9d:
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: p468u3.C11608h.Companion.m45040c(java.util.List, u3.s, eu.b):java.lang.Object");
            }

            public Companion() {
            }
        }
    }
