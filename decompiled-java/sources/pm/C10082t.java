package pm;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;
import p093e3.AbstractC4013b;
import p093e3.AbstractC4015c;
import p093e3.AbstractC4035m;
import p093e3.C4023g;
import p093e3.C4025h;
import p093e3.C4027i;
import p093e3.C4029j;
import p093e3.C4032k0;
import p093e3.C4034l0;
import p093e3.C4040o0;
import p093e3.C4042p0;
import p093e3.C4046r0;
import p093e3.C4050t0;
import p093e3.InterfaceC4039o;
import p093e3.InterfaceC4041p;
import p120f3.AbstractC4868f;
import p120f3.AbstractC4876n;
import p120f3.C4866d;
import p120f3.C4869g;
import p120f3.C4874l;
import p120f3.C4877o;
import p120f3.C4880r;
import p120f3.C4881s;
import p147g3.C5611l;
import p162h3.C6086a;
import p340ok.C9715k;
import p340ok.C9716l;
import p340ok.C9725u;

/* JADX INFO: renamed from: pm.t */
/* JADX INFO: loaded from: classes2.dex */
public class C10082t {

    /* JADX INFO: renamed from: d */
    public static final String f37860d = "t";

    /* JADX INFO: renamed from: a */
    public WeakReference<InterfaceC4039o> f37861a;

    /* JADX INFO: renamed from: b */
    public final C10075m f37862b = new C10075m();

    /* JADX INFO: renamed from: c */
    public final ExecutorService f37863c = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: pm.t$a */
    public class a implements InterfaceC4041p<C4034l0, AbstractC4876n> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d f37864a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f37865b;

        public a(d dVar, String str) {
            this.f37864a = dVar;
            this.f37865b = str;
        }

