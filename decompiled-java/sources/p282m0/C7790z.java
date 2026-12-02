package p282m0;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import java.util.UUID;
import p144g0.C5507f1;
import p144g0.C5515h1;
import p353p0.C9825g;

/* JADX INFO: renamed from: m0.z */
/* JADX INFO: loaded from: classes.dex */
public final class C7790z {
    /* JADX INFO: renamed from: a */
    public static Uri m32108a(File file, File file2) throws C5515h1 {
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return Uri.fromFile(file2);
        }
        throw new C5515h1(1, "Failed to overwrite the file: " + file2.getAbsolutePath(), null);
    }

    /* JADX INFO: renamed from: b */
    public static Uri m32109b(File file, C5507f1.h hVar) throws Throwable {
        ContentResolver contentResolverM25159a = hVar.m25159a();
        Objects.requireNonNull(contentResolverM25159a);
        ContentValues contentValues = hVar.m25160b() != null ? new ContentValues(hVar.m25160b()) : new ContentValues();
        m32118k(contentValues, 1);
        Uri uri = null;
        try {
            try {
                Uri uriInsert = contentResolverM25159a.insert(hVar.m25164f(), contentValues);
                try {
                    if (uriInsert == null) {
                        throw new C5515h1(1, "Failed to insert a MediaStore URI.", null);
                    }
                    m32111d(file, uriInsert, contentResolverM25159a);
                    m32120m(uriInsert, contentResolverM25159a, 0);
                    return uriInsert;
                } catch (IOException e10) {
                    e = e10;
                    uri = uriInsert;
                    throw new C5515h1(1, "Failed to write to MediaStore URI: " + uri, e);
                } catch (SecurityException e11) {
                    e = e11;
                    uri = uriInsert;
                    throw new C5515h1(1, "Failed to write to MediaStore URI: " + uri, e);
                } catch (Throwable th2) {
                    th = th2;
                    uri = uriInsert;
                    if (uri != null) {
                        m32120m(uri, contentResolverM25159a, 0);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e12) {
            e = e12;
        } catch (SecurityException e13) {
            e = e13;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m32110c(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[Barcode.FORMAT_UPC_E];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i10);
            }
        } catch (Throwable th2) {
            try {
                fileInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m32111d(File file, Uri uri, ContentResolver contentResolver) throws IOException {
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
        try {
            if (outputStreamOpenOutputStream != null) {
                m32110c(file, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.close();
            } else {
                throw new FileNotFoundException(uri + " cannot be resolved.");
            }
        } catch (Throwable th2) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public static File m32112e(C5507f1.h hVar) {
        try {
            File fileM25161c = hVar.m25161c();
            if (fileM25161c == null) {
                return File.createTempFile("CameraX", ".tmp");
            }
            return new File(fileM25161c.getParent(), "CameraX" + UUID.randomUUID().toString() + m32113f(fileM25161c));
        } catch (IOException e10) {
            throw new C5515h1(1, "Failed to create temp file.", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m32113f(File file) {
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf >= 0 ? name.substring(iLastIndexOf) : BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m32114g(C5507f1.h hVar) {
        return hVar.m25161c() != null;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m32115h(C5507f1.h hVar) {
        return (hVar.m25164f() == null || hVar.m25159a() == null || hVar.m25160b() == null) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m32116i(C5507f1.h hVar) {
        return hVar.m25163e() != null;
    }

    /* JADX INFO: renamed from: j */
    public static Uri m32117j(File file, C5507f1.h hVar) {
        Uri uriM32108a = null;
        try {
            try {
                if (m32115h(hVar)) {
                    uriM32108a = m32109b(file, hVar);
                } else if (m32116i(hVar)) {
                    OutputStream outputStreamM25163e = hVar.m25163e();
                    Objects.requireNonNull(outputStreamM25163e);
                    m32110c(file, outputStreamM25163e);
                } else if (m32114g(hVar)) {
                    File fileM25161c = hVar.m25161c();
                    Objects.requireNonNull(fileM25161c);
                    uriM32108a = m32108a(file, fileM25161c);
                }
                file.delete();
                return uriM32108a;
            } catch (IOException unused) {
                throw new C5515h1(1, "Failed to write to OutputStream.", null);
            }
        } catch (Throwable th2) {
            file.delete();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m32118k(ContentValues contentValues, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m32119l(File file, C9825g c9825g, C5507f1.h hVar, int i10) {
        try {
            C9825g c9825gM39286h = C9825g.m39286h(file);
            c9825g.m39294g(c9825gM39286h);
            if (c9825gM39286h.m39301s() == 0 && i10 != 0) {
                c9825gM39286h.m39308z(i10);
            }
            C5507f1.e eVarM25162d = hVar.m25162d();
            if (eVarM25162d.m25147b()) {
                c9825gM39286h.m39295l();
            }
            if (eVarM25162d.m25148c()) {
                c9825gM39286h.m39296m();
            }
            if (eVarM25162d.m25146a() != null) {
                c9825gM39286h.m39293b(eVarM25162d.m25146a());
            }
            c9825gM39286h.m39291A();
        } catch (IOException e10) {
            throw new C5515h1(1, "Failed to update Exif data", e10);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m32120m(Uri uri, ContentResolver contentResolver, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            m32118k(contentValues, i10);
            contentResolver.update(uri, contentValues, null, null);
        }
    }
}
