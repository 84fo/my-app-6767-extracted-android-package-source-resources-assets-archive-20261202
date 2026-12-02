package p481ul;

import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p369pu.InterfaceC10125n;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ul.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\bJA\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u001f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%R&\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010+R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\u001f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, m29992d2 = {"Lul/d;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "callId", "Lul/a;", "h", "(Ljava/lang/String;)Lul/a;", BuildConfig.FLAVOR, "callerUserId", "callerName", "k", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lul/a;", "call", "b", "(Lul/a;)Lul/a;", "j", "Lkotlin/Function1;", BuildConfig.FLAVOR, "onlyIf", "change", "n", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lul/a;", "f", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lul/a;", BuildConfig.FLAVOR, "d", "(Lul/a;)V", "e", "(Ljava/lang/String;)V", "Ldv/h;", "g", "(Ljava/lang/String;)Ldv/h;", "c", BuildConfig.FLAVOR, "m", "(Ljava/lang/String;)I", "Ldv/c0;", BuildConfig.FLAVOR, "Ldv/c0;", "state", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "lastRecord", "Ldv/h;", "i", "()Ldv/h;", "changes", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11762d {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11762d f43084a = new C11762d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3911c0<Map<String, ActiveCall>> state;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final AtomicInteger lastRecord;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3920h<ActiveCall> changes;

    /* JADX INFO: renamed from: ul.d$a */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u00002*\u0010\u0004\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m29992d2 = {"Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lul/a;", "<destruct>", "calls", "<anonymous>", "(Lkotlin/Pair;Ljava/util/Map;)Lkotlin/Pair;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.ActiveCalls$changes$1", m26366f = "ActiveCalls.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements InterfaceC10125n<Pair<? extends Map<String, ? extends ActiveCall>, ? extends Map<String, ? extends ActiveCall>>, Map<String, ? extends ActiveCall>, InterfaceC4681b<? super Pair<? extends Map<String, ? extends ActiveCall>, ? extends Map<String, ? extends ActiveCall>>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43088t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f43089u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f43090v;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(3, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.f43089u;
            Map map = (Map) this.f43090v;
            C5447c.m24843e();
            if (this.f43088t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return C13951s.m52708a((Map) pair.m29999b(), map);
        }

        @Override // p369pu.InterfaceC10125n
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Pair<? extends Map<String, ActiveCall>, ? extends Map<String, ActiveCall>> pair, Map<String, ActiveCall> map, InterfaceC4681b<? super Pair<? extends Map<String, ActiveCall>, ? extends Map<String, ActiveCall>>> interfaceC4681b) {
            a aVar = new a(interfaceC4681b);
            aVar.f43089u = pair;
            aVar.f43090v = map;
            return aVar.invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ul.d$b */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC3920h<ActiveCall> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f43091a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f43092b;

        /* JADX INFO: renamed from: ul.d$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i f43093a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f43094b;

            /* JADX INFO: renamed from: ul.d$b$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.ActiveCalls$follow$$inlined$map$1$2", m26366f = "ActiveCalls.kt", m26367l = {RequestError.RESPONSE_CODE_FAILURE}, m26368m = "emit", m26369v = 1)
            public static final class C14237a extends AbstractC6007d {

                /* JADX INFO: renamed from: A */
                public int f43095A;

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f43096t;

                /* JADX INFO: renamed from: u */
                public int f43097u;

                /* JADX INFO: renamed from: v */
                public Object f43098v;

                /* JADX INFO: renamed from: x */
                public Object f43100x;

                /* JADX INFO: renamed from: y */
                public Object f43101y;

                /* JADX INFO: renamed from: z */
                public Object f43102z;

                public C14237a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f43096t = obj;
                    this.f43097u |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3922i interfaceC3922i, String str) {
                this.f43093a = interfaceC3922i;
                this.f43094b = str;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p087dv.InterfaceC3922i
            public final Object emit(Object obj, InterfaceC4681b interfaceC4681b) {
                C14237a c14237a;
                if (interfaceC4681b instanceof C14237a) {
                    c14237a = (C14237a) interfaceC4681b;
                    int i10 = c14237a.f43097u;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c14237a.f43097u = i10 - Integer.MIN_VALUE;
                    } else {
                        c14237a = new C14237a(interfaceC4681b);
                    }
                } else {
                    c14237a = new C14237a(interfaceC4681b);
                }
                Object obj2 = c14237a.f43096t;
                Object objM24843e = C5447c.m24843e();
                int i11 = c14237a.f43097u;
                if (i11 == 0) {
                    C13947o.m52701b(obj2);
                    InterfaceC3922i interfaceC3922i = this.f43093a;
                    Object obj3 = ((Map) obj).get(this.f43094b);
                    c14237a.f43098v = C6015l.m26378a(obj);
                    c14237a.f43100x = C6015l.m26378a(c14237a);
                    c14237a.f43101y = C6015l.m26378a(obj);
                    c14237a.f43102z = C6015l.m26378a(interfaceC3922i);
                    c14237a.f43095A = 0;
                    c14237a.f43097u = 1;
                    if (interfaceC3922i.emit(obj3, c14237a) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj2);
                }
                return Unit.f28062a;
            }
        }

        public b(InterfaceC3920h interfaceC3920h, String str) {
            this.f43091a = interfaceC3920h;
            this.f43092b = str;
        }

        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super ActiveCall> interfaceC3922i, InterfaceC4681b interfaceC4681b) {
            Object objCollect = this.f43091a.collect(new a(interfaceC3922i, this.f43092b), interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: ul.d$c */
    @Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"Ldv/i;", "Lul/a;", "call", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;Lul/a;)Z"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.ActiveCalls$follow$2", m26366f = "ActiveCalls.kt", m26367l = {127}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements InterfaceC10125n<InterfaceC3922i<? super ActiveCall>, ActiveCall, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43103t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f43104u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f43105v;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(3, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f43104u;
            ActiveCall activeCall = (ActiveCall) this.f43105v;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43103t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                if (activeCall == null || activeCall.m45573n()) {
                    return C6005b.m26361a(false);
                }
                this.f43104u = C6015l.m26378a(interfaceC3922i);
                this.f43105v = C6015l.m26378a(activeCall);
                this.f43103t = 1;
                if (interfaceC3922i.emit(activeCall, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return C6005b.m26361a(true);
        }

        @Override // p369pu.InterfaceC10125n
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super ActiveCall> interfaceC3922i, ActiveCall activeCall, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            c cVar = new c(interfaceC4681b);
            cVar.f43104u = interfaceC3922i;
            cVar.f43105v = activeCall;
            return cVar.invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ul.d$d */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"R", "Ldv/i;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.ActiveCalls$special$$inlined$transform$1", m26366f = "ActiveCalls.kt", m26367l = {36}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class d extends AbstractC6016m implements Function2<InterfaceC3922i<? super ActiveCall>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f43106t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f43107u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC3920h f43108v;

        /* JADX INFO: renamed from: ul.d$d$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i<ActiveCall> f43109a;

            /* JADX INFO: renamed from: ul.d$d$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.ActiveCalls$special$$inlined$transform$1$1", m26366f = "ActiveCalls.kt", m26367l = {44}, m26368m = "emit", m26369v = 1)
            public static final class C14238a extends AbstractC6007d {

                /* JADX INFO: renamed from: A */
                public Object f43110A;

                /* JADX INFO: renamed from: B */
                public Object f43111B;

                /* JADX INFO: renamed from: C */
                public Object f43112C;

                /* JADX INFO: renamed from: D */
                public Object f43113D;

                /* JADX INFO: renamed from: E */
                public int f43114E;

                /* JADX INFO: renamed from: F */
                public int f43115F;

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f43116t;

                /* JADX INFO: renamed from: u */
                public int f43117u;

                /* JADX INFO: renamed from: w */
                public Object f43119w;

                /* JADX INFO: renamed from: x */
                public Object f43120x;

                /* JADX INFO: renamed from: y */
                public Object f43121y;

                /* JADX INFO: renamed from: z */
                public Object f43122z;

                public C14238a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f43116t = obj;
                    this.f43117u |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3922i interfaceC3922i) {
                this.f43109a = interfaceC3922i;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p087dv.InterfaceC3922i
            public final Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
                C14238a c14238a;
                Iterator it;
                InterfaceC3922i<ActiveCall> interfaceC3922i;
                int i10;
                Map map;
                Map map2;
                InterfaceC4681b interfaceC4681b2;
                Object obj;
                if (interfaceC4681b instanceof C14238a) {
                    c14238a = (C14238a) interfaceC4681b;
                    int i11 = c14238a.f43117u;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c14238a.f43117u = i11 - Integer.MIN_VALUE;
                    } else {
                        c14238a = new C14238a(interfaceC4681b);
                    }
                } else {
                    c14238a = new C14238a(interfaceC4681b);
                }
                Object obj2 = c14238a.f43116t;
                Object objM24843e = C5447c.m24843e();
                int i12 = c14238a.f43117u;
                if (i12 == 0) {
                    C13947o.m52701b(obj2);
                    InterfaceC3922i<ActiveCall> interfaceC3922i2 = this.f43109a;
                    Pair pair = (Pair) t8;
                    Map map3 = (Map) pair.m29998a();
                    Map map4 = (Map) pair.m29999b();
                    it = map4.values().iterator();
                    interfaceC3922i = interfaceC3922i2;
                    i10 = 0;
                    map = map3;
                    map2 = map4;
                    interfaceC4681b2 = c14238a;
                    obj = t8;
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i13 = c14238a.f43114E;
                    Iterator it2 = (Iterator) c14238a.f43111B;
                    map2 = (Map) c14238a.f43110A;
                    Map map5 = (Map) c14238a.f43122z;
                    InterfaceC3922i<ActiveCall> interfaceC3922i3 = (InterfaceC3922i) c14238a.f43121y;
                    InterfaceC4681b interfaceC4681b3 = (InterfaceC4681b) c14238a.f43120x;
                    Object obj3 = c14238a.f43119w;
                    C13947o.m52701b(obj2);
                    it = it2;
                    interfaceC4681b2 = interfaceC4681b3;
                    interfaceC3922i = interfaceC3922i3;
                    map = map5;
                    i10 = i13;
                    obj = (T) obj3;
                }
                while (it.hasNext()) {
                    ActiveCall activeCall = (ActiveCall) it.next();
                    ActiveCall activeCall2 = (ActiveCall) map.get(activeCall.getCallId());
                    int i14 = (activeCall2 != null && activeCall2.m45573n() && activeCall2.getRecord() == activeCall.getRecord()) ? 1 : 0;
                    if (!Intrinsics.m30301c(activeCall, activeCall2) && i14 == 0) {
                        c14238a.f43119w = C6015l.m26378a(obj);
                        c14238a.f43120x = C6015l.m26378a(interfaceC4681b2);
                        c14238a.f43121y = interfaceC3922i;
                        c14238a.f43122z = map;
                        c14238a.f43110A = C6015l.m26378a(map2);
                        c14238a.f43111B = it;
                        c14238a.f43112C = C6015l.m26378a(activeCall);
                        c14238a.f43113D = C6015l.m26378a(activeCall2);
                        c14238a.f43114E = i10;
                        c14238a.f43115F = i14;
                        c14238a.f43117u = 1;
                        if (interfaceC3922i.emit(activeCall, c14238a) == objM24843e) {
                            return objM24843e;
                        }
                    }
                }
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC3920h interfaceC3920h, InterfaceC4681b interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f43108v = interfaceC3920h;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            d dVar = new d(this.f43108v, interfaceC4681b);
            dVar.f43107u = obj;
            return dVar;
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f43106t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f43107u;
                InterfaceC3920h interfaceC3920h = this.f43108v;
                a aVar = new a(interfaceC3922i);
                this.f43107u = C6015l.m26378a(interfaceC3922i);
                this.f43106t = 1;
                if (interfaceC3920h.collect(aVar, this) == objM24843e) {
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
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super ActiveCall> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    static {
        InterfaceC3911c0<Map<String, ActiveCall>> interfaceC3911c0M20075a = C3941r0.m20075a(C7211k0.m30117j());
        state = interfaceC3911c0M20075a;
        lastRecord = new AtomicInteger();
        changes = C3924j.m20022w(new d(C3924j.m19988J(interfaceC3911c0M20075a, C13951s.m52708a(C7211k0.m30117j(), C7211k0.m30117j()), new a(null)), null));
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ ActiveCall m45576l(C11762d c11762d, String str, Long l10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            l10 = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        return c11762d.m45588k(str, l10, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public static /* synthetic */ ActiveCall m45577o(C11762d c11762d, String str, Function1 function1, Function1 function2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: ul.c
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(C11762d.m45578p((ActiveCall) obj2));
                }
            };
        }
        return c11762d.m45590n(str, function1, function2);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m45578p(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final ActiveCall m45579b(@NotNull ActiveCall call) {
        Map<String, ActiveCall> value;
        Map<String, ActiveCall> mapM30125r;
        boolean z10;
        Intrinsics.checkNotNullParameter(call, "call");
        InterfaceC3911c0<Map<String, ActiveCall>> interfaceC3911c0 = state;
        do {
            value = interfaceC3911c0.getValue();
            mapM30125r = value;
            ActiveCall activeCall = mapM30125r.get(call.getCallId());
            z10 = activeCall == null || activeCall.m45573n();
            if (z10) {
                mapM30125r = C7211k0.m30125r(mapM30125r, C13951s.m52708a(call.getCallId(), call));
            }
        } while (!interfaceC3911c0.mo19925h(value, mapM30125r));
        if (z10) {
            return call;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m45580c() {
        state.setValue(C7211k0.m30117j());
    }

    /* JADX INFO: renamed from: d */
    public final void m45581d(@NotNull ActiveCall call) {
        Map<String, ActiveCall> value;
        Map<String, ActiveCall> mapM30121n;
        Intrinsics.checkNotNullParameter(call, "call");
        InterfaceC3911c0<Map<String, ActiveCall>> interfaceC3911c0 = state;
        do {
            value = interfaceC3911c0.getValue();
            mapM30121n = value;
            ActiveCall activeCall = mapM30121n.get(call.getCallId());
            if (activeCall != null && activeCall.getRecord() == call.getRecord()) {
                mapM30121n = C7211k0.m30121n(mapM30121n, call.getCallId());
            }
        } while (!interfaceC3911c0.mo19925h(value, mapM30121n));
    }

    /* JADX INFO: renamed from: e */
    public final void m45582e(@NotNull String callId) {
        Map<String, ActiveCall> value;
        Map<String, ActiveCall> mapM30125r;
        Intrinsics.checkNotNullParameter(callId, "callId");
        InterfaceC3911c0<Map<String, ActiveCall>> interfaceC3911c0 = state;
        do {
            value = interfaceC3911c0.getValue();
            mapM30125r = value;
            ActiveCall activeCall = mapM30125r.get(callId);
            if (activeCall != null && activeCall.m45573n() && activeCall.getCallerAvatar() != null) {
                mapM30125r = C7211k0.m30125r(mapM30125r, C13951s.m52708a(callId, ActiveCall.m45560b(activeCall, null, 0, 0, null, null, null, null, 0, null, null, 767, null)));
            }
        } while (!interfaceC3911c0.mo19925h(value, mapM30125r));
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final ActiveCall m45583f(@NotNull String callId, @NotNull Function1<? super ActiveCall, ActiveCall> change) {
        Map<String, ActiveCall> value;
        Map<String, ActiveCall> mapM30125r;
        ActiveCall activeCallInvoke;
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(change, "change");
        InterfaceC3911c0<Map<String, ActiveCall>> interfaceC3911c0 = state;
        do {
            value = interfaceC3911c0.getValue();
            mapM30125r = value;
            ActiveCall activeCall = mapM30125r.get(callId);
            if (activeCall == null || activeCall.m45573n()) {
                activeCallInvoke = null;
            } else {
                activeCallInvoke = change.invoke(activeCall);
                if (!activeCallInvoke.m45573n()) {
                    throw new IllegalStateException(("end() must leave " + callId + " MISSED or ENDED").toString());
                }
                mapM30125r = C7211k0.m30125r(C7211k0.m30121n(mapM30125r, callId), C13951s.m52708a(callId, activeCallInvoke));
                Collection<ActiveCall> collectionValues = mapM30125r.values();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionValues) {
                    if (((ActiveCall) obj).m45573n()) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() > 32) {
                    mapM30125r = C7211k0.m30121n(mapM30125r, ((ActiveCall) CollectionsKt.m30033d0(arrayList)).getCallId());
                }
            }
        } while (!interfaceC3911c0.mo19925h(value, mapM30125r));
        return activeCallInvoke;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final InterfaceC3920h<ActiveCall> m45584g(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        return C3924j.m20012m(C3924j.m19999U(new b(state, callId), new c(null)));
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public final ActiveCall m45585h(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        ActiveCall activeCall = state.getValue().get(callId);
        if (activeCall == null || activeCall.m45573n()) {
            return null;
        }
        return activeCall;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final InterfaceC3920h<ActiveCall> m45586i() {
        return changes;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final ActiveCall m45587j(@NotNull String callId) {
        String str;
        ActiveCall activeCallM45576l;
        Intrinsics.checkNotNullParameter(callId, "callId");
        InterfaceC3911c0<Map<String, ActiveCall>> interfaceC3911c0 = state;
        while (true) {
            Map<String, ActiveCall> value = interfaceC3911c0.getValue();
            Map<String, ActiveCall> mapM30125r = value;
            ActiveCall activeCall = mapM30125r.get(callId);
            if (activeCall == null || activeCall.m45573n()) {
                activeCall = null;
            }
            if (activeCall == null) {
                str = callId;
                activeCallM45576l = m45576l(f43084a, str, null, null, 6, null);
            } else {
                str = callId;
                activeCallM45576l = activeCall;
            }
            if (activeCall == null) {
                mapM30125r = C7211k0.m30125r(mapM30125r, C13951s.m52708a(str, activeCallM45576l));
            }
            if (interfaceC3911c0.mo19925h(value, mapM30125r)) {
                break;
            }
            callId = str;
        }
        if (activeCallM45576l != null) {
            return activeCallM45576l;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final ActiveCall m45588k(@NotNull String callId, @Nullable Long callerUserId, @Nullable String callerName) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        return new ActiveCall(callId, m45589m(callId), lastRecord.incrementAndGet(), callerUserId, callerName, null, null, 0, null, null, 992, null);
    }

    /* JADX INFO: renamed from: m */
    public final int m45589m(String callId) {
        return ((callId.hashCode() & Integer.MAX_VALUE) % 1000000000) + 2000;
    }

    @Nullable
    /* JADX INFO: renamed from: n */
    public final ActiveCall m45590n(@NotNull String callId, @NotNull Function1<? super ActiveCall, Boolean> onlyIf, @NotNull Function1<? super ActiveCall, ActiveCall> change) {
        Map<String, ActiveCall> value;
        Map<String, ActiveCall> mapM30125r;
        ActiveCall activeCallInvoke;
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(onlyIf, "onlyIf");
        Intrinsics.checkNotNullParameter(change, "change");
        InterfaceC3911c0<Map<String, ActiveCall>> interfaceC3911c0 = state;
        do {
            value = interfaceC3911c0.getValue();
            mapM30125r = value;
            ActiveCall activeCall = mapM30125r.get(callId);
            if (activeCall == null || activeCall.m45573n() || !onlyIf.invoke(activeCall).booleanValue()) {
                activeCallInvoke = null;
            } else {
                activeCallInvoke = change.invoke(activeCall);
                mapM30125r = C7211k0.m30125r(mapM30125r, C13951s.m52708a(callId, activeCallInvoke));
            }
        } while (!interfaceC3911c0.mo19925h(value, mapM30125r));
        return activeCallInvoke;
    }
}
