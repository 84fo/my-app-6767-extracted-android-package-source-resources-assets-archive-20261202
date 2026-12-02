package p397qr;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p087dv.C3923i0;
import p087dv.C3924j;
import p087dv.C3941r0;
import p087dv.InterfaceC3909b0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.z */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR#\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u000b\u0010\u0011R0\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u0014\u0010\u0006¨\u0006\u001d"}, m29992d2 = {"Lqr/z;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lqr/f5;", "initialFiles", "<init>", "(Ljava/util/List;)V", BuildConfig.FLAVOR, "b", "()V", "Ldv/c0;", "a", "Ldv/c0;", "_selectedFiles", "Ldv/h;", "Ldv/h;", "getOnFilesChanged", "()Ldv/h;", "onFilesChanged", "Ldv/b0;", "c", "Ldv/b0;", "_pickRequested", "d", "onPickRequested", "value", "getSelectedFiles", "()Ljava/util/List;", "selectedFiles", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10537z {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<List<SelectedFile>> _selectedFiles;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3920h<List<SelectedFile>> onFilesChanged;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3909b0<Unit> _pickRequested;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3920h<Unit> onPickRequested;

    public C10537z(@NotNull List<SelectedFile> initialFiles) {
        Intrinsics.checkNotNullParameter(initialFiles, "initialFiles");
        InterfaceC3911c0<List<SelectedFile>> interfaceC3911c0M20075a = C3941r0.m20075a(initialFiles);
        this._selectedFiles = interfaceC3911c0M20075a;
        this.onFilesChanged = C3924j.m20013n(interfaceC3911c0M20075a, 1);
        InterfaceC3909b0<Unit> interfaceC3909b0M19973b = C3923i0.m19973b(0, 1, null, 5, null);
        this._pickRequested = interfaceC3909b0M19973b;
        this.onPickRequested = interfaceC3909b0M19973b;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC3920h<Unit> m41734a() {
        return this.onPickRequested;
    }

    /* JADX INFO: renamed from: b */
    public final void m41735b() {
        this._pickRequested.mo19922a(Unit.f28062a);
    }

    /* JADX INFO: renamed from: c */
    public final void m41736c(@NotNull List<SelectedFile> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._selectedFiles.setValue(value);
    }
}
