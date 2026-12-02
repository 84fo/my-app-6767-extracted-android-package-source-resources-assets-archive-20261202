package aq;

import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p143g.AbstractC5477d;
import p143g.C5483j;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: aq.i */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Laq/i;", BuildConfig.FLAVOR, "Lg/d;", "Landroid/net/Uri;", "pictureLaunchResultLauncher", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "openDocumentsResultLauncher", "Lg/j;", "selectFromPhotoLibraryLauncher", "<init>", "(Lg/d;Lg/d;Lg/d;)V", "c", "()Lg/d;", "a", "b", "Lg/d;", "launchers_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0906i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC5477d<Uri> pictureLaunchResultLauncher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC5477d<String[]> openDocumentsResultLauncher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC5477d<C5483j> selectFromPhotoLibraryLauncher;

    public C0906i(@NotNull AbstractC5477d<Uri> pictureLaunchResultLauncher, @NotNull AbstractC5477d<String[]> openDocumentsResultLauncher, @NotNull AbstractC5477d<C5483j> selectFromPhotoLibraryLauncher) {
        Intrinsics.checkNotNullParameter(pictureLaunchResultLauncher, "pictureLaunchResultLauncher");
        Intrinsics.checkNotNullParameter(openDocumentsResultLauncher, "openDocumentsResultLauncher");
        Intrinsics.checkNotNullParameter(selectFromPhotoLibraryLauncher, "selectFromPhotoLibraryLauncher");
        this.pictureLaunchResultLauncher = pictureLaunchResultLauncher;
        this.openDocumentsResultLauncher = openDocumentsResultLauncher;
        this.selectFromPhotoLibraryLauncher = selectFromPhotoLibraryLauncher;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AbstractC5477d<String[]> m5389a() {
        return this.openDocumentsResultLauncher;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final AbstractC5477d<C5483j> m5390b() {
        return this.selectFromPhotoLibraryLauncher;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final AbstractC5477d<Uri> m5391c() {
        return this.pictureLaunchResultLauncher;
    }
}
