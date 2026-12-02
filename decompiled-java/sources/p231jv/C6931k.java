package p231jv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6011h;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p019av.C1028r;
import p019av.InterfaceC0989i1;
import p019av.InterfaceC1001k3;
import p019av.InterfaceC1007m;
import p019av.InterfaceC1012n;
import p140fu.C5446b;
import p140fu.C5447c;
import p157gv.AbstractC6020b0;
import p369pu.InterfaceC10125n;
import p579y1.C13017b;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jv.k */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001!B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u000e\u0018\u00010\u0015R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\u0018\u0010\nJ!\u0010\u001a\u001a\u00020\f2\u0010\u0010\u0019\u001a\f0\u0015R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00028\u0000H\u0091@¢\u0006\u0004\b\u001c\u0010\nJ2\u0010!\u001a\u00020\f*\u00020\u001d2\u001c\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001eH\u0096\u0002¢\u0006\u0004\b!\u0010\"JD\u0010&\u001a\u00020\f\"\u0004\b\u0001\u0010#*\b\u0012\u0004\u0012\u00028\u00010$2\"\u0010 \u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00040%H\u0096\u0002¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\f*\f0\u0015R\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010)\u001a\u00020(H\u0001¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J#\u00103\u001a\u00020\f2\n\u00101\u001a\u0006\u0012\u0002\b\u0003002\u0006\u00102\u001a\u00020\u0012H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b5\u0010\u000eJ!\u00107\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\u00042\b\u00106\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u0002092\u0006\u0010\u000b\u001a\u00020\u00042\b\u00106\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b:\u0010;J\u0019\u0010>\u001a\u00020\f2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010@\u001a\u0004\bA\u0010BR(\u0010E\u001a\u0014\u0012\u000e\u0012\f0\u0015R\b\u0012\u0004\u0012\u00028\u00000\u0000\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010FR\u0016\u0010I\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010HR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010FR\u0014\u0010L\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0011\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00040M8\u0002X\u0082\u0004¨\u0006O"}, m29992d2 = {"Ljv/k;", "R", "Lav/m;", "Ljv/d;", BuildConfig.FLAVOR, "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "q", "(Leu/b;)Ljava/lang/Object;", "clauseObject", BuildConfig.FLAVOR, "k", "(Ljava/lang/Object;)V", "z", "w", "internalResult", BuildConfig.FLAVOR, "y", "(Ljava/lang/Object;Ljava/lang/Object;)I", "Ljv/k$a;", "r", "(Ljava/lang/Object;)Ljv/k$a;", "m", "selectedClause", "l", "(Ljv/k$a;)V", "o", "Ljv/f;", "Lkotlin/Function1;", "Leu/b;", "block", "a", "(Ljv/f;Lkotlin/jvm/functions/Function1;)V", "Q", "Ljv/h;", "Lkotlin/Function2;", "b", "(Ljv/h;Lkotlin/jvm/functions/Function2;)V", BuildConfig.FLAVOR, "reregister", "u", "(Ljv/k$a;Z)V", "Lav/i1;", "disposableHandle", "n", "(Lav/i1;)V", "Lgv/b0;", "segment", "index", "c", "(Lgv/b0;I)V", "e", "result", "f", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Ljv/o;", "x", "(Ljava/lang/Object;Ljava/lang/Object;)Ljv/o;", BuildConfig.FLAVOR, "cause", "d", "(Ljava/lang/Throwable;)V", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", BuildConfig.FLAVOR, "Ljava/util/List;", "clauses", "Ljava/lang/Object;", "disposableHandleOrSegment", "I", "indexInSegment", "t", "()Z", "isSelected", "Lkotlinx/atomicfu/AtomicRef;", "state", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C6931k<R> implements InterfaceC1007m, InterfaceC6924d<R>, InterfaceC6932l, InterfaceC1001k3 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f27332f = AtomicReferenceFieldUpdater.newUpdater(C6931k.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Object disposableHandleOrSegment;
    private volatile /* synthetic */ Object state$volatile = C6933m.f27352b;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public List<C6931k<R>.a> clauses = new ArrayList(2);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int indexInSegment = -1;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Object internalResult = C6933m.f27355e;

    /* JADX INFO: renamed from: jv.k$a */
    @Metadata(m29991d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001B¿\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012(\u0010\u0007\u001a$\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006\u0012(\u0010\t\u001a$\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u000b\u001a\u00020\u0001\u0012H\u0010\u000f\u001aD\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003\u0018\u00010\u0003j\u0004\u0018\u0001`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00028\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b \u0010!R\u0014\u0010\u0002\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\"R6\u0010\u0007\u001a$\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#R6\u0010\t\u001a$\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010#R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0014\u0010\u000b\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\"RV\u0010\u000f\u001aD\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003\u0018\u00010\u0003j\u0004\u0018\u0001`\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b%\u0010\"R\u0016\u0010*\u001a\u00020'8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m29992d2 = {"Ljv/k$a;", BuildConfig.FLAVOR, "clauseObject", "Lkotlin/Function3;", "Ljv/l;", BuildConfig.FLAVOR, "Lkotlinx/coroutines/selects/RegistrationFunction;", "regFunc", "Lkotlinx/coroutines/selects/ProcessResultFunction;", "processResFunc", "param", "block", BuildConfig.FLAVOR, "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "onCancellationConstructor", "<init>", "(Ljv/k;Ljava/lang/Object;Lpu/n;Lpu/n;Ljava/lang/Object;Ljava/lang/Object;Lpu/n;)V", "Ljv/k;", "select", BuildConfig.FLAVOR, "e", "(Ljv/k;)Z", "result", "d", "(Ljava/lang/Object;)Ljava/lang/Object;", "argument", "c", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "b", "()V", "internalResult", "a", "(Ljv/l;Ljava/lang/Object;)Lpu/n;", "Ljava/lang/Object;", "Lpu/n;", "f", "g", "disposableHandleOrSegment", BuildConfig.FLAVOR, "h", "I", "indexInSegment", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Object clauseObject;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC10125n<Object, InterfaceC6932l<?>, Object, Unit> regFunc;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC10125n<Object, Object, Object, Object> processResFunc;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final Object param;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final Object block;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        public final InterfaceC10125n<InterfaceC6932l<?>, Object, Object, InterfaceC10125n<Throwable, Object, CoroutineContext, Unit>> onCancellationConstructor;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        public Object disposableHandleOrSegment;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public int indexInSegment = -1;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull Object obj, @NotNull InterfaceC10125n<Object, ? super InterfaceC6932l<?>, Object, Unit> interfaceC10125n, @Nullable InterfaceC10125n<Object, Object, Object, ? extends Object> interfaceC10125n2, @NotNull Object obj2, @Nullable Object obj3, InterfaceC10125n<? super InterfaceC6932l<?>, Object, Object, ? extends InterfaceC10125n<? super Throwable, Object, ? super CoroutineContext, Unit>> interfaceC10125n3) {
            this.clauseObject = obj;
            this.regFunc = interfaceC10125n;
            this.processResFunc = interfaceC10125n2;
            this.param = obj2;
            this.block = obj3;
            this.onCancellationConstructor = interfaceC10125n3;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final InterfaceC10125n<Throwable, Object, CoroutineContext, Unit> m29073a(@NotNull InterfaceC6932l<?> select, @Nullable Object internalResult) {
            InterfaceC10125n<InterfaceC6932l<?>, Object, Object, InterfaceC10125n<Throwable, Object, CoroutineContext, Unit>> interfaceC10125n = this.onCancellationConstructor;
            if (interfaceC10125n != null) {
                return interfaceC10125n.invoke(select, this.param, internalResult);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final void m29074b() {
            Object obj = this.disposableHandleOrSegment;
            C6931k<R> c6931k = C6931k.this;
            if (obj instanceof AbstractC6020b0) {
                ((AbstractC6020b0) obj).mo18524s(this.indexInSegment, null, c6931k.getContext());
                return;
            }
            InterfaceC0989i1 interfaceC0989i1 = obj instanceof InterfaceC0989i1 ? (InterfaceC0989i1) obj : null;
            if (interfaceC0989i1 != null) {
                interfaceC0989i1.mo5685a();
            }
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final Object m29075c(@Nullable Object obj, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
            Object obj2 = this.block;
            if (this.param == C6933m.m29086i()) {
                Intrinsics.m30302d(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
                return ((Function1) obj2).invoke(interfaceC4681b);
            }
            Intrinsics.m30302d(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((Function2) obj2).invoke(obj, interfaceC4681b);
        }

        @Nullable
        /* JADX INFO: renamed from: d */
        public final Object m29076d(@Nullable Object result) {
            return this.processResFunc.invoke(this.clauseObject, this.param, result);
        }

        /* JADX INFO: renamed from: e */
        public final boolean m29077e(@NotNull C6931k<R> select) {
            this.regFunc.invoke(this.clauseObject, select, this.param);
            return select.internalResult == C6933m.f27355e;
        }
    }

    /* JADX INFO: renamed from: jv.k$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.selects.SelectImplementation", m26366f = "Select.kt", m26367l = {453, 456}, m26368m = "doSelectSuspend")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f27347t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f27348u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C6931k<R> f27349v;

        /* JADX INFO: renamed from: w */
        public int f27350w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C6931k<R> c6931k, InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
            this.f27349v = c6931k;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f27348u = obj;
            this.f27350w |= Integer.MIN_VALUE;
            return this.f27349v.m29066q(this);
        }
    }

    public C6931k(@NotNull CoroutineContext coroutineContext) {
        this.context = coroutineContext;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ <R> Object m29055p(C6931k<R> c6931k, InterfaceC4681b<? super R> interfaceC4681b) {
        return c6931k.m29057t() ? c6931k.m29063m(interfaceC4681b) : c6931k.m29066q(interfaceC4681b);
    }

    /* JADX INFO: renamed from: t */
    private final boolean m29057t() {
        return f27332f.get(this) instanceof a;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m29058v(C6931k c6931k, a aVar, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        c6931k.m29068u(aVar, z10);
    }

    @Override // p231jv.InterfaceC6924d
    /* JADX INFO: renamed from: a */
    public void mo29042a(@NotNull InterfaceC6926f interfaceC6926f, @NotNull Function1<? super InterfaceC4681b<? super R>, ? extends Object> function1) {
        m29058v(this, new a(interfaceC6926f.getClauseObject(), interfaceC6926f.mo29047a(), interfaceC6926f.mo29049c(), C6933m.m29086i(), function1, interfaceC6926f.mo29048b()), false, 1, null);
    }

    @Override // p231jv.InterfaceC6924d
    /* JADX INFO: renamed from: b */
    public <Q> void mo29043b(@NotNull InterfaceC6928h<? extends Q> interfaceC6928h, @NotNull Function2<? super Q, ? super InterfaceC4681b<? super R>, ? extends Object> function2) {
        m29058v(this, new a(interfaceC6928h.getClauseObject(), interfaceC6928h.mo29047a(), interfaceC6928h.mo29049c(), null, function2, interfaceC6928h.mo29048b()), false, 1, null);
    }

    @Override // p019av.InterfaceC1001k3
    /* JADX INFO: renamed from: c */
    public void mo5814c(@NotNull AbstractC6020b0<?> segment, int index) {
        this.disposableHandleOrSegment = segment;
        this.indexInSegment = index;
    }

    @Override // p019av.InterfaceC1007m
    /* JADX INFO: renamed from: d */
    public void mo5640d(@Nullable Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27332f;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == C6933m.f27353c) {
                return;
            }
        } while (!C13017b.m49676a(atomicReferenceFieldUpdater, this, obj, C6933m.f27354d));
        List<C6931k<R>.a> list = this.clauses;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((a) it.next()).m29074b();
        }
        this.internalResult = C6933m.f27355e;
        this.clauses = null;
    }

    @Override // p231jv.InterfaceC6932l
    /* JADX INFO: renamed from: e */
    public void mo29059e(@Nullable Object internalResult) {
        this.internalResult = internalResult;
    }

    @Override // p231jv.InterfaceC6932l
    /* JADX INFO: renamed from: f */
    public boolean mo29060f(@NotNull Object clauseObject, @Nullable Object result) {
        return m29071y(clauseObject, result) == 0;
    }

    @Override // p231jv.InterfaceC6932l
    @NotNull
    public CoroutineContext getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: k */
    public final void m29061k(Object clauseObject) {
        List<C6931k<R>.a> list = this.clauses;
        Intrinsics.checkNotNull(list);
        List<C6931k<R>.a> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((a) it.next()).clauseObject == clauseObject) {
                throw new IllegalStateException(("Cannot use select clauses on the same object: " + clauseObject).toString());
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m29062l(C6931k<R>.a selectedClause) {
        List<C6931k<R>.a> list = this.clauses;
        if (list == null) {
            return;
        }
        for (C6931k<R>.a aVar : list) {
            if (aVar != selectedClause) {
                aVar.m29074b();
            }
        }
        f27332f.set(this, C6933m.f27353c);
        this.internalResult = C6933m.f27355e;
        this.clauses = null;
    }

    /* JADX INFO: renamed from: m */
    public final Object m29063m(InterfaceC4681b<? super R> interfaceC4681b) {
        Object obj = f27332f.get(this);
        Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        C6931k<R>.a aVar = (a) obj;
        Object obj2 = this.internalResult;
        m29062l(aVar);
        return aVar.m29075c(aVar.m29076d(obj2), interfaceC4681b);
    }

    /* JADX INFO: renamed from: n */
    public void m29064n(@NotNull InterfaceC0989i1 disposableHandle) {
        this.disposableHandleOrSegment = disposableHandle;
    }

    @Nullable
    /* JADX INFO: renamed from: o */
    public Object m29065o(@NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        return m29055p(this, interfaceC4681b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public final Object m29066q(InterfaceC4681b<? super R> interfaceC4681b) {
        b bVar;
        C6931k c6931k;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f27350w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f27350w = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, interfaceC4681b);
            }
        } else {
            bVar = new b(this, interfaceC4681b);
        }
        Object obj = bVar.f27348u;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f27350w;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            bVar.f27347t = this;
            bVar.f27350w = 1;
            if (m29072z(bVar) != objM24843e) {
                c6931k = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return obj;
        }
        C6931k c6931k2 = (C6931k) bVar.f27347t;
        C13947o.m52701b(obj);
        c6931k = c6931k2;
        bVar.f27347t = null;
        bVar.f27350w = 2;
        Object objM29063m = c6931k.m29063m(bVar);
        return objM29063m == objM24843e ? objM24843e : objM29063m;
    }

    /* JADX INFO: renamed from: r */
    public final C6931k<R>.a m29067r(Object clauseObject) {
        List<C6931k<R>.a> list = this.clauses;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (((a) obj2).clauseObject == clauseObject) {
                obj = obj2;
                break;
            }
        }
        C6931k<R>.a aVar = (a) obj;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Clause with object " + clauseObject + " is not found").toString());
    }

    /* JADX INFO: renamed from: u */
    public final void m29068u(@NotNull C6931k<R>.a aVar, boolean z10) {
        if (f27332f.get(this) instanceof a) {
            return;
        }
        if (!z10) {
            m29061k(aVar.clauseObject);
        }
        if (!aVar.m29077e(this)) {
            f27332f.set(this, aVar);
            return;
        }
        if (!z10) {
            List<C6931k<R>.a> list = this.clauses;
            Intrinsics.checkNotNull(list);
            list.add(aVar);
        }
        aVar.disposableHandleOrSegment = this.disposableHandleOrSegment;
        aVar.indexInSegment = this.indexInSegment;
        this.disposableHandleOrSegment = null;
        this.indexInSegment = -1;
    }

    /* JADX INFO: renamed from: w */
    public final void m29069w(Object clauseObject) {
        C6931k<R>.a aVarM29067r = m29067r(clauseObject);
        Intrinsics.checkNotNull(aVarM29067r);
        aVarM29067r.disposableHandleOrSegment = null;
        aVarM29067r.indexInSegment = -1;
        m29068u(aVarM29067r, true);
    }

    @NotNull
    /* JADX INFO: renamed from: x */
    public final EnumC6935o m29070x(@NotNull Object clauseObject, @Nullable Object result) {
        return C6933m.m29078a(m29071y(clauseObject, result));
    }

    /* JADX INFO: renamed from: y */
    public final int m29071y(Object clauseObject, Object internalResult) {
        while (true) {
            Object obj = f27332f.get(this);
            if (obj instanceof InterfaceC1012n) {
                C6931k<R>.a aVarM29067r = m29067r(clauseObject);
                if (aVarM29067r == null) {
                    continue;
                } else {
                    InterfaceC10125n<Throwable, Object, CoroutineContext, Unit> interfaceC10125nM29073a = aVarM29067r.m29073a(this, internalResult);
                    if (C13017b.m49676a(f27332f, this, obj, aVarM29067r)) {
                        this.internalResult = internalResult;
                        if (C6933m.m29087j((InterfaceC1012n) obj, interfaceC10125nM29073a)) {
                            return 0;
                        }
                        this.internalResult = C6933m.f27355e;
                        return 2;
                    }
                }
            } else {
                if (Intrinsics.m30301c(obj, C6933m.f27353c) || (obj instanceof a)) {
                    return 3;
                }
                if (Intrinsics.m30301c(obj, C6933m.f27354d)) {
                    return 2;
                }
                if (Intrinsics.m30301c(obj, C6933m.f27352b)) {
                    if (C13017b.m49676a(f27332f, this, obj, C7218o.m30201d(clauseObject))) {
                        return 1;
                    }
                } else {
                    if (!(obj instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj).toString());
                    }
                    if (C13017b.m49676a(f27332f, this, obj, CollectionsKt.m30053x0((Collection) obj, clauseObject))) {
                        return 1;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final Object m29072z(InterfaceC4681b<? super Unit> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27332f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == C6933m.f27352b) {
                if (C13017b.m49676a(f27332f, this, obj, c1020p)) {
                    C1028r.m5927c(c1020p, this);
                    break;
                }
            } else {
                if (!(obj instanceof List)) {
                    if (obj instanceof a) {
                        c1020p.mo5835C(Unit.f28062a, ((a) obj).m29073a(this, this.internalResult));
                        break;
                    }
                    throw new IllegalStateException(("unexpected state: " + obj).toString());
                }
                if (C13017b.m49676a(f27332f, this, obj, C6933m.f27352b)) {
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        m29069w(it.next());
                    }
                }
            }
        }
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y == C5447c.m24843e() ? objM5908y : Unit.f28062a;
    }
}
