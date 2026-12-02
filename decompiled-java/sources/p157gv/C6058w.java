package p157gv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p019av.AbstractC1003l0;
import p019av.C1045v0;
import p019av.InterfaceC0989i1;
import p019av.InterfaceC1012n;
import p019av.InterfaceC1057y0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: gv.w */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0017¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ,\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m29992d2 = {"Lgv/w;", "Lav/l0;", "Lav/y0;", "dispatcher", BuildConfig.FLAVOR, "name", "<init>", "(Lav/l0;Ljava/lang/String;)V", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "N", "(Lkotlin/coroutines/CoroutineContext;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", BuildConfig.FLAVOR, "I", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "L", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "timeMillis", "Lav/n;", "continuation", "A", "(JLav/n;)V", "Lav/i1;", "g", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lav/i1;", "d", "Lav/l0;", "e", "Ljava/lang/String;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6058w extends AbstractC1003l0 implements InterfaceC1057y0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC1057y0 f23334c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 dispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public C6058w(@NotNull AbstractC1003l0 abstractC1003l0, @NotNull String str) {
        InterfaceC1057y0 interfaceC1057y0 = abstractC1003l0 instanceof InterfaceC1057y0 ? (InterfaceC1057y0) abstractC1003l0 : null;
        this.f23334c = interfaceC1057y0 == null ? C1045v0.m5948a() : interfaceC1057y0;
        this.dispatcher = abstractC1003l0;
        this.name = str;
    }

    @Override // p019av.InterfaceC1057y0
    /* JADX INFO: renamed from: A */
    public void mo5853A(long timeMillis, @NotNull InterfaceC1012n<? super Unit> continuation) {
        this.f23334c.mo5853A(timeMillis, continuation);
    }

    @Override // p019av.AbstractC1003l0
    /* JADX INFO: renamed from: I */
    public void mo4963I(@NotNull CoroutineContext context, @NotNull Runnable block) {
        this.dispatcher.mo4963I(context, block);
    }

    @Override // p019av.AbstractC1003l0
    /* JADX INFO: renamed from: L */
    public void mo5817L(@NotNull CoroutineContext context, @NotNull Runnable block) {
        this.dispatcher.mo5817L(context, block);
    }

    @Override // p019av.AbstractC1003l0
    /* JADX INFO: renamed from: N */
    public boolean mo4964N(@NotNull CoroutineContext context) {
        return this.dispatcher.mo4964N(context);
    }

    @Override // p019av.InterfaceC1057y0
    @NotNull
    /* JADX INFO: renamed from: g */
    public InterfaceC0989i1 mo5867g(long timeMillis, @NotNull Runnable block, @NotNull CoroutineContext context) {
        return this.f23334c.mo5867g(timeMillis, block, context);
    }

    @Override // p019av.AbstractC1003l0
    @NotNull
    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getName() {
        return this.name;
    }
}
