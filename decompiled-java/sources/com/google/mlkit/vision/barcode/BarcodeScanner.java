package com.google.mlkit.vision.barcode;

import androidx.annotation.NonNull;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0691f0;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.interfaces.Detector;
import java.util.List;
import p242k9.C7042d;
import p268l9.InterfaceC7489j;
import p383qd.C10268a;

/* JADX INFO: loaded from: classes2.dex */
public interface BarcodeScanner extends Detector<List<Barcode>>, InterfaceC7489j {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    @InterfaceC0691f0(AbstractC0702l.a.ON_DESTROY)
    void close();

    @Override // p268l9.InterfaceC7489j
    @NonNull
    /* synthetic */ C7042d[] getOptionalFeatures();

    @NonNull
    Task<List<Barcode>> process(@NonNull InputImage inputImage);

    @NonNull
    Task<List<Barcode>> process(@NonNull C10268a c10268a);
}
