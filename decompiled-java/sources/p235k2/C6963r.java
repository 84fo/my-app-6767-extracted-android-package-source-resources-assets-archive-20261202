package p235k2;

import android.app.Person;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;
import com.github.luben.zstd.BuildConfig;
import java.util.Objects;

/* JADX INFO: renamed from: k2.r */
/* JADX INFO: loaded from: classes.dex */
public class C6963r {

    /* JADX INFO: renamed from: a */
    public CharSequence f27544a;

    /* JADX INFO: renamed from: b */
    public IconCompat f27545b;

    /* JADX INFO: renamed from: c */
    public String f27546c;

    /* JADX INFO: renamed from: d */
    public String f27547d;

    /* JADX INFO: renamed from: e */
    public boolean f27548e;

    /* JADX INFO: renamed from: f */
    public boolean f27549f;

    /* JADX INFO: renamed from: k2.r$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static C6963r m29351a(PersistableBundle persistableBundle) {
            return new c().m29359f(persistableBundle.getString("name")).m29360g(persistableBundle.getString("uri")).m29358e(persistableBundle.getString("key")).m29355b(persistableBundle.getBoolean("isBot")).m29357d(persistableBundle.getBoolean("isImportant")).m29354a();
        }

        /* JADX INFO: renamed from: b */
        public static PersistableBundle m29352b(C6963r c6963r) {
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = c6963r.f27544a;
            persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
            persistableBundle.putString("uri", c6963r.f27546c);
            persistableBundle.putString("key", c6963r.f27547d);
            persistableBundle.putBoolean("isBot", c6963r.f27548e);
            persistableBundle.putBoolean("isImportant", c6963r.f27549f);
            return persistableBundle;
        }
    }

    /* JADX INFO: renamed from: k2.r$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Person m29353a(C6963r c6963r) {
            return new Person.Builder().setName(c6963r.m29343d()).setIcon(c6963r.m29341b() != null ? c6963r.m29341b().m1944o() : null).setUri(c6963r.m29344e()).setKey(c6963r.m29342c()).setBot(c6963r.m29345f()).setImportant(c6963r.m29346g()).build();
        }
    }

    /* JADX INFO: renamed from: k2.r$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public CharSequence f27550a;

        /* JADX INFO: renamed from: b */
        public IconCompat f27551b;

        /* JADX INFO: renamed from: c */
        public String f27552c;

        /* JADX INFO: renamed from: d */
        public String f27553d;

        /* JADX INFO: renamed from: e */
        public boolean f27554e;

        /* JADX INFO: renamed from: f */
        public boolean f27555f;

        /* JADX INFO: renamed from: a */
        public C6963r m29354a() {
            return new C6963r(this);
        }

        /* JADX INFO: renamed from: b */
        public c m29355b(boolean z10) {
            this.f27554e = z10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public c m29356c(IconCompat iconCompat) {
            this.f27551b = iconCompat;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public c m29357d(boolean z10) {
            this.f27555f = z10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public c m29358e(String str) {
            this.f27553d = str;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public c m29359f(CharSequence charSequence) {
            this.f27550a = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public c m29360g(String str) {
            this.f27552c = str;
            return this;
        }
    }

    public C6963r(c cVar) {
        this.f27544a = cVar.f27550a;
        this.f27545b = cVar.f27551b;
        this.f27546c = cVar.f27552c;
        this.f27547d = cVar.f27553d;
        this.f27548e = cVar.f27554e;
        this.f27549f = cVar.f27555f;
    }

    /* JADX INFO: renamed from: a */
    public static C6963r m29340a(PersistableBundle persistableBundle) {
        return a.m29351a(persistableBundle);
    }

    /* JADX INFO: renamed from: b */
    public IconCompat m29341b() {
        return this.f27545b;
    }

    /* JADX INFO: renamed from: c */
    public String m29342c() {
        return this.f27547d;
    }

    /* JADX INFO: renamed from: d */
    public CharSequence m29343d() {
        return this.f27544a;
    }

    /* JADX INFO: renamed from: e */
    public String m29344e() {
        return this.f27546c;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C6963r)) {
            return false;
        }
        C6963r c6963r = (C6963r) obj;
        String strM29342c = m29342c();
        String strM29342c2 = c6963r.m29342c();
        if (strM29342c == null && strM29342c2 == null) {
            return Objects.equals(Objects.toString(m29343d()), Objects.toString(c6963r.m29343d())) && Objects.equals(m29344e(), c6963r.m29344e()) && Boolean.valueOf(m29345f()).equals(Boolean.valueOf(c6963r.m29345f())) && Boolean.valueOf(m29346g()).equals(Boolean.valueOf(c6963r.m29346g()));
        }
        return Objects.equals(strM29342c, strM29342c2);
    }

    /* JADX INFO: renamed from: f */
    public boolean m29345f() {
        return this.f27548e;
    }

    /* JADX INFO: renamed from: g */
    public boolean m29346g() {
        return this.f27549f;
    }

    /* JADX INFO: renamed from: h */
    public String m29347h() {
        String str = this.f27546c;
        if (str != null) {
            return str;
        }
        if (this.f27544a == null) {
            return BuildConfig.FLAVOR;
        }
        return "name:" + ((Object) this.f27544a);
    }

    public int hashCode() {
        String strM29342c = m29342c();
        return strM29342c != null ? strM29342c.hashCode() : Objects.hash(m29343d(), m29344e(), Boolean.valueOf(m29345f()), Boolean.valueOf(m29346g()));
    }

    /* JADX INFO: renamed from: i */
    public Person m29348i() {
        return b.m29353a(this);
    }

    /* JADX INFO: renamed from: j */
    public Bundle m29349j() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f27544a);
        IconCompat iconCompat = this.f27545b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.m1943n() : null);
        bundle.putString("uri", this.f27546c);
        bundle.putString("key", this.f27547d);
        bundle.putBoolean("isBot", this.f27548e);
        bundle.putBoolean("isImportant", this.f27549f);
        return bundle;
    }

    /* JADX INFO: renamed from: k */
    public PersistableBundle m29350k() {
        return a.m29352b(this);
    }
}
