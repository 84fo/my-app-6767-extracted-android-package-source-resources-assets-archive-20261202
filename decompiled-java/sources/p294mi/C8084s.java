package p294mi;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import bh.C1250b1;
import com.roblox.client.RobloxApplication;
import java.net.CookiePolicy;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import mv.C8411n;
import mv.C8423z;
import p079dl.C3871h;
import p079dl.C3873j;
import p340ok.C9721q;
import p532wh.C12590d;
import p562xh.C12846a;

/* JADX INFO: renamed from: mi.s */
/* JADX INFO: loaded from: classes2.dex */
public class C8084s extends C3873j {

    /* JADX INFO: renamed from: d */
    public SharedPreferences f30268d;

    /* JADX INFO: renamed from: e */
    public final Executor f30269e;

    /* JADX INFO: renamed from: f */
    public AtomicBoolean f30270f;

    /* JADX INFO: renamed from: g */
    public AtomicBoolean f30271g;

    /* JADX INFO: renamed from: mi.s$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f30272a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f30273b;

        public a(String str, String str2) {
            this.f30272a = str;
            this.f30273b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C12846a.a aVarM49179b = C12846a.m49179b(this.f30272a);
            if (aVarM49179b != null) {
                C8084s.this.f30268d.edit().putString(this.f30273b, aVarM49179b.m49182a()).apply();
                C8084s.this.f30268d.edit().putString(this.f30273b + "-2", aVarM49179b.m49183b()).commit();
            }
        }
    }

    public C8084s(CookiePolicy cookiePolicy) {
        super(cookiePolicy);
        this.f30269e = Executors.newSingleThreadExecutor();
        this.f30270f = new AtomicBoolean(true);
        this.f30271g = new AtomicBoolean(false);
        Context contextM15178f = RobloxApplication.m15178f();
        if (contextM15178f != null) {
            this.f30268d = contextM15178f.getSharedPreferences("webView_backup", 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0073 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:38:0x0076 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: q */
    public static String m32906q(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        if (!str.equals("auth." + C1250b1.m6747O()) || !str2.startsWith(".ROBLOSECURITY")) {
            return str;
        }
        boolean z10 = false;
        boolean z11 = false;
        for (String str3 : str2.split(";")) {
            String strTrim = str3.trim();
            if (z10 || !strTrim.startsWith("domain")) {
                if (z11 || !strTrim.equals("secure")) {
                    if (!z10 && z11) {
                        break;
                    }
                } else {
                    z11 = true;
                }
            } else {
                String[] strArrSplit = strTrim.split("=");
                if (strArrSplit.length == 2 && strArrSplit[1].equals(C1250b1.m6747O())) {
                    z10 = true;
                } else if (z11) {
                    if (!z10) {
                        continue;
                    }
                } else if (!z10) {
                    continue;
                }
            }
        }
        if (!z10 || !z11) {
            return str;
        }
        return "https://" + str;
    }

    @Override // p079dl.C3873j, mv.InterfaceC8412o
    /* JADX INFO: renamed from: a */
    public void mo19807a(C8423z c8423z, List<C8411n> list) {
        super.mo19807a(c8423z, list);
        C3871h.m19797j().m19802n(c8423z.m34610u().toString());
    }

    @Override // p079dl.C3873j
    /* JADX INFO: renamed from: d */
    public String mo19809d(String str) {
        URL url;
        String strMo19809d = super.mo19809d(str);
        if (this.f30270f.getAndSet(false) && ((strMo19809d == null || C12590d.m48194a(strMo19809d)) && m32910p())) {
            C9721q.m38942b("ShellCookieHandler", "Cookie is invalid at first check.");
            this.f30271g.set(true);
        }
        if (this.f30271g.get()) {
            try {
                url = new URL(str);
            } catch (MalformedURLException unused) {
                url = null;
            }
            if (url != null) {
                C9721q.m38942b("ShellCookieHandler", "no cookie for " + url.getHost());
                String strM32909o = m32909o(str);
                if (!TextUtils.isEmpty(url.getHost()) && !TextUtils.isEmpty(strM32909o) && ((strMo19809d == null || !strMo19809d.contains(".ROBLOSECURITY")) && strM32909o.contains(".ROBLOSECURITY"))) {
                    C9721q.m38942b("ShellCookieHandler", "Use back up.");
                    super.mo19812h(C1250b1.m6747O(), strM32909o);
                    return strM32909o;
                }
                C9721q.m38942b("ShellCookieHandler", "No backup found.");
            }
        }
        return strMo19809d;
    }

    @Override // p079dl.C3873j
    /* JADX INFO: renamed from: h */
    public void mo19812h(String str, String str2) {
        m32908n(str, str2);
        super.mo19812h(m32906q(str, str2), str2);
    }

    @Override // p079dl.C3873j
    /* JADX INFO: renamed from: i */
    public void mo19813i(String str, String str2, ValueCallback<Boolean> valueCallback) {
        super.mo19813i(m32906q(str, str2), str2, valueCallback);
    }

    /* JADX INFO: renamed from: m */
    public void m32907m() {
        String str;
        String strMo19809d = super.mo19809d(C1250b1.m6747O());
        if (strMo19809d == null || !strMo19809d.contains(".ROBLOSECURITY")) {
            return;
        }
        String[] strArrSplit = strMo19809d.split(";");
        if (strArrSplit.length == 0) {
            return;
        }
        int length = strArrSplit.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                str = null;
                break;
            }
            str = strArrSplit[i10];
            if (str.contains(".ROBLOSECURITY")) {
                break;
            } else {
                i10++;
            }
        }
        if (str == null) {
            return;
        }
        m32911r(C1250b1.m6747O(), String.format("%s; domain=%s; path=/", str, C1250b1.m6747O()));
    }

    /* JADX INFO: renamed from: n */
    public final void m32908n(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.equals("auth." + C1250b1.m6747O())) {
            m32911r(C1250b1.m6747O(), str2);
        }
    }

    /* JADX INFO: renamed from: o */
    public final String m32909o(String str) {
        SharedPreferences sharedPreferences;
        try {
            URL url = new URL(str);
            if (TextUtils.isEmpty(url.getHost()) || !url.getHost().endsWith(C1250b1.m6747O()) || (sharedPreferences = this.f30268d) == null) {
                return null;
            }
            String string = sharedPreferences.getString(C1250b1.m6747O(), null);
            String string2 = this.f30268d.getString(C1250b1.m6747O() + "-2", null);
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                return C12846a.m49178a(string, string2);
            }
            return null;
        } catch (MalformedURLException unused) {
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m32910p() {
        SharedPreferences sharedPreferences = this.f30268d;
        return (sharedPreferences == null || sharedPreferences.getString(C1250b1.m6747O(), null) == null) ? false : true;
    }

    /* JADX INFO: renamed from: r */
    public final void m32911r(String str, String str2) {
        if (this.f30268d == null) {
            return;
        }
        this.f30269e.execute(new a(str2, str));
    }
}
