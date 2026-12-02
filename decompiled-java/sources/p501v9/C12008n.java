package p501v9;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import p101eb.C4174q;
import p101eb.C4175r;
import p101eb.C4177t;
import p101eb.C4178u;
import p329o9.C9177s;

/* JADX INFO: renamed from: v9.n */
/* JADX INFO: loaded from: classes.dex */
public class C12008n {

    /* JADX INFO: renamed from: a */
    public static String f44017a;

    /* JADX INFO: renamed from: b */
    public static int f44018b;

    /* JADX INFO: renamed from: c */
    public static Boolean f44019c;

    /* JADX INFO: renamed from: a */
    public static String m46565a() throws Throwable {
        BufferedReader bufferedReader;
        if (f44017a == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f44017a = Application.getProcessName();
            } else {
                int iMyPid = f44018b;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    f44018b = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                if (iMyPid > 0) {
                    try {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iMyPid).length() + 14);
                        sb2.append("/proc/");
                        sb2.append(iMyPid);
                        sb2.append("/cmdline");
                        String string = sb2.toString();
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(string));
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            try {
                                String line = bufferedReader.readLine();
                                C9177s.m37507l(line);
                                strTrim = line.trim();
                            } catch (IOException unused) {
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader2 = bufferedReader;
                                C12006l.m46553a(bufferedReader2);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th3;
                        }
                    } catch (IOException unused2) {
                        bufferedReader = null;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    C12006l.m46553a(bufferedReader);
                }
                f44017a = strTrim;
            }
        }
        return f44017a;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m46566b() {
        Boolean boolValueOf = f44019c;
        if (boolValueOf == null) {
            if (C12007m.m46561h()) {
                boolValueOf = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objM20568a = C4175r.m20568a(Process.class, "isIsolated", new C4174q[0]);
                    Object[] objArr = new Object[0];
                    if (objM20568a == null) {
                        throw new C4178u(C4177t.m20575a("expected a non-null reference", objArr));
                    }
                    boolValueOf = (Boolean) objM20568a;
                } catch (ReflectiveOperationException unused) {
                    boolValueOf = Boolean.FALSE;
                }
            }
            f44019c = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
