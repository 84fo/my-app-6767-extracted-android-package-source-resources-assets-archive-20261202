package p242k9;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.Arrays;
import p101eb.AbstractC4166i;
import p101eb.AbstractC4170m;
import p101eb.C4162e;
import p101eb.C4176s;
import p329o9.C9177s;
import p501v9.C11995a;

/* JADX INFO: renamed from: k9.k */
/* JADX INFO: loaded from: classes.dex */
public class C7056k {

    /* JADX INFO: renamed from: c */
    public static C7056k f27759c;

    /* JADX INFO: renamed from: a */
    public final Context f27760a;

    /* JADX INFO: renamed from: b */
    public volatile String f27761b;

    public C7056k(@NonNull Context context) {
        this.f27760a = context.getApplicationContext();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C7056k m29579a(@NonNull Context context) {
        C9177s.m37507l(context);
        synchronized (C7056k.class) {
            try {
                if (f27759c == null) {
                    C7045e0.m29556a(context);
                    f27759c = new C7056k(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f27759c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /* JADX INFO: renamed from: d */
    public static final boolean m29580d(PackageInfo packageInfo, boolean z10) {
        AbstractC4166i abstractC4166iM20555g;
        if (packageInfo == null) {
            return false;
        }
        if (z10 && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z10 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        try {
            AbstractC4166i abstractC4166i = z10 ? C7043d0.f27719c : C7043d0.f27718b;
            Object obj = C11995a.f44008a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 28) {
                Signature[] signatureArr = packageInfo.signatures;
                byte[] byteArray = null;
                if (signatureArr != null && signatureArr.length == 1) {
                    byteArray = signatureArr[0].toByteArray();
                }
                abstractC4166iM20555g = byteArray != null ? AbstractC4166i.m20556h(byteArray) : AbstractC4166i.m20555g();
            } else {
                C4176s.m20570a(i10 >= 28);
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                    abstractC4166iM20555g = AbstractC4166i.m20555g();
                } else {
                    AbstractC4170m abstractC4170m = AbstractC4166i.f17192b;
                    C4162e c4162e = new C4162e();
                    for (Signature signature : signingInfo.getSigningCertificateHistory()) {
                        c4162e.m20549b(signature.toByteArray());
                    }
                    abstractC4166iM20555g = c4162e.m20550c();
                }
            }
            if (abstractC4166iM20555g.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            AbstractC4166i abstractC4166iMo20552e = abstractC4166iM20555g.mo20552e();
            int size = abstractC4166iMo20552e.size();
            int i11 = 0;
            while (i11 < size) {
                byte[] bArr = (byte[]) abstractC4166iMo20552e.get(i11);
                AbstractC4170m abstractC4170mListIterator = abstractC4166i.listIterator(0);
                do {
                    int i12 = i11 + 1;
                    if (!abstractC4170mListIterator.hasNext()) {
                        i11 = i12;
                    }
                } while (!Arrays.equals(bArr, (byte[]) abstractC4170mListIterator.next()));
                return true;
            }
            return false;
        } catch (IllegalArgumentException unused) {
            Log.i("GoogleSignatureVerifier", "package info is not set correctly");
            return (z10 ? m29581f(packageInfo, C7043d0.f27717a) : m29581f(packageInfo, C7043d0.f27717a[0])) != null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static AbstractBinderC7077z m29581f(PackageInfo packageInfo, AbstractBinderC7077z... abstractBinderC7077zArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            BinderC7037a0 binderC7037a0 = new BinderC7037a0(packageInfo.signatures[0].toByteArray());
            for (int i10 = 0; i10 < abstractBinderC7077zArr.length; i10++) {
                if (abstractBinderC7077zArr[i10].equals(binderC7037a0)) {
                    return abstractBinderC7077zArr[i10];
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m29582b(@NonNull PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (m29580d(packageInfo, false)) {
            return true;
        }
        if (m29580d(packageInfo, true)) {
            if (C7054j.m29572e(this.f27760a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean m29583c(int i10) {
        C7065o0 c7065o0M29594c;
        String[] packagesForUid = this.f27760a.getPackageManager().getPackagesForUid(i10);
        if (packagesForUid == null || (packagesForUid.length) == 0) {
            c7065o0M29594c = C7065o0.m29594c("no pkgs");
        } else {
            c7065o0M29594c = null;
            for (String str : packagesForUid) {
                c7065o0M29594c = m29584e(str, false, false);
                if (!c7065o0M29594c.f27776a) {
                }
            }
            C9177s.m37507l(c7065o0M29594c);
        }
        c7065o0M29594c.m29598e();
        return c7065o0M29594c.f27776a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    @SuppressLint({"PackageManagerGetSignatures"})
    /* JADX INFO: renamed from: e */
    public final C7065o0 m29584e(String str, boolean z10, boolean z11) {
        C7065o0 c7065o0M29594c;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return C7065o0.m29594c("null pkg");
        }
        if (str.equals(this.f27761b)) {
            return C7065o0.m29593b();
        }
        AbstractBinderC7041c0 abstractBinderC7041c0 = C7045e0.f27724a;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                C7045e0.m29557b();
                boolean zMo37540c = C7045e0.f27730g.mo37540c();
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                if (zMo37540c) {
                    C7059l0 c7059l0 = new C7059l0(null);
                    c7059l0.m29585a(str);
                    c7059l0.m29586b(C7054j.m29572e(this.f27760a));
                    c7059l0.m29587c(true);
                    c7065o0M29594c = C7045e0.m29558c(c7059l0.m29588d());
                } else {
                    threadPolicyAllowThreadDiskReads = Build.VERSION.SDK_INT;
                    try {
                        PackageInfo packageInfo = this.f27760a.getPackageManager().getPackageInfo(str, threadPolicyAllowThreadDiskReads >= 28 ? 134217792 : 64);
                        boolean zM29572e = C7054j.m29572e(this.f27760a);
                        if (packageInfo == null) {
                            c7065o0M29594c = C7065o0.m29594c("null pkg");
                        } else {
                            Signature[] signatureArr = packageInfo.signatures;
                            if (signatureArr == null || signatureArr.length != 1) {
                                c7065o0M29594c = C7065o0.m29594c("single cert required");
                            } else {
                                BinderC7037a0 binderC7037a0 = new BinderC7037a0(packageInfo.signatures[0].toByteArray());
                                String str2 = packageInfo.packageName;
                                C7065o0 c7065o0M29559d = C7045e0.m29559d(str2, binderC7037a0, zM29572e, false);
                                c7065o0M29594c = (!c7065o0M29559d.f27776a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !C7045e0.m29559d(str2, binderC7037a0, false, true).f27776a) ? c7065o0M29559d : C7065o0.m29594c("debuggable release cert app rejected");
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e10) {
                        return C7065o0.m29595d("no pkg ".concat(str), e10);
                    }
                }
            } catch (Throwable th2) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                throw th2;
            }
        } catch (RemoteException | DynamiteModule.C1809a e11) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
        if (c7065o0M29594c.f27776a) {
            this.f27761b = str;
        }
        return c7065o0M29594c;
    }
}
