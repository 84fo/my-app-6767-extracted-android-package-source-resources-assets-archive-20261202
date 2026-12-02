package p379q7;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p454t7.C11196e;

/* JADX INFO: renamed from: q7.g */
/* JADX INFO: loaded from: classes3.dex */
public class C10245g {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final InterfaceC10243e f38764a;

    public C10245g(@NonNull InterfaceC10243e interfaceC10243e) {
        this.f38764a = interfaceC10243e;
    }

    /* JADX INFO: renamed from: b */
    public static String m41061b(String str, EnumC10241c enumC10241c, boolean z10) {
        String strM41060b = z10 ? enumC10241c.m41060b() : enumC10241c.f38763a;
        String strReplaceAll = str.replaceAll("\\W+", BuildConfig.FLAVOR);
        int length = 242 - strM41060b.length();
        if (strReplaceAll.length() > length) {
            strReplaceAll = m41062d(strReplaceAll, length);
        }
        return "lottie_cache_" + strReplaceAll + strM41060b;
    }

    /* JADX INFO: renamed from: d */
    public static String m41062d(String str, int i10) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb2 = new StringBuilder();
            for (byte b : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException unused) {
            return str.substring(0, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public Pair<EnumC10241c, InputStream> m41063a(String str) {
        EnumC10241c enumC10241c;
        try {
            File fileM41064c = m41064c(str);
            if (fileM41064c == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileM41064c);
            if (fileM41064c.getAbsolutePath().endsWith(".zip")) {
                enumC10241c = EnumC10241c.ZIP;
            } else {
                enumC10241c = fileM41064c.getAbsolutePath().endsWith(".gz") ? EnumC10241c.GZIP : EnumC10241c.JSON;
            }
            C11196e.m44054a("Cache hit for " + str + " at " + fileM41064c.getAbsolutePath());
            return new Pair<>(enumC10241c, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final File m41064c(String str) {
        File file = new File(m41065e(), m41061b(str, EnumC10241c.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m41065e(), m41061b(str, EnumC10241c.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(m41065e(), m41061b(str, EnumC10241c.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final File m41065e() {
        File fileMo25741a = this.f38764a.mo25741a();
        if (fileMo25741a.isFile()) {
            fileMo25741a.delete();
        }
        if (!fileMo25741a.exists()) {
            fileMo25741a.mkdirs();
        }
        return fileMo25741a;
    }

    /* JADX INFO: renamed from: f */
    public void m41066f(String str, EnumC10241c enumC10241c) {
        File file = new File(m41065e(), m41061b(str, enumC10241c, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", BuildConfig.FLAVOR));
        boolean zRenameTo = file.renameTo(file2);
        C11196e.m44054a("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        C11196e.m44056c("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    /* JADX INFO: renamed from: g */
    public File m41067g(String str, InputStream inputStream, EnumC10241c enumC10241c) throws IOException {
        File file = new File(m41065e(), m41061b(str, enumC10241c, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[Barcode.FORMAT_UPC_E];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th2) {
                fileOutputStream.close();
                throw th2;
            }
        } catch (Throwable th3) {
            inputStream.close();
            throw th3;
        }
    }
}
