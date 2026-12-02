package p602yq;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p121f4.ComponentCallbacksC4919q;
import p226jq.C6911h;
import p319o.C9065d;
import p438s5.InterfaceC10880a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: yq.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0017\u0010\u0005J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0011\u0010\t\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006%"}, m29992d2 = {"Lyq/a;", "Ls5/a;", "T", "Lf4/q;", "<init>", "()V", BuildConfig.FLAVOR, "d2", "()Z", "binding", BuildConfig.FLAVOR, "e2", "(Ls5/a;)V", "Landroid/content/Context;", "context", "C0", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/LayoutInflater;", "O0", "(Landroid/os/Bundle;)Landroid/view/LayoutInflater;", "M0", "N0", "v", "()Landroid/content/Context;", "Lyq/d;", "c2", "()Lyq/d;", "f0", "Ls5/a;", "_binding", "g0", "Landroid/content/Context;", "themedContext", "b2", "()Ls5/a;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public class C13362a<T extends InterfaceC10880a> extends ComponentCallbacksC4919q {

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    @Nullable
    public T _binding;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    @Nullable
    public Context themedContext;

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: C0 */
    public void mo6963C0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo6963C0(context);
        InterfaceC13365d interfaceC13365dM50978c2 = m50978c2();
        if (interfaceC13365dM50978c2 == null || !interfaceC13365dM50978c2.isInline()) {
            this.themedContext = context;
        } else {
            Integer theme = interfaceC13365dM50978c2.getTheme();
            this.themedContext = new C9065d(context, (theme == null || theme.intValue() == 0) ? C6911h.f27287c : theme.intValue());
        }
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: M0 */
    public void mo7016M0() {
        super.mo7016M0();
        this._binding = null;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: N0 */
    public void mo6967N0() {
        super.mo6967N0();
        this.themedContext = null;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @NotNull
    /* JADX INFO: renamed from: O0 */
    public LayoutInflater mo23409O0(@Nullable Bundle savedInstanceState) {
        LayoutInflater layoutInflaterMo23409O0 = super.mo23409O0(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterMo23409O0, "onGetLayoutInflater(...)");
        Context contextMo17065v = this.themedContext;
        if (contextMo17065v == null) {
            contextMo17065v = mo17065v();
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflaterMo23409O0.cloneInContext(contextMo17065v);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
        return layoutInflaterCloneInContext;
    }

    @NotNull
    /* JADX INFO: renamed from: b2 */
    public final T m50977b2() {
        T t8 = this._binding;
        Intrinsics.checkNotNull(t8);
        return t8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c2 */
    public final InterfaceC13365d m50978c2() {
        for (ComponentCallbacksC4919q componentCallbacksC4919qM23452J = m23452J(); componentCallbacksC4919qM23452J != 0; componentCallbacksC4919qM23452J = componentCallbacksC4919qM23452J.m23452J()) {
            if (componentCallbacksC4919qM23452J instanceof InterfaceC13365d) {
                return (InterfaceC13365d) componentCallbacksC4919qM23452J;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d2 */
    public final boolean m50979d2() {
        return this._binding != null;
    }

    /* JADX INFO: renamed from: e2 */
    public final void m50980e2(@NotNull T binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this._binding = binding;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @Nullable
    /* JADX INFO: renamed from: v */
    public Context mo17065v() {
        Context context = this.themedContext;
        return context == null ? super.mo17065v() : context;
    }
}
