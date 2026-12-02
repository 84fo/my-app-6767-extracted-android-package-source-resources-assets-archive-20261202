package p047ce;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: ce.d */
/* JADX INFO: loaded from: classes2.dex */
public class C1541d {

    /* JADX INFO: renamed from: a */
    public final List f6432a;

    /* JADX INFO: renamed from: b */
    public final List f6433b;

    /* JADX INFO: renamed from: ce.d$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final List f6434a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final List f6435b = new ArrayList();

        public /* synthetic */ a(C1565p c1565p) {
        }

        /* JADX INFO: renamed from: a */
        public a m8287a(String str) {
            this.f6434a.add(str);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public C1541d m8288b() {
            return new C1541d(this, null);
        }
    }

    public /* synthetic */ C1541d(a aVar, C1567q c1567q) {
        this.f6432a = new ArrayList(aVar.f6434a);
        this.f6433b = new ArrayList(aVar.f6435b);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static a m8282c() {
        return new a(null);
    }

    /* JADX INFO: renamed from: a */
    public List<Locale> m8283a() {
        return this.f6433b;
    }

    /* JADX INFO: renamed from: b */
    public List<String> m8284b() {
        return this.f6432a;
    }

    public String toString() {
        return String.format("SplitInstallRequest{modulesNames=%s,languages=%s}", this.f6432a, this.f6433b);
    }
}
