package p284m2;

import android.app.Person;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p235k2.C6963r;
import p261l2.C7420d;
import p449t2.C11168b;

/* JADX INFO: renamed from: m2.c */
/* JADX INFO: loaded from: classes.dex */
public class C7866c {

    /* JADX INFO: renamed from: a */
    public Context f29772a;

    /* JADX INFO: renamed from: b */
    public String f29773b;

    /* JADX INFO: renamed from: c */
    public String f29774c;

    /* JADX INFO: renamed from: d */
    public Intent[] f29775d;

    /* JADX INFO: renamed from: e */
    public ComponentName f29776e;

    /* JADX INFO: renamed from: f */
    public CharSequence f29777f;

    /* JADX INFO: renamed from: g */
    public CharSequence f29778g;

    /* JADX INFO: renamed from: h */
    public CharSequence f29779h;

    /* JADX INFO: renamed from: i */
    public IconCompat f29780i;

    /* JADX INFO: renamed from: j */
    public C6963r[] f29781j;

    /* JADX INFO: renamed from: k */
    public Set<String> f29782k;

    /* JADX INFO: renamed from: l */
    public C7420d f29783l;

    /* JADX INFO: renamed from: m */
    public boolean f29784m;

    /* JADX INFO: renamed from: n */
    public int f29785n;

    /* JADX INFO: renamed from: o */
    public PersistableBundle f29786o;

    /* JADX INFO: renamed from: p */
    public long f29787p;

    /* JADX INFO: renamed from: q */
    public UserHandle f29788q;

    /* JADX INFO: renamed from: r */
    public boolean f29789r;

    /* JADX INFO: renamed from: s */
    public boolean f29790s;

    /* JADX INFO: renamed from: t */
    public boolean f29791t;

    /* JADX INFO: renamed from: u */
    public boolean f29792u;

    /* JADX INFO: renamed from: v */
    public boolean f29793v;

    /* JADX INFO: renamed from: w */
    public boolean f29794w = true;

    /* JADX INFO: renamed from: x */
    public boolean f29795x;

    /* JADX INFO: renamed from: y */
    public int f29796y;

    /* JADX INFO: renamed from: z */
    public int f29797z;

    /* JADX INFO: renamed from: m2.c$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m32320a(ShortcutInfo.Builder builder, int i10) {
            builder.setExcludedFromSurfaces(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static List<C7866c> m32305b(Context context, List<ShortcutInfo> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<ShortcutInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new b(context, it.next()).m32321a());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static C7420d m32306h(ShortcutInfo shortcutInfo) {
        if (Build.VERSION.SDK_INT < 29) {
            return m32307i(shortcutInfo.getExtras());
        }
        if (shortcutInfo.getLocusId() == null) {
            return null;
        }
        return C7420d.m31010d(shortcutInfo.getLocusId());
    }

    /* JADX INFO: renamed from: i */
    public static C7420d m32307i(PersistableBundle persistableBundle) {
        String string;
        if (persistableBundle == null || (string = persistableBundle.getString("extraLocusId")) == null) {
            return null;
        }
        return new C7420d(string);
    }

