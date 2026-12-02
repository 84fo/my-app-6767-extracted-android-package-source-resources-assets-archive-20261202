package p087dv;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.HttpStatusCode;
import cv.EnumC3461a;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.AbstractC4687b;
import kotlin.C4707t;
import kotlin.InterfaceC4704q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.C6026e0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dv.q0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030!2\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b\"\u0010#J-\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000)2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\u00020\r2\b\u0010,\u001a\u0004\u0018\u00010\u00072\u0006\u0010-\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\u000fR\u0016\u00101\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R$\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u0010\nR\u0011\u00106\u001a\b\u0012\u0004\u0012\u00020\u0007058\u0002X\u0082\u0004¨\u00067"}, m29992d2 = {"Ldv/q0;", "T", "Lev/b;", "Ldv/s0;", "Ldv/c0;", "Ldv/c;", "Lev/q;", BuildConfig.FLAVOR, "initialState", "<init>", "(Ljava/lang/Object;)V", "expect", "update", BuildConfig.FLAVOR, "h", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "value", "a", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "k", "()V", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "n", "()Ldv/s0;", BuildConfig.FLAVOR, "size", BuildConfig.FLAVOR, "o", "(I)[Ldv/s0;", "Lkotlin/coroutines/CoroutineContext;", "context", "capacity", "Lcv/a;", "onBufferOverflow", "Ldv/h;", "g", "(Lkotlin/coroutines/CoroutineContext;ILcv/a;)Ldv/h;", "expectedState", "newState", "q", "e", "I", "sequence", "getValue", "()Ljava/lang/Object;", "setValue", "Lkotlinx/atomicfu/AtomicRef;", "_state", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3939q0<T> extends AbstractC4687b<C3943s0> implements InterfaceC3911c0<T>, InterfaceC3910c<T>, InterfaceC4704q<T> {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16627f = AtomicReferenceFieldUpdater.newUpdater(C3939q0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int sequence;

    /* JADX INFO: renamed from: dv.q0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.StateFlowImpl", m26366f = "StateFlow.kt", m26367l = {389, HttpStatusCode.UNAUTHORIZED_401, 406}, m26368m = "collect")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f16629A;

        /* JADX INFO: renamed from: t */
        public Object f16630t;

        /* JADX INFO: renamed from: u */
        public Object f16631u;

        /* JADX INFO: renamed from: v */
        public Object f16632v;

        /* JADX INFO: renamed from: w */
        public Object f16633w;

        /* JADX INFO: renamed from: x */
        public Object f16634x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f16635y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ C3939q0<T> f16636z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3939q0<T> c3939q0, InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
            this.f16636z = c3939q0;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16635y = obj;
            this.f16629A |= Integer.MIN_VALUE;
            return this.f16636z.collect(null, this);
        }
    }

    public C3939q0(@NotNull Object obj) {
        this._state$volatile = obj;
    }

    @Override // p087dv.InterfaceC3909b0
    /* JADX INFO: renamed from: a */
    public boolean mo19922a(T value) {
        setValue(value);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ac A[Catch: all -> 0x0043, PHI: r2 r6 r7 r8 r11
      0x00ac: PHI (r2v8 av.d2) = (r2v6 av.d2), (r2v7 av.d2), (r2v7 av.d2), (r2v13 av.d2) binds: [B:35:0x009d, B:51:0x00e0, B:53:0x00f2, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r6v7 ??) = (r6v14 ??), (r6v15 ??), (r6v16 ??), (r6v17 ??) binds: [B:35:0x009d, B:51:0x00e0, B:53:0x00f2, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r7v2 ??) = (r7v0 ??), (r7v7 ??), (r7v8 ??), (r7v9 ??) binds: [B:35:0x009d, B:51:0x00e0, B:53:0x00f2, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r8v6 dv.q0<T>) = (r8v4 dv.q0<T>), (r8v5 dv.q0<T>), (r8v5 dv.q0<T>), (r8v12 dv.q0<T>) binds: [B:35:0x009d, B:51:0x00e0, B:53:0x00f2, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r11v7 java.lang.Object) = (r11v5 java.lang.Object), (r11v6 java.lang.Object), (r11v6 java.lang.Object), (r11v19 java.lang.Object) binds: [B:35:0x009d, B:51:0x00e0, B:53:0x00f2, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ac, B:38:0x00b6, B:40:0x00bb, B:50:0x00dc, B:52:0x00e2, B:42:0x00c1, B:46:0x00c8, B:21:0x0060, B:24:0x0073, B:35:0x009d), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ac, B:38:0x00b6, B:40:0x00bb, B:50:0x00dc, B:52:0x00e2, B:42:0x00c1, B:46:0x00c8, B:21:0x0060, B:24:0x0073, B:35:0x009d), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ac, B:38:0x00b6, B:40:0x00bb, B:50:0x00dc, B:52:0x00e2, B:42:0x00c1, B:46:0x00c8, B:21:0x0060, B:24:0x0073, B:35:0x009d), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ac, B:38:0x00b6, B:40:0x00bb, B:50:0x00dc, B:52:0x00e2, B:42:0x00c1, B:46:0x00c8, B:21:0x0060, B:24:0x0073, B:35:0x009d), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    /* JADX WARN: Code duplicated, block: B:49:0x00db  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ac, B:38:0x00b6, B:40:0x00bb, B:50:0x00dc, B:52:0x00e2, B:42:0x00c1, B:46:0x00c8, B:21:0x0060, B:24:0x0073, B:35:0x009d), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [ev.d] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6, types: [dv.s0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [dv.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00e0 -> B:36:0x00ac). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f2 -> B:36:0x00ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p087dv.InterfaceC3919g0, p087dv.InterfaceC3920h
    @org.jetbrains.annotations.Nullable
    public java.lang.Object collect(@org.jetbrains.annotations.NotNull p087dv.InterfaceC3922i<? super T> r11, @org.jetbrains.annotations.NotNull eu.InterfaceC4681b<?> r12) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p087dv.C3939q0.collect(dv.i, eu.b):java.lang.Object");
    }

    @Override // p087dv.InterfaceC3909b0, p087dv.InterfaceC3922i
    @Nullable
    public Object emit(T t8, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        setValue(t8);
        return Unit.f28062a;
    }

    @Override // kotlin.InterfaceC4704q
    @NotNull
    /* JADX INFO: renamed from: g */
    public InterfaceC3920h<T> mo19926g(@NotNull CoroutineContext context, int capacity, @NotNull EnumC3461a onBufferOverflow) {
        return C3941r0.m20078d(this, context, capacity, onBufferOverflow);
    }

    @Override // p087dv.InterfaceC3911c0, p087dv.InterfaceC3937p0
    public T getValue() {
        C6026e0 c6026e0 = C4707t.f18965a;
        T t8 = (T) f16627f.get(this);
        if (t8 == c6026e0) {
            return null;
        }
        return t8;
    }

    @Override // p087dv.InterfaceC3911c0
    /* JADX INFO: renamed from: h */
    public boolean mo19925h(T expect, T update) {
        if (expect == null) {
            expect = (T) C4707t.f18965a;
        }
        if (update == null) {
            update = (T) C4707t.f18965a;
        }
        return m20074q(expect, update);
    }

    @Override // p087dv.InterfaceC3909b0
    /* JADX INFO: renamed from: k */
    public void mo19924k() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // kotlin.AbstractC4687b
    @NotNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C3943s0 mo19967e() {
        return new C3943s0();
    }

    @Override // kotlin.AbstractC4687b
    @NotNull
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C3943s0[] mo19968i(int size) {
        return new C3943s0[size];
    }

    /* JADX INFO: renamed from: q */
    public final boolean m20074q(Object expectedState, Object newState) {
        int i10;
        C3943s0[] c3943s0ArrM22256m;
        synchronized (this) {
            Object obj = f16627f.get(this);
            if (expectedState != null && !Intrinsics.m30301c(obj, expectedState)) {
                return false;
            }
            if (Intrinsics.m30301c(obj, newState)) {
                return true;
            }
            f16627f.set(this, newState);
            int i11 = this.sequence;
            if ((i11 & 1) != 0) {
                this.sequence = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.sequence = i12;
            C3943s0[] c3943s0ArrM22256m2 = m22256m();
            Unit unit = Unit.f28062a;
            while (true) {
                C3943s0[] c3943s0Arr = c3943s0ArrM22256m2;
                if (c3943s0Arr != null) {
                    for (C3943s0 c3943s0 : c3943s0Arr) {
                        if (c3943s0 != null) {
                            c3943s0.m20083g();
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.sequence;
                    if (i10 == i12) {
                        this.sequence = i12 + 1;
                        return true;
                    }
                    c3943s0ArrM22256m = m22256m();
                    Unit unit2 = Unit.f28062a;
                }
                c3943s0ArrM22256m2 = c3943s0ArrM22256m;
                i12 = i10;
            }
        }
    }

    @Override // p087dv.InterfaceC3911c0
    public void setValue(T t8) {
        if (t8 == null) {
            t8 = (T) C4707t.f18965a;
        }
        m20074q(null, t8);
    }
}
