package sn;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6005b;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3941r0;
import p087dv.InterfaceC3937p0;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sn.u0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u000fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0096@¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, m29992d2 = {"Lsn/u0;", "Lsn/i;", "Landroid/view/View;", "previewView", "<init>", "(Landroid/view/View;)V", BuildConfig.FLAVOR, "j", "()V", "destroy", BuildConfig.FLAVOR, "enable", "a", "(Z)V", "d", "Lzt/n;", "Ljava/io/File;", "g", "(Leu/b;)Ljava/lang/Object;", "i", "k", "enableAnalyzer", "e", "Landroid/view/View;", "c", "()Landroid/view/View;", "Ldv/p0;", "Lsn/y;", "b", "()Ldv/p0;", "cameraState", "Lsn/v;", "f", "()Lsn/v;", "cameraProperties", "h", "()Z", "isRecordingLocally", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11059u0 implements InterfaceC11031i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View previewView;

    public C11059u0(@NotNull View previewView) {
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        this.previewView = previewView;
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: a */
    public void mo43369a(boolean enable) {
    }

    @Override // sn.InterfaceC11031i
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceC3937p0<InterfaceC11066y> mo43370b() {
        return C3941r0.m20075a(InterfaceC11066y.c.f40985a);
    }

    @Override // sn.InterfaceC11031i
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public View getPreviewView() {
        return this.previewView;
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: d */
    public void mo43372d() {
    }

    @Override // sn.InterfaceC11031i
    public void destroy() {
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: e */
    public void mo43373e(boolean enableAnalyzer) {
    }

    @Override // sn.InterfaceC11031i
    @NotNull
    /* JADX INFO: renamed from: f */
    public C11060v mo43374f() {
        return new C11060v(null, null, null, 0, 0, 31, null);
    }

    @Override // sn.InterfaceC11031i
    @Nullable
    /* JADX INFO: renamed from: g */
    public Object mo43375g(@NotNull InterfaceC4681b<? super C13946n<? extends File>> interfaceC4681b) {
        C13946n.Companion companion = C13946n.INSTANCE;
        return C13946n.m52691b(C13947o.m52700a(new C11061v0()));
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: h */
    public boolean getRecordingOngoing() {
        return false;
    }

    @Override // sn.InterfaceC11031i
    @Nullable
    /* JADX INFO: renamed from: i */
    public Object mo43377i(@NotNull InterfaceC4681b<? super C13946n<Boolean>> interfaceC4681b) {
        C13946n.Companion companion = C13946n.INSTANCE;
        return C13946n.m52691b(C6005b.m26361a(false));
    }

    @Override // sn.InterfaceC11031i
    /* JADX INFO: renamed from: j */
    public void mo43378j() {
    }

    @Override // sn.InterfaceC11031i
    @Nullable
    /* JADX INFO: renamed from: k */
    public Object mo43379k(@NotNull InterfaceC4681b<? super C13946n<? extends File>> interfaceC4681b) {
        C13946n.Companion companion = C13946n.INSTANCE;
        return C13946n.m52691b(C13947o.m52700a(new C11061v0()));
    }
}
