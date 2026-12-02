package p104eh;

import android.text.TextUtils;
import bh.C1250b1;
import bi.C1336h;
import com.appsflyer.sdk_base.referrer.Payload;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.engine.jni.NativeGLInterface;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import p294mi.AsyncTaskC8083r;
import p294mi.C8075j;
import p294mi.InterfaceC8078m;
import p340ok.C9704c;
import p340ok.C9707d0;
import p340ok.C9721q;
import p340ok.InterfaceC9705c0;

/* JADX INFO: renamed from: eh.k */
/* JADX INFO: loaded from: classes2.dex */
public class C4250k {

    /* JADX INFO: renamed from: a */
    public final Object f17466a = new Object();

    /* JADX INFO: renamed from: b */
    public final List<String> f17467b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public long f17468c;

    /* JADX INFO: renamed from: d */
    public final c f17469d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC9705c0 f17470e;

    /* JADX INFO: renamed from: eh.k$a */
    public class a implements InterfaceC8078m {
        public a() {
        }

        @Override // p294mi.InterfaceC8078m
        /* JADX INFO: renamed from: a */
        public void mo7044a(C8075j c8075j) {
            if (c8075j.m32885b() == 200 || c8075j.m32885b() == 202) {
                return;
            }
            C9721q.m38951k("EventStreamManager", "addEvent: Failed to post events. Ignore and do nothing");
        }
    }

    /* JADX INFO: renamed from: eh.k$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final C4250k f17472a = new C4250k(new d(), new C9707d0());
    }

    /* JADX INFO: renamed from: eh.k$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        AsyncTaskC8083r mo20912a(String str, String str2, InterfaceC8078m interfaceC8078m, String str3);
    }

    /* JADX INFO: renamed from: eh.k$d */
    public static class d implements c {
        @Override // p104eh.C4250k.c
        /* JADX INFO: renamed from: a */
        public AsyncTaskC8083r mo20912a(String str, String str2, InterfaceC8078m interfaceC8078m, String str3) {
            return new AsyncTaskC8083r(str, str2, interfaceC8078m, str3);
        }
    }

    public C4250k(c cVar, InterfaceC9705c0 interfaceC9705c0) {
        C9721q.m38948h("EventStreamManager", "[Constructor]: ENTER.");
        this.f17469d = cVar;
        this.f17470e = interfaceC9705c0;
    }

