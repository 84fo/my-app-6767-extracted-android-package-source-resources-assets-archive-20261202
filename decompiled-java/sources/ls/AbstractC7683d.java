package ls;

import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import ls.InterfaceC7687h;
import org.jetbrains.annotations.NotNull;
import p019av.InterfaceC1021p0;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ls.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u0002*\u0004\b\u0002\u0010\u0004*\u0004\b\u0003\u0010\u00052\u00020\u0006B\u001f\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0002H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00028\u0001H\u0004¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00158\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00030\u00158\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b \u0010\u0019¨\u0006\""}, m29992d2 = {"Lls/d;", "PropsT", "Lls/h;", "StateT", "OutputT", "RenderingT", BuildConfig.FLAVOR, "initialProp", "Landroidx/lifecycle/l0;", "savedStateHandle", "Lav/p0;", "baseScope", "<init>", "(Ljava/lang/Object;Landroidx/lifecycle/l0;Lav/p0;)V", "output", BuildConfig.FLAVOR, "e", "(Ljava/lang/Object;)V", "newState", "f", "(Lls/h;)V", "Ldv/c0;", "a", "Ldv/c0;", "b", "()Ldv/c0;", "props", "Lls/g;", "Lls/g;", "d", "()Lls/g;", "workflowContext", "c", "rendering", "workflows_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC7683d<PropsT, StateT extends InterfaceC7687h, OutputT, RenderingT> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<PropsT> props;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C7686g<StateT> workflowContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<OutputT> output;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<RenderingT> rendering;

    public AbstractC7683d(PropsT propst, @NotNull C0703l0 savedStateHandle, @NotNull InterfaceC1021p0 baseScope) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(baseScope, "baseScope");
        this.props = C3941r0.m20075a(propst);
        this.workflowContext = new C7686g<>(savedStateHandle, baseScope);
        this.output = C3941r0.m20075a(null);
        this.rendering = C3941r0.m20075a(null);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3911c0<OutputT> m31739a() {
        return this.output;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final InterfaceC3911c0<PropsT> m31740b() {
        return this.props;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final InterfaceC3911c0<RenderingT> m31741c() {
        return this.rendering;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final C7686g<StateT> m31742d() {
        return this.workflowContext;
    }

    /* JADX INFO: renamed from: e */
    public void m31743e(OutputT output) {
        if (this.output.getValue() != null) {
            return;
        }
        this.output.setValue(output);
    }

    /* JADX INFO: renamed from: f */
    public final void m31744f(StateT newState) {
        this.workflowContext.m31762p(newState);
    }
}
