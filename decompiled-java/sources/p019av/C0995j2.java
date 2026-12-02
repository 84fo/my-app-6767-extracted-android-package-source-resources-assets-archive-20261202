package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6014k;
import gu.C6011h;
import gu.InterfaceC6009f;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5446b;
import p140fu.C5447c;
import p157gv.C6047p;
import p579y1.C13017b;
import p605yu.AbstractC13414h;
import p605yu.C13415i;
import p634zt.C13927a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.sequences.Sequence;

/* JADX INFO: renamed from: av.j2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0005i\u0098\u0001ª\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u0014*\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010!J\u0019\u0010&\u001a\u00020%2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b4\u00105J\u001b\u00106\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b6\u00103J\u0019\u00107\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\u0017H\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b9\u0010:J%\u0010;\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b;\u0010<J#\u0010=\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b=\u0010>J*\u0010A\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010@\u001a\u00020?2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082\u0010¢\u0006\u0004\bA\u0010BJ)\u0010D\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010C\u001a\u00020?2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u0004\u0018\u00010?*\u00020FH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020I2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bJ\u0010KJ\u0012\u0010L\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\bL\u00101J\u0019\u0010N\u001a\u00020\u00142\b\u0010M\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\u0004¢\u0006\u0004\bP\u0010/J\u000f\u0010Q\u001a\u00020\u0014H\u0014¢\u0006\u0004\bQ\u0010RJ\u0011\u0010U\u001a\u00060Sj\u0002`T¢\u0006\u0004\bU\u0010VJ#\u0010X\u001a\u00060Sj\u0002`T*\u00020\u000f2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010IH\u0004¢\u0006\u0004\bX\u0010YJ'\u0010^\u001a\u00020]2\u0018\u0010\\\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140Zj\u0002`[¢\u0006\u0004\b^\u0010_J7\u0010b\u001a\u00020]2\u0006\u0010`\u001a\u00020\u00042\u0006\u0010a\u001a\u00020\u00042\u0018\u0010\\\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140Zj\u0002`[¢\u0006\u0004\bb\u0010cJ\u001f\u0010e\u001a\u00020]2\u0006\u0010a\u001a\u00020\u00042\u0006\u0010d\u001a\u00020+H\u0000¢\u0006\u0004\be\u0010fJ\u0010\u0010g\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bg\u00101J\u0017\u0010h\u001a\u00020\u00142\u0006\u0010d\u001a\u00020+H\u0000¢\u0006\u0004\bh\u0010-J\u001f\u0010i\u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0018\u00010Sj\u0004\u0018\u0001`TH\u0016¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020IH\u0014¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bm\u0010nJ\u0015\u0010p\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u0003¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\br\u0010#J\u0017\u0010s\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bs\u0010#J\u0019\u0010t\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bt\u0010uJ\u0013\u0010v\u001a\u00060Sj\u0002`TH\u0016¢\u0006\u0004\bv\u0010VJ\u0019\u0010w\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bw\u0010uJ\u001b\u0010x\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bx\u00103J\u0015\u0010z\u001a\u00020y2\u0006\u0010@\u001a\u00020\u0002¢\u0006\u0004\bz\u0010{J\u0017\u0010}\u001a\u00020\u00142\u0006\u0010|\u001a\u00020\u000fH\u0010¢\u0006\u0004\b}\u0010nJ\u0019\u0010~\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b~\u0010nJ\u0017\u0010\u007f\u001a\u00020\u00042\u0006\u0010|\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u007f\u0010#J\u001c\u0010\u0080\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0082\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0082\u0001\u0010\u0081\u0001J\u0011\u0010\u0083\u0001\u001a\u00020IH\u0016¢\u0006\u0005\b\u0083\u0001\u0010lJ\u0011\u0010\u0084\u0001\u001a\u00020IH\u0007¢\u0006\u0005\b\u0084\u0001\u0010lJ\u0011\u0010\u0085\u0001\u001a\u00020IH\u0010¢\u0006\u0005\b\u0085\u0001\u0010lJ\u0014\u0010\u0086\u0001\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0014\u0010\u0088\u0001\u001a\u0004\u0018\u00010\nH\u0084@¢\u0006\u0005\b\u0088\u0001\u00101R\u001e\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u00105R\u0019\u0010\u008e\u0001\u001a\u0007\u0012\u0002\b\u00030\u008b\u00018F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R.\u0010\u0094\u0001\u001a\u0004\u0018\u00010y2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010y8@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010M\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0087\u0001R\u0016\u0010\u0099\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010/R\u0013\u0010\u009b\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010/R\u0013\u0010\u009c\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010/R\u0016\u0010\u009e\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010/R\u001b\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010\u009f\u00018F¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001R\u0016\u0010¤\u0001\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010/R\u0016\u0010¦\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010/R\u0015\u0010¨\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\n0§\u00018\u0002X\u0082\u0004R\u0015\u0010©\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010y0§\u00018\u0002X\u0082\u0004¨\u0006«\u0001"}, m29992d2 = {"Lav/j2;", "Lav/d2;", "Lav/w;", "Lav/s2;", BuildConfig.FLAVOR, "active", "<init>", "(Z)V", "Lav/j2$c;", "state", BuildConfig.FLAVOR, "proposedUpdate", "c0", "(Lav/j2$c;Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "exceptions", "f0", "(Lav/j2$c;Ljava/util/List;)Ljava/lang/Throwable;", "rootCause", BuildConfig.FLAVOR, "O", "(Ljava/lang/Throwable;Ljava/util/List;)V", "Lav/y1;", "update", "O0", "(Lav/y1;Ljava/lang/Object;)Z", "Z", "(Lav/y1;Ljava/lang/Object;)V", "Lav/o2;", "list", "cause", "A0", "(Lav/o2;Ljava/lang/Throwable;)V", "W", "(Ljava/lang/Throwable;)Z", "B0", BuildConfig.FLAVOR, "J0", "(Ljava/lang/Object;)I", "Lav/l1;", "F0", "(Lav/l1;)V", "Lav/i2;", "G0", "(Lav/i2;)V", "t0", "()Z", "u0", "(Leu/b;)Ljava/lang/Object;", "V", "(Ljava/lang/Object;)Ljava/lang/Object;", "b0", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "v0", "i0", "(Lav/y1;)Lav/o2;", "P0", "(Lav/y1;Ljava/lang/Throwable;)Z", "Q0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "R0", "(Lav/y1;Ljava/lang/Object;)Ljava/lang/Object;", "Lav/v;", "child", "S0", "(Lav/j2$c;Lav/v;Ljava/lang/Object;)Z", "lastChild", "a0", "(Lav/j2$c;Lav/v;Ljava/lang/Object;)V", "Lgv/p;", "z0", "(Lgv/p;)Lav/v;", BuildConfig.FLAVOR, "K0", "(Ljava/lang/Object;)Ljava/lang/String;", "R", "parent", "q0", "(Lav/d2;)V", "start", "E0", "()V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "k", "()Ljava/util/concurrent/CancellationException;", "message", "L0", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lav/i1;", "o", "(Lkotlin/jvm/functions/Function1;)Lav/i1;", "onCancelling", "invokeImmediately", "h", "(ZZLkotlin/jvm/functions/Function1;)Lav/i1;", "node", "r0", "(ZLav/i2;)Lav/i1;", "z", "H0", "c", "(Ljava/util/concurrent/CancellationException;)V", "X", "()Ljava/lang/String;", "U", "(Ljava/lang/Throwable;)V", "parentJob", "u", "(Lav/s2;)V", "Y", "S", "T", "(Ljava/lang/Object;)Z", "w", "w0", "x0", "Lav/u;", "E", "(Lav/w;)Lav/u;", "exception", "p0", "C0", "o0", "D0", "(Ljava/lang/Object;)V", "P", "toString", "N0", "y0", "d0", "()Ljava/lang/Object;", "Q", "e0", "exceptionOrNull", "Lkotlin/coroutines/CoroutineContext$b;", "getKey", "()Lkotlin/coroutines/CoroutineContext$b;", "key", "value", "k0", "()Lav/u;", "I0", "(Lav/u;)V", "parentHandle", "j0", "()Lav/d2;", "l0", "b", "isActive", "d", "isCompleted", "isCancelled", "h0", "onCancelComplete", "Lkotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "children", "s0", "isScopedCoroutine", "g0", "handlesException", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "a", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C0995j2 implements InterfaceC0965d2, InterfaceC1048w, InterfaceC1035s2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4365a = AtomicReferenceFieldUpdater.newUpdater(C0995j2.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4366b = AtomicReferenceFieldUpdater.newUpdater(C0995j2.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: av.j2$a */
    @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lav/j2$a;", "T", "Lav/p;", "Leu/b;", "delegate", "Lav/j2;", "job", "<init>", "(Leu/b;Lav/j2;)V", "Lav/d2;", "parent", BuildConfig.FLAVOR, "w", "(Lav/d2;)Ljava/lang/Throwable;", BuildConfig.FLAVOR, "O", "()Ljava/lang/String;", "i", "Lav/j2;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a<T> extends C1020p<T> {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final C0995j2 job;

        public a(@NotNull InterfaceC4681b<? super T> interfaceC4681b, @NotNull C0995j2 c0995j2) {
            super(interfaceC4681b, 1);
            this.job = c0995j2;
        }

        @Override // p019av.C1020p
        @NotNull
        /* JADX INFO: renamed from: O */
        public String mo5784O() {
            return "AwaitContinuation";
        }

        @Override // p019av.C1020p
        @NotNull
        /* JADX INFO: renamed from: w */
        public Throwable mo5785w(@NotNull InterfaceC0965d2 parent) {
            Throwable thM5792f;
            Object objM5772l0 = this.job.m5772l0();
            if (!(objM5772l0 instanceof c) || (thM5792f = ((c) objM5772l0).m5792f()) == null) {
                return objM5772l0 instanceof C0958c0 ? ((C0958c0) objM5772l0).cause : parent.mo5618k();
            }
            return thM5792f;
        }
    }

    /* JADX INFO: renamed from: av.j2$b */
    @Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m29992d2 = {"Lav/j2$b;", "Lav/i2;", "Lav/j2;", "parent", "Lav/j2$c;", "state", "Lav/v;", "child", BuildConfig.FLAVOR, "proposedUpdate", "<init>", "(Lav/j2;Lav/j2$c;Lav/v;Ljava/lang/Object;)V", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "x", "(Ljava/lang/Throwable;)V", "e", "Lav/j2;", "f", "Lav/j2$c;", "g", "Lav/v;", "h", "Ljava/lang/Object;", BuildConfig.FLAVOR, "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b extends AbstractC0990i2 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final C0995j2 parent;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final c state;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final C1044v child;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        public final Object proposedUpdate;

        public b(@NotNull C0995j2 c0995j2, @NotNull c cVar, @NotNull C1044v c1044v, @Nullable Object obj) {
            this.parent = c0995j2;
            this.state = cVar;
            this.child = c1044v;
            this.proposedUpdate = obj;
        }

        @Override // p019av.AbstractC0990i2
        /* JADX INFO: renamed from: w */
        public boolean mo5592w() {
            return false;
        }

        @Override // p019av.AbstractC0990i2
        /* JADX INFO: renamed from: x */
        public void mo5593x(@Nullable Throwable cause) {
            this.parent.m5763a0(this.state, this.child, this.proposedUpdate);
        }
    }

    /* JADX INFO: renamed from: av.j2$c */
    @Metadata(m29991d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0017j\b\u0012\u0004\u0012\u00020\b`\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u0013R\u0011\u0010'\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b&\u0010 R\u0011\u0010)\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b(\u0010 R\u0014\u0010+\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010 R(\u00100\u001a\u0004\u0018\u00010\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u000b\u00102\u001a\u0002018\u0002X\u0082\u0004R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b038\u0002X\u0082\u0004R\u0013\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001038\u0002X\u0082\u0004¨\u00066"}, m29992d2 = {"Lav/j2$c;", BuildConfig.FLAVOR, "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lav/y1;", "Lav/o2;", "list", BuildConfig.FLAVOR, "isCompleting", BuildConfig.FLAVOR, "rootCause", "<init>", "(Lav/o2;ZLjava/lang/Throwable;)V", "proposedException", BuildConfig.FLAVOR, "m", "(Ljava/lang/Throwable;)Ljava/util/List;", "exception", BuildConfig.FLAVOR, "a", "(Ljava/lang/Throwable;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "()Ljava/util/ArrayList;", "Lav/o2;", "d", "()Lav/o2;", "value", "k", "()Z", "n", "(Z)V", "f", "()Ljava/lang/Throwable;", "p", "l", "isSealed", "j", "isCancelling", "b", "isActive", "e", "()Ljava/lang/Object;", "o", "(Ljava/lang/Object;)V", "exceptionsHolder", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleting", "Lkotlinx/atomicfu/AtomicRef;", "_rootCause", "_exceptionsHolder", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class c implements InterfaceC1058y1 {

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f4372b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f4373c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f4374d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C1019o2 list;

        public c(@NotNull C1019o2 c1019o2, boolean z10, @Nullable Throwable th2) {
            this.list = c1019o2;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th2;
        }

        /* JADX INFO: renamed from: a */
        public final void m5789a(@NotNull Throwable exception) {
            Throwable thM5792f = m5792f();
            if (thM5792f == null) {
                m5799p(exception);
                return;
            }
            if (exception == thM5792f) {
                return;
            }
            Object objM5791e = m5791e();
            if (objM5791e == null) {
                m5798o(exception);
                return;
            }
            if (objM5791e instanceof Throwable) {
                if (exception == objM5791e) {
                    return;
                }
                ArrayList<Throwable> arrayListM5790c = m5790c();
                arrayListM5790c.add(objM5791e);
                arrayListM5790c.add(exception);
                m5798o(arrayListM5790c);
                return;
            }
            if (objM5791e instanceof ArrayList) {
                ((ArrayList) objM5791e).add(exception);
                return;
            }
            throw new IllegalStateException(("State is " + objM5791e).toString());
        }

        @Override // p019av.InterfaceC1058y1
        /* JADX INFO: renamed from: b */
        public boolean getIsActive() {
            return m5792f() == null;
        }

        /* JADX INFO: renamed from: c */
        public final ArrayList<Throwable> m5790c() {
            return new ArrayList<>(4);
        }

        @Override // p019av.InterfaceC1058y1
        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public C1019o2 getList() {
            return this.list;
        }

        /* JADX INFO: renamed from: e */
        public final Object m5791e() {
            return f4374d.get(this);
        }

        @Nullable
        /* JADX INFO: renamed from: f */
        public final Throwable m5792f() {
            return (Throwable) f4373c.get(this);
        }

        /* JADX INFO: renamed from: j */
        public final boolean m5793j() {
            return m5792f() != null;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m5794k() {
            return f4372b.get(this) == 1;
        }

        /* JADX INFO: renamed from: l */
        public final boolean m5795l() {
            return m5791e() == C1000k2.f4387e;
        }

        @NotNull
        /* JADX INFO: renamed from: m */
        public final List<Throwable> m5796m(@Nullable Throwable proposedException) {
            ArrayList<Throwable> arrayListM5790c;
            Object objM5791e = m5791e();
            if (objM5791e == null) {
                arrayListM5790c = m5790c();
            } else if (objM5791e instanceof Throwable) {
                ArrayList<Throwable> arrayListM5790c2 = m5790c();
                arrayListM5790c2.add(objM5791e);
                arrayListM5790c = arrayListM5790c2;
            } else {
                if (!(objM5791e instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objM5791e).toString());
                }
                arrayListM5790c = (ArrayList) objM5791e;
            }
            Throwable thM5792f = m5792f();
            if (thM5792f != null) {
                arrayListM5790c.add(0, thM5792f);
            }
            if (proposedException != null && !Intrinsics.m30301c(proposedException, thM5792f)) {
                arrayListM5790c.add(proposedException);
            }
            m5798o(C1000k2.f4387e);
            return arrayListM5790c;
        }

        /* JADX INFO: renamed from: n */
        public final void m5797n(boolean z10) {
            f4372b.set(this, z10 ? 1 : 0);
        }

        /* JADX INFO: renamed from: o */
        public final void m5798o(Object obj) {
            f4374d.set(this, obj);
        }

        /* JADX INFO: renamed from: p */
        public final void m5799p(@Nullable Throwable th2) {
            f4373c.set(this, th2);
        }

        @NotNull
        public String toString() {
            return "Finishing[cancelling=" + m5793j() + ", completing=" + m5794k() + ", rootCause=" + m5792f() + ", exceptions=" + m5791e() + ", list=" + getList() + ']';
        }
    }

    /* JADX INFO: renamed from: av.j2$d */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lyu/h;", "Lav/d2;", BuildConfig.FLAVOR, "<anonymous>", "(Lyu/h;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.JobSupport$children$1", m26366f = "JobSupport.kt", m26367l = {1003, 1005}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6014k implements Function2<AbstractC13414h<? super InterfaceC0965d2>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: u */
        public Object f4376u;

        /* JADX INFO: renamed from: v */
        public Object f4377v;

        /* JADX INFO: renamed from: w */
        public int f4378w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f4379x;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            d dVar = C0995j2.this.new d(interfaceC4681b);
            dVar.f4379x = obj;
            return dVar;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0069  */
        /* JADX WARN: Code duplicated, block: B:24:0x006d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006b -> B:27:0x0081). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:27:0x0081). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r5.f4378w
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r5.f4377v
                gv.p r1 = (p157gv.C6047p) r1
                java.lang.Object r3 = r5.f4376u
                gv.o r3 = (p157gv.C6045o) r3
                java.lang.Object r4 = r5.f4379x
                yu.h r4 = (p605yu.AbstractC13414h) r4
                p634zt.C13947o.m52701b(r6)
                goto L81
            L1e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L26:
                p634zt.C13947o.m52701b(r6)
                goto L86
            L2a:
                p634zt.C13947o.m52701b(r6)
                java.lang.Object r6 = r5.f4379x
                yu.h r6 = (p605yu.AbstractC13414h) r6
                av.j2 r1 = p019av.C0995j2.this
                java.lang.Object r1 = r1.m5772l0()
                boolean r4 = r1 instanceof p019av.C1044v
                if (r4 == 0) goto L48
                av.v r1 = (p019av.C1044v) r1
                av.w r1 = r1.childJob
                r5.f4378w = r3
                java.lang.Object r6 = r6.mo51100a(r1, r5)
                if (r6 != r0) goto L86
                goto L80
            L48:
                boolean r3 = r1 instanceof p019av.InterfaceC1058y1
                if (r3 == 0) goto L86
                av.y1 r1 = (p019av.InterfaceC1058y1) r1
                av.o2 r1 = r1.getList()
                if (r1 == 0) goto L86
                java.lang.Object r3 = r1.m26473l()
                java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
                p638kotlin.jvm.internal.Intrinsics.m30302d(r3, r4)
                gv.p r3 = (p157gv.C6047p) r3
                r4 = r3
                r3 = r1
                r1 = r4
                r4 = r6
            L63:
                boolean r6 = p638kotlin.jvm.internal.Intrinsics.m30301c(r1, r3)
                if (r6 != 0) goto L86
                boolean r6 = r1 instanceof p019av.C1044v
                if (r6 == 0) goto L81
                r6 = r1
                av.v r6 = (p019av.C1044v) r6
                av.w r6 = r6.childJob
                r5.f4379x = r4
                r5.f4376u = r3
                r5.f4377v = r1
                r5.f4378w = r2
                java.lang.Object r6 = r4.mo51100a(r6, r5)
                if (r6 != r0) goto L81
            L80:
                return r0
            L81:
                gv.p r1 = r1.m26474m()
                goto L63
            L86:
                kotlin.Unit r6 = p638kotlin.Unit.f28062a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p019av.C0995j2.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC13414h<? super InterfaceC0965d2> abstractC13414h, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(abstractC13414h, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C0995j2(boolean z10) {
        this._state$volatile = z10 ? C1000k2.f4389g : C1000k2.f4388f;
    }

    /* JADX INFO: renamed from: M0 */
    public static /* synthetic */ CancellationException m5732M0(C0995j2 c0995j2, Throwable th2, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return c0995j2.m5746L0(th2, str);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m5736A0(C1019o2 list, Throwable cause) throws Throwable {
        m5738C0(cause);
        list.m26469h(4);
        Object objM26473l = list.m26473l();
        Intrinsics.m30302d(objM26473l, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C0963d0 c0963d0 = null;
        for (C6047p c6047pM26474m = (C6047p) objM26473l; !Intrinsics.m30301c(c6047pM26474m, list); c6047pM26474m = c6047pM26474m.m26474m()) {
            if ((c6047pM26474m instanceof AbstractC0990i2) && ((AbstractC0990i2) c6047pM26474m).mo5592w()) {
                try {
                    ((AbstractC0990i2) c6047pM26474m).mo5593x(cause);
                } catch (Throwable th2) {
                    if (c0963d0 != null) {
                        C13927a.m52660a(c0963d0, th2);
                    } else {
                        c0963d0 = new C0963d0("Exception in completion handler " + c6047pM26474m + " for " + this, th2);
                        Unit unit = Unit.f28062a;
                    }
                }
            }
        }
        if (c0963d0 != null) {
            mo5575p0(c0963d0);
        }
        m5760W(cause);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m5737B0(C1019o2 c1019o2, Throwable th2) throws Throwable {
        c1019o2.m26469h(1);
        Object objM26473l = c1019o2.m26473l();
        Intrinsics.m30302d(objM26473l, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C0963d0 c0963d0 = null;
        for (C6047p c6047pM26474m = (C6047p) objM26473l; !Intrinsics.m30301c(c6047pM26474m, c1019o2); c6047pM26474m = c6047pM26474m.m26474m()) {
            if (c6047pM26474m instanceof AbstractC0990i2) {
                try {
                    ((AbstractC0990i2) c6047pM26474m).mo5593x(th2);
                } catch (Throwable th3) {
                    if (c0963d0 != null) {
                        C13927a.m52660a(c0963d0, th3);
                    } else {
                        c0963d0 = new C0963d0("Exception in completion handler " + c6047pM26474m + " for " + this, th3);
                        Unit unit = Unit.f28062a;
                    }
                }
            }
        }
        if (c0963d0 != null) {
            mo5575p0(c0963d0);
        }
    }

    /* JADX INFO: renamed from: C0 */
    public void m5738C0(@Nullable Throwable cause) {
    }

    /* JADX INFO: renamed from: D0 */
    public void mo5568D0(@Nullable Object state) {
    }

    @Override // p019av.InterfaceC0965d2
    @NotNull
    /* JADX INFO: renamed from: E */
    public final InterfaceC1040u mo5614E(@NotNull InterfaceC1048w child) {
        C1044v c1044v = new C1044v(child);
        c1044v.m5711y(this);
        while (true) {
            Object objM5772l0 = m5772l0();
            if (objM5772l0 instanceof C1004l1) {
                C1004l1 c1004l1 = (C1004l1) objM5772l0;
                if (!c1004l1.getIsActive()) {
                    m5740F0(c1004l1);
                } else if (C13017b.m49676a(f4365a, this, objM5772l0, c1044v)) {
                    return c1044v;
                }
            } else {
                Throwable thM5792f = null;
                if (!(objM5772l0 instanceof InterfaceC1058y1)) {
                    Object objM5772l1 = m5772l0();
                    C0958c0 c0958c0 = objM5772l1 instanceof C0958c0 ? (C0958c0) objM5772l1 : null;
                    c1044v.mo5593x(c0958c0 != null ? c0958c0.cause : null);
                    return C1027q2.f4424a;
                }
                C1019o2 list = ((InterfaceC1058y1) objM5772l0).getList();
                if (list != null) {
                    if (!list.m26466e(c1044v, 7)) {
                        boolean zM26466e = list.m26466e(c1044v, 3);
                        Object objM5772l2 = m5772l0();
                        if (objM5772l2 instanceof c) {
                            thM5792f = ((c) objM5772l2).m5792f();
                        } else {
                            C0958c0 c0958c1 = objM5772l2 instanceof C0958c0 ? (C0958c0) objM5772l2 : null;
                            if (c0958c1 != null) {
                                thM5792f = c0958c1.cause;
                            }
                        }
                        c1044v.mo5593x(thM5792f);
                        if (!zM26466e) {
                            return C1027q2.f4424a;
                        }
                    }
                    return c1044v;
                }
                Intrinsics.m30302d(objM5772l0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                m5741G0((AbstractC0990i2) objM5772l0);
            }
        }
    }

    /* JADX INFO: renamed from: E0 */
    public void mo5739E0() {
    }

    /* JADX INFO: renamed from: F0 */
    public final void m5740F0(C1004l1 state) {
        C1019o2 c1019o2 = new C1019o2();
        Object c1054x1 = c1019o2;
        if (!state.getIsActive()) {
            c1054x1 = new C1054x1(c1019o2);
        }
        C13017b.m49676a(f4365a, this, state, c1054x1);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m5741G0(AbstractC0990i2 state) {
        state.m26468g(new C1019o2());
        C13017b.m49676a(f4365a, this, state, state.m26474m());
    }

    /* JADX INFO: renamed from: H0 */
    public final void m5742H0(@NotNull AbstractC0990i2 node) {
        Object objM5772l0;
        do {
            objM5772l0 = m5772l0();
            if (!(objM5772l0 instanceof AbstractC0990i2)) {
                if (!(objM5772l0 instanceof InterfaceC1058y1) || ((InterfaceC1058y1) objM5772l0).getList() == null) {
                    return;
                }
                node.m26476s();
                return;
            }
            if (objM5772l0 != node) {
                return;
            }
        } while (!C13017b.m49676a(f4365a, this, objM5772l0, C1000k2.f4389g));
    }

    /* JADX INFO: renamed from: I0 */
    public final void m5743I0(@Nullable InterfaceC1040u interfaceC1040u) {
        f4366b.set(this, interfaceC1040u);
    }

    /* JADX INFO: renamed from: J0 */
    public final int m5744J0(Object state) {
        if (state instanceof C1004l1) {
            if (((C1004l1) state).getIsActive()) {
                return 0;
            }
            if (!C13017b.m49676a(f4365a, this, state, C1000k2.f4389g)) {
                return -1;
            }
            mo5739E0();
            return 1;
        }
        if (!(state instanceof C1054x1)) {
            return 0;
        }
        if (!C13017b.m49676a(f4365a, this, state, ((C1054x1) state).getList())) {
            return -1;
        }
        mo5739E0();
        return 1;
    }

    /* JADX INFO: renamed from: K0 */
    public final String m5745K0(Object state) {
        if (!(state instanceof c)) {
            if (state instanceof InterfaceC1058y1) {
                return ((InterfaceC1058y1) state).getIsActive() ? "Active" : "New";
            }
            return state instanceof C0958c0 ? "Cancelled" : "Completed";
        }
        c cVar = (c) state;
        if (cVar.m5793j()) {
            return "Cancelling";
        }
        return cVar.m5794k() ? "Completing" : "Active";
    }

    @NotNull
    /* JADX INFO: renamed from: L0 */
    public final CancellationException m5746L0(@NotNull Throwable th2, @Nullable String str) {
        CancellationException c0970e2 = th2 instanceof CancellationException ? (CancellationException) th2 : null;
        if (c0970e2 == null) {
            if (str == null) {
                str = mo5573X();
            }
            c0970e2 = new C0970e2(str, th2, this);
        }
        return c0970e2;
    }

    @NotNull
    /* JADX INFO: renamed from: N0 */
    public final String m5747N0() {
        return mo5576y0() + '{' + m5745K0(m5772l0()) + '}';
    }

    /* JADX INFO: renamed from: O */
    public final void m5748O(Throwable rootCause, List<? extends Throwable> exceptions) throws IllegalAccessException, InvocationTargetException {
        if (exceptions.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(exceptions.size()));
        for (Throwable th2 : exceptions) {
            if (th2 != rootCause && th2 != rootCause && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                C13927a.m52660a(rootCause, th2);
            }
        }
    }

    /* JADX INFO: renamed from: O0 */
    public final boolean m5749O0(InterfaceC1058y1 state, Object update) throws Throwable {
        if (!C13017b.m49676a(f4365a, this, state, C1000k2.m5812g(update))) {
            return false;
        }
        m5738C0(null);
        mo5568D0(update);
        m5762Z(state, update);
        return true;
    }

    /* JADX INFO: renamed from: P */
    public void mo5602P(@Nullable Object state) {
    }

    /* JADX INFO: renamed from: P0 */
    public final boolean m5750P0(InterfaceC1058y1 state, Throwable rootCause) throws Throwable {
        C1019o2 c1019o2M5769i0 = m5769i0(state);
        if (c1019o2M5769i0 == null) {
            return false;
        }
        if (!C13017b.m49676a(f4365a, this, state, new c(c1019o2M5769i0, false, rootCause))) {
            return false;
        }
        m5736A0(c1019o2M5769i0, rootCause);
        return true;
    }

    @Nullable
    /* JADX INFO: renamed from: Q */
    public final Object m5751Q(@NotNull InterfaceC4681b<Object> interfaceC4681b) throws Throwable {
        Object objM5772l0;
        do {
            objM5772l0 = m5772l0();
            if (!(objM5772l0 instanceof InterfaceC1058y1)) {
                if (objM5772l0 instanceof C0958c0) {
                    throw ((C0958c0) objM5772l0).cause;
                }
                return C1000k2.m5813h(objM5772l0);
            }
        } while (m5744J0(objM5772l0) < 0);
        return m5753R(interfaceC4681b);
    }

    /* JADX INFO: renamed from: Q0 */
    public final Object m5752Q0(Object state, Object proposedUpdate) {
        if (!(state instanceof InterfaceC1058y1)) {
            return C1000k2.f4383a;
        }
        if ((!(state instanceof C1004l1) && !(state instanceof AbstractC0990i2)) || (state instanceof C1044v) || (proposedUpdate instanceof C0958c0)) {
            return m5754R0((InterfaceC1058y1) state, proposedUpdate);
        }
        return m5749O0((InterfaceC1058y1) state, proposedUpdate) ? proposedUpdate : C1000k2.f4385c;
    }

    /* JADX INFO: renamed from: R */
    public final Object m5753R(InterfaceC4681b<Object> interfaceC4681b) {
        a aVar = new a(C5446b.m24841c(interfaceC4681b), this);
        aVar.m5884G();
        C1028r.m5925a(aVar, C0985h2.m5697l(this, false, new C1039t2(aVar), 1, null));
        Object objM5908y = aVar.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX INFO: renamed from: R0 */
    public final Object m5754R0(InterfaceC1058y1 state, Object proposedUpdate) throws Throwable {
        C1019o2 c1019o2M5769i0 = m5769i0(state);
        if (c1019o2M5769i0 == null) {
            return C1000k2.f4385c;
        }
        c cVar = state instanceof c ? (c) state : null;
        if (cVar == null) {
            cVar = new c(c1019o2M5769i0, false, null);
        }
        C7250c0 c7250c0 = new C7250c0();
        synchronized (cVar) {
            if (cVar.m5794k()) {
                return C1000k2.f4383a;
            }
            cVar.m5797n(true);
            if (cVar != state && !C13017b.m49676a(f4365a, this, state, cVar)) {
                return C1000k2.f4385c;
            }
            boolean zM5793j = cVar.m5793j();
            C0958c0 c0958c0 = proposedUpdate instanceof C0958c0 ? (C0958c0) proposedUpdate : null;
            if (c0958c0 != null) {
                cVar.m5789a(c0958c0.cause);
            }
            ?? M5792f = zM5793j ? 0 : cVar.m5792f();
            c7250c0.f28156a = M5792f;
            Unit unit = Unit.f28062a;
            if (M5792f != 0) {
                m5736A0(c1019o2M5769i0, M5792f);
            }
            C1044v c1044vM5783z0 = m5783z0(c1019o2M5769i0);
            if (c1044vM5783z0 != null && m5756S0(cVar, c1044vM5783z0, proposedUpdate)) {
                return C1000k2.f4384b;
            }
            c1019o2M5769i0.m26469h(2);
            C1044v c1044vM5783z1 = m5783z0(c1019o2M5769i0);
            return (c1044vM5783z1 == null || !m5756S0(cVar, c1044vM5783z1, proposedUpdate)) ? m5765c0(cVar, proposedUpdate) : C1000k2.f4384b;
        }
    }

    /* JADX INFO: renamed from: S */
    public final boolean m5755S(@Nullable Throwable cause) {
        return m5757T(cause);
    }

    /* JADX INFO: renamed from: S0 */
    public final boolean m5756S0(c state, C1044v child, Object proposedUpdate) {
        while (C0980g2.m5675k(child.childJob, false, new b(this, state, child, proposedUpdate)) == C1027q2.f4424a) {
            child = m5783z0(child);
            if (child == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m5757T(@Nullable Object cause) throws Throwable {
        Object objM5779v0 = C1000k2.f4383a;
        if (mo5658h0() && (objM5779v0 = m5759V(cause)) == C1000k2.f4384b) {
            return true;
        }
        if (objM5779v0 == C1000k2.f4383a) {
            objM5779v0 = m5779v0(cause);
        }
        if (objM5779v0 == C1000k2.f4383a || objM5779v0 == C1000k2.f4384b) {
            return true;
        }
        if (objM5779v0 == C1000k2.f4386d) {
            return false;
        }
        mo5602P(objM5779v0);
        return true;
    }

    /* JADX INFO: renamed from: U */
    public void mo5758U(@NotNull Throwable cause) throws Throwable {
        m5757T(cause);
    }

    /* JADX INFO: renamed from: V */
    public final Object m5759V(Object cause) {
        Object objM5752Q0;
        do {
            Object objM5772l0 = m5772l0();
            if (!(objM5772l0 instanceof InterfaceC1058y1) || ((objM5772l0 instanceof c) && ((c) objM5772l0).m5794k())) {
                return C1000k2.f4383a;
            }
            objM5752Q0 = m5752Q0(objM5772l0, new C0958c0(m5764b0(cause), false, 2, null));
        } while (objM5752Q0 == C1000k2.f4385c);
        return objM5752Q0;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m5760W(Throwable cause) {
        if (mo5660s0()) {
            return true;
        }
        boolean z10 = cause instanceof CancellationException;
        InterfaceC1040u interfaceC1040uM5771k0 = m5771k0();
        if (interfaceC1040uM5771k0 == null || interfaceC1040uM5771k0 == C1027q2.f4424a) {
            return z10;
        }
        return interfaceC1040uM5771k0.mo5924c(cause) || z10;
    }

    @NotNull
    /* JADX INFO: renamed from: X */
    public String mo5573X() {
        return "Job was cancelled";
    }

    /* JADX INFO: renamed from: Y */
    public boolean mo5761Y(@NotNull Throwable cause) {
        if (cause instanceof CancellationException) {
            return true;
        }
        return m5757T(cause) && getHandlesException();
    }

    /* JADX INFO: renamed from: Z */
    public final void m5762Z(InterfaceC1058y1 state, Object update) throws Throwable {
        InterfaceC1040u interfaceC1040uM5771k0 = m5771k0();
        if (interfaceC1040uM5771k0 != null) {
            interfaceC1040uM5771k0.mo5685a();
            m5743I0(C1027q2.f4424a);
        }
        C0958c0 c0958c0 = update instanceof C0958c0 ? (C0958c0) update : null;
        Throwable th2 = c0958c0 != null ? c0958c0.cause : null;
        if (!(state instanceof AbstractC0990i2)) {
            C1019o2 list = state.getList();
            if (list != null) {
                m5737B0(list, th2);
                return;
            }
            return;
        }
        try {
            ((AbstractC0990i2) state).mo5593x(th2);
        } catch (Throwable th3) {
            mo5575p0(new C0963d0("Exception in completion handler " + state + " for " + this, th3));
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m5763a0(c state, C1044v lastChild, Object proposedUpdate) {
        C1044v c1044vM5783z0 = m5783z0(lastChild);
        if (c1044vM5783z0 == null || !m5756S0(state, c1044vM5783z0, proposedUpdate)) {
            state.getList().m26469h(2);
            C1044v c1044vM5783z1 = m5783z0(lastChild);
            if (c1044vM5783z1 == null || !m5756S0(state, c1044vM5783z1, proposedUpdate)) {
                mo5602P(m5765c0(state, proposedUpdate));
            }
        }
    }

    @Override // p019av.InterfaceC0965d2
    /* JADX INFO: renamed from: b */
    public boolean mo5574b() {
        Object objM5772l0 = m5772l0();
        return (objM5772l0 instanceof InterfaceC1058y1) && ((InterfaceC1058y1) objM5772l0).getIsActive();
    }

    /* JADX INFO: renamed from: b0 */
    public final Throwable m5764b0(Object cause) {
        if (cause == null ? true : cause instanceof Throwable) {
            Throwable th2 = (Throwable) cause;
            return th2 == null ? new C0970e2(mo5573X(), null, this) : th2;
        }
        Intrinsics.m30302d(cause, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((InterfaceC1035s2) cause).mo5780w();
    }

    @Override // p019av.InterfaceC0965d2
    /* JADX INFO: renamed from: c */
    public void mo5615c(@Nullable CancellationException cause) throws Throwable {
        if (cause == null) {
            cause = new C0970e2(mo5573X(), null, this);
        }
        mo5758U(cause);
    }

    /* JADX INFO: renamed from: c0 */
    public final Object m5765c0(c state, Object proposedUpdate) throws Throwable {
        boolean zM5793j;
        Throwable thM5768f0;
        C0958c0 c0958c0 = proposedUpdate instanceof C0958c0 ? (C0958c0) proposedUpdate : null;
        Throwable th2 = c0958c0 != null ? c0958c0.cause : null;
        synchronized (state) {
            zM5793j = state.m5793j();
            List<Throwable> listM5796m = state.m5796m(th2);
            thM5768f0 = m5768f0(state, listM5796m);
            if (thM5768f0 != null) {
                m5748O(thM5768f0, listM5796m);
            }
        }
        if (thM5768f0 != null && thM5768f0 != th2) {
            proposedUpdate = new C0958c0(thM5768f0, false, 2, null);
        }
        if (thM5768f0 != null && (m5760W(thM5768f0) || mo5773o0(thM5768f0))) {
            Intrinsics.m30302d(proposedUpdate, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((C0958c0) proposedUpdate).m5598c();
        }
        if (!zM5793j) {
            m5738C0(thM5768f0);
        }
        mo5568D0(proposedUpdate);
        C13017b.m49676a(f4365a, this, state, C1000k2.m5812g(proposedUpdate));
        m5762Z(state, proposedUpdate);
        return proposedUpdate;
    }

    @Override // p019av.InterfaceC0965d2
    /* JADX INFO: renamed from: d */
    public final boolean mo5616d() {
        return !(m5772l0() instanceof InterfaceC1058y1);
    }

    @Nullable
    /* JADX INFO: renamed from: d0 */
    public final Object m5766d0() throws Throwable {
        Object objM5772l0 = m5772l0();
        if (objM5772l0 instanceof InterfaceC1058y1) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objM5772l0 instanceof C0958c0) {
            throw ((C0958c0) objM5772l0).cause;
        }
        return C1000k2.m5813h(objM5772l0);
    }

    /* JADX INFO: renamed from: e0 */
    public final Throwable m5767e0(Object obj) {
        C0958c0 c0958c0 = obj instanceof C0958c0 ? (C0958c0) obj : null;
        if (c0958c0 != null) {
            return c0958c0.cause;
        }
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public final Throwable m5768f0(c state, List<? extends Throwable> exceptions) {
        Object next;
        Object obj = null;
        if (exceptions.isEmpty()) {
            if (state.m5793j()) {
                return new C0970e2(mo5573X(), null, this);
            }
            return null;
        }
        List<? extends Throwable> list = exceptions;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th2 = (Throwable) next;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = exceptions.get(0);
        if (th3 instanceof C0971e3) {
            for (Object obj2 : list) {
                Throwable th4 = (Throwable) obj2;
                if (th4 != th3 && (th4 instanceof C0971e3)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    @Override // p638kotlin.coroutines.CoroutineContext
    public <R> R fold(R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) InterfaceC0965d2.a.m5622b(this, r10, function2);
    }

    /* JADX INFO: renamed from: g0 */
    public boolean getHandlesException() {
        return true;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, p638kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.InterfaceC7237b<E> interfaceC7237b) {
        return (E) InterfaceC0965d2.a.m5623c(this, interfaceC7237b);
    }

    @Override // p019av.InterfaceC0965d2
    @NotNull
    public final Sequence<InterfaceC0965d2> getChildren() {
        return C13415i.m51107b(new d(null));
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public final CoroutineContext.InterfaceC7237b<?> getKey() {
        return InterfaceC0965d2.INSTANCE;
    }

    @Override // p019av.InterfaceC0965d2
    @NotNull
    /* JADX INFO: renamed from: h */
    public final InterfaceC0989i1 mo5617h(boolean onCancelling, boolean invokeImmediately, @NotNull Function1<? super Throwable, Unit> handler) {
        return m5775r0(invokeImmediately, onCancelling ? new C0955b2(handler) : new C0960c2(handler));
    }

    /* JADX INFO: renamed from: h0 */
    public boolean mo5658h0() {
        return false;
    }

    /* JADX INFO: renamed from: i0 */
    public final C1019o2 m5769i0(InterfaceC1058y1 state) {
        C1019o2 list = state.getList();
        if (list != null) {
            return list;
        }
        if (state instanceof C1004l1) {
            return new C1019o2();
        }
        if (state instanceof AbstractC0990i2) {
            m5741G0((AbstractC0990i2) state);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + state).toString());
    }

    @Override // p019av.InterfaceC0965d2
    public final boolean isCancelled() {
        Object objM5772l0 = m5772l0();
        if (objM5772l0 instanceof C0958c0) {
            return true;
        }
        return (objM5772l0 instanceof c) && ((c) objM5772l0).m5793j();
    }

    @Nullable
    /* JADX INFO: renamed from: j0 */
    public InterfaceC0965d2 m5770j0() {
        InterfaceC1040u interfaceC1040uM5771k0 = m5771k0();
        if (interfaceC1040uM5771k0 != null) {
            return interfaceC1040uM5771k0.getParent();
        }
        return null;
    }

    @Override // p019av.InterfaceC0965d2
    @NotNull
    /* JADX INFO: renamed from: k */
    public final CancellationException mo5618k() {
        Object objM5772l0 = m5772l0();
        if (!(objM5772l0 instanceof c)) {
            if (objM5772l0 instanceof InterfaceC1058y1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objM5772l0 instanceof C0958c0) {
                return m5732M0(this, ((C0958c0) objM5772l0).cause, null, 1, null);
            }
            return new C0970e2(C1037t0.m5934a(this) + " has completed normally", null, this);
        }
        Throwable thM5792f = ((c) objM5772l0).m5792f();
        if (thM5792f != null) {
            CancellationException cancellationExceptionM5746L0 = m5746L0(thM5792f, C1037t0.m5934a(this) + " is cancelling");
            if (cancellationExceptionM5746L0 != null) {
                return cancellationExceptionM5746L0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Nullable
    /* JADX INFO: renamed from: k0 */
    public final InterfaceC1040u m5771k0() {
        return (InterfaceC1040u) f4366b.get(this);
    }

    @Nullable
    /* JADX INFO: renamed from: l0 */
    public final Object m5772l0() {
        return f4365a.get(this);
    }

    @Override // p638kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.InterfaceC7237b<?> interfaceC7237b) {
        return InterfaceC0965d2.a.m5624d(this, interfaceC7237b);
    }

    @Override // p019av.InterfaceC0965d2
    @NotNull
    /* JADX INFO: renamed from: o */
    public final InterfaceC0989i1 mo5619o(@NotNull Function1<? super Throwable, Unit> handler) {
        return m5775r0(true, new C0960c2(handler));
    }

    /* JADX INFO: renamed from: o0 */
    public boolean mo5773o0(@NotNull Throwable exception) {
        return false;
    }

    /* JADX INFO: renamed from: p0 */
    public void mo5575p0(@NotNull Throwable exception) throws Throwable {
        throw exception;
    }

    @Override // p638kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return InterfaceC0965d2.a.m5625e(this, coroutineContext);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m5774q0(@Nullable InterfaceC0965d2 parent) {
        if (parent == null) {
            m5743I0(C1027q2.f4424a);
            return;
        }
        parent.start();
        InterfaceC1040u interfaceC1040uMo5614E = parent.mo5614E(this);
        m5743I0(interfaceC1040uMo5614E);
        if (mo5616d()) {
            interfaceC1040uMo5614E.mo5685a();
            m5743I0(C1027q2.f4424a);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: r0 */
    public final InterfaceC0989i1 m5775r0(boolean invokeImmediately, @NotNull AbstractC0990i2 node) {
        boolean z10;
        boolean zM26466e;
        node.m5711y(this);
        while (true) {
            Object objM5772l0 = m5772l0();
            z10 = true;
            if (!(objM5772l0 instanceof C1004l1)) {
                if (!(objM5772l0 instanceof InterfaceC1058y1)) {
                    z10 = false;
                    break;
                }
                InterfaceC1058y1 interfaceC1058y1 = (InterfaceC1058y1) objM5772l0;
                C1019o2 list = interfaceC1058y1.getList();
                if (list == null) {
                    Intrinsics.m30302d(objM5772l0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m5741G0((AbstractC0990i2) objM5772l0);
                } else {
                    if (node.mo5592w()) {
                        c cVar = interfaceC1058y1 instanceof c ? (c) interfaceC1058y1 : null;
                        Throwable thM5792f = cVar != null ? cVar.m5792f() : null;
                        if (thM5792f != null) {
                            if (invokeImmediately) {
                                node.mo5593x(thM5792f);
                            }
                            return C1027q2.f4424a;
                        }
                        zM26466e = list.m26466e(node, 5);
                    } else {
                        zM26466e = list.m26466e(node, 1);
                    }
                    if (zM26466e) {
                        break;
                    }
                }
            } else {
                C1004l1 c1004l1 = (C1004l1) objM5772l0;
                if (!c1004l1.getIsActive()) {
                    m5740F0(c1004l1);
                } else if (C13017b.m49676a(f4365a, this, objM5772l0, node)) {
                    break;
                }
            }
        }
        if (z10) {
            return node;
        }
        if (invokeImmediately) {
            Object objM5772l1 = m5772l0();
            C0958c0 c0958c0 = objM5772l1 instanceof C0958c0 ? (C0958c0) objM5772l1 : null;
            node.mo5593x(c0958c0 != null ? c0958c0.cause : null);
        }
        return C1027q2.f4424a;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean mo5660s0() {
        return false;
    }

    @Override // p019av.InterfaceC0965d2
    public final boolean start() {
        int iM5744J0;
        do {
            iM5744J0 = m5744J0(m5772l0());
            if (iM5744J0 == 0) {
                return false;
            }
        } while (iM5744J0 != 1);
        return true;
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m5776t0() {
        Object objM5772l0;
        do {
            objM5772l0 = m5772l0();
            if (!(objM5772l0 instanceof InterfaceC1058y1)) {
                return false;
            }
        } while (m5744J0(objM5772l0) < 0);
        return true;
    }

    @NotNull
    public String toString() {
        return m5747N0() + '@' + C1037t0.m5935b(this);
    }

    @Override // p019av.InterfaceC1048w
    /* JADX INFO: renamed from: u */
    public final void mo5777u(@NotNull InterfaceC1035s2 parentJob) throws Throwable {
        m5757T(parentJob);
    }

    /* JADX INFO: renamed from: u0 */
    public final Object m5778u0(InterfaceC4681b<? super Unit> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        C1028r.m5925a(c1020p, C0985h2.m5697l(this, false, new C1043u2(c1020p), 1, null));
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y == C5447c.m24843e() ? objM5908y : Unit.f28062a;
    }

    /* JADX INFO: renamed from: v0 */
    public final Object m5779v0(Object cause) throws Throwable {
        Throwable thM5764b0 = null;
        while (true) {
            Object objM5772l0 = m5772l0();
            if (objM5772l0 instanceof c) {
                synchronized (objM5772l0) {
                    if (((c) objM5772l0).m5795l()) {
                        return C1000k2.f4386d;
                    }
                    boolean zM5793j = ((c) objM5772l0).m5793j();
                    if (cause != null || !zM5793j) {
                        if (thM5764b0 == null) {
                            thM5764b0 = m5764b0(cause);
                        }
                        ((c) objM5772l0).m5789a(thM5764b0);
                    }
                    Throwable thM5792f = zM5793j ? null : ((c) objM5772l0).m5792f();
                    if (thM5792f != null) {
                        m5736A0(((c) objM5772l0).getList(), thM5792f);
                    }
                    return C1000k2.f4383a;
                }
            }
            if (!(objM5772l0 instanceof InterfaceC1058y1)) {
                return C1000k2.f4386d;
            }
            if (thM5764b0 == null) {
                thM5764b0 = m5764b0(cause);
            }
            InterfaceC1058y1 interfaceC1058y1 = (InterfaceC1058y1) objM5772l0;
            if (!interfaceC1058y1.getIsActive()) {
                Object objM5752Q0 = m5752Q0(objM5772l0, new C0958c0(thM5764b0, false, 2, null));
                if (objM5752Q0 == C1000k2.f4383a) {
                    throw new IllegalStateException(("Cannot happen in " + objM5772l0).toString());
                }
                if (objM5752Q0 != C1000k2.f4385c) {
                    return objM5752Q0;
                }
            } else if (m5750P0(interfaceC1058y1, thM5764b0)) {
                return C1000k2.f4383a;
            }
        }
    }

    @Override // p019av.InterfaceC1035s2
    @NotNull
    /* JADX INFO: renamed from: w */
    public CancellationException mo5780w() {
        Throwable thM5792f;
        Object objM5772l0 = m5772l0();
        if (objM5772l0 instanceof c) {
            thM5792f = ((c) objM5772l0).m5792f();
        } else if (objM5772l0 instanceof C0958c0) {
            thM5792f = ((C0958c0) objM5772l0).cause;
        } else {
            if (objM5772l0 instanceof InterfaceC1058y1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objM5772l0).toString());
            }
            thM5792f = null;
        }
        CancellationException cancellationException = thM5792f instanceof CancellationException ? (CancellationException) thM5792f : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new C0970e2("Parent job is " + m5745K0(objM5772l0), thM5792f, this);
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m5781w0(@Nullable Object proposedUpdate) {
        Object objM5752Q0;
        do {
            objM5752Q0 = m5752Q0(m5772l0(), proposedUpdate);
            if (objM5752Q0 == C1000k2.f4383a) {
                return false;
            }
            if (objM5752Q0 == C1000k2.f4384b) {
                return true;
            }
        } while (objM5752Q0 == C1000k2.f4385c);
        mo5602P(objM5752Q0);
        return true;
    }

    @Nullable
    /* JADX INFO: renamed from: x0 */
    public final Object m5782x0(@Nullable Object proposedUpdate) {
        Object objM5752Q0;
        do {
            objM5752Q0 = m5752Q0(m5772l0(), proposedUpdate);
            if (objM5752Q0 == C1000k2.f4383a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + proposedUpdate, m5767e0(proposedUpdate));
            }
        } while (objM5752Q0 == C1000k2.f4385c);
        return objM5752Q0;
    }

    @NotNull
    /* JADX INFO: renamed from: y0 */
    public String mo5576y0() {
        return C1037t0.m5934a(this);
    }

    @Override // p019av.InterfaceC0965d2
    @Nullable
    /* JADX INFO: renamed from: z */
    public final Object mo5620z(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        if (m5776t0()) {
            Object objM5778u0 = m5778u0(interfaceC4681b);
            return objM5778u0 == C5447c.m24843e() ? objM5778u0 : Unit.f28062a;
        }
        C0980g2.m5673i(interfaceC4681b.getContext());
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z0 */
    public final C1044v m5783z0(C6047p c6047p) {
        while (c6047p.mo26461r()) {
            c6047p = c6047p.m26475n();
        }
        while (true) {
            c6047p = c6047p.m26474m();
            if (!c6047p.mo26461r()) {
                if (c6047p instanceof C1044v) {
                    return (C1044v) c6047p;
                }
                if (c6047p instanceof C1019o2) {
                    return null;
                }
            }
        }
    }
}
