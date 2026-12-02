package p468u3;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6005b;
import gu.InterfaceC6009f;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p369pu.InterfaceC10125n;
import p634zt.C13927a;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.p */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJF\u0010\u0017\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00102.\u0010\u0016\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0011H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J:\u0010\u001b\u001a\u00020\n2(\u0010\u0016\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0019H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u000fJ\u0013\u0010\u001e\u001a\u00020\n*\u00020\u0003H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\"R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010&R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010,¨\u0006."}, m29992d2 = {"Lu3/p;", "T", "Lu3/f0;", "Ljava/io/File;", "file", "Lu3/a0;", "serializer", "Lu3/t;", "coordinator", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onClose", "<init>", "(Ljava/io/File;Lu3/a0;Lu3/t;Lkotlin/jvm/functions/Function0;)V", "f", "()V", "R", "Lkotlin/Function3;", "Lu3/y;", BuildConfig.FLAVOR, "Leu/b;", BuildConfig.FLAVOR, "block", "d", "(Lpu/n;Leu/b;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lu3/k0;", "b", "(Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "close", "g", "(Ljava/io/File;)V", "a", "Ljava/io/File;", "Lu3/a0;", "c", "Lu3/t;", "()Lu3/t;", "Lkotlin/jvm/functions/Function0;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "e", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "Lkv/a;", "Lkv/a;", "transactionMutex", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11620p<T> implements InterfaceC11605f0<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final File file;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11595a0<T> serializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11624t coordinator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onClose;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean closed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7383a transactionMutex;

    /* JADX INFO: renamed from: u3.p$a */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.FileStorageConnection", m26366f = "FileStorage.kt", m26367l = {MlKitException.NOT_ENOUGH_SPACE}, m26368m = "readScope")
    public static final class a<R> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42642t;

        /* JADX INFO: renamed from: u */
        public Object f42643u;

        /* JADX INFO: renamed from: v */
        public boolean f42644v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f42645w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C11620p<T> f42646x;

        /* JADX INFO: renamed from: y */
        public int f42647y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C11620p<T> c11620p, InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
            this.f42646x = c11620p;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42645w = obj;
            this.f42647y |= Integer.MIN_VALUE;
            return this.f42646x.mo45032d(null, this);
        }
    }

    /* JADX INFO: renamed from: u3.p$b */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.FileStorageConnection", m26366f = "FileStorage.kt", m26367l = {214, 118}, m26368m = "writeScope")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42648t;

        /* JADX INFO: renamed from: u */
        public Object f42649u;

        /* JADX INFO: renamed from: v */
        public Object f42650v;

        /* JADX INFO: renamed from: w */
        public Object f42651w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f42652x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ C11620p<T> f42653y;

        /* JADX INFO: renamed from: z */
        public int f42654z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C11620p<T> c11620p, InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
            this.f42653y = c11620p;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42652x = obj;
            this.f42654z |= Integer.MIN_VALUE;
            return this.f42653y.mo45030b(null, this);
        }
    }

    public C11620p(@NotNull File file, @NotNull InterfaceC11595a0<T> serializer, @NotNull InterfaceC11624t coordinator, @NotNull Function0<Unit> onClose) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        this.file = file;
        this.serializer = serializer;
        this.coordinator = coordinator;
        this.onClose = onClose;
        this.closed = new AtomicBoolean(false);
        this.transactionMutex = C7389g.m30891b(false, 1, null);
    }

    /* JADX INFO: renamed from: f */
    private final void m45115f() {
        if (this.closed.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bb A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TryCatch #0 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fd, B:58:0x010c, B:60:0x0112, B:61:0x0115, B:56:0x010a, B:55:0x0107, B:24:0x007a, B:25:0x0096), top: B:64:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fd, B:58:0x010c, B:60:0x0112, B:61:0x0115, B:56:0x010a, B:55:0x0107, B:24:0x007a, B:25:0x0096), top: B:64:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, kv.a] */
    @Override // p468u3.InterfaceC11605f0
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo45030b(@NotNull Function2<? super InterfaceC11615k0<T>, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) throws IOException {
        b bVar;
        File file;
        C11620p<T> c11620p;
        InterfaceC7383a interfaceC7383a;
        C11621q c11621q;
        Throwable th2;
        InterfaceC11598c interfaceC11598c;
        File file2;
        C11620p<T> c11620p2;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f42654z;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f42654z = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, interfaceC4681b);
            }
        } else {
            bVar = new b(this, interfaceC4681b);
        }
        Object obj = bVar.f42652x;
        Object objM24843e = C5447c.m24843e();
        ?? r10 = bVar.f42654z;
        try {
            try {
                try {
                    try {
                        if (r10 == 0) {
                            C13947o.m52701b(obj);
                            m45115f();
                            m45116g(this.file);
                            InterfaceC7383a interfaceC7383a2 = this.transactionMutex;
                            bVar.f42648t = this;
                            bVar.f42649u = function2;
                            bVar.f42650v = interfaceC7383a2;
                            bVar.f42654z = 1;
                            if (interfaceC7383a2.mo221d(null, bVar) != objM24843e) {
                                c11620p = this;
                                interfaceC7383a = interfaceC7383a2;
                            }
                            return objM24843e;
                        }
                        if (r10 != 1) {
                            if (r10 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC11598c = (InterfaceC11598c) bVar.f42651w;
                            File file3 = (File) bVar.f42650v;
                            interfaceC7383a = (InterfaceC7383a) bVar.f42649u;
                            c11620p2 = (C11620p) bVar.f42648t;
                            try {
                                C13947o.m52701b(obj);
                                file2 = file3;
                                Unit unit = Unit.f28062a;
                                try {
                                    interfaceC11598c.close();
                                    th = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                if (th == null) {
                                    throw th;
                                }
                                if (file2.exists() && !C11617m.m45103a(file2, c11620p2.file)) {
                                    throw new IOException("Unable to rename " + file2 + " to " + c11620p2.file + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                }
                                Unit unit2 = Unit.f28062a;
                                interfaceC7383a.mo223f(null);
                                return Unit.f28062a;
                            } catch (Throwable th4) {
                                th2 = th4;
                                try {
                                    interfaceC11598c.close();
                                } catch (Throwable th5) {
                                    C13927a.m52660a(th2, th5);
                                }
                                throw th2;
                            }
                        }
                        InterfaceC7383a interfaceC7383a3 = (InterfaceC7383a) bVar.f42650v;
                        Function2<? super InterfaceC11615k0<T>, ? super InterfaceC4681b<? super Unit>, ? extends Object> function3 = (Function2) bVar.f42649u;
                        c11620p = (C11620p) bVar.f42648t;
                        C13947o.m52701b(obj);
                        interfaceC7383a = interfaceC7383a3;
                        function2 = function3;
                        bVar.f42648t = c11620p;
                        bVar.f42649u = interfaceC7383a;
                        bVar.f42650v = file;
                        bVar.f42651w = c11621q;
                        bVar.f42654z = 2;
                        if (function2.invoke(c11621q, bVar) != objM24843e) {
                            file2 = file;
                            c11620p2 = c11620p;
                            interfaceC11598c = c11621q;
                            Unit unit3 = Unit.f28062a;
                            interfaceC11598c.close();
                            th = null;
                            if (th == null) {
                                throw th;
                            }
                            if (file2.exists()) {
                                throw new IOException("Unable to rename " + file2 + " to " + c11620p2.file + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                            }
                            Unit unit4 = Unit.f28062a;
                            interfaceC7383a.mo223f(null);
                            return Unit.f28062a;
                        }
                        return objM24843e;
                    } catch (Throwable th6) {
                        th2 = th6;
                        interfaceC11598c = c11621q;
                        interfaceC11598c.close();
                        throw th2;
                    }
                    c11621q = new C11621q(file, c11620p.serializer);
                } catch (IOException e10) {
                    e = e10;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(c11620p.file.getAbsolutePath() + ".tmp");
            } catch (Throwable th7) {
                r10.mo223f(null);
                throw th7;
            }
        } catch (IOException e11) {
            e = e11;
            file = objM24843e;
        }
    }

    @Override // p468u3.InterfaceC11605f0
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public InterfaceC11624t getCoordinator() {
        return this.coordinator;
    }

    @Override // p468u3.InterfaceC11598c
    public void close() {
        this.closed.set(true);
        this.onClose.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b A[Catch: all -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x007c, blocks: (B:31:0x007b, B:40:0x008c, B:39:0x0089, B:36:0x0084), top: B:52:0x0022, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [u3.p] */
    /* JADX WARN: Type inference failed for: r0v14, types: [u3.p] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, u3.p$a] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [u3.p] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [pu.n, pu.n<? super u3.y<T>, ? super java.lang.Boolean, ? super eu.b<? super R>, ? extends java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // p468u3.InterfaceC11605f0
    @Nullable
    /* JADX INFO: renamed from: d */
    public <R> Object mo45032d(@NotNull InterfaceC10125n<? super InterfaceC11629y<T>, ? super Boolean, ? super InterfaceC4681b<? super R>, ? extends Object> interfaceC10125n, @NotNull InterfaceC4681b<? super R> interfaceC4681b) throws Throwable {
        ?? aVar;
        Throwable th2;
        InterfaceC11598c interfaceC11598c;
        ?? r10;
        ?? r11;
        if (interfaceC4681b instanceof a) {
            a aVar2 = (a) interfaceC4681b;
            int i10 = aVar2.f42647y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar2.f42647y = i10 - Integer.MIN_VALUE;
                aVar = aVar2;
            } else {
                aVar = new a(this, interfaceC4681b);
            }
        } else {
            aVar = new a(this, interfaceC4681b);
        }
        Object obj = aVar.f42645w;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f42647y;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC10125n = (InterfaceC10125n<? super InterfaceC11629y<T>, ? super Boolean, ? super InterfaceC4681b<? super R>, ? extends Object>) aVar.f42644v;
                interfaceC11598c = (InterfaceC11598c) aVar.f42643u;
                aVar = (C11620p) aVar.f42642t;
                try {
                    C13947o.m52701b(obj);
                    r11 = aVar;
                    r10 = interfaceC10125n;
                    try {
                        interfaceC11598c.close();
                        th = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r10 != 0) {
                        InterfaceC7383a.a.m30871c(r11.transactionMutex, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th4) {
                    th2 = th4;
                    try {
                        interfaceC11598c.close();
                    } catch (Throwable th5) {
                        C13927a.m52660a(th2, th5);
                    }
                    throw th2;
                }
            }
            C13947o.m52701b(obj);
            m45115f();
            boolean zM30870b = InterfaceC7383a.a.m30870b(this.transactionMutex, null, 1, null);
            try {
                C11618n c11618n = new C11618n(this.file, this.serializer);
                try {
                    Boolean boolM26361a = C6005b.m26361a(zM30870b);
                    aVar.f42642t = this;
                    aVar.f42643u = c11618n;
                    aVar.f42644v = zM30870b;
                    aVar.f42647y = 1;
                    Object objInvoke = interfaceC10125n.invoke(c11618n, boolM26361a, aVar);
                    if (objInvoke == objM24843e) {
                        return objM24843e;
                    }
                    obj = objInvoke;
                    r10 = zM30870b;
                    r11 = this;
                    interfaceC11598c = c11618n;
                    interfaceC11598c.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r10 != 0) {
                        InterfaceC7383a.a.m30871c(r11.transactionMutex, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th6) {
                    th2 = th6;
                    interfaceC10125n = zM30870b;
                    aVar = this;
                    interfaceC11598c = c11618n;
                    interfaceC11598c.close();
                    throw th2;
                }
            } catch (Throwable th7) {
                th = th7;
                interfaceC10125n = zM30870b;
                aVar = this;
                if (interfaceC10125n != 0) {
                    InterfaceC7383a.a.m30871c(aVar.transactionMutex, null, 1, null);
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            if (interfaceC10125n != 0) {
                InterfaceC7383a.a.m30871c(aVar.transactionMutex, null, 1, null);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m45116g(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of " + file);
        }
    }
}
