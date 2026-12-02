package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import androidx.annotation.NonNull;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import p579y1.C13021f;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: androidx.profileinstaller.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0738d {

    /* JADX INFO: renamed from: a */
    public static final C13021f<c> f3121a = C13021f.m49691B();

    /* JADX INFO: renamed from: b */
    public static final Object f3122b = new Object();

    /* JADX INFO: renamed from: c */
    public static c f3123c = null;

    /* JADX INFO: renamed from: androidx.profileinstaller.d$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static PackageInfo m3808a(PackageManager packageManager, Context context) {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.d$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int f3124a;

        /* JADX INFO: renamed from: b */
        public final int f3125b;

        /* JADX INFO: renamed from: c */
        public final long f3126c;

        /* JADX INFO: renamed from: d */
        public final long f3127d;

        public b(int i10, int i11, long j10, long j11) {
            this.f3124a = i10;
            this.f3125b = i11;
            this.f3126c = j10;
            this.f3127d = j11;
        }

        /* JADX INFO: renamed from: a */
        public static b m3809a(@NonNull File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th2) {
                try {
                    dataInputStream.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m3810b(@NonNull File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f3124a);
                dataOutputStream.writeInt(this.f3125b);
                dataOutputStream.writeLong(this.f3126c);
                dataOutputStream.writeLong(this.f3127d);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f3125b == bVar.f3125b && this.f3126c == bVar.f3126c && this.f3124a == bVar.f3124a && this.f3127d == bVar.f3127d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f3125b), Long.valueOf(this.f3126c), Integer.valueOf(this.f3124a), Long.valueOf(this.f3127d));
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.d$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final int f3128a;

        /* JADX INFO: renamed from: b */
        public final boolean f3129b;

        /* JADX INFO: renamed from: c */
        public final boolean f3130c;

        /* JADX INFO: renamed from: d */
        public final boolean f3131d;

        public c(int i10, boolean z10, boolean z11, boolean z12) {
            this.f3128a = i10;
            this.f3130c = z11;
            this.f3129b = z10;
            this.f3131d = z12;
        }

        /* JADX INFO: renamed from: a */
        public int m3811a() {
            return this.f3128a;
        }

        /* JADX INFO: renamed from: b */
        public boolean m3812b() {
            return this.f3130c;
        }

        /* JADX INFO: renamed from: c */
        public boolean m3813c() {
            return this.f3129b;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static InterfaceFutureC10017x<c> m3804a() {
        return f3121a;
    }

    /* JADX INFO: renamed from: b */
    public static long m3805b(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.m3808a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX INFO: renamed from: c */
    public static c m3806c(int i10, boolean z10, boolean z11, boolean z12) {
        c cVar = new c(i10, z10, z11, z12);
        f3123c = cVar;
        f3121a.mo49666x(cVar);
        return f3123c;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    /* JADX WARN: Code duplicated, block: B:21:0x002d  */
    /* JADX WARN: Code duplicated, block: B:43:0x006e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    @NonNull
    /* JADX INFO: renamed from: d */
    public static c m3807d(@NonNull Context context, boolean z10) {
        int i10;
        boolean z11;
        int i11;
        File file;
        boolean z12;
        File file2;
        long length;
        boolean z13;
        File file3;
        b bVarM3809a;
        b bVar;
        int i12;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        c cVar;
        if (!z10 && (cVar = f3123c) != null) {
            return cVar;
        }
        synchronized (f3122b) {
            if (z10) {
                i10 = 0;
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                if (assetFileDescriptorOpenFd.getLength() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                assetFileDescriptorOpenFd.close();
                i11 = Build.VERSION.SDK_INT;
                if (i11 >= 28) {
                    file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length2 = file.length();
                    if (file.exists()) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    length = file2.length();
                    if (file2.exists()) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    long jM3805b = m3805b(context);
                    file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        bVarM3809a = b.m3809a(file3);
                    } else {
                        bVarM3809a = null;
                    }
                    if (bVarM3809a == null) {
                        if (!z11) {
                            i10 = 327680;
                        } else if (z12) {
                            i10 = 1;
                        } else if (z13) {
                            i10 = 2;
                        }
                    } else if (!z11) {
                        i10 = 327680;
                    } else if (z12) {
                        i10 = 1;
                    } else if (z13) {
                        i10 = 2;
                    }
                    if (z10) {
                        i10 = 2;
                    }
                    if (bVarM3809a != null) {
                        i10 = 3;
                    }
                    int i13 = i10;
                    bVar = new b(1, i13, jM3805b, length);
                    if (bVarM3809a != null) {
                        bVar.m3810b(file3);
                    } else {
                        bVar.m3810b(file3);
                    }
                    return m3806c(i13, z12, z13, z11);
                }
                return m3806c(262144, false, false, z11);
            }
            c cVar2 = f3123c;
            if (cVar2 != null) {
                return cVar2;
            }
            i10 = 0;
            try {
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                try {
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                } catch (Throwable th2) {
                    if (assetFileDescriptorOpenFd == null) {
                        throw th2;
                    }
                    try {
                        assetFileDescriptorOpenFd.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (IOException unused) {
                z11 = false;
            }
            i11 = Build.VERSION.SDK_INT;
            if (i11 >= 28 && i11 != 30) {
                file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length3 = file.length();
                if (file.exists() || length3 <= 0) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                length = file2.length();
                if (file2.exists() || length <= 0) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                try {
                    long jM3805b2 = m3805b(context);
                    file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            bVarM3809a = b.m3809a(file3);
                        } catch (IOException unused2) {
                            return m3806c(131072, z12, z13, z11);
                        }
                    } else {
                        bVarM3809a = null;
                    }
                    if (bVarM3809a == null && bVarM3809a.f3126c == jM3805b2 && (i12 = bVarM3809a.f3125b) != 2) {
                        i10 = i12;
                    } else if (!z11) {
                        i10 = 327680;
                    } else if (z12) {
                        i10 = 1;
                    } else if (z13) {
                        i10 = 2;
                    }
                    if (z10 && z13 && i10 != 1) {
                        i10 = 2;
                    }
                    if (bVarM3809a != null && bVarM3809a.f3125b == 2 && i10 == 1 && length3 < bVarM3809a.f3127d) {
                        i10 = 3;
                    }
                    int i14 = i10;
                    bVar = new b(1, i14, jM3805b2, length);
                    if (bVarM3809a != null || !bVarM3809a.equals(bVar)) {
                        try {
                            bVar.m3810b(file3);
                        } catch (IOException unused3) {
                            i14 = 196608;
                        }
                    }
                    return m3806c(i14, z12, z13, z11);
                } catch (PackageManager.NameNotFoundException unused4) {
                    return m3806c(65536, z12, z13, z11);
                }
            }
            return m3806c(262144, false, false, z11);
            throw th;
        }
    }
}
