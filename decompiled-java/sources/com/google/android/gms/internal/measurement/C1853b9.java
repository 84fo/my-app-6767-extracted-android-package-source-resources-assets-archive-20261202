package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import je.AbstractC6863k;
import p519w1.C12396a;
import p519w1.C12405j;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1853b9 {

    /* JADX INFO: renamed from: a */
    public static volatile AbstractC6863k f8300a;

    /* JADX WARN: Code duplicated, block: B:20:0x0036 A[Catch: all -> 0x0022, TryCatch #3 {all -> 0x0022, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0019, B:20:0x0036, B:76:0x017f, B:15:0x0025, B:17:0x002d, B:21:0x003c, B:23:0x0042, B:25:0x0048, B:27:0x0050, B:75:0x017c, B:77:0x0182, B:78:0x0185, B:79:0x0186, B:28:0x0054, B:30:0x0058, B:31:0x0065, B:33:0x006b, B:39:0x0084, B:41:0x008a, B:42:0x0096, B:62:0x015f, B:63:0x0162, B:71:0x0171, B:70:0x016e, B:72:0x0172, B:73:0x0177, B:74:0x0178, B:36:0x0073, B:38:0x0079), top: B:88:0x0007, inners: #0 }] */
    /* JADX INFO: renamed from: a */
    public static AbstractC6863k m10064a(Context context) {
        AbstractC6863k abstractC6863kM28850a;
        AbstractC6863k abstractC6863kM28850a2;
        AbstractC6863k abstractC6863k = f8300a;
        if (abstractC6863k != null) {
            return abstractC6863k;
        }
        synchronized (C1853b9.class) {
            try {
                abstractC6863kM28850a = f8300a;
                if (abstractC6863kM28850a == null) {
                    String str = Build.TYPE;
                    String str2 = Build.TAGS;
                    C12396a c12396a = C1910e9.f8429a;
                    if (!str.equals("eng") && !str.equals("userdebug")) {
                        abstractC6863kM28850a = AbstractC6863k.m28850a();
                    } else if (str2.contains("dev-keys") || str2.contains("test-keys")) {
                        Context contextCreateDeviceProtectedStorageContext = (!C2096o8.m11032a() || context.isDeviceProtectedStorage()) ? context : context.createDeviceProtectedStorageContext();
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            StrictMode.allowThreadDiskWrites();
                            char c10 = 0;
                            try {
                                File file = new File(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                                abstractC6863kM28850a2 = file.exists() ? AbstractC6863k.m28851d(file) : AbstractC6863k.m28850a();
                            } catch (RuntimeException e10) {
                                Log.e("HermeticFileOverrides", "no data dir", e10);
                                abstractC6863kM28850a2 = AbstractC6863k.m28850a();
                            }
                            if (abstractC6863kM28850a2.mo28822c()) {
                                File file2 = (File) abstractC6863kM28850a2.mo28821b();
                                try {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                    try {
                                        C12405j c12405j = new C12405j();
                                        HashMap map = new HashMap();
                                        while (true) {
                                            String line = bufferedReader.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            String[] strArrSplit = line.split(" ", 3);
                                            if (strArrSplit.length != 3) {
                                                StringBuilder sb2 = new StringBuilder(line.length() + 9);
                                                sb2.append("Invalid: ");
                                                sb2.append(line);
                                                Log.e("HermeticFileOverrides", sb2.toString());
                                            } else {
                                                String str3 = new String(strArrSplit[c10]);
                                                String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                String strDecode2 = (String) map.get(strArrSplit[2]);
                                                if (strDecode2 == null) {
                                                    String str4 = new String(strArrSplit[2]);
                                                    strDecode2 = Uri.decode(str4);
                                                    if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                        map.put(str4, strDecode2);
                                                    }
                                                }
                                                C12405j c12405j2 = (C12405j) c12405j.get(str3);
                                                if (c12405j2 == null) {
                                                    c12405j2 = new C12405j();
                                                    c12405j.put(str3, c12405j2);
                                                }
                                                c12405j2.put(strDecode, strDecode2);
                                                c10 = 0;
                                            }
                                        }
                                        String string = file2.toString();
                                        String packageName = contextCreateDeviceProtectedStorageContext.getPackageName();
                                        StringBuilder sb3 = new StringBuilder(string.length() + 28 + String.valueOf(packageName).length());
                                        sb3.append("Parsed ");
                                        sb3.append(string);
                                        sb3.append(" for Android package ");
                                        sb3.append(packageName);
                                        Log.w("HermeticFileOverrides", sb3.toString());
                                        C2222v8 c2222v8 = new C2222v8(c12405j);
                                        bufferedReader.close();
                                        abstractC6863kM28850a = AbstractC6863k.m28851d(c2222v8);
                                    } catch (Throwable th2) {
                                        try {
                                            bufferedReader.close();
                                            throw th2;
                                        } catch (Throwable th3) {
                                            th2.addSuppressed(th3);
                                            throw th2;
                                        }
                                    }
                                } catch (IOException e11) {
                                    throw new RuntimeException(e11);
                                }
                            } else {
                                abstractC6863kM28850a = AbstractC6863k.m28850a();
                            }
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        } catch (Throwable th4) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th4;
                        }
                    } else {
                        abstractC6863kM28850a = AbstractC6863k.m28850a();
                    }
                    f8300a = abstractC6863kM28850a;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return abstractC6863kM28850a;
    }
}
