package p303n6;

import android.content.res.AssetFileDescriptor;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.Callable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.AbstractC4734k;
import p115ew.C4717b0;
import p584y6.Options;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.z */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Ln6/s;", "Ly6/p;", "options", BuildConfig.FLAVOR, "animated", "Landroid/graphics/ImageDecoder$Source;", "b", "(Ln6/s;Ly6/p;Z)Landroid/graphics/ImageDecoder$Source;", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8633z {
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final ImageDecoder.Source m35560b(@NotNull InterfaceC8626s interfaceC8626s, @NotNull Options options, boolean z10) {
        C4717b0 c4717b0Mo35543b3;
        if (interfaceC8626s.getFileSystem() == AbstractC4734k.f19058b && (c4717b0Mo35543b3 = interfaceC8626s.mo35543b3()) != null) {
            return ImageDecoder.createSource(c4717b0Mo35543b3.toFile());
        }
        InterfaceC8626s.a metadata = interfaceC8626s.getMetadata();
        if (metadata instanceof C8608a) {
            return ImageDecoder.createSource(options.getContext().getAssets(), ((C8608a) metadata).getFilePath());
        }
        if ((metadata instanceof C8612e) && Build.VERSION.SDK_INT >= 29) {
            try {
                final AssetFileDescriptor assetFileDescriptor = ((C8612e) metadata).getAssetFileDescriptor();
                Os.lseek(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), OsConstants.SEEK_SET);
                return ImageDecoder.createSource((Callable<AssetFileDescriptor>) new Callable() { // from class: n6.y
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return C8633z.m35561c(assetFileDescriptor);
                    }
                });
            } catch (ErrnoException unused) {
                return null;
            }
        }
        if (metadata instanceof C8628u) {
            C8628u c8628u = (C8628u) metadata;
            if (Intrinsics.m30301c(c8628u.getPackageName(), options.getContext().getPackageName())) {
                return ImageDecoder.createSource(options.getContext().getResources(), c8628u.getResId());
            }
        }
        if (!(metadata instanceof C8611d)) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30 || !z10 || ((C8611d) metadata).getByteBuffer().isDirect()) {
            return ImageDecoder.createSource(((C8611d) metadata).getByteBuffer());
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final AssetFileDescriptor m35561c(AssetFileDescriptor assetFileDescriptor) {
        return assetFileDescriptor;
    }
}
