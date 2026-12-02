package com.google.mlkit.vision.common.internal;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0691f0;
import androidx.p637lifecycle.InterfaceC0714r;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.mlkit_vision_common.zzlx;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.MLTask;
import com.google.mlkit.vision.common.InputImage;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p329o9.C9153k;
import p329o9.C9177s;
import p383qd.C10268a;
import p457tb.C11274b;
import p457tb.C11296m;
import p457tb.InterfaceC11282f;

/* JADX INFO: loaded from: classes2.dex */
public class MobileVisionBase<DetectionResultT> implements Closeable, InterfaceC0714r {
    public static final /* synthetic */ int zza = 0;
    private static final C9153k zzb = new C9153k("MobileVisionBase", BuildConfig.FLAVOR);
    private final AtomicBoolean zzc = new AtomicBoolean(false);
    private final MLTask zzd;
    private final C11274b zze;
    private final Executor zzf;
    private final Task zzg;

    public MobileVisionBase(@NonNull MLTask<DetectionResultT, InputImage> mLTask, @NonNull Executor executor) {
        this.zzd = mLTask;
        C11274b c11274b = new C11274b();
        this.zze = c11274b;
        this.zzf = executor;
        mLTask.pin();
        this.zzg = mLTask.callAfterLoad(executor, new Callable() { // from class: com.google.mlkit.vision.common.internal.zzb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i10 = MobileVisionBase.zza;
                return null;
            }
        }, c11274b.m44250b()).mo12261e(new InterfaceC11282f() { // from class: com.google.mlkit.vision.common.internal.zzc
            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception exc) {
                MobileVisionBase.zzb.m37461e("MobileVisionBase", "Error preloading model resource", exc);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, com.google.mlkit.vision.barcode.BarcodeScanner
    @InterfaceC0691f0(AbstractC0702l.a.ON_DESTROY)
    public synchronized void close() {
        if (this.zzc.getAndSet(true)) {
            return;
        }
        this.zze.m44249a();
        this.zzd.unpin(this.zzf);
    }

    @NonNull
    public synchronized Task<Void> closeWithTask() {
        if (this.zzc.getAndSet(true)) {
            return C11296m.m44272f(null);
        }
        this.zze.m44249a();
        return this.zzd.unpinWithTask(this.zzf);
    }

    @NonNull
    public synchronized Task<Void> getInitTaskBase() {
        return this.zzg;
    }

    @NonNull
    public Task<DetectionResultT> process(@NonNull Bitmap bitmap, int i10) {
        return processBase(InputImage.fromBitmap(bitmap, i10));
    }

    @NonNull
    public synchronized Task<DetectionResultT> processBase(@NonNull C10268a c10268a) {
        C9177s.m37508m(c10268a, "MlImage can not be null");
        if (!this.zzc.get()) {
            throw null;
        }
        return C11296m.m44271e(new MlKitException("This detector is already closed!", 14));
    }

    public final /* synthetic */ Object zza(InputImage inputImage) {
        zzlx zzlxVarZze = zzlx.zze("detectorTaskWithResource#run");
        zzlxVarZze.zzb();
        try {
            Object objRun = this.zzd.run(inputImage);
            zzlxVarZze.close();
            return objRun;
        } catch (Throwable th2) {
            try {
                zzlxVarZze.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    public final /* synthetic */ Object zzb(C10268a c10268a) throws MlKitException {
        InputImage inputImageConvertMlImagetoInputImage = CommonConvertUtils.convertMlImagetoInputImage(c10268a);
        if (inputImageConvertMlImagetoInputImage != null) {
            return this.zzd.run(inputImageConvertMlImagetoInputImage);
        }
        throw new MlKitException("Current type of MlImage is not supported.", 13);
    }

    @NonNull
    public Task<DetectionResultT> process(@NonNull Image image, int i10) {
        return processBase(InputImage.fromMediaImage(image, i10));
    }

    @NonNull
    public Task<DetectionResultT> process(@NonNull Image image, int i10, @NonNull Matrix matrix) {
        return processBase(InputImage.fromMediaImage(image, i10, matrix));
    }

    @NonNull
    public Task<DetectionResultT> process(@NonNull ByteBuffer byteBuffer, int i10, int i11, int i12, int i13) {
        return processBase(InputImage.fromByteBuffer(byteBuffer, i10, i11, i12, i13));
    }

    @NonNull
    public synchronized Task<DetectionResultT> processBase(@NonNull final InputImage inputImage) {
        C9177s.m37508m(inputImage, "InputImage can not be null");
        if (this.zzc.get()) {
            return C11296m.m44271e(new MlKitException("This detector is already closed!", 14));
        }
        if (inputImage.getWidth() >= 32 && inputImage.getHeight() >= 32) {
            return this.zzd.callAfterLoad(this.zzf, new Callable() { // from class: com.google.mlkit.vision.common.internal.zza
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.zza(inputImage);
                }
            }, this.zze.m44250b());
        }
        return C11296m.m44271e(new MlKitException("InputImage width and height should be at least 32!", 3));
    }
}
