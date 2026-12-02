package p037c1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: renamed from: c1.e */
/* JADX INFO: loaded from: classes.dex */
public class C1440e {

    /* JADX INFO: renamed from: a */
    public final Context f5943a;

    /* JADX INFO: renamed from: b */
    public InterfaceC1441f f5944b;

    /* JADX INFO: renamed from: c */
    public InterfaceC1441f f5945c;

    public C1440e(Context context) {
        this.f5943a = context;
        if (Build.VERSION.SDK_INT >= 35) {
            this.f5945c = new C1438c(context);
        }
        this.f5944b = m7719b();
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC1439d m7718a(String str) {
        ArrayList arrayList = new ArrayList();
        InterfaceC1441f interfaceC1441f = this.f5944b;
        if (interfaceC1441f != null) {
            arrayList.add(interfaceC1441f.mo7716a(str));
        }
        InterfaceC1441f interfaceC1441f2 = this.f5945c;
        if (interfaceC1441f2 != null) {
            try {
                arrayList.add(interfaceC1441f2.mo7716a(str));
            } catch (UnsupportedOperationException unused) {
            }
        }
        return new C1436a(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1441f m7719b() {
        String string;
        try {
            ServiceInfo[] serviceInfoArr = this.f5943a.getPackageManager().getPackageInfo(this.f5943a.getPackageName(), 132).services;
            if (serviceInfoArr == null) {
                return null;
            }
            String str = null;
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                    if (str != null) {
                        throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                    }
                    str = string;
                }
            }
            if (str == null) {
                return null;
            }
            return m7720c(str);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC1441f m7720c(String str) {
        try {
            return (InterfaceC1441f) Class.forName(str).getConstructor(Context.class).newInstance(this.f5943a);
        } catch (Exception e10) {
            throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e10);
        }
    }
}