    /* JADX INFO: renamed from: k */
    public static C6963r[] m32308k(PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey("extraPersonCount")) {
            return null;
        }
        int i10 = persistableBundle.getInt("extraPersonCount");
        C6963r[] c6963rArr = new C6963r[i10];
        int i11 = 0;
        while (i11 < i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("extraPerson_");
            int i12 = i11 + 1;
            sb2.append(i12);
            c6963rArr[i11] = C6963r.m29340a(persistableBundle.getPersistableBundle(sb2.toString()));
            i11 = i12;
        }
        return c6963rArr;
    }

    /* JADX INFO: renamed from: a */
    public final PersistableBundle m32309a() {
        if (this.f29786o == null) {
            this.f29786o = new PersistableBundle();
        }
        C6963r[] c6963rArr = this.f29781j;
        if (c6963rArr != null && c6963rArr.length > 0) {
            this.f29786o.putInt("extraPersonCount", c6963rArr.length);
            int i10 = 0;
            while (i10 < this.f29781j.length) {
                PersistableBundle persistableBundle = this.f29786o;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("extraPerson_");
                int i11 = i10 + 1;
                sb2.append(i11);
                persistableBundle.putPersistableBundle(sb2.toString(), this.f29781j[i10].m29350k());
                i10 = i11;
            }
        }
        C7420d c7420d = this.f29783l;
        if (c7420d != null) {
            this.f29786o.putString("extraLocusId", c7420d.m31011a());
        }
        this.f29786o.putBoolean("extraLongLived", this.f29784m);
        return this.f29786o;
    }

    /* JADX INFO: renamed from: c */
    public Set<String> m32310c() {
        return this.f29782k;
    }

    /* JADX INFO: renamed from: d */
    public PersistableBundle m32311d() {
        return this.f29786o;
    }

    /* JADX INFO: renamed from: e */
    public IconCompat m32312e() {
        return this.f29780i;
    }

    /* JADX INFO: renamed from: f */
    public String m32313f() {
        return this.f29773b;
    }

    /* JADX INFO: renamed from: g */
    public Intent m32314g() {
        Intent[] intentArr = this.f29775d;
        return intentArr[intentArr.length - 1];
    }

    /* JADX INFO: renamed from: j */
    public CharSequence m32315j() {
        return this.f29778g;
    }

    /* JADX INFO: renamed from: l */
    public int m32316l() {
        return this.f29785n;
    }

    /* JADX INFO: renamed from: m */
    public CharSequence m32317m() {
        return this.f29777f;
    }

    /* JADX INFO: renamed from: n */
    public boolean m32318n(int i10) {
        return (i10 & this.f29797z) != 0;
    }

    /* JADX INFO: renamed from: o */
    public ShortcutInfo m32319o() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.f29772a, this.f29773b).setShortLabel(this.f29777f).setIntents(this.f29775d);
        IconCompat iconCompat = this.f29780i;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.m1945p(this.f29772a));
        }
        if (!TextUtils.isEmpty(this.f29778g)) {
            intents.setLongLabel(this.f29778g);
        }
        if (!TextUtils.isEmpty(this.f29779h)) {
            intents.setDisabledMessage(this.f29779h);
        }
        ComponentName componentName = this.f29776e;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set<String> set = this.f29782k;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.f29785n);
        PersistableBundle persistableBundle = this.f29786o;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            C6963r[] c6963rArr = this.f29781j;
            if (c6963rArr != null && c6963rArr.length > 0) {
                int length = c6963rArr.length;
                Person[] personArr = new Person[length];
                for (int i10 = 0; i10 < length; i10++) {
                    personArr[i10] = this.f29781j[i10].m29348i();
                }
                intents.setPersons(personArr);
            }
            C7420d c7420d = this.f29783l;
            if (c7420d != null) {
                intents.setLocusId(c7420d.m31013c());
            }
            intents.setLongLived(this.f29784m);
        } else {
            intents.setExtras(m32309a());
        }
        if (Build.VERSION.SDK_INT >= 33) {
            a.m32320a(intents, this.f29797z);
        }
        return intents.build();
    }

    /* JADX INFO: renamed from: m2.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final C7866c f29798a;

        /* JADX INFO: renamed from: b */
        public boolean f29799b;

        /* JADX INFO: renamed from: c */
        public Set<String> f29800c;

        /* JADX INFO: renamed from: d */
        public Map<String, Map<String, List<String>>> f29801d;

        /* JADX INFO: renamed from: e */
        public Uri f29802e;

        public b(Context context, String str) {
            C7866c c7866c = new C7866c();
            this.f29798a = c7866c;
            c7866c.f29772a = context;
            c7866c.f29773b = str;
        }

        /* JADX INFO: renamed from: a */
        public C7866c m32321a() {
            if (TextUtils.isEmpty(this.f29798a.f29777f)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            C7866c c7866c = this.f29798a;
            Intent[] intentArr = c7866c.f29775d;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (this.f29799b) {
                if (c7866c.f29783l == null) {
                    c7866c.f29783l = new C7420d(c7866c.f29773b);
                }
                this.f29798a.f29784m = true;
            }
            if (this.f29800c != null) {
                C7866c c7866c2 = this.f29798a;
                if (c7866c2.f29782k == null) {
                    c7866c2.f29782k = new HashSet();
                }
                this.f29798a.f29782k.addAll(this.f29800c);
            }
            if (this.f29801d != null) {
                C7866c c7866c3 = this.f29798a;
                if (c7866c3.f29786o == null) {
                    c7866c3.f29786o = new PersistableBundle();
                }
                for (String str : this.f29801d.keySet()) {
                    Map<String, List<String>> map = this.f29801d.get(str);
                    this.f29798a.f29786o.putStringArray(str, (String[]) map.keySet().toArray(new String[0]));
                    for (String str2 : map.keySet()) {
                        List<String> list = map.get(str2);
                        this.f29798a.f29786o.putStringArray(str + "/" + str2, list == null ? new String[0] : (String[]) list.toArray(new String[0]));
                    }
                }
            }
            if (this.f29802e != null) {
                C7866c c7866c4 = this.f29798a;
                if (c7866c4.f29786o == null) {
                    c7866c4.f29786o = new PersistableBundle();
                }
                this.f29798a.f29786o.putString("extraSliceUri", C11168b.m43962a(this.f29802e));
            }
            return this.f29798a;
        }

        /* JADX INFO: renamed from: b */
        public b m32322b(ComponentName componentName) {
            this.f29798a.f29776e = componentName;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m32323c(IconCompat iconCompat) {
            this.f29798a.f29780i = iconCompat;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m32324d(Intent intent) {
            return m32325e(new Intent[]{intent});
        }

        /* JADX INFO: renamed from: e */
        public b m32325e(Intent[] intentArr) {
            this.f29798a.f29775d = intentArr;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m32326f(boolean z10) {
            this.f29798a.f29784m = z10;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m32327g(int i10) {
            this.f29798a.f29785n = i10;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m32328h(CharSequence charSequence) {
            this.f29798a.f29777f = charSequence;
            return this;
        }

        public b(Context context, ShortcutInfo shortcutInfo) {
            C7866c c7866c = new C7866c();
            this.f29798a = c7866c;
            c7866c.f29772a = context;
            c7866c.f29773b = shortcutInfo.getId();
            c7866c.f29774c = shortcutInfo.getPackage();
            Intent[] intents = shortcutInfo.getIntents();
            c7866c.f29775d = (Intent[]) Arrays.copyOf(intents, intents.length);
            c7866c.f29776e = shortcutInfo.getActivity();
            c7866c.f29777f = shortcutInfo.getShortLabel();
            c7866c.f29778g = shortcutInfo.getLongLabel();
            c7866c.f29779h = shortcutInfo.getDisabledMessage();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                c7866c.f29796y = shortcutInfo.getDisabledReason();
            } else {
                c7866c.f29796y = shortcutInfo.isEnabled() ? 0 : 3;
            }
            c7866c.f29782k = shortcutInfo.getCategories();
            c7866c.f29781j = C7866c.m32308k(shortcutInfo.getExtras());
            c7866c.f29788q = shortcutInfo.getUserHandle();
            c7866c.f29787p = shortcutInfo.getLastChangedTimestamp();
            if (i10 >= 30) {
                c7866c.f29789r = shortcutInfo.isCached();
            }
            c7866c.f29790s = shortcutInfo.isDynamic();
            c7866c.f29791t = shortcutInfo.isPinned();
            c7866c.f29792u = shortcutInfo.isDeclaredInManifest();
            c7866c.f29793v = shortcutInfo.isImmutable();
            c7866c.f29794w = shortcutInfo.isEnabled();
            c7866c.f29795x = shortcutInfo.hasKeyFieldsOnly();
            c7866c.f29783l = C7866c.m32306h(shortcutInfo);
            c7866c.f29785n = shortcutInfo.getRank();
            c7866c.f29786o = shortcutInfo.getExtras();
        }
    }
}
