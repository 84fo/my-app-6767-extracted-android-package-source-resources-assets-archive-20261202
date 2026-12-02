package p047ce;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: ce.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1540c0 {

    /* JADX INFO: renamed from: a */
    public final Context f6431a;

    public C1540c0(@NonNull Context context) {
        this.f6431a = context;
    }

    /* JADX INFO: renamed from: a */
    public final Set m8277a() {
        Set<String> hashSet;
        synchronized (C1540c0.class) {
            try {
                hashSet = m8281e().getStringSet("modules_to_uninstall_if_emulated", new HashSet());
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                }
            } catch (Exception unused) {
                hashSet = new HashSet<>();
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: b */
    public final void m8278b() {
        synchronized (C1540c0.class) {
            m8281e().edit().putStringSet("modules_to_uninstall_if_emulated", new HashSet()).apply();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8279c(Collection collection) {
        synchronized (C1540c0.class) {
            HashSet hashSet = new HashSet(m8277a());
            Iterator it = collection.iterator();
            boolean zAdd = false;
            while (it.hasNext()) {
                zAdd |= hashSet.add((String) it.next());
            }
            if (zAdd) {
                try {
                    m8281e().edit().putStringSet("modules_to_uninstall_if_emulated", hashSet).apply();
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m8280d(Collection collection) {
        synchronized (C1540c0.class) {
            Set<String> setM8277a = m8277a();
            HashSet hashSet = new HashSet();
            boolean z10 = false;
            for (String str : setM8277a) {
                if (collection.contains(str)) {
                    z10 = true;
                } else {
                    hashSet.add(str);
                }
            }
            if (z10) {
                try {
                    m8281e().edit().putStringSet("modules_to_uninstall_if_emulated", hashSet).apply();
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final SharedPreferences m8281e() {
        return this.f6431a.getSharedPreferences("playcore_split_install_internal", 0);
    }
}
