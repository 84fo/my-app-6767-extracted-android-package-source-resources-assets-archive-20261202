package mn;

import com.github.luben.zstd.BuildConfig;
import cv.InterfaceC3485y;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import p019av.InterfaceC1021p0;
import p277ln.AbstractC7636r;
import p277ln.InterfaceC7616a;
import p277ln.InterfaceC7626h;
import p277ln.InterfaceC7635q;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mn.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00042\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00060\u0005:\u0002)$BI\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u001e\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00060\u000b¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012Jq\u0010\u001d\u001a\u00028\u0005\"\u0004\b\u0003\u0010\u0013\"\u0004\b\u0004\u0010\u0014\"\u0004\b\u0005\u0010\u00152\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00162\u0006\u0010\u0018\u001a\u00028\u00032\u0006\u0010\u001a\u001a\u00020\u00192$\u0010\u001c\u001a \u0012\u0004\u0012\u00028\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00060\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ>\u0010$\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\"\u0010#\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100!\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0010¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010'R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00078\bX\u0088\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010+R,\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00060\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010,R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R,\u00102\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00060\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u00101\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, m29992d2 = {"Lmn/f;", "PropsT", "StateT", "OutputT", "Lln/a;", "Lln/h;", "Lln/r;", "Lmn/f$a;", "renderer", "Lmn/f$b;", "sideEffectRunner", "Lcv/y;", "eventActionsChannel", "<init>", "(Lmn/f$a;Lmn/f$b;Lcv/y;)V", "value", BuildConfig.FLAVOR, "g", "(Lln/r;)V", "ChildPropsT", "ChildOutputT", "ChildRenderingT", "Lln/q;", "child", "props", BuildConfig.FLAVOR, "key", "Lkotlin/Function1;", "handler", "c", "(Lln/q;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lav/p0;", "Leu/b;", BuildConfig.FLAVOR, "sideEffect", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "f", "()V", "e", "a", "Lmn/f$a;", "Lmn/f$b;", "Lcv/y;", BuildConfig.FLAVOR, "d", "Z", "frozen", "()Lln/h;", "actionSink", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8119f<PropsT, StateT, OutputT> implements InterfaceC7616a<PropsT, StateT, OutputT>, InterfaceC7626h<AbstractC7636r<? super PropsT, StateT, ? extends OutputT>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final a<PropsT, StateT, OutputT> renderer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final b sideEffectRunner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3485y<AbstractC7636r<? super PropsT, StateT, ? extends OutputT>> eventActionsChannel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean frozen;

    /* JADX INFO: renamed from: mn.f$a */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0003\u0010\u0001*\u0004\b\u0004\u0010\u0002*\u0004\b\u0005\u0010\u00032\u00020\u0004Jq\u0010\u0010\u001a\u00028\b\"\u0004\b\u0006\u0010\u0005\"\u0004\b\u0007\u0010\u0006\"\u0004\b\b\u0010\u00072\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u0007\u0012\u0004\u0012\u00028\b0\b2\u0006\u0010\n\u001a\u00028\u00062\u0006\u0010\f\u001a\u00020\u000b2$\u0010\u000f\u001a \u0012\u0004\u0012\u00028\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u000e0\rH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lmn/f$a;", "PropsT", "StateT", "OutputT", BuildConfig.FLAVOR, "ChildPropsT", "ChildOutputT", "ChildRenderingT", "Lln/q;", "child", "props", BuildConfig.FLAVOR, "key", "Lkotlin/Function1;", "Lln/r;", "handler", "a", "(Lln/q;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public interface a<PropsT, StateT, OutputT> {
        /* JADX INFO: renamed from: a */
        <ChildPropsT, ChildOutputT, ChildRenderingT> ChildRenderingT mo32987a(@NotNull InterfaceC7635q<? super ChildPropsT, ? extends ChildOutputT, ? extends ChildRenderingT> child, ChildPropsT props, @NotNull String key, @NotNull Function1<? super ChildOutputT, ? extends AbstractC7636r<? super PropsT, StateT, ? extends OutputT>> handler);
    }

    /* JADX INFO: renamed from: mn.f$b */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J>\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m29992d2 = {"Lmn/f$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "key", "Lkotlin/Function2;", "Lav/p0;", "Leu/b;", BuildConfig.FLAVOR, "sideEffect", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public interface b {
        /* JADX INFO: renamed from: b */
        void mo32988b(@NotNull String key, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> sideEffect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8119f(@NotNull a<PropsT, StateT, OutputT> renderer, @NotNull b sideEffectRunner, @NotNull InterfaceC3485y<? super AbstractC7636r<? super PropsT, StateT, ? extends OutputT>> eventActionsChannel) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(sideEffectRunner, "sideEffectRunner");
        Intrinsics.checkNotNullParameter(eventActionsChannel, "eventActionsChannel");
        this.renderer = renderer;
        this.sideEffectRunner = sideEffectRunner;
        this.eventActionsChannel = eventActionsChannel;
    }

    @Override // p277ln.InterfaceC7616a
    /* JADX INFO: renamed from: b */
    public void mo31521b(@NotNull String key, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> sideEffect) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
        m32984e();
        this.sideEffectRunner.mo32988b(key, sideEffect);
    }

    @Override // p277ln.InterfaceC7616a
    /* JADX INFO: renamed from: c */
    public <ChildPropsT, ChildOutputT, ChildRenderingT> ChildRenderingT mo31522c(@NotNull InterfaceC7635q<? super ChildPropsT, ? extends ChildOutputT, ? extends ChildRenderingT> child, ChildPropsT props, @NotNull String key, @NotNull Function1<? super ChildOutputT, ? extends AbstractC7636r<? super PropsT, StateT, ? extends OutputT>> handler) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(handler, "handler");
        m32984e();
        return (ChildRenderingT) this.renderer.mo32987a(child, props, key, handler);
    }

    @Override // p277ln.InterfaceC7616a
    @NotNull
    /* JADX INFO: renamed from: d */
    public InterfaceC7626h<AbstractC7636r<? super PropsT, StateT, ? extends OutputT>> mo31523d() {
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final void m32984e() {
        if (this.frozen) {
            throw new IllegalStateException("RenderContext cannot be used after render method returns.");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m32985f() {
        m32984e();
        this.frozen = true;
    }

    @Override // p277ln.InterfaceC7626h
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo21498a(@NotNull AbstractC7636r<? super PropsT, StateT, ? extends OutputT> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!this.frozen) {
            throw new UnsupportedOperationException(Intrinsics.m30310l("Expected sink to not be sent to until after the render pass. Received action: ", value));
        }
        this.eventActionsChannel.offer(value);
    }
}
