package p067d5;

import androidx.room.C0811c;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p006a5.C0094r;
import p006a5.InterfaceC0093q;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p149g5.InterfaceC5639b;
import p582y4.AbstractC13084u;
import p582y4.C13057c0;
import p582y4.C13085v;
import p582y4.InterfaceC13063f0;
import p582y4.InterfaceC13065g0;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7266l;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d5.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001aB\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0087@¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a<\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0006H\u0087@¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001c\u0010\u0012\u001a\u00020\u0011*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0003H\u0080@¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m29992d2 = {"R", "Ly4/u;", "db", BuildConfig.FLAVOR, "isReadOnly", "inTransaction", "Lkotlin/Function1;", "Lg5/b;", "block", "d", "(Ly4/u;ZZLkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "b", "(Ly4/u;ZZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Leu/b;", BuildConfig.FLAVOR, "c", "(Ly4/u;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "a", "(Ly4/u;ZLeu/b;)Ljava/lang/Object;", "Ljava/io/File;", "databaseFile", BuildConfig.FLAVOR, "e", "(Ljava/io/File;)I", "room-runtime"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "androidx/room/util/DBUtil")
public final /* synthetic */ class C3559c {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: d5.c$a */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m29992d2 = {"R", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1", m26366f = "DBUtil.android.kt", m26367l = {72}, m26368m = "invokeSuspend")
    public static final class a<R> extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super R>, Object> {

        /* JADX INFO: renamed from: t */
        public int f15438t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ CoroutineContext f15439u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC13084u f15440v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ boolean f15441w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ boolean f15442x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ Function1<InterfaceC5639b, R> f15443y;

        /* JADX INFO: renamed from: d5.c$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m29992d2 = {"R", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1", m26366f = "DBUtil.android.kt", m26367l = {260}, m26368m = "invokeSuspend")
        public static final class C14031a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super R>, Object> {

            /* JADX INFO: renamed from: t */
            public int f15444t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ AbstractC13084u f15445u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ boolean f15446v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ boolean f15447w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ Function1<InterfaceC5639b, R> f15448x;

            /* JADX INFO: renamed from: d5.c$a$a$a, reason: collision with other inner class name */
            @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m29992d2 = {"R", "Ly4/g0;", "transactor", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
            @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1", m26366f = "DBUtil.android.kt", m26367l = {56, 57, 59, 60}, m26368m = "invokeSuspend")
            public static final class C14032a extends AbstractC6016m implements Function2<InterfaceC13065g0, InterfaceC4681b<? super R>, Object> {

                /* JADX INFO: renamed from: t */
                public Object f15449t;

                /* JADX INFO: renamed from: u */
                public int f15450u;

                /* JADX INFO: renamed from: v */
                public /* synthetic */ Object f15451v;

                /* JADX INFO: renamed from: w */
                public final /* synthetic */ boolean f15452w;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ boolean f15453x;

                /* JADX INFO: renamed from: y */
                public final /* synthetic */ AbstractC13084u f15454y;

                /* JADX INFO: renamed from: z */
                public final /* synthetic */ Function1 f15455z;

                /* JADX INFO: renamed from: d5.c$a$a$a$a, reason: collision with other inner class name */
                @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, m29992d2 = {"R", "Ly4/f0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
                @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1$1", m26366f = "DBUtil.android.kt", m26367l = {}, m26368m = "invokeSuspend")
                public static final class C14033a extends AbstractC6016m implements Function2<InterfaceC13063f0<R>, InterfaceC4681b<? super R>, Object> {

                    /* JADX INFO: renamed from: t */
                    public int f15456t;

                    /* JADX INFO: renamed from: u */
                    public /* synthetic */ Object f15457u;

                    /* JADX INFO: renamed from: v */
                    public final /* synthetic */ Function1 f15458v;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C14033a(InterfaceC4681b interfaceC4681b, Function1 function1) {
                        super(2, interfaceC4681b);
                        this.f15458v = function1;
                    }

                    @Override // gu.AbstractC6004a
                    public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                        C14033a c14033a = new C14033a(interfaceC4681b, this.f15458v);
                        c14033a.f15457u = obj;
                        return c14033a;
                    }

                    @Override // gu.AbstractC6004a
                    public final Object invokeSuspend(Object obj) {
                        C5447c.m24843e();
                        if (this.f15456t != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                        InterfaceC13063f0 interfaceC13063f0 = (InterfaceC13063f0) this.f15457u;
                        Intrinsics.m30302d(interfaceC13063f0, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                        return this.f15458v.invoke(((InterfaceC0093q) interfaceC13063f0).getDelegate());
                    }

                    @Override // p638kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(InterfaceC13063f0<R> interfaceC13063f0, InterfaceC4681b<? super R> interfaceC4681b) {
                        return ((C14033a) create(interfaceC13063f0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C14032a(boolean z10, boolean z11, AbstractC13084u abstractC13084u, InterfaceC4681b interfaceC4681b, Function1 function1) {
                    super(2, interfaceC4681b);
                    this.f15452w = z10;
                    this.f15453x = z11;
                    this.f15454y = abstractC13084u;
                    this.f15455z = function1;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                    C14032a c14032a = new C14032a(this.f15452w, this.f15453x, this.f15454y, interfaceC4681b, this.f15455z);
                    c14032a.f15451v = obj;
                    return c14032a;
                }

                /* JADX WARN: Code duplicated, block: B:37:0x00a2 A[PHI: r1 r8
                  0x00a2: PHI (r1v11 y4.g0) = (r1v8 y4.g0), (r1v18 y4.g0) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]
                  0x00a2: PHI (r8v15 java.lang.Object) = (r8v14 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
                /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
                /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
                /* JADX WARN: Code duplicated, block: B:47:0x00c5 A[RETURN] */
                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    InterfaceC13065g0.a aVar;
                    InterfaceC13065g0 interfaceC13065g0;
                    InterfaceC13065g0 interfaceC13065g1;
                    InterfaceC13065g0.a aVar2;
                    InterfaceC13065g0 interfaceC13065g2;
                    Object objMo241b;
                    Object obj2;
                    Object objM24843e = C5447c.m24843e();
                    int i10 = this.f15450u;
                    if (i10 == 0) {
                        C13947o.m52701b(obj);
                        InterfaceC13065g0 interfaceC13065g3 = (InterfaceC13065g0) this.f15451v;
                        if (!this.f15452w) {
                            Intrinsics.m30302d(interfaceC13065g3, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                            return this.f15455z.invoke(((InterfaceC0093q) interfaceC13065g3).getDelegate());
                        }
                        boolean z10 = this.f15453x;
                        aVar = z10 ? InterfaceC13065g0.a.DEFERRED : InterfaceC13065g0.a.IMMEDIATE;
                        if (z10) {
                            interfaceC13065g0 = interfaceC13065g3;
                            C14033a c14033a = new C14033a(null, this.f15455z);
                            this.f15451v = interfaceC13065g0;
                            this.f15449t = null;
                            this.f15450u = 3;
                            obj = interfaceC13065g0.mo242c(aVar, c14033a, this);
                            if (obj != objM24843e) {
                                if (this.f15453x) {
                                    return obj;
                                }
                                this.f15451v = obj;
                                this.f15450u = 4;
                                objMo241b = interfaceC13065g0.mo241b(this);
                                if (objMo241b != objM24843e) {
                                    obj2 = obj;
                                    obj = objMo241b;
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.f15454y.m50021t().m4865u();
                                    }
                                    return obj2;
                                }
                            }
                        } else {
                            this.f15451v = interfaceC13065g3;
                            this.f15449t = aVar;
                            this.f15450u = 1;
                            Object objMo241b2 = interfaceC13065g3.mo241b(this);
                            if (objMo241b2 != objM24843e) {
                                interfaceC13065g1 = interfaceC13065g3;
                                obj = objMo241b2;
                                aVar2 = aVar;
                            }
                        }
                        return objM24843e;
                    }
                    if (i10 == 1) {
                        aVar2 = (InterfaceC13065g0.a) this.f15449t;
                        interfaceC13065g1 = (InterfaceC13065g0) this.f15451v;
                        C13947o.m52701b(obj);
                    } else {
                        if (i10 == 2) {
                            aVar2 = (InterfaceC13065g0.a) this.f15449t;
                            interfaceC13065g2 = (InterfaceC13065g0) this.f15451v;
                            C13947o.m52701b(obj);
                            aVar = aVar2;
                            interfaceC13065g0 = interfaceC13065g2;
                            C14033a c14033a2 = new C14033a(null, this.f15455z);
                            this.f15451v = interfaceC13065g0;
                            this.f15449t = null;
                            this.f15450u = 3;
                            obj = interfaceC13065g0.mo242c(aVar, c14033a2, this);
                            if (obj != objM24843e) {
                                if (this.f15453x) {
                                    return obj;
                                }
                                this.f15451v = obj;
                                this.f15450u = 4;
                                objMo241b = interfaceC13065g0.mo241b(this);
                                if (objMo241b != objM24843e) {
                                    obj2 = obj;
                                    obj = objMo241b;
                                }
                            }
                            return objM24843e;
                        }
                        if (i10 == 3) {
                            interfaceC13065g0 = (InterfaceC13065g0) this.f15451v;
                            C13947o.m52701b(obj);
                            if (this.f15453x) {
                                return obj;
                            }
                            this.f15451v = obj;
                            this.f15450u = 4;
                            objMo241b = interfaceC13065g0.mo241b(this);
                            if (objMo241b != objM24843e) {
                                obj2 = obj;
                                obj = objMo241b;
                            }
                            return objM24843e;
                        }
                        if (i10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj2 = this.f15451v;
                        C13947o.m52701b(obj);
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        this.f15454y.m50021t().m4865u();
                    }
                    return obj2;
                    if (((Boolean) obj).booleanValue()) {
                        aVar = aVar2;
                        interfaceC13065g0 = interfaceC13065g1;
                        C14033a c14033a3 = new C14033a(null, this.f15455z);
                        this.f15451v = interfaceC13065g0;
                        this.f15449t = null;
                        this.f15450u = 3;
                        obj = interfaceC13065g0.mo242c(aVar, c14033a3, this);
                        if (obj != objM24843e) {
                            if (this.f15453x) {
                                return obj;
                            }
                            this.f15451v = obj;
                            this.f15450u = 4;
                            objMo241b = interfaceC13065g0.mo241b(this);
                            if (objMo241b != objM24843e) {
                                obj2 = obj;
                                obj = objMo241b;
                                if (!((Boolean) obj).booleanValue()) {
                                    this.f15454y.m50021t().m4865u();
                                }
                                return obj2;
                            }
                        }
                    } else {
                        C0811c c0811cM50021t = this.f15454y.m50021t();
                        this.f15451v = interfaceC13065g1;
                        this.f15449t = aVar2;
                        this.f15450u = 2;
                        if (c0811cM50021t.m4852A(this) != objM24843e) {
                            interfaceC13065g2 = interfaceC13065g1;
                            aVar = aVar2;
                            interfaceC13065g0 = interfaceC13065g2;
                            C14033a c14033a4 = new C14033a(null, this.f15455z);
                            this.f15451v = interfaceC13065g0;
                            this.f15449t = null;
                            this.f15450u = 3;
                            obj = interfaceC13065g0.mo242c(aVar, c14033a4, this);
                            if (obj != objM24843e) {
                                if (this.f15453x) {
                                    return obj;
                                }
                                this.f15451v = obj;
                                this.f15450u = 4;
                                objMo241b = interfaceC13065g0.mo241b(this);
                                if (objMo241b != objM24843e) {
                                    obj2 = obj;
                                    obj = objMo241b;
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.f15454y.m50021t().m4865u();
                                    }
                                    return obj2;
                                }
                            }
                        }
                    }
                    return objM24843e;
                }

                @Override // p638kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC13065g0 interfaceC13065g0, InterfaceC4681b<? super R> interfaceC4681b) {
                    return ((C14032a) create(interfaceC13065g0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C14031a(AbstractC13084u abstractC13084u, boolean z10, boolean z11, Function1<? super InterfaceC5639b, ? extends R> function1, InterfaceC4681b<? super C14031a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f15445u = abstractC13084u;
                this.f15446v = z10;
                this.f15447w = z11;
                this.f15448x = function1;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new C14031a(this.f15445u, this.f15446v, this.f15447w, this.f15448x, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super R> interfaceC4681b) {
                return ((C14031a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f15444t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                boolean z10 = !(this.f15445u.m49996F() && this.f15445u.m49997G()) && this.f15446v;
                AbstractC13084u abstractC13084u = this.f15445u;
                boolean z11 = this.f15447w;
                C14032a c14032a = new C14032a(z10, z11, abstractC13084u, null, this.f15448x);
                this.f15444t = 1;
                Object objM50010W = abstractC13084u.m50010W(z11, c14032a, this);
                return objM50010W == objM24843e ? objM24843e : objM50010W;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(CoroutineContext coroutineContext, AbstractC13084u abstractC13084u, boolean z10, boolean z11, Function1<? super InterfaceC5639b, ? extends R> function1, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f15439u = coroutineContext;
            this.f15440v = abstractC13084u;
            this.f15441w = z10;
            this.f15442x = z11;
            this.f15443y = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f15439u, this.f15440v, this.f15441w, this.f15442x, this.f15443y, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super R> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f15438t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            CoroutineContext coroutineContext = this.f15439u;
            C14031a c14031a = new C14031a(this.f15440v, this.f15441w, this.f15442x, this.f15443y, null);
            this.f15438t = 1;
            Object objM5707g = C0987i.m5707g(coroutineContext, c14031a, this);
            return objM5707g == objM24843e ? objM24843e : objM5707g;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: d5.c$b */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m29992d2 = {"R", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", m26366f = "DBUtil.android.kt", m26367l = {261}, m26368m = "invokeSuspend")
    public static final class b<R> extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super R>, Object> {

        /* JADX INFO: renamed from: t */
        public int f15459t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC13084u f15460u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function1 f15461v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC4681b interfaceC4681b, AbstractC13084u abstractC13084u, Function1 function1) {
            super(2, interfaceC4681b);
            this.f15460u = abstractC13084u;
            this.f15461v = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(interfaceC4681b, this.f15460u, this.f15461v);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super R> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f15459t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            AbstractC13084u abstractC13084u = this.f15460u;
            e eVar = new e(true, false, abstractC13084u, null, this.f15461v);
            this.f15459t = 1;
            Object objM50010W = abstractC13084u.m50010W(false, eVar, this);
            return objM50010W == objM24843e ? objM24843e : objM50010W;
        }
    }

    /* JADX INFO: renamed from: d5.c$c */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt", m26366f = "DBUtil.android.kt", m26367l = {97, 262, 264, 264}, m26368m = "performInTransactionSuspending")
    public static final class c<R> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f15462t;

        /* JADX INFO: renamed from: u */
        public Object f15463u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f15464v;

        /* JADX INFO: renamed from: w */
        public int f15465w;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f15464v = obj;
            this.f15465w |= Integer.MIN_VALUE;
            return C3557a.m18991d(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: d5.c$d */
    @Metadata(m29991d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, m29992d2 = {"<anonymous>", "R"}, m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2", m26366f = "DBUtil.android.kt", m26367l = {260}, m26368m = "invokeSuspend")
    public static final class d<R> extends AbstractC6016m implements Function1<InterfaceC4681b<? super R>, Object> {

        /* JADX INFO: renamed from: t */
        public int f15466t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC13084u f15467u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function1<InterfaceC4681b<? super R>, Object> f15468v;

        /* JADX INFO: renamed from: d5.c$d$a */
        @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m29992d2 = {"R", "Ly4/g0;", "transactor", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1", m26366f = "DBUtil.android.kt", m26367l = {56, 57, 59, 60, 172}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC13065g0, InterfaceC4681b<? super R>, Object> {

            /* JADX INFO: renamed from: t */
            public Object f15469t;

            /* JADX INFO: renamed from: u */
            public int f15470u;

            /* JADX INFO: renamed from: v */
            public /* synthetic */ Object f15471v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ boolean f15472w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ boolean f15473x;

            /* JADX INFO: renamed from: y */
            public final /* synthetic */ AbstractC13084u f15474y;

            /* JADX INFO: renamed from: z */
            public final /* synthetic */ Function1 f15475z;

            /* JADX INFO: renamed from: d5.c$d$a$a, reason: collision with other inner class name */
            @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, m29992d2 = {"R", "Ly4/f0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
            @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1$1", m26366f = "DBUtil.android.kt", m26367l = {60}, m26368m = "invokeSuspend")
            public static final class C14034a extends AbstractC6016m implements Function2<InterfaceC13063f0<R>, InterfaceC4681b<? super R>, Object> {

                /* JADX INFO: renamed from: t */
                public int f15476t;

                /* JADX INFO: renamed from: u */
                public /* synthetic */ Object f15477u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ Function1 f15478v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C14034a(InterfaceC4681b interfaceC4681b, Function1 function1) {
                    super(2, interfaceC4681b);
                    this.f15478v = function1;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                    C14034a c14034a = new C14034a(interfaceC4681b, this.f15478v);
                    c14034a.f15477u = obj;
                    return c14034a;
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    Object objM24843e = C5447c.m24843e();
                    int i10 = this.f15476t;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                        return obj;
                    }
                    C13947o.m52701b(obj);
                    Function1 function1 = this.f15478v;
                    this.f15476t = 1;
                    C7266l.m30386c(6);
                    Object objInvoke = function1.invoke(this);
                    C7266l.m30386c(7);
                    return objInvoke == objM24843e ? objM24843e : objInvoke;
                }

                @Override // p638kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC13063f0<R> interfaceC13063f0, InterfaceC4681b<? super R> interfaceC4681b) {
                    return ((C14034a) create(interfaceC13063f0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z10, boolean z11, AbstractC13084u abstractC13084u, InterfaceC4681b interfaceC4681b, Function1 function1) {
                super(2, interfaceC4681b);
                this.f15472w = z10;
                this.f15473x = z11;
                this.f15474y = abstractC13084u;
                this.f15475z = function1;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                a aVar = new a(this.f15472w, this.f15473x, this.f15474y, interfaceC4681b, this.f15475z);
                aVar.f15471v = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:38:0x00a8 A[PHI: r1 r9
              0x00a8: PHI (r1v12 y4.g0) = (r1v9 y4.g0), (r1v19 y4.g0) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
              0x00a8: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
            /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
            /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
            /* JADX WARN: Code duplicated, block: B:48:0x00cb A[RETURN] */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
            
                if (r9.m4852A(r8) == r0) goto L51;
             */
            @Override // gu.AbstractC6004a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                InterfaceC13065g0.a aVar;
                InterfaceC13065g0 interfaceC13065g0;
                InterfaceC13065g0 interfaceC13065g1;
                InterfaceC13065g0.a aVar2;
                Object objMo241b;
                Object obj2;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f15470u;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC13065g0 interfaceC13065g2 = (InterfaceC13065g0) this.f15471v;
                    if (this.f15472w) {
                        boolean z10 = this.f15473x;
                        aVar = z10 ? InterfaceC13065g0.a.DEFERRED : InterfaceC13065g0.a.IMMEDIATE;
                        if (z10) {
                            interfaceC13065g0 = interfaceC13065g2;
                            C14034a c14034a = new C14034a(null, this.f15475z);
                            this.f15471v = interfaceC13065g0;
                            this.f15469t = null;
                            this.f15470u = 3;
                            obj = interfaceC13065g0.mo242c(aVar, c14034a, this);
                            if (obj != objM24843e) {
                                if (!this.f15473x) {
                                    return obj;
                                }
                                this.f15471v = obj;
                                this.f15470u = 4;
                                objMo241b = interfaceC13065g0.mo241b(this);
                                if (objMo241b != objM24843e) {
                                    obj2 = obj;
                                    obj = objMo241b;
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.f15474y.m50021t().m4865u();
                                    }
                                    return obj2;
                                }
                            }
                        } else {
                            this.f15471v = interfaceC13065g2;
                            this.f15469t = aVar;
                            this.f15470u = 1;
                            Object objMo241b2 = interfaceC13065g2.mo241b(this);
                            if (objMo241b2 != objM24843e) {
                                InterfaceC13065g0.a aVar3 = aVar;
                                interfaceC13065g1 = interfaceC13065g2;
                                obj = objMo241b2;
                                aVar2 = aVar3;
                            }
                        }
                    } else {
                        Function1 function1 = this.f15475z;
                        this.f15470u = 5;
                        C7266l.m30386c(6);
                        Object objInvoke = function1.invoke(this);
                        C7266l.m30386c(7);
                        if (objInvoke != objM24843e) {
                            return objInvoke;
                        }
                    }
                    return objM24843e;
                }
                if (i10 == 1) {
                    aVar2 = (InterfaceC13065g0.a) this.f15469t;
                    interfaceC13065g1 = (InterfaceC13065g0) this.f15471v;
                    C13947o.m52701b(obj);
                } else {
                    if (i10 == 2) {
                        aVar2 = (InterfaceC13065g0.a) this.f15469t;
                        interfaceC13065g1 = (InterfaceC13065g0) this.f15471v;
                        C13947o.m52701b(obj);
                        InterfaceC13065g0 interfaceC13065g3 = interfaceC13065g1;
                        aVar = aVar2;
                        interfaceC13065g0 = interfaceC13065g3;
                        C14034a c14034a2 = new C14034a(null, this.f15475z);
                        this.f15471v = interfaceC13065g0;
                        this.f15469t = null;
                        this.f15470u = 3;
                        obj = interfaceC13065g0.mo242c(aVar, c14034a2, this);
                        if (obj != objM24843e) {
                            if (!this.f15473x) {
                                return obj;
                            }
                            this.f15471v = obj;
                            this.f15470u = 4;
                            objMo241b = interfaceC13065g0.mo241b(this);
                            if (objMo241b != objM24843e) {
                                obj2 = obj;
                                obj = objMo241b;
                            }
                        }
                        return objM24843e;
                    }
                    if (i10 == 3) {
                        interfaceC13065g0 = (InterfaceC13065g0) this.f15471v;
                        C13947o.m52701b(obj);
                        if (!this.f15473x) {
                            return obj;
                        }
                        this.f15471v = obj;
                        this.f15470u = 4;
                        objMo241b = interfaceC13065g0.mo241b(this);
                        if (objMo241b != objM24843e) {
                            obj2 = obj;
                            obj = objMo241b;
                        }
                        return objM24843e;
                    }
                    if (i10 != 4) {
                        if (i10 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                        return obj;
                    }
                    obj2 = this.f15471v;
                    C13947o.m52701b(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    this.f15474y.m50021t().m4865u();
                }
                return obj2;
                if (!((Boolean) obj).booleanValue()) {
                    C0811c c0811cM50021t = this.f15474y.m50021t();
                    this.f15471v = interfaceC13065g1;
                    this.f15469t = aVar2;
                    this.f15470u = 2;
                }
                InterfaceC13065g0 interfaceC13065g4 = interfaceC13065g1;
                aVar = aVar2;
                interfaceC13065g0 = interfaceC13065g4;
                C14034a c14034a3 = new C14034a(null, this.f15475z);
                this.f15471v = interfaceC13065g0;
                this.f15469t = null;
                this.f15470u = 3;
                obj = interfaceC13065g0.mo242c(aVar, c14034a3, this);
                if (obj != objM24843e) {
                    if (!this.f15473x) {
                        return obj;
                    }
                    this.f15471v = obj;
                    this.f15470u = 4;
                    objMo241b = interfaceC13065g0.mo241b(this);
                    if (objMo241b != objM24843e) {
                        obj2 = obj;
                        obj = objMo241b;
                        if (!((Boolean) obj).booleanValue()) {
                            this.f15474y.m50021t().m4865u();
                        }
                        return obj2;
                    }
                }
                return objM24843e;
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC13065g0 interfaceC13065g0, InterfaceC4681b<? super R> interfaceC4681b) {
                return ((a) create(interfaceC13065g0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(AbstractC13084u abstractC13084u, Function1<? super InterfaceC4681b<? super R>, ? extends Object> function1, InterfaceC4681b<? super d> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f15467u = abstractC13084u;
            this.f15468v = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new d(this.f15467u, this.f15468v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f15466t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            AbstractC13084u abstractC13084u = this.f15467u;
            a aVar = new a(true, false, abstractC13084u, null, this.f15468v);
            this.f15466t = 1;
            Object objM50010W = abstractC13084u.m50010W(false, aVar, this);
            return objM50010W == objM24843e ? objM24843e : objM50010W;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super R> interfaceC4681b) {
            return ((d) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: d5.c$e */
    @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m29992d2 = {"R", "Ly4/g0;", "transactor", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1", m26366f = "DBUtil.android.kt", m26367l = {56, 57, 59, 60, 172}, m26368m = "invokeSuspend")
    public static final class e<R> extends AbstractC6016m implements Function2<InterfaceC13065g0, InterfaceC4681b<? super R>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f15479t;

        /* JADX INFO: renamed from: u */
        public int f15480u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f15481v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ boolean f15482w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ boolean f15483x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ AbstractC13084u f15484y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ Function1 f15485z;

        /* JADX INFO: renamed from: d5.c$e$a */
        @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, m29992d2 = {"R", "Ly4/f0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1$1", m26366f = "DBUtil.android.kt", m26367l = {60}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC13063f0<R>, InterfaceC4681b<? super R>, Object> {

            /* JADX INFO: renamed from: t */
            public int f15486t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f15487u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ Function1 f15488v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC4681b interfaceC4681b, Function1 function1) {
                super(2, interfaceC4681b);
                this.f15488v = function1;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                a aVar = new a(interfaceC4681b, this.f15488v);
                aVar.f15487u = obj;
                return aVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f15486t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                Function1 function1 = this.f15488v;
                this.f15486t = 1;
                C7266l.m30386c(6);
                Object objInvoke = function1.invoke(this);
                C7266l.m30386c(7);
                return objInvoke == objM24843e ? objM24843e : objInvoke;
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC13063f0<R> interfaceC13063f0, InterfaceC4681b<? super R> interfaceC4681b) {
                return ((a) create(interfaceC13063f0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z10, boolean z11, AbstractC13084u abstractC13084u, InterfaceC4681b interfaceC4681b, Function1 function1) {
            super(2, interfaceC4681b);
            this.f15482w = z10;
            this.f15483x = z11;
            this.f15484y = abstractC13084u;
            this.f15485z = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            e eVar = new e(this.f15482w, this.f15483x, this.f15484y, interfaceC4681b, this.f15485z);
            eVar.f15481v = obj;
            return eVar;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00a8 A[PHI: r1 r9
          0x00a8: PHI (r1v12 y4.g0) = (r1v9 y4.g0), (r1v19 y4.g0) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
          0x00a8: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:48:0x00cb A[RETURN] */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
        
            if (r9.m4852A(r8) == r0) goto L51;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC13065g0.a aVar;
            InterfaceC13065g0 interfaceC13065g0;
            InterfaceC13065g0 interfaceC13065g1;
            InterfaceC13065g0.a aVar2;
            Object objMo241b;
            Object obj2;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f15480u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC13065g0 interfaceC13065g2 = (InterfaceC13065g0) this.f15481v;
                if (this.f15482w) {
                    boolean z10 = this.f15483x;
                    aVar = z10 ? InterfaceC13065g0.a.DEFERRED : InterfaceC13065g0.a.IMMEDIATE;
                    if (z10) {
                        interfaceC13065g0 = interfaceC13065g2;
                        a aVar3 = new a(null, this.f15485z);
                        this.f15481v = interfaceC13065g0;
                        this.f15479t = null;
                        this.f15480u = 3;
                        obj = interfaceC13065g0.mo242c(aVar, aVar3, this);
                        if (obj != objM24843e) {
                            if (!this.f15483x) {
                                return obj;
                            }
                            this.f15481v = obj;
                            this.f15480u = 4;
                            objMo241b = interfaceC13065g0.mo241b(this);
                            if (objMo241b != objM24843e) {
                                obj2 = obj;
                                obj = objMo241b;
                                if (!((Boolean) obj).booleanValue()) {
                                    this.f15484y.m50021t().m4865u();
                                }
                                return obj2;
                            }
                        }
                    } else {
                        this.f15481v = interfaceC13065g2;
                        this.f15479t = aVar;
                        this.f15480u = 1;
                        Object objMo241b2 = interfaceC13065g2.mo241b(this);
                        if (objMo241b2 != objM24843e) {
                            InterfaceC13065g0.a aVar4 = aVar;
                            interfaceC13065g1 = interfaceC13065g2;
                            obj = objMo241b2;
                            aVar2 = aVar4;
                        }
                    }
                } else {
                    Function1 function1 = this.f15485z;
                    this.f15480u = 5;
                    C7266l.m30386c(6);
                    Object objInvoke = function1.invoke(this);
                    C7266l.m30386c(7);
                    if (objInvoke != objM24843e) {
                        return objInvoke;
                    }
                }
                return objM24843e;
            }
            if (i10 == 1) {
                aVar2 = (InterfaceC13065g0.a) this.f15479t;
                interfaceC13065g1 = (InterfaceC13065g0) this.f15481v;
                C13947o.m52701b(obj);
            } else {
                if (i10 == 2) {
                    aVar2 = (InterfaceC13065g0.a) this.f15479t;
                    interfaceC13065g1 = (InterfaceC13065g0) this.f15481v;
                    C13947o.m52701b(obj);
                    InterfaceC13065g0 interfaceC13065g3 = interfaceC13065g1;
                    aVar = aVar2;
                    interfaceC13065g0 = interfaceC13065g3;
                    a aVar5 = new a(null, this.f15485z);
                    this.f15481v = interfaceC13065g0;
                    this.f15479t = null;
                    this.f15480u = 3;
                    obj = interfaceC13065g0.mo242c(aVar, aVar5, this);
                    if (obj != objM24843e) {
                        if (!this.f15483x) {
                            return obj;
                        }
                        this.f15481v = obj;
                        this.f15480u = 4;
                        objMo241b = interfaceC13065g0.mo241b(this);
                        if (objMo241b != objM24843e) {
                            obj2 = obj;
                            obj = objMo241b;
                        }
                    }
                    return objM24843e;
                }
                if (i10 == 3) {
                    interfaceC13065g0 = (InterfaceC13065g0) this.f15481v;
                    C13947o.m52701b(obj);
                    if (!this.f15483x) {
                        return obj;
                    }
                    this.f15481v = obj;
                    this.f15480u = 4;
                    objMo241b = interfaceC13065g0.mo241b(this);
                    if (objMo241b != objM24843e) {
                        obj2 = obj;
                        obj = objMo241b;
                    }
                    return objM24843e;
                }
                if (i10 != 4) {
                    if (i10 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                obj2 = this.f15481v;
                C13947o.m52701b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.f15484y.m50021t().m4865u();
            }
            return obj2;
            if (!((Boolean) obj).booleanValue()) {
                C0811c c0811cM50021t = this.f15484y.m50021t();
                this.f15481v = interfaceC13065g1;
                this.f15479t = aVar2;
                this.f15480u = 2;
            }
            InterfaceC13065g0 interfaceC13065g4 = interfaceC13065g1;
            aVar = aVar2;
            interfaceC13065g0 = interfaceC13065g4;
            a aVar6 = new a(null, this.f15485z);
            this.f15481v = interfaceC13065g0;
            this.f15479t = null;
            this.f15480u = 3;
            obj = interfaceC13065g0.mo242c(aVar, aVar6, this);
            if (obj != objM24843e) {
                if (!this.f15483x) {
                    return obj;
                }
                this.f15481v = obj;
                this.f15480u = 4;
                objMo241b = interfaceC13065g0.mo241b(this);
                if (objMo241b != objM24843e) {
                    obj2 = obj;
                    obj = objMo241b;
                    if (!((Boolean) obj).booleanValue()) {
                        this.f15484y.m50021t().m4865u();
                    }
                    return obj2;
                }
            }
            return objM24843e;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC13065g0 interfaceC13065g0, InterfaceC4681b<? super R> interfaceC4681b) {
            return ((e) create(interfaceC13065g0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: d5.c$f */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m29992d2 = {"R", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", m26366f = "DBUtil.android.kt", m26367l = {261}, m26368m = "invokeSuspend")
    public static final class f<R> extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super R>, Object> {

        /* JADX INFO: renamed from: t */
        public int f15489t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC13084u f15490u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ boolean f15491v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ boolean f15492w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ Function1 f15493x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC4681b interfaceC4681b, AbstractC13084u abstractC13084u, boolean z10, boolean z11, Function1 function1) {
            super(2, interfaceC4681b);
            this.f15490u = abstractC13084u;
            this.f15491v = z10;
            this.f15492w = z11;
            this.f15493x = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new f(interfaceC4681b, this.f15490u, this.f15491v, this.f15492w, this.f15493x);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super R> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f15489t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            AbstractC13084u abstractC13084u = this.f15490u;
            boolean z10 = this.f15491v;
            h hVar = new h(this.f15492w, z10, abstractC13084u, null, this.f15493x);
            this.f15489t = 1;
            Object objM50010W = abstractC13084u.m50010W(z10, hVar, this);
            return objM50010W == objM24843e ? objM24843e : objM50010W;
        }
    }

    /* JADX INFO: renamed from: d5.c$g */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt", m26366f = "DBUtil.android.kt", m26367l = {262, 264, 264}, m26368m = "performSuspending")
    public static final class g<R> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f15494t;

        /* JADX INFO: renamed from: u */
        public Object f15495u;

        /* JADX INFO: renamed from: v */
        public boolean f15496v;

        /* JADX INFO: renamed from: w */
        public boolean f15497w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f15498x;

        /* JADX INFO: renamed from: y */
        public int f15499y;

        public g(InterfaceC4681b<? super g> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f15498x = obj;
            this.f15499y |= Integer.MIN_VALUE;
            return C3557a.m18992e(null, false, false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: d5.c$h */
    @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m29992d2 = {"R", "Ly4/g0;", "transactor", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1", m26366f = "DBUtil.android.kt", m26367l = {56, 57, 59, 60}, m26368m = "invokeSuspend")
    public static final class h<R> extends AbstractC6016m implements Function2<InterfaceC13065g0, InterfaceC4681b<? super R>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f15500t;

        /* JADX INFO: renamed from: u */
        public int f15501u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f15502v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ boolean f15503w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ boolean f15504x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ AbstractC13084u f15505y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ Function1 f15506z;

        /* JADX INFO: renamed from: d5.c$h$a */
        @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, m29992d2 = {"R", "Ly4/f0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$1", m26366f = "DBUtil.android.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC13063f0<R>, InterfaceC4681b<? super R>, Object> {

            /* JADX INFO: renamed from: t */
            public int f15507t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f15508u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ Function1 f15509v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC4681b interfaceC4681b, Function1 function1) {
                super(2, interfaceC4681b);
                this.f15509v = function1;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                a aVar = new a(interfaceC4681b, this.f15509v);
                aVar.f15508u = obj;
                return aVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f15507t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                InterfaceC13063f0 interfaceC13063f0 = (InterfaceC13063f0) this.f15508u;
                Intrinsics.m30302d(interfaceC13063f0, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return this.f15509v.invoke(((InterfaceC0093q) interfaceC13063f0).getDelegate());
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC13063f0<R> interfaceC13063f0, InterfaceC4681b<? super R> interfaceC4681b) {
                return ((a) create(interfaceC13063f0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z10, boolean z11, AbstractC13084u abstractC13084u, InterfaceC4681b interfaceC4681b, Function1 function1) {
            super(2, interfaceC4681b);
            this.f15503w = z10;
            this.f15504x = z11;
            this.f15505y = abstractC13084u;
            this.f15506z = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            h hVar = new h(this.f15503w, this.f15504x, this.f15505y, interfaceC4681b, this.f15506z);
            hVar.f15502v = obj;
            return hVar;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00a2 A[PHI: r1 r8
          0x00a2: PHI (r1v11 y4.g0) = (r1v8 y4.g0), (r1v18 y4.g0) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x00a2: PHI (r8v15 java.lang.Object) = (r8v14 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:47:0x00c5 A[RETURN] */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC13065g0.a aVar;
            InterfaceC13065g0 interfaceC13065g0;
            InterfaceC13065g0 interfaceC13065g1;
            InterfaceC13065g0.a aVar2;
            InterfaceC13065g0 interfaceC13065g2;
            Object objMo241b;
            Object obj2;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f15501u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC13065g0 interfaceC13065g3 = (InterfaceC13065g0) this.f15502v;
                if (!this.f15503w) {
                    Intrinsics.m30302d(interfaceC13065g3, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return this.f15506z.invoke(((InterfaceC0093q) interfaceC13065g3).getDelegate());
                }
                boolean z10 = this.f15504x;
                aVar = z10 ? InterfaceC13065g0.a.DEFERRED : InterfaceC13065g0.a.IMMEDIATE;
                if (z10) {
                    interfaceC13065g0 = interfaceC13065g3;
                    a aVar3 = new a(null, this.f15506z);
                    this.f15502v = interfaceC13065g0;
                    this.f15500t = null;
                    this.f15501u = 3;
                    obj = interfaceC13065g0.mo242c(aVar, aVar3, this);
                    if (obj != objM24843e) {
                        if (this.f15504x) {
                            return obj;
                        }
                        this.f15502v = obj;
                        this.f15501u = 4;
                        objMo241b = interfaceC13065g0.mo241b(this);
                        if (objMo241b != objM24843e) {
                            obj2 = obj;
                            obj = objMo241b;
                            if (!((Boolean) obj).booleanValue()) {
                                this.f15505y.m50021t().m4865u();
                            }
                            return obj2;
                        }
                    }
                } else {
                    this.f15502v = interfaceC13065g3;
                    this.f15500t = aVar;
                    this.f15501u = 1;
                    Object objMo241b2 = interfaceC13065g3.mo241b(this);
                    if (objMo241b2 != objM24843e) {
                        interfaceC13065g1 = interfaceC13065g3;
                        obj = objMo241b2;
                        aVar2 = aVar;
                    }
                }
                return objM24843e;
            }
            if (i10 == 1) {
                aVar2 = (InterfaceC13065g0.a) this.f15500t;
                interfaceC13065g1 = (InterfaceC13065g0) this.f15502v;
                C13947o.m52701b(obj);
            } else {
                if (i10 == 2) {
                    aVar2 = (InterfaceC13065g0.a) this.f15500t;
                    interfaceC13065g2 = (InterfaceC13065g0) this.f15502v;
                    C13947o.m52701b(obj);
                    aVar = aVar2;
                    interfaceC13065g0 = interfaceC13065g2;
                    a aVar4 = new a(null, this.f15506z);
                    this.f15502v = interfaceC13065g0;
                    this.f15500t = null;
                    this.f15501u = 3;
                    obj = interfaceC13065g0.mo242c(aVar, aVar4, this);
                    if (obj != objM24843e) {
                        if (this.f15504x) {
                            return obj;
                        }
                        this.f15502v = obj;
                        this.f15501u = 4;
                        objMo241b = interfaceC13065g0.mo241b(this);
                        if (objMo241b != objM24843e) {
                            obj2 = obj;
                            obj = objMo241b;
                        }
                    }
                    return objM24843e;
                }
                if (i10 == 3) {
                    interfaceC13065g0 = (InterfaceC13065g0) this.f15502v;
                    C13947o.m52701b(obj);
                    if (this.f15504x) {
                        return obj;
                    }
                    this.f15502v = obj;
                    this.f15501u = 4;
                    objMo241b = interfaceC13065g0.mo241b(this);
                    if (objMo241b != objM24843e) {
                        obj2 = obj;
                        obj = objMo241b;
                    }
                    return objM24843e;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f15502v;
                C13947o.m52701b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.f15505y.m50021t().m4865u();
            }
            return obj2;
            if (((Boolean) obj).booleanValue()) {
                aVar = aVar2;
                interfaceC13065g0 = interfaceC13065g1;
                a aVar5 = new a(null, this.f15506z);
                this.f15502v = interfaceC13065g0;
                this.f15500t = null;
                this.f15501u = 3;
                obj = interfaceC13065g0.mo242c(aVar, aVar5, this);
                if (obj != objM24843e) {
                    if (this.f15504x) {
                        return obj;
                    }
                    this.f15502v = obj;
                    this.f15501u = 4;
                    objMo241b = interfaceC13065g0.mo241b(this);
                    if (objMo241b != objM24843e) {
                        obj2 = obj;
                        obj = objMo241b;
                        if (!((Boolean) obj).booleanValue()) {
                            this.f15505y.m50021t().m4865u();
                        }
                        return obj2;
                    }
                }
            } else {
                C0811c c0811cM50021t = this.f15505y.m50021t();
                this.f15502v = interfaceC13065g1;
                this.f15500t = aVar2;
                this.f15501u = 2;
                if (c0811cM50021t.m4852A(this) != objM24843e) {
                    interfaceC13065g2 = interfaceC13065g1;
                    aVar = aVar2;
                    interfaceC13065g0 = interfaceC13065g2;
                    a aVar6 = new a(null, this.f15506z);
                    this.f15502v = interfaceC13065g0;
                    this.f15500t = null;
                    this.f15501u = 3;
                    obj = interfaceC13065g0.mo242c(aVar, aVar6, this);
                    if (obj != objM24843e) {
                        if (this.f15504x) {
                            return obj;
                        }
                        this.f15502v = obj;
                        this.f15501u = 4;
                        objMo241b = interfaceC13065g0.mo241b(this);
                        if (objMo241b != objM24843e) {
                            obj2 = obj;
                            obj = objMo241b;
                            if (!((Boolean) obj).booleanValue()) {
                                this.f15505y.m50021t().m4865u();
                            }
                            return obj2;
                        }
                    }
                }
            }
            return objM24843e;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC13065g0 interfaceC13065g0, InterfaceC4681b<? super R> interfaceC4681b) {
            return ((h) create(interfaceC13065g0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Object m18995a(@NotNull AbstractC13084u abstractC13084u, boolean z10, @NotNull InterfaceC4681b<? super CoroutineContext> interfaceC4681b) {
        C13057c0 c13057c0 = (C13057c0) interfaceC4681b.getContext().get(C13057c0.INSTANCE);
        CoroutineContext transactionDispatcher = c13057c0 != null ? c13057c0.getTransactionDispatcher() : null;
        if (abstractC13084u.m49996F()) {
            if (transactionDispatcher != null) {
                return abstractC13084u.m50023v().plus(transactionDispatcher);
            }
            return z10 ? abstractC13084u.m49993C() : abstractC13084u.m50023v();
        }
        CoroutineContext coroutineContextM50023v = abstractC13084u.m50023v();
        if (transactionDispatcher == null) {
            transactionDispatcher = C7242e.f28124a;
        }
        return coroutineContextM50023v.plus(transactionDispatcher);
    }

    /* JADX INFO: renamed from: b */
    public static final <R> R m18996b(@NotNull AbstractC13084u db2, boolean z10, boolean z11, @NotNull Function1<? super InterfaceC5639b, ? extends R> block) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(block, "block");
        db2.m50012g();
        db2.m50013h();
        CoroutineContext coroutineContext = db2.m49992B().get();
        if (coroutineContext == null) {
            coroutineContext = C7242e.f28124a;
        }
        return (R) C0094r.m270a(new a(coroutineContext, db2, z11, z10, block, null));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    /* JADX INFO: renamed from: c */
    public static final <R> Object m18997c(@NotNull AbstractC13084u abstractC13084u, @NotNull Function1<? super InterfaceC4681b<? super R>, ? extends Object> function1, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        c cVar;
        AbstractC13084u abstractC13084u2;
        Function1<? super InterfaceC4681b<? super R>, ? extends Object> function2;
        if (interfaceC4681b instanceof c) {
            cVar = (c) interfaceC4681b;
            int i10 = cVar.f15465w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f15465w = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC4681b);
            }
        } else {
            cVar = new c(interfaceC4681b);
        }
        c cVar2 = cVar;
        Object objM18989b = cVar2.f15464v;
        Object objM24843e = C5447c.m24843e();
        int i11 = cVar2.f15465w;
        if (i11 == 0) {
            C13947o.m52701b(objM18989b);
            if (abstractC13084u.m49996F()) {
                d dVar = new d(abstractC13084u, function1, null);
                cVar2.f15465w = 1;
                Object objM50054e = C13085v.m50054e(abstractC13084u, dVar, cVar2);
                if (objM50054e != objM24843e) {
                    return objM50054e;
                }
            } else if (abstractC13084u.m49996F() && abstractC13084u.m50003M() && abstractC13084u.m49997G()) {
                e eVar = new e(true, false, abstractC13084u, null, function1);
                cVar2.f15465w = 2;
                Object objM50010W = abstractC13084u.m50010W(false, eVar, cVar2);
                if (objM50010W != objM24843e) {
                    return objM50010W;
                }
            } else {
                cVar2.f15462t = abstractC13084u;
                cVar2.f15463u = function1;
                cVar2.f15465w = 3;
                objM18989b = C3557a.m18989b(abstractC13084u, true, cVar2);
                if (objM18989b != objM24843e) {
                    abstractC13084u2 = abstractC13084u;
                    function2 = function1;
                }
            }
        }
        if (i11 == 1) {
            C13947o.m52701b(objM18989b);
            return objM18989b;
        }
        if (i11 == 2) {
            C13947o.m52701b(objM18989b);
            return objM18989b;
        }
        if (i11 != 3) {
            if (i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM18989b);
            return objM18989b;
        }
        function2 = (Function1) cVar2.f15463u;
        abstractC13084u2 = (AbstractC13084u) cVar2.f15462t;
        C13947o.m52701b(objM18989b);
        b bVar = new b(null, abstractC13084u2, function2);
        cVar2.f15462t = null;
        cVar2.f15463u = null;
        cVar2.f15465w = 4;
        Object objM5707g = C0987i.m5707g((CoroutineContext) objM18989b, bVar, cVar2);
        return objM5707g == objM24843e ? objM24843e : objM5707g;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Nullable
    /* JADX INFO: renamed from: d */
    public static final <R> Object m18998d(@NotNull AbstractC13084u abstractC13084u, boolean z10, boolean z11, @NotNull Function1<? super InterfaceC5639b, ? extends R> function1, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        g gVar;
        AbstractC13084u abstractC13084u2;
        boolean z12;
        Function1<? super InterfaceC5639b, ? extends R> function2;
        if (interfaceC4681b instanceof g) {
            gVar = (g) interfaceC4681b;
            int i10 = gVar.f15499y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f15499y = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC4681b);
            }
        } else {
            gVar = new g(interfaceC4681b);
        }
        g gVar2 = gVar;
        Object obj = gVar2.f15498x;
        Object objM24843e = C5447c.m24843e();
        int i11 = gVar2.f15499y;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            if (abstractC13084u.m49996F() && abstractC13084u.m50003M() && abstractC13084u.m49997G()) {
                h hVar = new h(z11, z10, abstractC13084u, null, function1);
                gVar2.f15499y = 1;
                Object objM50010W = abstractC13084u.m50010W(z10, hVar, gVar2);
                if (objM50010W != objM24843e) {
                    return objM50010W;
                }
            } else {
                gVar2.f15494t = abstractC13084u;
                gVar2.f15495u = function1;
                gVar2.f15496v = z10;
                gVar2.f15497w = z11;
                gVar2.f15499y = 2;
                Object objM18989b = C3557a.m18989b(abstractC13084u, z11, gVar2);
                if (objM18989b != objM24843e) {
                    abstractC13084u2 = abstractC13084u;
                    obj = objM18989b;
                    z12 = z11;
                    function2 = function1;
                }
            }
        }
        if (i11 == 1) {
            C13947o.m52701b(obj);
            return obj;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return obj;
        }
        boolean z13 = gVar2.f15497w;
        z10 = gVar2.f15496v;
        Function1<? super InterfaceC5639b, ? extends R> function3 = (Function1) gVar2.f15495u;
        AbstractC13084u abstractC13084u3 = (AbstractC13084u) gVar2.f15494t;
        C13947o.m52701b(obj);
        z12 = z13;
        function2 = function3;
        abstractC13084u2 = abstractC13084u3;
        f fVar = new f(null, abstractC13084u2, z10, z12, function2);
        gVar2.f15494t = null;
        gVar2.f15495u = null;
        gVar2.f15499y = 3;
        Object objM5707g = C0987i.m5707g((CoroutineContext) obj, fVar, gVar2);
        return objM5707g == objM24843e ? objM24843e : objM5707g;
    }

    /* JADX INFO: renamed from: e */
    public static final int m18999e(@NotNull File databaseFile) {
        Intrinsics.checkNotNullParameter(databaseFile, "databaseFile");
        FileChannel channel = new FileInputStream(databaseFile).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i10 = byteBufferAllocate.getInt();
            C7713c.m31849a(channel, null);
            return i10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C7713c.m31849a(channel, th2);
                throw th3;
            }
        }
    }
}
