package p297n0;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import p144g0.C5555r1;
import p446t.InterfaceC11160a;

/* JADX INFO: renamed from: n0.j3 */
/* JADX INFO: loaded from: classes.dex */
public class C8497j3 implements InterfaceC11160a<Context, C8485h3> {

    /* JADX INFO: renamed from: n0.j3$a */
    public static class a extends Service {
        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static C8485h3 m34937b(Context context, Bundle bundle) {
        boolean z10 = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] strArrM34938c = m34938c(context, bundle, "androidx.camera.core.quirks.FORCE_ENABLED");
        String[] strArrM34938c2 = m34938c(context, bundle, "androidx.camera.core.quirks.FORCE_DISABLED");
        C5555r1.m25289a("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        C5555r1.m25289a("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z10);
        C5555r1.m25289a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(strArrM34938c));
        C5555r1.m25289a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(strArrM34938c2));
        return new C8485h3.b().m34865d(z10).m34864c(m34940e(strArrM34938c)).m34863b(m34940e(strArrM34938c2)).m34862a();
    }

    /* JADX INFO: renamed from: c */
    public static String[] m34938c(Context context, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i10 = bundle.getInt(str, -1);
        if (i10 == -1) {
            C5555r1.m25300l("QuirkSettingsLoader", "Resource ID not found for key: " + str);
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i10);
        } catch (Resources.NotFoundException e10) {
            C5555r1.m25301m("QuirkSettingsLoader", "Quirk class names resource not found: " + i10, e10);
            return new String[0];
        }
    }

    /* JADX INFO: renamed from: d */
    public static Class<? extends InterfaceC8479g3> m34939d(String str) {
        try {
            Class cls = Class.forName(str);
            if (InterfaceC8479g3.class.isAssignableFrom(cls)) {
                return cls;
            }
            C5555r1.m25300l("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
            return null;
        } catch (ClassNotFoundException e10) {
            C5555r1.m25301m("QuirkSettingsLoader", "Class not found: " + str, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Set<Class<? extends InterfaceC8479g3>> m34940e(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            Class<? extends InterfaceC8479g3> clsM34939d = m34939d(str);
            if (clsM34939d != null) {
                hashSet.add(clsM34939d);
            }
        }
        return hashSet;
    }

    @Override // p446t.InterfaceC11160a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C8485h3 apply(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) a.class), 640).metaData;
            if (bundle != null) {
                return m34937b(context, bundle);
            }
            C5555r1.m25300l("QuirkSettingsLoader", "No metadata in MetadataHolderService.");
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            C5555r1.m25289a("QuirkSettingsLoader", "QuirkSettings$MetadataHolderService is not found.");
            return null;
        }
    }
}