        @Override // p093e3.InterfaceC4041p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo20351a(@NonNull AbstractC4876n abstractC4876n) {
            Log.e(C10082t.f37860d, "Error getting credentials: ", abstractC4876n);
            if (abstractC4876n instanceof C4877o) {
                this.f37864a.mo40211b(2, abstractC4876n.getMessage());
                return;
            }
            if (abstractC4876n instanceof C4874l) {
                this.f37864a.mo40211b(1, abstractC4876n.getMessage());
                return;
            }
            if (abstractC4876n instanceof C4881s) {
                this.f37864a.mo40211b(6, abstractC4876n.getMessage());
            } else if (abstractC4876n instanceof C4880r) {
                this.f37864a.mo40211b(7, abstractC4876n.getMessage());
            } else {
                this.f37864a.mo40211b(0, abstractC4876n.getMessage());
            }
        }

        @Override // p093e3.InterfaceC4041p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onResult(C4034l0 c4034l0) {
            AbstractC4035m abstractC4035mM20337a = c4034l0.getCredential();
            if (abstractC4035mM20337a instanceof C4050t0) {
                this.f37864a.mo40210a(((C4050t0) abstractC4035mM20337a).getAuthenticationResponseJson(), this.f37865b);
                return;
            }
            if (!(abstractC4035mM20337a instanceof C4046r0)) {
                this.f37864a.mo40211b(0, "Unexpected GetCredentialResponse");
                return;
            }
            C4046r0 c4046r0 = (C4046r0) abstractC4035mM20337a;
            String strM20363c = c4046r0.getId();
            String strM20364d = c4046r0.getPassword();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("username", strM20363c);
                jSONObject.put("password", strM20364d);
                this.f37864a.mo40210a(jSONObject.toString(), this.f37865b);
            } catch (JSONException e10) {
                this.f37864a.mo40211b(4, e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: pm.t$b */
    public class b implements InterfaceC4041p<AbstractC4015c, AbstractC4868f> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d f37867a;

        public b(d dVar) {
            this.f37867a = dVar;
        }

        @Override // p093e3.InterfaceC4041p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo20351a(@NonNull AbstractC4868f abstractC4868f) {
            Log.e(C10082t.f37860d, "Error registering credentials ", abstractC4868f);
            if (abstractC4868f instanceof C6086a) {
                if (((C6086a) abstractC4868f).getDomError() instanceof C5611l) {
                    this.f37867a.mo40211b(11, abstractC4868f.getMessage());
                    return;
                } else {
                    this.f37867a.mo40211b(0, abstractC4868f.getMessage());
                    return;
                }
            }
            if (abstractC4868f instanceof C4866d) {
                this.f37867a.mo40211b(1, abstractC4868f.getMessage());
                return;
            }
            if (abstractC4868f instanceof C4869g) {
                this.f37867a.mo40211b(2, abstractC4868f.getMessage());
                return;
            }
            Log.w(C10082t.f37860d, "Unexpected exception type " + abstractC4868f.getClass().getName());
            this.f37867a.mo40211b(0, abstractC4868f.getMessage());
        }

        @Override // p093e3.InterfaceC4041p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onResult(AbstractC4015c abstractC4015c) {
            if (abstractC4015c instanceof C4029j) {
                this.f37867a.mo40210a(((C4029j) abstractC4015c).getRegistrationResponseJson(), "FIDO2");
            } else if (abstractC4015c instanceof C4025h) {
                this.f37867a.mo40210a(BuildConfig.FLAVOR, "password");
            } else {
                this.f37867a.mo40211b(0, "Unexpected CreateCredentialResponse");
            }
        }
    }

    /* JADX INFO: renamed from: pm.t$c */
    public static class c implements C10075m.a {

        /* JADX INFO: renamed from: a */
        public final d f37869a;

        public c(d dVar) {
            this.f37869a = dVar;
        }

        @Override // pm.C10075m.a
        /* JADX INFO: renamed from: a */
        public void mo40183a(String str, String str2) {
            this.f37869a.mo40210a(str, str2);
        }

        @Override // pm.C10075m.a
        /* JADX INFO: renamed from: b */
        public void mo40184b(int i10, String str) {
            this.f37869a.mo40211b(i10, str);
        }
    }

    /* JADX INFO: renamed from: pm.t$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo40210a(String str, String str2);

        /* JADX INFO: renamed from: b */
        void mo40211b(int i10, String str);
    }

    /* JADX INFO: renamed from: b */
    public void m40214b(Activity activity, JSONObject jSONObject, String str, d dVar) {
        try {
            if (str.equals("keystore")) {
                this.f37862b.m40179m(activity, jSONObject, new c(dVar));
                return;
            }
            AbstractC4013b abstractC4013bM40217e = m40217e(jSONObject, str);
            if (abstractC4013bM40217e != null) {
                m40215c(activity, abstractC4013bM40217e, dVar, m40221i(activity));
            } else {
                dVar.mo40211b(0, BuildConfig.FLAVOR);
            }
        } catch (IllegalArgumentException e10) {
            e = e10;
            dVar.mo40211b(3, e.getMessage());
        } catch (JSONException e11) {
            e = e11;
            dVar.mo40211b(3, e.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m40215c(Activity activity, AbstractC4013b abstractC4013b, d dVar, InterfaceC4039o interfaceC4039o) {
        interfaceC4039o.mo20346b(activity, abstractC4013b, new CancellationSignal(), this.f37863c, new b(dVar));
    }

    /* JADX INFO: renamed from: d */
    public void m40216d(Activity activity, JSONObject jSONObject, d dVar) {
        try {
            if (jSONObject.optString("credentialType").equals("keystore")) {
                this.f37862b.m40180t(activity, jSONObject, new c(dVar));
            }
        } catch (Exception e10) {
            dVar.mo40211b(0, e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: e */
    public AbstractC4013b m40217e(@NonNull JSONObject jSONObject, @NonNull String str) throws JSONException {
        AbstractC4013b c4023g;
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("CredentialType not set!");
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("parameters");
        if (str.equals("FIDO2") && m40226n()) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("publicKey");
            if (C1336h.m7066a().mo7103F0()) {
                c4023g = new C4027i(jSONObject3.toString(), null, false, null, false, jSONObject2.optBoolean("isSilentPasskeyUpgrade"));
            } else {
                c4023g = new C4027i(jSONObject3.toString());
            }
        } else {
            c4023g = str.equals("password") ? new C4023g(jSONObject2.getString("username"), jSONObject2.getString("password")) : null;
        }
        if (c4023g != null) {
            return c4023g;
        }
        throw new IllegalArgumentException("Invalid create credential request!");
    }

    /* JADX INFO: renamed from: f */
    public void m40218f(Activity activity, JSONObject jSONObject, d dVar) {
        Throwable th2;
        try {
            if (jSONObject.optString("credentialType").equals("keystore")) {
                try {
                    this.f37862b.m40182y(activity, jSONObject, new c(dVar));
                    return;
                } catch (IllegalArgumentException | JSONException e10) {
                    th2 = e10;
                }
            } else {
                C4032k0 c4032k0M40222j = m40222j(jSONObject);
                try {
                    if (c4032k0M40222j != null) {
                        m40219g(activity, c4032k0M40222j, m40220h(jSONObject), dVar, m40221i(activity));
                        return;
                    } else {
                        dVar.mo40211b(0, BuildConfig.FLAVOR);
                        return;
                    }
                } catch (IllegalArgumentException e11) {
                    e = e11;
                } catch (JSONException e12) {
                    e = e12;
                }
            }
        } catch (IllegalArgumentException e13) {
            e = e13;
        } catch (JSONException e14) {
            e = e14;
        }
        th2 = e;
        dVar.mo40211b(3, th2.getMessage());
    }

    /* JADX INFO: renamed from: g */
    public void m40219g(Activity activity, C4032k0 c4032k0, String str, d dVar, InterfaceC4039o interfaceC4039o) {
        interfaceC4039o.mo20348d(activity, c4032k0, new CancellationSignal(), this.f37863c, new a(dVar, str));
    }

    /* JADX INFO: renamed from: h */
    public String m40220h(JSONObject jSONObject) {
        return (jSONObject.has("credentialType") || !(jSONObject.has("FIDO2") || jSONObject.has("password"))) ? "FIDO2" : "all";
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC4039o m40221i(Activity activity) {
        WeakReference<InterfaceC4039o> weakReference = this.f37861a;
        if (weakReference == null || weakReference.get() == null) {
            this.f37861a = new WeakReference<>(InterfaceC4039o.create(activity));
        }
        return this.f37861a.get();
    }

    /* JADX INFO: renamed from: j */
    public C4032k0 m40222j(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        C4040o0 c4040o0;
        C4032k0.a aVar = new C4032k0.a();
        if (m40220h(jSONObject).equalsIgnoreCase("FIDO2")) {
            jSONObject2 = jSONObject.getJSONObject("parameters");
        } else {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("FIDO2");
            if (jSONObject.has("password")) {
                if (C1336h.m7066a().mo7068A0()) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("password");
                    String strOptString = jSONObjectOptJSONObject2 == null ? BuildConfig.FLAVOR : jSONObjectOptJSONObject2.optString("username");
                    HashSet hashSet = new HashSet();
                    if (strOptString.length() > 0) {
                        hashSet.add(strOptString);
                    }
                    c4040o0 = new C4040o0(hashSet);
                } else {
                    c4040o0 = new C4040o0();
                }
                aVar.m20332a(c4040o0);
            }
            jSONObject2 = jSONObjectOptJSONObject;
        }
        if (jSONObject2 != null && m40226n()) {
            aVar.m20332a(new C4042p0(jSONObject2.getJSONObject("publicKey").toString()));
            if (C1336h.m7066a().mo7424y3()) {
                aVar.m20334c(jSONObject2.optBoolean("deviceBoundOnly"));
            }
        }
        return aVar.m20333b();
    }

    /* JADX INFO: renamed from: k */
    public boolean m40223k(@NonNull Context context) {
        if (!C1336h.m7066a().mo7290f2()) {
            return m40226n() || m40225m();
        }
        if (C9715k.m38932a(context)) {
            return Build.VERSION.SDK_INT >= 34 && C9716l.m38933a(context, 263000000);
        }
        return m40226n() || m40225m();
    }

    /* JADX INFO: renamed from: l */
    public boolean m40224l(Activity activity) {
        return C9725u.m38982a(activity);
    }

    /* JADX INFO: renamed from: m */
    public boolean m40225m() {
        return true;
    }

    /* JADX INFO: renamed from: n */
    public boolean m40226n() {
        return Build.VERSION.SDK_INT >= 28;
    }
}
