package p335of;

import ag.InterfaceC0177b;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: of.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9649f<T> {

    /* JADX INFO: renamed from: a */
    public final T f36284a;

    /* JADX INFO: renamed from: b */
    public final c<T> f36285b;

    /* JADX INFO: renamed from: of.f$b */
    public static class b implements c<Context> {

        /* JADX INFO: renamed from: a */
        public final Class<? extends Service> f36286a;

        /* JADX INFO: renamed from: b */
        public final Bundle m38660b(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("ComponentDiscovery", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, this.f36286a), Barcode.FORMAT_ITF);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("ComponentDiscovery", this.f36286a + " has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("ComponentDiscovery", "Application info not found.");
                return null;
            }
        }

        @Override // p335of.C9649f.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<String> mo38659a(Context context) {
            Bundle bundleM38660b = m38660b(context);
            if (bundleM38660b == null) {
                Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : bundleM38660b.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundleM38660b.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }

        public b(Class<? extends Service> cls) {
            this.f36286a = cls;
        }
    }

    /* JADX INFO: renamed from: of.f$c */
    public interface c<T> {
        /* JADX INFO: renamed from: a */
        List<String> mo38659a(T t8);
    }

    public C9649f(T t8, c<T> cVar) {
        this.f36284a = t8;
        this.f36285b = cVar;
    }

    /* JADX INFO: renamed from: c */
    public static C9649f<Context> m38656c(Context context, Class<? extends Service> cls) {
        return new C9649f<>(context, new b(cls));
    }

    /* JADX INFO: renamed from: d */
    public static ComponentRegistrar m38657d(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new C9667w(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (ClassNotFoundException unused) {
            Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str));
            return null;
        } catch (IllegalAccessException e10) {
            throw new C9667w(String.format("Could not instantiate %s.", str), e10);
        } catch (InstantiationException e11) {
            throw new C9667w(String.format("Could not instantiate %s.", str), e11);
        } catch (NoSuchMethodException e12) {
            throw new C9667w(String.format("Could not instantiate %s", str), e12);
        } catch (InvocationTargetException e13) {
            throw new C9667w(String.format("Could not instantiate %s", str), e13);
        }
    }

    /* JADX INFO: renamed from: b */
    public List<InterfaceC0177b<ComponentRegistrar>> m38658b() {
        ArrayList arrayList = new ArrayList();
        for (final String str : this.f36285b.mo38659a(this.f36284a)) {
            arrayList.add(new InterfaceC0177b() { // from class: of.e
                @Override // ag.InterfaceC0177b
                public final Object get() {
                    return C9649f.m38657d(str);
                }
            });
        }
        return arrayList;
    }
}
