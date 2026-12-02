package de;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.util.Log;
import be.C1206a;
import be.C1211f;
import be.C1225t;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p047ce.InterfaceC1552i0;
import p047ce.InterfaceC1556k0;

/* JADX INFO: renamed from: de.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C3741l implements InterfaceC1556k0 {

    /* JADX INFO: renamed from: a */
    public final Context f15853a;

    /* JADX INFO: renamed from: b */
    public final C1211f f15854b;

    /* JADX INFO: renamed from: c */
    public final C3747n f15855c;

    /* JADX INFO: renamed from: d */
    public final Executor f15856d;

    /* JADX INFO: renamed from: e */
    public final C1225t f15857e;

    public C3741l(Context context, Executor executor, C3747n c3747n, C1211f c1211f, C1225t c1225t) {
        this.f15853a = context;
        this.f15854b = c1211f;
        this.f15855c = c3747n;
        this.f15856d = executor;
        this.f15857e = c1225t;
    }

    /* JADX INFO: renamed from: c */
    public static /* bridge */ /* synthetic */ void m19340c(C3741l c3741l, List list, InterfaceC1552i0 interfaceC1552i0) {
        Integer numM19342e = c3741l.m19342e(list);
        if (numM19342e == null) {
            return;
        }
        if (numM19342e.intValue() == 0) {
            interfaceC1552i0.zzc();
        } else {
            interfaceC1552i0.mo8311a(numM19342e.intValue());
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* bridge */ /* synthetic */ void m19341d(C3741l c3741l, InterfaceC1552i0 interfaceC1552i0) {
        try {
            if (C1206a.m6618f(C3748n0.m19351a(c3741l.f15853a))) {
                Log.i("SplitCompat", "Splits installed.");
                interfaceC1552i0.zza();
            } else {
                Log.e("SplitCompat", "Emulating splits failed.");
                interfaceC1552i0.mo8311a(-12);
            }
        } catch (Exception e10) {
            Log.e("SplitCompat", "Error emulating splits.", e10);
            interfaceC1552i0.mo8311a(-12);
        }
    }

    @Override // p047ce.InterfaceC1556k0
    /* JADX INFO: renamed from: a */
    public final void mo8315a(List list, InterfaceC1552i0 interfaceC1552i0) {
        if (!C1206a.m6619g()) {
            throw new IllegalStateException("Ingestion should only be called in SplitCompat mode.");
        }
        this.f15856d.execute(new RunnableC3738k(this, list, interfaceC1552i0));
    }

    /* JADX INFO: renamed from: e */
    public final Integer m19342e(List list) {
        FileLock fileLockTryLock;
        int i10;
        try {
            FileChannel channel = new RandomAccessFile(this.f15854b.m6640d(), "rw").getChannel();
            Integer numValueOf = null;
            try {
                try {
                    fileLockTryLock = channel.tryLock();
                } catch (OverlappingFileLockException unused) {
                    fileLockTryLock = null;
                }
                if (fileLockTryLock != null) {
                    try {
                        Log.i("SplitCompat", "Copying splits.");
                        Iterator it = list.iterator();
                        while (true) {
                            i10 = 0;
                            if (!it.hasNext()) {
                                break;
                            }
                            Intent intent = (Intent) it.next();
                            String stringExtra = intent.getStringExtra("split_id");
                            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.f15853a.getContentResolver().openAssetFileDescriptor(intent.getData(), "r");
                            try {
                                File fileM6641e = this.f15854b.m6641e(stringExtra);
                                if ((fileM6641e.exists() && fileM6641e.length() != assetFileDescriptorOpenAssetFileDescriptor.getLength()) || !fileM6641e.exists()) {
                                    if (!this.f15854b.m6643g(stringExtra).exists()) {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(assetFileDescriptorOpenAssetFileDescriptor.createInputStream());
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(fileM6641e);
                                            try {
                                                byte[] bArr = new byte[Barcode.FORMAT_AZTEC];
                                                while (true) {
                                                    int i11 = bufferedInputStream.read(bArr);
                                                    if (i11 <= 0) {
                                                        break;
                                                    }
                                                    fileOutputStream.write(bArr, 0, i11);
                                                    try {
                                                        bufferedInputStream.close();
                                                    } catch (Throwable th2) {
                                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                                    }
                                                    throw th;
                                                }
                                                fileOutputStream.close();
                                                bufferedInputStream.close();
                                            } catch (Throwable th3) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (Throwable th4) {
                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                                }
                                                throw th3;
                                            }
                                        } catch (Throwable th5) {
                                            bufferedInputStream.close();
                                            throw th5;
                                        }
                                    }
                                }
                                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                    assetFileDescriptorOpenAssetFileDescriptor.close();
                                }
                            } catch (Throwable th6) {
                                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                    try {
                                        assetFileDescriptorOpenAssetFileDescriptor.close();
                                    } catch (Throwable th7) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th6, th7);
                                    }
                                }
                                throw th6;
                            }
                            Log.e("SplitCompat", "Error locking files.", e);
                            return -13;
                        }
                        Log.i("SplitCompat", "Splits copied.");
                        try {
                            File[] fileArrListFiles = this.f15854b.m6638b().listFiles();
                            try {
                                if (this.f15855c.m19349c(fileArrListFiles) && this.f15855c.m19347a(fileArrListFiles)) {
                                    try {
                                        File[] fileArrListFiles2 = this.f15854b.m6638b().listFiles();
                                        Arrays.sort(fileArrListFiles2);
                                        int length = fileArrListFiles2.length;
                                        while (true) {
                                            length--;
                                            if (length < 0) {
                                                break;
                                            }
                                            C1211f.m6632m(fileArrListFiles2[length]);
                                            File file = fileArrListFiles2[length];
                                            file.renameTo(this.f15854b.m6642f(file));
                                        }
                                        Log.i("SplitCompat", "Splits verified.");
                                    } catch (IOException e10) {
                                        Log.e("SplitCompat", "Cannot write verified split.", e10);
                                        i10 = -13;
                                    }
                                } else {
                                    Log.e("SplitCompat", "Split verification failed.");
                                    i10 = -11;
                                }
                            } catch (Exception e11) {
                                Log.e("SplitCompat", "Error verifying splits.", e11);
                            }
                        } catch (IOException e12) {
                            Log.e("SplitCompat", "Cannot access directory for unverified splits.", e12);
                        }
                    } catch (Exception e13) {
                        Log.e("SplitCompat", "Error copying splits.", e13);
                    }
                    numValueOf = Integer.valueOf(i10);
                    fileLockTryLock.release();
                }
                if (channel != null) {
                    channel.close();
                }
                return numValueOf;
            } catch (Throwable th8) {
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (Throwable th9) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th8, th9);
                    }
                }
                throw th8;
            }
        } catch (Exception e14) {
            Log.e("SplitCompat", "Error locking files.", e14);
            return -13;
        }
    }
}
