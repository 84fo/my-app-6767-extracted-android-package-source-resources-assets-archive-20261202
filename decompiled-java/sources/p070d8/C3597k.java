package p070d8;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: d8.k */
/* JADX INFO: loaded from: classes.dex */
public class C3597k implements InterfaceC3591e {

    /* JADX INFO: renamed from: a */
    public final a f15585a;

    /* JADX INFO: renamed from: b */
    public final C3595i f15586b;

    /* JADX INFO: renamed from: c */
    public final Map<String, InterfaceC3599m> f15587c;

    /* JADX INFO: renamed from: d8.k$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Context f15588a;

        /* JADX INFO: renamed from: b */
        public Map<String, String> f15589b = null;

        public a(Context context) {
            this.f15588a = context;
        }

        /* JADX INFO: renamed from: d */
        public static Bundle m19095d(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), Barcode.FORMAT_ITF);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        public final Map<String, String> m19096a(Context context) {
            Bundle bundleM19095d = m19095d(context);
            if (bundleM19095d == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.EMPTY_MAP;
            }
            HashMap map = new HashMap();
            for (String str : bundleM19095d.keySet()) {
                Object obj = bundleM19095d.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }

        /* JADX INFO: renamed from: b */
        public InterfaceC3590d m19097b(String str) {
            String str2 = m19098c().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (InterfaceC3590d) Class.forName(str2).asSubclass(InterfaceC3590d.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e10) {
                Log.w("BackendRegistry", String.format("Class %s is not found.", str2), e10);
                return null;
            } catch (IllegalAccessException e11) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e11);
                return null;
            } catch (InstantiationException e12) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e12);
                return null;
            } catch (NoSuchMethodException e13) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e13);
                return null;
            } catch (InvocationTargetException e14) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e14);
                return null;
            }
        }

        /* JADX INFO: renamed from: c */
        public final Map<String, String> m19098c() {
            if (this.f15589b == null) {
                this.f15589b = m19096a(this.f15588a);
            }
            return this.f15589b;
        }
    }

    public C3597k(Context context, C3595i c3595i) {
        this(new a(context), c3595i);
    }

    @Override // p070d8.InterfaceC3591e
    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC3599m mo19084a(String str) {
        if (this.f15587c.containsKey(str)) {
            return this.f15587c.get(str);
        }
        InterfaceC3590d interfaceC3590dM19097b = this.f15585a.m19097b(str);
        if (interfaceC3590dM19097b == null) {
            return null;
        }
        InterfaceC3599m interfaceC3599mCreate = interfaceC3590dM19097b.create(this.f15586b.m19091a(str));
        this.f15587c.put(str, interfaceC3599mCreate);
        return interfaceC3599mCreate;
    }

    public C3597k(a aVar, C3595i c3595i) {
        this.f15587c = new HashMap();
        this.f15585a = aVar;
        this.f15586b = c3595i;
    }
}
