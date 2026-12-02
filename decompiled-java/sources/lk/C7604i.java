package lk;

import android.os.Handler;
import bi.C1336h;
import cm.EnumC1675a;
import com.roblox.engine.jni.memstorage.Callback;
import com.roblox.engine.jni.memstorage.Connection;
import com.roblox.engine.jni.memstorage.MemStorage;
import p311nk.C8770c;
import p340ok.C9721q;

/* JADX INFO: renamed from: lk.i */
/* JADX INFO: loaded from: classes2.dex */
public class C7604i {

    /* JADX INFO: renamed from: a */
    public final String f29025a = "UserThemeListener";

    /* JADX INFO: renamed from: b */
    public Connection f29026b;

    /* JADX INFO: renamed from: c */
    public Handler f29027c;

    public C7604i(Handler handler) {
        this.f29027c = handler;
    }

    /* JADX INFO: renamed from: b */
    public void m31491b() {
        if (this.f29026b == null) {
            this.f29026b = MemStorage.bind("ThemeUpdate", new Callback() { // from class: lk.g
                @Override // com.roblox.engine.jni.memstorage.Callback
                public final void onItemSet(String str) {
                    this.f29023a.m31492c(str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public void m31492c(String str) {
        C9721q.m38942b("UserThemeListener", "Theme updated from MemStorage: " + str);
        boolean zEqualsIgnoreCase = str.equalsIgnoreCase(C8770c.m36077c().m36085i());
        boolean z10 = zEqualsIgnoreCase ^ true;
        if (!C1336h.m7066a().mo7330l0()) {
            z10 = zEqualsIgnoreCase;
        }
        if (z10) {
            final EnumC1675a enumC1675aM9112b = EnumC1675a.m9112b(str);
            m31493d(new Runnable() { // from class: lk.h
                @Override // java.lang.Runnable
                public final void run() {
                    C8770c.m36077c().m36097u(enumC1675aM9112b);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m31493d(Runnable runnable) {
        this.f29027c.post(runnable);
    }

    /* JADX INFO: renamed from: e */
    public void m31494e() {
        Connection connection = this.f29026b;
        if (connection != null) {
            connection.disconnect();
            this.f29026b = null;
        }
    }
}
