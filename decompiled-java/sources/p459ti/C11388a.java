package p459ti;

import android.os.Build;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import java.security.SecureRandom;
import java.util.ArrayList;
import p249kk.AsyncTaskC7175b;
import p249kk.C7177d;
import p249kk.InterfaceC7174a;
import sh.InterfaceC10992a;
import sh.InterfaceC10994c;

/* JADX INFO: renamed from: ti.a */
/* JADX INFO: loaded from: classes2.dex */
public class C11388a implements InterfaceC10994c {

    /* JADX INFO: renamed from: g */
    public static int f41821g;

    /* JADX INFO: renamed from: a */
    public StringBuilder f41822a;

    /* JADX INFO: renamed from: b */
    public StringBuilder f41823b;

    /* JADX INFO: renamed from: c */
    public String f41824c;

    /* JADX INFO: renamed from: d */
    public boolean f41825d = false;

    /* JADX INFO: renamed from: e */
    public long f41826e = 0;

    /* JADX INFO: renamed from: f */
    public ArrayList<String> f41827f = new ArrayList<>();

    /* JADX INFO: renamed from: ti.a$a */
    public class a implements InterfaceC7174a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC10992a f41828a;

        public a(InterfaceC10992a interfaceC10992a) {
            this.f41828a = interfaceC10992a;
        }

        @Override // p249kk.InterfaceC7174a
        /* JADX INFO: renamed from: a */
        public void mo29950a(C7177d c7177d) {
            InterfaceC10992a interfaceC10992a = this.f41828a;
            if (interfaceC10992a != null) {
                interfaceC10992a.mo43305a();
            }
        }
    }

    public C11388a(String str) {
        this.f41822a = null;
        this.f41823b = null;
        this.f41824c = BuildConfig.FLAVOR;
        this.f41824c = str;
        this.f41823b = new StringBuilder();
        this.f41822a = new StringBuilder();
    }

    /* JADX INFO: renamed from: h */
    public static void m44499h() {
        f41821g = new SecureRandom().nextInt(100);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m44500k() {
        return f41821g < C1336h.m7066a().mo7137K();
    }

    @Override // sh.InterfaceC10994c
    /* JADX INFO: renamed from: a */
    public void mo43310a(InterfaceC10992a interfaceC10992a) {
        if (this.f41825d || m44500k()) {
            if (this.f41826e == 0) {
                this.f41826e = m44506i();
            }
            new AsyncTaskC7175b(C1336h.m7066a().mo7389t3(), C1336h.m7066a().mo7196S3(), m44507j(), new a(interfaceC10992a)).m29951d();
        } else if (interfaceC10992a != null) {
            interfaceC10992a.mo43305a();
        }
    }

    @Override // sh.InterfaceC10994c
    /* JADX INFO: renamed from: b */
    public boolean mo43311b() {
        return C1336h.m7066a().mo7389t3() != null;
    }

    /* JADX INFO: renamed from: c */
    public C11388a m44501c(String str, long j10) {
        StringBuilder sb2 = this.f41822a;
        sb2.append(str);
        sb2.append("=");
        sb2.append(j10);
        sb2.append("i,");
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C11388a m44502d(String str, Object obj) {
        StringBuilder sb2 = this.f41822a;
        sb2.append(str);
        sb2.append("=");
        sb2.append('\"');
        sb2.append(obj);
        sb2.append('\"');
        sb2.append(",");
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C11388a m44503e(String str, boolean z10) {
        StringBuilder sb2 = this.f41822a;
        sb2.append(str);
        sb2.append("=");
        sb2.append(z10);
        sb2.append(",");
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C11388a m44504f(String str, Object obj) {
        StringBuilder sb2 = this.f41823b;
        sb2.append(str);
        sb2.append('=');
        sb2.append(obj.toString().replace(" ", "\\ ").replace(",", "\\,"));
        sb2.append(",");
        return this;
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC10994c m44505g() {
        C11389b.m44512f().m43307b(this);
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final long m44506i() {
        return System.currentTimeMillis() * 1000000;
    }

    /* JADX INFO: renamed from: j */
    public String m44507j() {
        m44504f("appVersion", "2.748.1527");
        m44502d("deviceType", Build.MODEL);
        m44504f("deviceOSVersion", Integer.valueOf(Build.VERSION.SDK_INT));
        m44504f("platform", "Android");
        m44504f("reporter", "App");
        if (this.f41826e == 0) {
            this.f41826e = m44506i();
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < this.f41827f.size(); i10++) {
            sb2.append(this.f41827f.get(i10));
        }
        return ((CharSequence) sb2) + this.f41824c + "," + m44508l(this.f41823b.toString()) + " " + m44508l(this.f41822a.toString()) + " " + this.f41826e + "\n";
    }

    /* JADX INFO: renamed from: l */
    public final String m44508l(String str) {
        int iLastIndexOf = str.lastIndexOf(",");
        return iLastIndexOf != -1 ? str.substring(0, iLastIndexOf) : str;
    }

    /* JADX INFO: renamed from: m */
    public C11388a m44509m(boolean z10) {
        this.f41825d = z10;
        return this;
    }
}
