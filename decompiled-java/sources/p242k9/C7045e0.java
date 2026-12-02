package p242k9;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.concurrent.Callable;
import p329o9.AbstractBinderC9196y0;
import p329o9.C9177s;
import p329o9.InterfaceC9199z0;
import p501v9.C11995a;
import p501v9.C12005k;
import p617z9.BinderC13763b;

/* JADX INFO: renamed from: k9.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7045e0 {

    /* JADX INFO: renamed from: g */
    public static volatile InterfaceC9199z0 f27730g;

    /* JADX INFO: renamed from: i */
    public static Context f27732i;

    /* JADX INFO: renamed from: a */
    public static final AbstractBinderC7041c0 f27724a = new BinderC7071t(AbstractBinderC7077z.m29601u2("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));

    /* JADX INFO: renamed from: b */
    public static final AbstractBinderC7041c0 f27725b = new BinderC7072u(AbstractBinderC7077z.m29601u2("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));

    /* JADX INFO: renamed from: c */
    public static final AbstractBinderC7041c0 f27726c = new BinderC7073v(AbstractBinderC7077z.m29601u2("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));

    /* JADX INFO: renamed from: d */
    public static final AbstractBinderC7041c0 f27727d = new BinderC7074w(AbstractBinderC7077z.m29601u2("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));

    /* JADX INFO: renamed from: e */
    public static final AbstractBinderC7041c0 f27728e = new BinderC7075x(AbstractBinderC7077z.m29601u2("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* JADX INFO: renamed from: f */
    public static final AbstractBinderC7041c0 f27729f = new BinderC7076y(AbstractBinderC7077z.m29601u2("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* JADX INFO: renamed from: h */
    public static final Object f27731h = new Object();

    /* JADX INFO: renamed from: a */
    public static synchronized void m29556a(Context context) {
        if (f27732i != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f27732i = context.getApplicationContext();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m29557b() {
        if (f27730g != null) {
            return;
        }
        C9177s.m37507l(f27732i);
        synchronized (f27731h) {
            try {
                if (f27730g == null) {
                    f27730g = AbstractBinderC9196y0.m37544s2(DynamiteModule.m9787e(f27732i, DynamiteModule.f8034f, "com.google.android.gms.googlecertificates").m9796d("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static C7065o0 m29558c(C7061m0 c7061m0) {
        C7065o0 c7065o0M29595d;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            C9177s.m37507l(f27732i);
            try {
                m29557b();
                C9177s.m37507l(f27732i);
                C7047f0 c7047f0M29591b = c7061m0.m29591b(f27732i);
                try {
                    C7051h0 c7051h0Mo37541l2 = c7061m0.m29590a() ? f27730g.mo37541l2(c7047f0M29591b) : f27730g.mo37538N1(c7047f0M29591b);
                    if (c7051h0Mo37541l2.zza()) {
                        c7065o0M29595d = C7065o0.m29596f(c7051h0Mo37541l2.zze(), c7051h0Mo37541l2.zzc());
                    } else {
                        String strZzb = c7051h0Mo37541l2.zzb();
                        PackageManager.NameNotFoundException nameNotFoundException = c7051h0Mo37541l2.zzd() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (strZzb == null) {
                            strZzb = "error checking package certificate";
                        }
                        c7065o0M29595d = C7065o0.m29597g(c7051h0Mo37541l2.zze(), c7051h0Mo37541l2.zzd(), strZzb, nameNotFoundException);
                    }
                } catch (RemoteException e10) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                    c7065o0M29595d = C7065o0.m29595d("module call", e10);
                }
            } catch (DynamiteModule.C1809a e11) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
                c7065o0M29595d = C7065o0.m29595d("module init: ".concat(String.valueOf(e11.getMessage())), e11);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return c7065o0M29595d;
        } catch (Throwable th2) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th2;
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static C7065o0 m29559d(String str, AbstractBinderC7077z abstractBinderC7077z, boolean z10, boolean z11) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return m29561f(str, abstractBinderC7077z, z10, z11);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ String m29560e(boolean z10, String str, AbstractBinderC7077z abstractBinderC7077z) {
        String str2 = (z10 || !m29561f(str, abstractBinderC7077z, true, false).f27776a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestM46527b = C11995a.m46527b("SHA-256");
        C9177s.m37507l(messageDigestM46527b);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, C12005k.m46550a(messageDigestM46527b.digest(abstractBinderC7077z.mo29523t2())), Boolean.valueOf(z10), "12451000.false");
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public static C7065o0 m29561f(final String str, final AbstractBinderC7077z abstractBinderC7077z, final boolean z10, boolean z11) {
        try {
            m29557b();
            C9177s.m37507l(f27732i);
            try {
                return f27730g.mo37539Q1(new C7055j0(str, abstractBinderC7077z, z10, z11), BinderC13763b.m52296u2(f27732i.getPackageManager())) ? C7065o0.m29593b() : new C7063n0(new Callable() { // from class: k9.b0
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return C7045e0.m29560e(z10, str, abstractBinderC7077z);
                    }
                }, null);
            } catch (RemoteException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                return C7065o0.m29595d("module call", e10);
            }
        } catch (DynamiteModule.C1809a e11) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
            return C7065o0.m29595d("module init: ".concat(String.valueOf(e11.getMessage())), e11);
        }
    }
}