    /* JADX INFO: renamed from: b */
    public static String m20891b(List<String> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        int size = list.size();
        int i10 = 0;
        for (String str : list) {
            sb2.append("\"");
            sb2.append(str);
            sb2.append("\"");
            i10++;
            if (i10 < size) {
                sb2.append(",");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: p */
    public static String m20892p() {
        try {
            return URLEncoder.encode(C1250b1.m6773a1(), "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            C9721q.m38945e("EventStreamManager", "Failed to URL-encode the user-agent. Exception: " + e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static C4250k m20893q() {
        return b.f17472a;
    }

    /* JADX INFO: renamed from: a */
    public void m20894a(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("lt=");
        sb2.append(String.format("%tFT%<tT.%<tLZ", Calendar.getInstance(TimeZone.getTimeZone("Z"))));
        sb2.append("&mdid=");
        sb2.append(C1250b1.f5125t);
        sb2.append("&idfv=");
        sb2.append(C1250b1.f5125t);
        sb2.append("&idfa=");
        C9704c.m38901g();
        sb2.append(C9704c.m38900d());
        String str2 = sb2.toString() + "&" + str;
        synchronized (this.f17466a) {
            try {
                this.f17467b.add(str2);
                if (this.f17467b.size() == 1) {
                    this.f17468c = this.f17470e.mo38908b();
                }
                if (m20910t()) {
                    m20909s();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m20895c(String str, long j10) {
        String str2 = "evt=appLaunch&ctx=" + str + "&appStoreSource=" + Payload.SOURCE_GOOGLE;
        if (C1336h.m7066a().mo7327k4() && j10 > 0) {
            str2 = str2 + "&android_first_install_time=" + j10;
        }
        m20894a(str2);
    }

    /* JADX INFO: renamed from: d */
    public void m20896d(String str, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder("evt=authFormInteraction");
        if (str != null) {
            sb2.append("&ctx=");
            sb2.append(str);
        }
        if (str2 != null) {
            sb2.append("&field=");
            sb2.append(str2);
        }
        if (str3 != null) {
            sb2.append("&entered=");
            sb2.append(str3);
        }
        if (str4 != null) {
            sb2.append("&state=");
            sb2.append(str4);
        }
        m20894a(sb2.toString());
    }

    /* JADX INFO: renamed from: e */
    public void m20897e(String str, String str2) {
        m20894a("evt=buttonClick&ctx=" + str + "&btn=" + str2);
    }

    /* JADX INFO: renamed from: f */
    public void m20898f(String str, String str2, String str3) {
        m20894a("evt=buttonClick&ctx=" + str + "&btn=" + str2 + "&cstm=" + str3);
    }

    /* JADX INFO: renamed from: g */
    public void m20899g(String str, String str2, String str3) {
        m20894a("evt=clientSideError&ctx=" + str + "&error=" + str2 + "&data=" + str3);
    }

    /* JADX INFO: renamed from: h */
    public void m20900h(String str, String str2, int i10, int i11) {
        m20894a("evt=endpointFailure&ctx=" + str + "&url=" + str2 + "&errorCode=" + i10 + "&serverErrorCode=" + i11);
    }

    /* JADX INFO: renamed from: i */
    public void m20901i(String str, String str2, List<NameValuePair> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("evt=");
        sb2.append(str);
        sb2.append("&ctx=");
        sb2.append(str2);
        if (list != null) {
            for (NameValuePair nameValuePair : list) {
                sb2.append("&");
                sb2.append(nameValuePair.getName());
                sb2.append("=");
                sb2.append(nameValuePair.getValue());
            }
        }
        m20894a(sb2.toString());
    }

    /* JADX INFO: renamed from: j */
    public void m20902j(String str, boolean z10) {
        m20894a("evt=pushNotificationOSSettingsChanged&ua=" + m20892p() + "&ctx=" + str + "&enabled=" + z10);
    }

    /* JADX INFO: renamed from: k */
    public void m20903k(String str) {
        m20894a("evt=screenLoaded&ctx=" + str);
    }

    /* JADX INFO: renamed from: l */
    public void m20904l(String str, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("evt=sharingAppSelected&ua=");
        sb2.append(m20892p());
        sb2.append("&ctx=");
        if (TextUtils.isEmpty(str)) {
            str = "Unknown";
        }
        sb2.append(str);
        String string = sb2.toString();
        if (TextUtils.isEmpty(str2)) {
            str3 = string + "&status=Fail";
        } else {
            str3 = string + "&status=Success&appName=" + str2;
        }
        m20894a(str3);
    }

    /* JADX INFO: renamed from: m */
    public void m20905m(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("evt=shareSheetLoad&ua=");
        sb2.append(m20892p());
        sb2.append("&ctx=");
        if (TextUtils.isEmpty(str)) {
            str = "Unknown";
        }
        sb2.append(str);
        sb2.append("&link=");
        sb2.append(str2);
        m20894a(sb2.toString());
    }

    /* JADX INFO: renamed from: n */
    public void m20906n(String str) {
        m20894a("evt=sharingAppSelected&appName=" + str);
    }

    /* JADX INFO: renamed from: o */
    public void m20907o() {
        m20894a("evt=switchAccount");
    }

    /* JADX INFO: renamed from: r */
    public void m20908r() {
        NativeGLInterface.nativeReleaseAllRbxEventStreams();
    }

    /* JADX INFO: renamed from: s */
    public void m20909s() {
        synchronized (this.f17466a) {
            try {
                if (this.f17467b.isEmpty()) {
                    return;
                }
                C9721q.m38942b("EventStreamManager", "sendAllNow: # of events " + this.f17467b.size());
                String strM20891b = m20891b(this.f17467b);
                C9721q.m38942b("EventStreamManager", "sendAllNow: httpPostBody: " + strM20891b);
                this.f17467b.clear();
                this.f17468c = 0L;
                this.f17469d.mo20912a(C1250b1.m6726D0(), strM20891b, new a(), C1250b1.m6755S()).m32904c();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m20910t() {
        return this.f17467b.size() >= Math.min(C1336h.m7066a().mo7380s1(), 900) || this.f17470e.mo38908b() - this.f17468c >= ((long) C1336h.m7066a().mo7392u()) * 1000;
    }
}
