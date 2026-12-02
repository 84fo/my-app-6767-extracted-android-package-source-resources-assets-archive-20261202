package p248kj;

import android.content.Context;
import android.content.SharedPreferences;
import bh.C1250b1;
import com.github.luben.zstd.BuildConfig;
import p107ek.C4331a;
import p340ok.C9730z;
import ph.C10050c;

/* JADX INFO: renamed from: kj.c */
/* JADX INFO: loaded from: classes2.dex */
public class C7173c implements C10050c.a {

    /* JADX INFO: renamed from: a */
    public C4331a f28003a;

    /* JADX INFO: renamed from: b */
    public SharedPreferences f28004b;

    /* JADX INFO: renamed from: c */
    public String f28005c;

    public C7173c(Context context) {
        this.f28003a = new C4331a(context);
        this.f28004b = C9730z.m38992e(context.getApplicationContext()).m38994d("configure_dev_roblox", true);
        C1250b1.m6756S0(context);
        this.f28005c = C1250b1.m6800m(context);
    }

    @Override // ph.C10050c.a
    /* JADX INFO: renamed from: a */
    public void mo29943a(String str) {
        this.f28004b.edit().putString("dev_commit", str).apply();
    }

    @Override // ph.C10050c.a
    /* JADX INFO: renamed from: b */
    public void mo29944b(String str) {
        if (str != null) {
            this.f28003a.m21256k(str);
        } else {
            this.f28003a.m21247b();
        }
    }

    @Override // ph.C10050c.a
    /* JADX INFO: renamed from: c */
    public void mo29945c(String str) {
        if (str != null) {
            this.f28004b.edit().putString("BaseUrl", str).apply();
        } else {
            this.f28004b.edit().remove("BaseUrl").apply();
        }
    }

    @Override // ph.C10050c.a
    /* JADX INFO: renamed from: d */
    public void mo29946d(String str) {
        this.f28004b.edit().putString("dev_branch", str).apply();
    }

    @Override // ph.C10050c.a
    /* JADX INFO: renamed from: e */
    public void mo29947e(String str) {
        if (str != null) {
            this.f28004b.edit().putString("user_agent", str).apply();
        } else {
            this.f28004b.edit().remove("user_agent").apply();
        }
    }

    @Override // ph.C10050c.a
    /* JADX INFO: renamed from: f */
    public void mo29948f(String str) {
        if (str != null) {
            this.f28004b.edit().putString("dev_rpc_ip_port_override", str).apply();
        } else {
            this.f28004b.edit().remove("dev_rpc_ip_port_override").apply();
        }
    }

    @Override // ph.C10050c.a
    /* JADX INFO: renamed from: g */
    public void mo29949g(String str) {
        if (str != null) {
            this.f28004b.edit().putString("RobloxChannel", str).apply();
        } else {
            this.f28004b.edit().remove("RobloxChannel").apply();
        }
    }

    @Override // ph.C10050c.a
    public C10050c read() {
        String strM21255j = this.f28003a.m21255j();
        return new C10050c(this.f28004b.getString("RobloxChannel", null), BuildConfig.FLAVOR, this.f28004b.getString("BaseUrl", null), "www.roblox.com", strM21255j, this.f28004b.getString("user_agent", null), this.f28005c, this.f28004b.getString("dev_rpc_ip_port_override", null), this.f28004b.getString("dev_branch", null), this.f28004b.getString("dev_commit", null));
    }
}
