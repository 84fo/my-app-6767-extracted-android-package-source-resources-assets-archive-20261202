package p294mi;

import android.content.Context;
import bi.C1336h;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import p115ew.C4751v;
import p115ew.InterfaceC4726g;
import p340ok.C9706d;
import p340ok.C9721q;

/* JADX INFO: renamed from: mi.b */
/* JADX INFO: loaded from: classes2.dex */
public class C8067b {

    /* JADX INFO: renamed from: a */
    public final Map<String, byte[]> f30228a = new HashMap();

    /* JADX INFO: renamed from: mi.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C8067b f30229a = new C8067b();
    }

    /* JADX INFO: renamed from: b */
    public static C8067b m32865b() {
        return a.f30229a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized byte[] m32866a(Context context, String str) {
        if (this.f30228a.containsKey(str)) {
            return this.f30228a.get(str);
        }
        String str2 = "android/shared_compression_dictionaries/" + str + ".dict";
        if (C1336h.m7066a().mo7310i1()) {
            C9706d.m38909a(str2);
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open(str2);
            try {
                InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(C4751v.m22563j(inputStreamOpen));
                try {
                    byte[] bArrMo22386a2 = interfaceC4726gM22556c.mo22386a2();
                    this.f30228a.put(str, bArrMo22386a2);
                    interfaceC4726gM22556c.close();
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    return bArrMo22386a2;
                } catch (Throwable th2) {
                    if (interfaceC4726gM22556c != null) {
                        try {
                            interfaceC4726gM22556c.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                }
                throw th4;
            }
        } catch (IOException e10) {
            C9721q.m38946f("DictionaryManager", "Error reading dictionary " + str, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m32867c() {
        this.f30228a.clear();
    }
}
