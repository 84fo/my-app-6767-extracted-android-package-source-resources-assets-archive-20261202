package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6011h;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5446b;
import p140fu.C5447c;
import p634zt.C13946n;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: av.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u000f\u000bB\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0086@¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u000b\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¨\u0006\u0010"}, m29992d2 = {"Lav/e;", "T", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lav/w0;", "deferreds", "<init>", "([Lav/w0;)V", BuildConfig.FLAVOR, "c", "(Leu/b;)Ljava/lang/Object;", "a", "[Lav/w0;", "Lkotlinx/atomicfu/AtomicInt;", "notCompletedCount", "b", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0967e<T> {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4331b = AtomicIntegerFieldUpdater.newUpdater(C0967e.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1049w0<T>[] deferreds;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* JADX INFO: renamed from: av.e$a */
    @Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R<\u0010\u001d\u001a\u000e\u0018\u00010\u0016R\b\u0012\u0004\u0012\u00028\u00000\u00172\u0012\u0010\u0018\u001a\u000e\u0018\u00010\u0016R\b\u0012\u0004\u0012\u00028\u00000\u00178F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001d\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0018\u00010\u0016R\b\u0012\u0004\u0012\u00028\u00000\u00170\"8\u0002X\u0082\u0004¨\u0006$"}, m29992d2 = {"Lav/e$a;", "Lav/i2;", "Lav/n;", BuildConfig.FLAVOR, "continuation", "<init>", "(Lav/e;Lav/n;)V", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "x", "(Ljava/lang/Throwable;)V", "e", "Lav/n;", "Lav/i1;", "f", "Lav/i1;", "A", "()Lav/i1;", "D", "(Lav/i1;)V", "handle", "Lav/e$b;", "Lav/e;", "value", "z", "()Lav/e$b;", "C", "(Lav/e$b;)V", "disposer", BuildConfig.FLAVOR, "w", "()Z", "onCancelling", "Lkotlinx/atomicfu/AtomicRef;", "_disposer", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class a extends AbstractC0990i2 {

        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f4333h = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC1012n<List<? extends T>> continuation;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public InterfaceC0989i1 handle;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC1012n<? super List<? extends T>> interfaceC1012n) {
            this.continuation = interfaceC1012n;
        }

        @NotNull
        /* JADX INFO: renamed from: A */
        public final InterfaceC0989i1 m5635A() {
            InterfaceC0989i1 interfaceC0989i1 = this.handle;
            if (interfaceC0989i1 != null) {
                return interfaceC0989i1;
            }
            Intrinsics.m30319u("handle");
            return null;
        }

        /* JADX INFO: renamed from: C */
        public final void m5636C(@Nullable C0967e<T>.b bVar) {
            f4333h.set(this, bVar);
        }

        /* JADX INFO: renamed from: D */
        public final void m5637D(@NotNull InterfaceC0989i1 interfaceC0989i1) {
            this.handle = interfaceC0989i1;
        }

        @Override // p019av.AbstractC0990i2
        /* JADX INFO: renamed from: w */
        public boolean mo5592w() {
            return false;
        }

        @Override // p019av.AbstractC0990i2
        /* JADX INFO: renamed from: x */
        public void mo5593x(@Nullable Throwable cause) {
            if (cause != null) {
                Object objMo5843l = this.continuation.mo5843l(cause);
                if (objMo5843l != null) {
                    this.continuation.mo5838L(objMo5843l);
                    C0967e<T>.b bVarM5638z = m5638z();
                    if (bVarM5638z != null) {
                        bVarM5638z.m5639a();
                        return;
                    }
                    return;
                }
                return;
            }
            if (C0967e.m5632d().decrementAndGet(C0967e.this) == 0) {
                InterfaceC1012n<List<? extends T>> interfaceC1012n = this.continuation;
                InterfaceC1049w0[] interfaceC1049w0Arr = C0967e.this.deferreds;
                ArrayList arrayList = new ArrayList(interfaceC1049w0Arr.length);
                for (InterfaceC1049w0 interfaceC1049w0 : interfaceC1049w0Arr) {
                    arrayList.add(interfaceC1049w0.mo5953f());
                }
                interfaceC1012n.resumeWith(C13946n.m52691b(arrayList));
            }
        }

        @Nullable
        /* JADX INFO: renamed from: z */
        public final C0967e<T>.b m5638z() {
            return (b) f4333h.get(this);
        }
    }

    /* JADX INFO: renamed from: av.e$b */
    @Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f0\u0003R\b\u0012\u0004\u0012\u00028\u00000\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f0\u0003R\b\u0012\u0004\u0012\u00028\u00000\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lav/e$b;", "Lav/m;", BuildConfig.FLAVOR, "Lav/e$a;", "Lav/e;", "nodes", "<init>", "(Lav/e;[Lav/e$a;)V", BuildConfig.FLAVOR, "a", "()V", BuildConfig.FLAVOR, "cause", "d", "(Ljava/lang/Throwable;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "[Lav/e$a;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class b implements InterfaceC1007m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C0967e<T>.a[] nodes;

        public b(C0967e<T>.a[] aVarArr) {
            this.nodes = aVarArr;
        }

        /* JADX INFO: renamed from: a */
        public final void m5639a() {
            for (C0967e<T>.a aVar : this.nodes) {
                aVar.m5635A().mo5685a();
            }
        }

        @Override // p019av.InterfaceC1007m
        /* JADX INFO: renamed from: d */
        public void mo5640d(@Nullable Throwable cause) {
            m5639a();
        }

        @NotNull
        public String toString() {
            return "DisposeHandlersOnCancel[" + this.nodes + ']';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0967e(@NotNull InterfaceC1049w0<? extends T>[] interfaceC1049w0Arr) {
        this.deferreds = interfaceC1049w0Arr;
        this.notCompletedCount$volatile = interfaceC1049w0Arr.length;
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater m5632d() {
        return f4331b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final Object m5633c(@NotNull InterfaceC4681b<? super List<? extends T>> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        int length = this.deferreds.length;
        a[] aVarArr = new a[length];
        for (int i10 = 0; i10 < length; i10++) {
            InterfaceC1049w0 interfaceC1049w0 = this.deferreds[i10];
            interfaceC1049w0.start();
            a aVar = new a(c1020p);
            aVar.m5637D(C0985h2.m5697l(interfaceC1049w0, false, aVar, 1, null));
            Unit unit = Unit.f28062a;
            aVarArr[i10] = aVar;
        }
        C0967e<T>.b bVar = new b(aVarArr);
        for (int i11 = 0; i11 < length; i11++) {
            aVarArr[i11].m5636C(bVar);
        }
        if (c1020p.mo5840d()) {
            bVar.m5639a();
        } else {
            C1028r.m5927c(c1020p, bVar);
        }
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y;
    }
}
