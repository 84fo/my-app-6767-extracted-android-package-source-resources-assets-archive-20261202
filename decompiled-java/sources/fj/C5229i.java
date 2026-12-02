package fj;

import androidx.appcompat.widget.SearchView;
import bh.C1303r0;
import cm.EnumC1675a;
import com.roblox.client.C2943c;
import lk.C7601f;
import lk.InterfaceC7598c;
import mw.C8426c;
import p593yh.C13272k;

/* JADX INFO: renamed from: fj.i */
/* JADX INFO: loaded from: classes2.dex */
public class C5229i implements C5226f.e {

    /* JADX INFO: renamed from: a */
    public C2943c f20752a;

    /* JADX INFO: renamed from: b */
    public String f20753b;

    /* JADX INFO: renamed from: c */
    public final String f20754c;

    /* JADX INFO: renamed from: d */
    public final String f20755d;

    /* JADX INFO: renamed from: e */
    public final String f20756e;

    /* JADX INFO: renamed from: f */
    public final String f20757f;

    /* JADX INFO: renamed from: g */
    public InterfaceC7598c f20758g = new C7601f();

    public C5229i(C2943c c2943c) {
        this.f20752a = c2943c;
        this.f20754c = c2943c.m23494d0(C1303r0.f5399J1);
        this.f20755d = this.f20752a.m23494d0(C1303r0.f5405L1);
        this.f20756e = this.f20752a.m23494d0(C1303r0.f5396I1);
        this.f20757f = this.f20752a.m23494d0(C1303r0.f5402K1);
    }

    @Override // fj.C5226f.e
    /* JADX INFO: renamed from: a */
    public boolean mo24279a(String str) {
        return false;
    }

    @Override // fj.C5226f.e
    /* JADX INFO: renamed from: b */
    public boolean mo24280b(SearchView searchView, String str) {
        C8426c.m34652d().m34659j(new C13272k(mo24282d(), str));
        searchView.onActionViewCollapsed();
        return true;
    }

    @Override // fj.C5226f.e
    /* JADX INFO: renamed from: c */
    public String mo24281c() {
        int iMo24282d = mo24282d();
        if (iMo24282d != 1) {
            if (iMo24282d == 3) {
                return this.f20756e;
            }
            if (iMo24282d != 4) {
                return iMo24282d != 5 ? this.f20754c : this.f20757f;
            }
        }
        return this.f20755d;
    }

    @Override // fj.C5226f.e
    /* JADX INFO: renamed from: d */
    public int mo24282d() {
        String strM24287e = m24287e();
        if (strM24287e != null) {
            if (strM24287e.contains("profile") || strM24287e.contains("friends") || strM24287e.contains("users")) {
                return 1;
            }
            if (strM24287e.contains("games")) {
                return 2;
            }
            if (strM24287e.contains("catalog")) {
                return 3;
            }
            if (strM24287e.contains("groups")) {
                return 5;
            }
        }
        return 2;
    }

    /* JADX INFO: renamed from: e */
    public final String m24287e() {
        String str = this.f20753b;
        return str != null ? str : this.f20752a.m15367d3();
    }

    /* JADX INFO: renamed from: f */
    public void m24288f(String str) {
        this.f20753b = str;
    }

    @Override // lk.InterfaceC7598c
    public EnumC1675a getTheme() {
        return this.f20758g.getTheme();
    }
}
