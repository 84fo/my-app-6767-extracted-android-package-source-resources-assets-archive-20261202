package p284m2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p549x2.C12778g;

/* JADX INFO: renamed from: m2.e */
/* JADX INFO: loaded from: classes.dex */
public class C7868e {

    /* JADX INFO: renamed from: a */
    public static volatile AbstractC7867d<?> f29803a;

    /* JADX INFO: renamed from: b */
    public static volatile List<AbstractC7865b> f29804b;

    /* JADX INFO: renamed from: m2.e$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static String m32351a(List<ShortcutInfo> list) {
            int rank = -1;
            String id2 = null;
            for (ShortcutInfo shortcutInfo : list) {
                if (shortcutInfo.getRank() > rank) {
                    id2 = shortcutInfo.getId();
                    rank = shortcutInfo.getRank();
                }
            }
            return id2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m32336a(Context context, C7866c c7866c) {
        Bitmap bitmapDecodeStream;
        IconCompat iconCompat = c7866c.f29780i;
        if (iconCompat == null) {
            return false;
        }
        int i10 = iconCompat.f2008a;
        if (i10 != 6 && i10 != 4) {
            return true;
        }
        InputStream inputStreamM1940k = iconCompat.m1940k(context);
        if (inputStreamM1940k == null || (bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamM1940k)) == null) {
            return false;
        }
        c7866c.f29780i = i10 == 6 ? IconCompat.m1930b(bitmapDecodeStream) : IconCompat.m1931c(bitmapDecodeStream);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m32337b(Context context) {
        C12778g.m48587g(context);
        return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getMaxShortcutCountPerActivity();
    }

    /* JADX INFO: renamed from: c */
    public static String m32338c(List<C7866c> list) {
        int iM32316l = -1;
        String strM32313f = null;
        for (C7866c c7866c : list) {
            if (c7866c.m32316l() > iM32316l) {
                strM32313f = c7866c.m32313f();
                iM32316l = c7866c.m32316l();
            }
        }
        return strM32313f;
    }

