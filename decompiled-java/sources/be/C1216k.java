package be;

import android.util.Log;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: be.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C1216k implements InterfaceC1218m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Set f5047a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1226u f5048b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ZipFile f5049c;

    public C1216k(C1220o c1220o, Set set, AbstractC1226u abstractC1226u, ZipFile zipFile) {
        this.f5047a = set;
        this.f5048b = abstractC1226u;
        this.f5049c = zipFile;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // be.InterfaceC1218m
    /* JADX INFO: renamed from: a */
    public final void mo6656a(C1219n c1219n, File file, boolean z10) throws IllegalAccessException, IOException, InvocationTargetException {
        this.f5047a.add(file);
        if (z10) {
            return;
        }
        Log.i("SplitCompat", String.format("NativeLibraryExtractor: split '%s' has native library '%s' that does not exist; extracting from '%s!%s' to '%s'", this.f5048b.mo6629b(), c1219n.f5050a, this.f5048b.mo6628a().getAbsolutePath(), c1219n.f5051b.getName(), file.getAbsolutePath()));
        ZipFile zipFile = this.f5049c;
        ZipEntry zipEntry = c1219n.f5051b;
        byte[] bArr = new byte[Barcode.FORMAT_AZTEC];
        if (file.exists()) {
            file.delete();
        }
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                C1211f.m6632m(file);
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 <= 0) {
                        fileOutputStream.close();
                        inputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th4) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th5;
        }
    }
}
