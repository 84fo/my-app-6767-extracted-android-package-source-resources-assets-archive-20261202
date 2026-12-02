package de;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import be.C1207b;
import be.C1211f;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: de.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C3747n {

    /* JADX INFO: renamed from: a */
    public final C1211f f15860a;

    /* JADX INFO: renamed from: b */
    public final C3732i f15861b;

    /* JADX INFO: renamed from: c */
    public final Context f15862c;

    /* JADX INFO: renamed from: d */
    public final C3744m f15863d;

    /* JADX INFO: renamed from: e */
    public PackageInfo f15864e;

    public C3747n(Context context, C1211f c1211f, C3732i c3732i) {
        C3744m c3744m = new C3744m(new C1207b(c1211f));
        this.f15860a = c1211f;
        this.f15861b = c3732i;
        this.f15862c = context;
        this.f15863d = c3744m;
    }

    /* JADX INFO: renamed from: e */
    public static X509Certificate m19346e(Signature signature) {
        try {
            return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
        } catch (CertificateException e10) {
            Log.e("SplitCompat", "Cannot decode certificate.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m19347a(File[] fileArr) {
        PackageInfo packageInfoM19350d = m19350d();
        long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfoM19350d.getLongVersionCode() : packageInfoM19350d.versionCode;
        AssetManager assetManager = (AssetManager) C3727g0.m19318c(AssetManager.class);
        int length = fileArr.length;
        do {
            length--;
            if (length < 0) {
                return true;
            }
            this.f15863d.m19345b(assetManager, fileArr[length]);
        } while (longVersionCode == this.f15863d.m19344a());
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m19348b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!this.f15860a.m6643g(((Intent) it.next()).getStringExtra("split_id")).exists()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m19349c(File[] fileArr) {
        PackageInfo packageInfoM19350d = m19350d();
        ArrayList arrayList = null;
        if (packageInfoM19350d != null && packageInfoM19350d.signatures != null) {
            arrayList = new ArrayList();
            for (Signature signature : packageInfoM19350d.signatures) {
                X509Certificate x509CertificateM19346e = m19346e(signature);
                if (x509CertificateM19346e != null) {
                    arrayList.add(x509CertificateM19346e);
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            Log.e("SplitCompat", "No app certificates found.");
            return false;
        }
        int length = fileArr.length;
        loop1: while (true) {
            length--;
            if (length < 0) {
                return true;
            }
            try {
                String absolutePath = fileArr[length].getAbsolutePath();
                try {
                    X509Certificate[][] x509CertificateArrM19271a = C3722e1.m19271a(absolutePath);
                    if (x509CertificateArrM19271a != null && x509CertificateArrM19271a.length != 0 && x509CertificateArrM19271a[0].length != 0) {
                        if (arrayList.isEmpty()) {
                            Log.e("SplitCompat", "No certificates found for app.");
                            break;
                        }
                        int size = arrayList.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj = arrayList.get(i10);
                            i10++;
                            X509Certificate x509Certificate = (X509Certificate) obj;
                            int length2 = x509CertificateArrM19271a.length;
                            int i11 = 0;
                            while (true) {
                                if (i11 >= length2) {
                                    Log.i("SplitCompat", "There's an app certificate that doesn't sign the split.");
                                    break loop1;
                                }
                                if (!x509CertificateArrM19271a[i11][0].equals(x509Certificate)) {
                                    i11++;
                                }
                            }
                        }
                    } else {
                        Log.e("SplitCompat", "Downloaded split " + absolutePath + " is not signed.");
                        break;
                    }
                } catch (Exception e10) {
                    Log.e("SplitCompat", "Downloaded split " + absolutePath + " is not signed.", e10);
                }
            } catch (Exception e11) {
                Log.e("SplitCompat", "Split verification error.", e11);
                return false;
            }
        }
        Log.e("SplitCompat", "Split verification failure.");
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final PackageInfo m19350d() {
        if (this.f15864e == null) {
            try {
                this.f15864e = this.f15862c.getPackageManager().getPackageInfo(this.f15862c.getPackageName(), 64);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
        return this.f15864e;
    }
}