    /* JADX INFO: renamed from: d */
    public static List<AbstractC7865b> m32339d(Context context) {
        Bundle bundle;
        String string;
        if (f29804b == null) {
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("androidx.core.content.pm.SHORTCUT_LISTENER");
            intent.setPackage(context.getPackageName());
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, Barcode.FORMAT_ITF).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && (bundle = activityInfo.metaData) != null && (string = bundle.getString("androidx.core.content.pm.shortcut_listener_impl")) != null) {
                    try {
                        arrayList.add((AbstractC7865b) Class.forName(string, false, C7868e.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context));
                    } catch (Exception unused) {
                    }
                }
            }
            if (f29804b == null) {
                f29804b = arrayList;
            }
        }
        return f29804b;
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC7867d<?> m32340e(Context context) {
        if (f29803a == null) {
            try {
                f29803a = (AbstractC7867d) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, C7868e.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
            } catch (Exception unused) {
            }
            if (f29803a == null) {
                f29803a = new AbstractC7867d.a();
            }
        }
        return f29803a;
    }

    /* JADX INFO: renamed from: f */
    public static List<C7866c> m32341f(Context context, int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            return C7866c.m32305b(context, ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getShortcuts(i10));
        }
        ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
        ArrayList arrayList = new ArrayList();
        if ((i10 & 1) != 0) {
            arrayList.addAll(shortcutManager.getManifestShortcuts());
        }
        if ((i10 & 2) != 0) {
            arrayList.addAll(shortcutManager.getDynamicShortcuts());
        }
        if ((i10 & 4) != 0) {
            arrayList.addAll(shortcutManager.getPinnedShortcuts());
        }
        return C7866c.m32305b(context, arrayList);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m32342g(Context context) {
        return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).isRequestPinShortcutSupported();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m32343h(Context context, C7866c c7866c) {
        C12778g.m48587g(context);
        C12778g.m48587g(c7866c);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 32 && c7866c.m32318n(1)) {
            Iterator<AbstractC7865b> it = m32339d(context).iterator();
            while (it.hasNext()) {
                it.next().mo1901b(Collections.singletonList(c7866c));
            }
            return true;
        }
        int iM32337b = m32337b(context);
        if (iM32337b == 0) {
            return false;
        }
        if (i10 <= 29) {
            m32336a(context, c7866c);
        }
        if (i10 >= 30) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).pushDynamicShortcut(c7866c.m32319o());
        } else {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
            if (shortcutManager.isRateLimitingActive()) {
                return false;
            }
            List<ShortcutInfo> dynamicShortcuts = shortcutManager.getDynamicShortcuts();
            if (dynamicShortcuts.size() >= iM32337b) {
                shortcutManager.removeDynamicShortcuts(Arrays.asList(a.m32351a(dynamicShortcuts)));
            }
            shortcutManager.addDynamicShortcuts(Arrays.asList(c7866c.m32319o()));
        }
        AbstractC7867d<?> abstractC7867dM32340e = m32340e(context);
        try {
            List<C7866c> listM32330b = abstractC7867dM32340e.m32330b();
            if (listM32330b.size() >= iM32337b) {
                abstractC7867dM32340e.mo32332d(Arrays.asList(m32338c(listM32330b)));
            }
            abstractC7867dM32340e.mo32329a(Arrays.asList(c7866c));
            return true;
        } catch (Exception unused) {
            return false;
        } finally {
            Iterator<AbstractC7865b> it2 = m32339d(context).iterator();
            while (it2.hasNext()) {
                it2.next().mo1901b(Collections.singletonList(c7866c));
            }
            m32348m(context, c7866c.m32313f());
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m32344i(Context context) {
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeAllDynamicShortcuts();
        m32340e(context).mo32331c();
        Iterator<AbstractC7865b> it = m32339d(context).iterator();
        while (it.hasNext()) {
            it.next().mo1900a();
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m32345j(Context context, List<String> list) {
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeDynamicShortcuts(list);
        m32340e(context).mo32332d(list);
        Iterator<AbstractC7865b> it = m32339d(context).iterator();
        while (it.hasNext()) {
            it.next().mo1902c(list);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m32346k(Context context, List<String> list) {
        if (Build.VERSION.SDK_INT < 30) {
            m32345j(context, list);
            return;
        }
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeLongLivedShortcuts(list);
        m32340e(context).mo32332d(list);
        Iterator<AbstractC7865b> it = m32339d(context).iterator();
        while (it.hasNext()) {
            it.next().mo1902c(list);
        }
    }

    /* JADX INFO: renamed from: l */
    public static List<C7866c> m32347l(List<C7866c> list, int i10) {
        Objects.requireNonNull(list);
        if (Build.VERSION.SDK_INT > 32) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        for (C7866c c7866c : list) {
            if (c7866c.m32318n(i10)) {
                arrayList.remove(c7866c);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public static void m32348m(Context context, String str) {
        C12778g.m48587g(context);
        C12778g.m48587g(str);
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).reportShortcutUsed(str);
        Iterator<AbstractC7865b> it = m32339d(context).iterator();
        while (it.hasNext()) {
            it.next().mo1903d(Collections.singletonList(str));
        }
    }

    /* JADX INFO: renamed from: n */
    public static boolean m32349n(Context context, C7866c c7866c, IntentSender intentSender) {
        if (Build.VERSION.SDK_INT > 32 || !c7866c.m32318n(1)) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).requestPinShortcut(c7866c.m32319o(), intentSender);
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m32350o(Context context, List<C7866c> list) {
        C12778g.m48587g(context);
        C12778g.m48587g(list);
        List<C7866c> listM32347l = m32347l(list, 1);
        ArrayList arrayList = new ArrayList(listM32347l.size());
        Iterator<C7866c> it = listM32347l.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m32319o());
        }
        if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).setDynamicShortcuts(arrayList)) {
            return false;
        }
        m32340e(context).mo32331c();
        m32340e(context).mo32329a(listM32347l);
        for (AbstractC7865b abstractC7865b : m32339d(context)) {
            abstractC7865b.mo1900a();
            abstractC7865b.mo1901b(list);
        }
        return true;
    }
}
