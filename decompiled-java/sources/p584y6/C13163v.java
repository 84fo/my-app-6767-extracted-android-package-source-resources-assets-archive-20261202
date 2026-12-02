package p584y6;

import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0714r;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC0965d2;
import p043c7.InterfaceC1494d;
import p124f7.C4970s;
import p140fu.C5447c;
import p265l6.InterfaceC7468s;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: renamed from: y6.v */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0018\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m29992d2 = {"Ly6/v;", "Ly6/q;", "Landroidx/lifecycle/f;", "Ll6/s;", "imageLoader", "Ly6/g;", "initialRequest", "Lc7/d;", "target", "Landroidx/lifecycle/l;", "lifecycle", "Lav/d2;", "job", "<init>", "(Ll6/s;Ly6/g;Lc7/d;Landroidx/lifecycle/l;Lav/d2;)V", BuildConfig.FLAVOR, "f", "()V", "b", "start", "c", "(Leu/b;)Ljava/lang/Object;", "d", "Landroidx/lifecycle/s;", "owner", "onDestroy", "(Landroidx/lifecycle/s;)V", "a", "Ll6/s;", "Ly6/g;", "Lc7/d;", "Landroidx/lifecycle/l;", "e", "Lav/d2;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13163v implements InterfaceC13158q, InterfaceC0690f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7468s imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ImageRequest initialRequest;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1494d<?> target;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final AbstractC0702l lifecycle;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0965d2 job;

    public C13163v(@NotNull InterfaceC7468s interfaceC7468s, @NotNull ImageRequest imageRequest, @NotNull InterfaceC1494d<?> interfaceC1494d, @Nullable AbstractC0702l abstractC0702l, @NotNull InterfaceC0965d2 interfaceC0965d2) {
        this.imageLoader = interfaceC7468s;
        this.initialRequest = imageRequest;
        this.target = interfaceC1494d;
        this.lifecycle = abstractC0702l;
        this.job = interfaceC0965d2;
    }

    @Override // p584y6.InterfaceC13158q
    /* JADX INFO: renamed from: b */
    public void mo50361b() {
        if (this.target.getView().isAttachedToWindow()) {
            return;
        }
        C13165x.m50373a(this.target.getView()).m50372d(this);
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // p584y6.InterfaceC13158q
    @Nullable
    /* JADX INFO: renamed from: c */
    public Object mo50345c(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM23784a;
        AbstractC0702l abstractC0702l = this.lifecycle;
        return (abstractC0702l == null || (objM23784a = C4970s.m23784a(abstractC0702l, interfaceC4681b)) != C5447c.m24843e()) ? Unit.f28062a : objM23784a;
    }

    /* JADX INFO: renamed from: d */
    public void m50367d() {
        AbstractC0702l abstractC0702l;
        InterfaceC0965d2.a.m5621a(this.job, null, 1, null);
        InterfaceC1494d<?> interfaceC1494d = this.target;
        if ((interfaceC1494d instanceof InterfaceC0714r) && (abstractC0702l = this.lifecycle) != null) {
            abstractC0702l.mo3681d((InterfaceC0714r) interfaceC1494d);
        }
        AbstractC0702l abstractC0702l2 = this.lifecycle;
        if (abstractC0702l2 != null) {
            abstractC0702l2.mo3681d(this);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m50368f() {
        this.imageLoader.mo31125d(this.initialRequest);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onDestroy(@NotNull InterfaceC0716s owner) {
        C13165x.m50373a(this.target.getView()).m50369a();
    }

    @Override // p584y6.InterfaceC13158q
    public void start() {
        AbstractC0702l abstractC0702l;
        AbstractC0702l abstractC0702l2 = this.lifecycle;
        if (abstractC0702l2 != null) {
            abstractC0702l2.mo3678a(this);
        }
        InterfaceC1494d<?> interfaceC1494d = this.target;
        if ((interfaceC1494d instanceof InterfaceC0714r) && (abstractC0702l = this.lifecycle) != null) {
            C4970s.m23785b(abstractC0702l, (InterfaceC0714r) interfaceC1494d);
        }
        C13165x.m50373a(this.target.getView()).m50372d(this);
    }
}
