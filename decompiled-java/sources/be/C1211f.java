package be;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: be.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C1211f {

    /* JADX INFO: renamed from: a */
    public final long f5036a;

    /* JADX INFO: renamed from: b */
    public final Context f5037b;

    /* JADX INFO: renamed from: c */
    public File f5038c;

    public C1211f(Context context) {
        this.f5037b = context;
        this.f5036a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
    }

    /* JADX INFO: renamed from: l */
    public static void m6631l(File file) throws IOException {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                m6631l(file2);
            }
        }
        if (file.exists() && !file.delete()) {
            throw new IOException(String.format("Failed to delete '%s'", file.getAbsolutePath()));
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m6632m(File file) {
        file.setWritable(false, true);
        file.setWritable(false, false);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m6633p(File file) {
        return !file.canWrite();
    }

    /* JADX INFO: renamed from: q */
    public static File m6634q(File file, String str) {
        File file2 = new File(file, str);
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            return file2;
        }
        throw new IllegalArgumentException("split ID cannot be placed in target directory");
    }

    /* JADX INFO: renamed from: u */
    public static File m6635u(File file) throws IOException {
        if (!file.exists()) {
            file.mkdirs();
            if (!file.isDirectory()) {
                throw new IOException("Unable to create directory: ".concat(String.valueOf(file.getAbsolutePath())));
            }
        } else if (!file.isDirectory()) {
            throw new IllegalArgumentException("File input must be directory when it exists.");
        }
        return file;
    }

    /* JADX INFO: renamed from: x */
    public static String m6636x(String str) {
        return String.valueOf(str).concat(".apk");
    }

    /* JADX INFO: renamed from: a */
    public final File m6637a(String str) throws IOException {
        File file = new File(m6654w(), "dex");
        m6635u(file);
        File fileM6634q = m6634q(file, str);
        m6635u(fileM6634q);
        return fileM6634q;
    }

    /* JADX INFO: renamed from: b */
    public final File m6638b() throws IOException {
        File file = new File(m6654w(), "unverified-splits");
        m6635u(file);
        return file;
    }

    /* JADX INFO: renamed from: c */
    public final File m6639c(String str, String str2) {
        return m6634q(m6651s(str), str2);
    }

    /* JADX INFO: renamed from: d */
    public final File m6640d() {
        return new File(m6654w(), "lock.tmp");
    }

    /* JADX INFO: renamed from: e */
    public final File m6641e(String str) {
        return m6634q(m6638b(), m6636x(str));
    }

    /* JADX INFO: renamed from: f */
    public final File m6642f(File file) {
        return m6634q(m6652t(), file.getName());
    }

    /* JADX INFO: renamed from: g */
    public final File m6643g(String str) {
        return m6634q(m6652t(), m6636x(str));
    }

    /* JADX INFO: renamed from: h */
    public final List m6644h() {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = m6650r().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    arrayList.add(file.getName());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final Set m6645i(String str) {
        HashSet hashSet = new HashSet();
        File[] fileArrListFiles = m6651s(str).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    hashSet.add(file);
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: j */
    public final Set m6646j() throws IOException {
        File fileM6652t = m6652t();
        HashSet hashSet = new HashSet();
        File[] fileArrListFiles = fileM6652t.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile() && file.getName().endsWith(".apk") && m6633p(file)) {
                    String name = file.getName();
                    hashSet.add(new C1208c(file, name.substring(0, name.length() - 4)));
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: k */
    public final void m6647k() throws IOException {
        File fileM6653v = m6653v();
        String[] list = fileM6653v.list();
        if (list != null) {
            for (String str : list) {
                if (!str.equals(Long.toString(this.f5036a))) {
                    File file = new File(fileM6653v, str);
                    Log.d("SplitCompat", "FileStorage: removing directory for different version code (directory = " + file.toString() + ", current version code = " + this.f5036a + ")");
                    m6631l(file);
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m6648n(String str) throws IOException {
        m6631l(m6651s(str));
    }

    /* JADX INFO: renamed from: o */
    public final void m6649o(File file) throws IOException {
        if (!file.getParentFile().getParentFile().equals(m6650r())) {
            throw new IllegalStateException("File to remove is not a native library");
        }
        m6631l(file);
    }

    /* JADX INFO: renamed from: r */
    public final File m6650r() throws IOException {
        File file = new File(m6654w(), "native-libraries");
        m6635u(file);
        return file;
    }

    /* JADX INFO: renamed from: s */
    public final File m6651s(String str) throws IOException {
        File fileM6634q = m6634q(m6650r(), str);
        m6635u(fileM6634q);
        return fileM6634q;
    }

    /* JADX INFO: renamed from: t */
    public final File m6652t() throws IOException {
        File file = new File(m6654w(), "verified-splits");
        m6635u(file);
        return file;
    }

    /* JADX INFO: renamed from: v */
    public final File m6653v() throws IOException {
        if (this.f5038c == null) {
            Context context = this.f5037b;
            if (context == null) {
                throw new IllegalStateException("context must be non-null to populate null filesDir");
            }
            this.f5038c = context.getFilesDir();
        }
        File file = new File(this.f5038c, "splitcompat");
        m6635u(file);
        return file;
    }

    /* JADX INFO: renamed from: w */
    public final File m6654w() throws IOException {
        File file = new File(m6653v(), Long.toString(this.f5036a));
        m6635u(file);
        return file;
    }
}
