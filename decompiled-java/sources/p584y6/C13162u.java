package p584y6;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p019av.InterfaceC1049w0;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: y6.u */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m29992d2 = {"Ly6/u;", "Ly6/d;", "Landroid/view/View;", "view", "Lav/w0;", "Ly6/k;", "job", "<init>", "(Landroid/view/View;Lav/w0;)V", BuildConfig.FLAVOR, "a", "()V", "Landroid/view/View;", "b", "Lav/w0;", "()Lav/w0;", "d", "(Lav/w0;)V", BuildConfig.FLAVOR, "c", "()Z", "isDisposed", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13162u implements InterfaceC13145d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public volatile InterfaceC1049w0<? extends InterfaceC13152k> job;

    public C13162u(@NotNull View view, @NotNull InterfaceC1049w0<? extends InterfaceC13152k> interfaceC1049w0) {
        this.view = view;
        this.job = interfaceC1049w0;
    }

    @Override // p584y6.InterfaceC13145d
    /* JADX INFO: renamed from: a */
    public void mo50231a() {
        if (m50365c()) {
            return;
        }
        C13165x.m50373a(this.view).m50369a();
    }

    @Override // p584y6.InterfaceC13145d
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceC1049w0<InterfaceC13152k> mo50232b() {
        return this.job;
    }

    /* JADX INFO: renamed from: c */
    public boolean m50365c() {
        return C13165x.m50373a(this.view).m50371c(this);
    }

    /* JADX INFO: renamed from: d */
    public void m50366d(@NotNull InterfaceC1049w0<? extends InterfaceC13152k> interfaceC1049w0) {
        this.job = interfaceC1049w0;
    }
}
