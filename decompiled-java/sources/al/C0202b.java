package al;

import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import java.util.HashMap;

/* JADX INFO: renamed from: al.b */
/* JADX INFO: loaded from: classes2.dex */
public class C0202b {

    /* JADX INFO: renamed from: a */
    public String f617a;

    /* JADX INFO: renamed from: b */
    public HashMap<String, a> f618b = new HashMap<>();

    /* JADX INFO: renamed from: al.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo674a(AbstractC0201a abstractC0201a);
    }

    /* JADX INFO: renamed from: al.b$b */
    public class b implements a {
        @Override // al.C0202b.a
        /* JADX INFO: renamed from: a */
        public void mo674a(AbstractC0201a abstractC0201a) {
            abstractC0201a.mo660a(C0202b.this.m672c(abstractC0201a.m665f().optString("functionName", BuildConfig.FLAVOR)), null);
        }

        public b() {
        }
    }

    public C0202b(String str) {
        this.f617a = str;
        m673d("supports", new b());
    }

    /* JADX INFO: renamed from: a */
    public void mo670a(AbstractC0201a abstractC0201a) {
        String strM663d = abstractC0201a.m663d();
        a aVar = this.f618b.get(strM663d);
        if (aVar != null) {
            aVar.mo674a(abstractC0201a);
            return;
        }
        Log.e("RBHybridModule", "Cannot find function " + strM663d + " in module " + this.f617a);
        abstractC0201a.mo660a(false, null);
    }

    /* JADX INFO: renamed from: b */
    public String m671b() {
        return this.f617a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m672c(String str) {
        return this.f618b.containsKey(str);
    }

    /* JADX INFO: renamed from: d */
    public void m673d(String str, a aVar) {
        this.f618b.put(str, aVar);
    }
}
