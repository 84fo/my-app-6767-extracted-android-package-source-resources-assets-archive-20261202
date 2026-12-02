package p584y6;

import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC0965d2;
import p124f7.C4970s;
import p140fu.C5447c;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: renamed from: y6.l */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Ly6/l;", "Ly6/q;", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/l;", "lifecycle", "Lav/d2;", "job", "<init>", "(Landroidx/lifecycle/l;Lav/d2;)V", BuildConfig.FLAVOR, "start", "()V", "c", "(Leu/b;)Ljava/lang/Object;", "e", "d", "Landroidx/lifecycle/s;", "owner", "onDestroy", "(Landroidx/lifecycle/s;)V", "a", "Landroidx/lifecycle/l;", "b", "Lav/d2;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13153l implements InterfaceC13158q, InterfaceC0690f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC0702l lifecycle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0965d2 job;

    public C13153l(@NotNull AbstractC0702l abstractC0702l, @NotNull InterfaceC0965d2 interfaceC0965d2) {
        this.lifecycle = abstractC0702l;
        this.job = interfaceC0965d2;
    }

    @Override // p584y6.InterfaceC13158q
    @Nullable
    /* JADX INFO: renamed from: c */
    public Object mo50345c(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        Object objM23784a = C4970s.m23784a(this.lifecycle, interfaceC4681b);
        return objM23784a == C5447c.m24843e() ? objM23784a : Unit.f28062a;
    }

    /* JADX INFO: renamed from: d */
    public void m50346d() {
        InterfaceC0965d2.a.m5621a(this.job, null, 1, null);
    }

    @Override // p584y6.InterfaceC13158q
    /* JADX INFO: renamed from: e */
    public void mo50347e() {
        this.lifecycle.mo3681d(this);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onDestroy(@NotNull InterfaceC0716s owner) {
        m50346d();
    }

    @Override // p584y6.InterfaceC13158q
    public void start() {
        this.lifecycle.mo3678a(this);
    }
}
