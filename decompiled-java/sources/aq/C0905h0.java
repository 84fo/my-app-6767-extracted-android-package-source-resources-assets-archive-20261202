package aq;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p143g.AbstractC5477d;
import p143g.InterfaceC5475b;
import p143g.InterfaceC5476c;
import p158h.AbstractC6062a;
import p235k2.C6948c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: aq.h0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00028\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001b¨\u0006\u001d"}, m29992d2 = {"Laq/h0;", "I", "O", "Lg/d;", "Lh/a;", "contract", "Lg/b;", "callback", "<init>", "(Lh/a;Lg/b;)V", "input", "Lk2/c;", "options", BuildConfig.FLAVOR, "c", "(Ljava/lang/Object;Lk2/c;)V", "d", "()V", "Lg/c;", "activityResultCaller", "e", "(Lg/c;)V", "a", "Lh/a;", "()Lh/a;", "b", "Lg/b;", "Lg/d;", "currentLauncher", "launchers_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0905h0<I, O> extends AbstractC5477d<I> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC6062a<I, O> contract;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5475b<O> callback;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public AbstractC5477d<I> currentLauncher;

    public C0905h0(@NotNull AbstractC6062a<I, O> contract, @NotNull InterfaceC5475b<O> callback) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.contract = contract;
        this.callback = callback;
    }

    @Override // p143g.AbstractC5477d
    @NotNull
    /* JADX INFO: renamed from: a */
    public AbstractC6062a<I, O> mo5385a() {
        return this.contract;
    }

    @Override // p143g.AbstractC5477d
    /* JADX INFO: renamed from: c */
    public void mo5386c(I input, @Nullable C6948c options) {
        AbstractC5477d<I> abstractC5477d = this.currentLauncher;
        if (abstractC5477d != null) {
            abstractC5477d.mo5386c(input, options);
        }
    }

    @Override // p143g.AbstractC5477d
    /* JADX INFO: renamed from: d */
    public void mo5387d() {
        AbstractC5477d<I> abstractC5477d = this.currentLauncher;
        if (abstractC5477d != null) {
            abstractC5477d.mo5387d();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5388e(@NotNull InterfaceC5476c activityResultCaller) {
        Intrinsics.checkNotNullParameter(activityResultCaller, "activityResultCaller");
        this.currentLauncher = activityResultCaller.mo20193h(mo5385a(), this.callback);
    }
}
