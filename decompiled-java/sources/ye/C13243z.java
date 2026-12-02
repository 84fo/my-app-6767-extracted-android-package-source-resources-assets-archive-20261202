package ye;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import re.AbstractC10709x;

/* JADX INFO: renamed from: ye.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C13243z {

    /* JADX INFO: renamed from: b */
    public static final C13243z f48516b = new C13243z();

    /* JADX INFO: renamed from: a */
    public final Map<String, AbstractC10709x> f48517a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static C13243z m50655a() {
        return f48516b;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m50656b(String str, AbstractC10709x abstractC10709x) {
        try {
            if (!this.f48517a.containsKey(str)) {
                this.f48517a.put(str, abstractC10709x);
                return;
            }
            if (this.f48517a.get(str).equals(abstractC10709x)) {
                return;
            }
            throw new GeneralSecurityException("Parameters object with name " + str + " already exists (" + this.f48517a.get(str) + "), cannot insert " + abstractC10709x);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m50657c(Map<String, AbstractC10709x> map) {
        for (Map.Entry<String, AbstractC10709x> entry : map.entrySet()) {
            m50656b(entry.getKey(), entry.getValue());
        }
    }
}
