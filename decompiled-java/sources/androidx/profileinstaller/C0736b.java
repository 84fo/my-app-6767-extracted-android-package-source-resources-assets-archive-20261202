package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.annotation.NonNull;
import backtraceio.library.services.BacktraceMetrics;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;
import p497v4.C11976b;
import p497v4.C11977c;
import p497v4.C11983i;
import p497v4.C11984j;

/* JADX INFO: renamed from: androidx.profileinstaller.b */
/* JADX INFO: loaded from: classes.dex */
public class C0736b {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final AssetManager f3108a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Executor f3109b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final C0737c.c f3110c;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final File f3112e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final String f3113f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final String f3114g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final String f3115h;

    /* JADX INFO: renamed from: j */
    public C11976b[] f3117j;

    /* JADX INFO: renamed from: k */
    public byte[] f3118k;

    /* JADX INFO: renamed from: i */
    public boolean f3116i = false;

    /* JADX INFO: renamed from: d */
    public final byte[] f3111d = m3781d();

    public C0736b(@NonNull AssetManager assetManager, @NonNull Executor executor, @NonNull C0737c.c cVar, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull File file) {
        this.f3108a = assetManager;
        this.f3109b = executor;
        this.f3110c = cVar;
        this.f3113f = str;
        this.f3114g = str2;
        this.f3115h = str3;
        this.f3112e = file;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m3781d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return C11984j.f43980a;
        }
        switch (i10) {
            case 26:
                return C11984j.f43983d;
            case 27:
                return C11984j.f43982c;
            case 28:
            case 29:
            case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                return C11984j.f43981b;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m3782j() {
        return Build.VERSION.SDK_INT >= 31;
    }

    /* JADX INFO: renamed from: b */
    public final C0736b m3783b(C11976b[] c11976bArr, byte[] bArr) {
        try {
            InputStream inputStreamM3787g = m3787g(this.f3108a, this.f3115h);
            if (inputStreamM3787g == null) {
                if (inputStreamM3787g != null) {
                    inputStreamM3787g.close();
                }
                return null;
            }
            try {
                this.f3117j = C11983i.m46500r(inputStreamM3787g, C11983i.m46498p(inputStreamM3787g, C11983i.f43979b), bArr, c11976bArr);
                inputStreamM3787g.close();
                return this;
            } catch (Throwable th2) {
                try {
                    inputStreamM3787g.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (FileNotFoundException e10) {
            this.f3110c.mo3767a(9, e10);
        } catch (IOException e11) {
            this.f3110c.mo3767a(7, e11);
        } catch (IllegalStateException e12) {
            this.f3117j = null;
            this.f3110c.mo3767a(8, e12);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3784c() {
        if (!this.f3116i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m3785e() {
        if (this.f3111d == null) {
            m3790k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f3112e.exists()) {
            try {
                if (!this.f3112e.createNewFile()) {
                    m3790k(4, null);
                    return false;
                }
            } catch (IOException unused) {
                m3790k(4, null);
                return false;
            }
        } else if (!this.f3112e.canWrite()) {
            m3790k(4, null);
            return false;
        }
        this.f3116i = true;
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final InputStream m3786f(AssetManager assetManager) {
        try {
            return m3787g(assetManager, this.f3114g);
        } catch (FileNotFoundException e10) {
            this.f3110c.mo3767a(6, e10);
            return null;
        } catch (IOException e11) {
            this.f3110c.mo3767a(7, e11);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final InputStream m3787g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f3110c.mo3768b(5, null);
            }
            return null;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public C0736b m3788h() {
        C0736b c0736bM3783b;
        m3784c();
        if (this.f3111d != null) {
            InputStream inputStreamM3786f = m3786f(this.f3108a);
            if (inputStreamM3786f != null) {
                this.f3117j = m3789i(inputStreamM3786f);
            }
            C11976b[] c11976bArr = this.f3117j;
            if (c11976bArr != null && m3782j() && (c0736bM3783b = m3783b(c11976bArr, this.f3111d)) != null) {
                return c0736bM3783b;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final C11976b[] m3789i(InputStream inputStream) {
        try {
            try {
                try {
                    C11976b[] c11976bArrM46506x = C11983i.m46506x(inputStream, C11983i.m46498p(inputStream, C11983i.f43978a), this.f3113f);
                    try {
                        inputStream.close();
                        return c11976bArrM46506x;
                    } catch (IOException e10) {
                        this.f3110c.mo3767a(7, e10);
                        return c11976bArrM46506x;
                    }
                } catch (IllegalStateException e11) {
                    this.f3110c.mo3767a(8, e11);
                    try {
                        inputStream.close();
                    } catch (IOException e12) {
                        this.f3110c.mo3767a(7, e12);
                    }
                    return null;
                }
            } catch (IOException e13) {
                this.f3110c.mo3767a(7, e13);
                inputStream.close();
                return null;
            }
        } catch (Throwable th2) {
            try {
                inputStream.close();
            } catch (IOException e14) {
                this.f3110c.mo3767a(7, e14);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3790k(final int i10, final Object obj) {
        this.f3109b.execute(new Runnable() { // from class: v4.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f43952a.f3110c.mo3767a(i10, obj);
            }
        });
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public C0736b m3791l() {
        C11976b[] c11976bArr = this.f3117j;
        byte[] bArr = this.f3111d;
        if (c11976bArr != null && bArr != null) {
            m3784c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    C11983i.m46471F(byteArrayOutputStream, bArr);
                    if (!C11983i.m46468C(byteArrayOutputStream, bArr, c11976bArr)) {
                        this.f3110c.mo3767a(5, null);
                        this.f3117j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.f3118k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.f3117j = null;
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                this.f3110c.mo3767a(7, e10);
            } catch (IllegalStateException e11) {
                this.f3110c.mo3767a(8, e11);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: m */
    public boolean m3792m() {
        byte[] bArr = this.f3118k;
        if (bArr == null) {
            return false;
        }
        m3784c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f3112e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                C11977c.m46457l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                m3790k(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                this.f3118k = null;
                                this.f3117j = null;
                                return true;
                            } catch (Throwable th2) {
                                if (fileLockTryLock != null) {
                                    try {
                                        fileLockTryLock.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (Throwable th5) {
                                    th4.addSuppressed(th5);
                                }
                            }
                            throw th4;
                        }
                    } catch (Throwable th6) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                        }
                        throw th6;
                    }
                } catch (Throwable th8) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                    }
                    throw th8;
                }
            } catch (FileNotFoundException e10) {
                m3790k(6, e10);
                this.f3118k = null;
                this.f3117j = null;
                return false;
            } catch (IOException e11) {
                m3790k(7, e11);
                this.f3118k = null;
                this.f3117j = null;
                return false;
            }
        } catch (Throwable th10) {
            this.f3118k = null;
            this.f3117j = null;
            throw th10;
        }
    }
}
