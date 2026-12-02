package p594yi;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import p340ok.C9721q;

/* JADX INFO: renamed from: yi.b */
/* JADX INFO: loaded from: classes2.dex */
public class C13274b {

    /* JADX INFO: renamed from: f */
    public c f48570f;

    /* JADX INFO: renamed from: g */
    public InterfaceC13275c f48571g;

    /* JADX INFO: renamed from: h */
    public Connection f48572h;

    /* JADX INFO: renamed from: a */
    public C13278f f48565a = null;

    /* JADX INFO: renamed from: b */
    public C13278f f48566b = null;

    /* JADX INFO: renamed from: c */
    public Locale f48567c = null;

    /* JADX INFO: renamed from: d */
    public C13278f f48568d = null;

    /* JADX INFO: renamed from: e */
    public String f48569e = null;

    /* JADX INFO: renamed from: i */
    public InterfaceC13275c.a f48573i = new a();

    /* JADX INFO: renamed from: yi.b$a */
    public class a implements InterfaceC13275c.a {
        public a() {
        }

        @Override // p594yi.InterfaceC13275c.a
        /* JADX INFO: renamed from: a */
        public InterfaceC13275c mo50728a(Context context) {
            return new C13276d(context);
        }
    }

    /* JADX INFO: renamed from: yi.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final C13274b f48575a = new C13274b();
    }

    /* JADX INFO: renamed from: yi.b$c */
    public enum c {
        LOCALE_MODE_LOGIN_SIGN_UP,
        LOCALE_MODE_GENERAL_EXPERIENCE
    }

    /* JADX INFO: renamed from: b */
    public static Locale m50706b(String str) {
        if (!str.contains("_")) {
            return new Locale(str);
        }
        String[] strArrSplit = str.split("_");
        return new Locale(strArrSplit[0], strArrSplit[1]);
    }

    /* JADX INFO: renamed from: f */
    public static C13274b m50707f() {
        return b.f48575a;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final C13278f m50708c() {
        Locale localeM50710e = m50710e();
        if (localeM50710e != null) {
            String country = localeM50710e.getCountry();
            String language = localeM50710e.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                if (!TextUtils.isEmpty(country)) {
                    language = language + "_" + country;
                }
                C13278f c13278fM50742a = C13278f.m50742a(language);
                return c13278fM50742a != null ? c13278fM50742a : C13278f.f48581d;
            }
        }
        return C13278f.f48581d;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public C13278f m50709d(Context context) {
        C13278f c13278f = this.f48566b;
        if (c13278f != null) {
            return c13278f;
        }
        C13278f c13278fMo50732b = m50712h(context).mo50732b();
        return c13278fMo50732b == null ? m50708c() : c13278fMo50732b;
    }

    /* JADX INFO: renamed from: e */
    public Locale m50710e() {
        return this.f48567c;
    }

    /* JADX INFO: renamed from: g */
    public c m50711g() {
        return this.f48570f;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC13275c m50712h(Context context) {
        if (this.f48571g == null) {
            this.f48571g = this.f48573i.mo50728a(context);
        }
        return this.f48571g;
    }

    /* JADX INFO: renamed from: i */
    public String m50713i(Context context) {
        String strM50745d = this.f48569e;
        if (strM50745d == null && context != null) {
            C9721q.m38949i("rbx.locale", "mUGCLocaleCode is Empty");
            C13278f c13278fMo50734d = m50712h(context).mo50734d();
            if (c13278fMo50734d != null) {
                strM50745d = c13278fMo50734d.m50745d();
            }
            if (strM50745d == null) {
                C9721q.m38948h("rbx.locale", "No stored value for mUGCLocaleCode. Use English");
                strM50745d = C13278f.f48581d.m50745d();
            }
        }
        C9721q.m38949i("rbx.locale", "mUGCLocaleCode value is: " + strM50745d);
        return strM50745d;
    }

    /* JADX INFO: renamed from: j */
    public C13278f m50714j() {
        return this.f48565a;
    }

    /* JADX INFO: renamed from: k */
    public boolean m50715k(C13278f c13278f) {
        return this.f48565a.equals(c13278f);
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m50716l(Context context, JSONObject jSONObject) {
        C13278f c13278fM50743b;
        try {
            String string = jSONObject.getString("localeId");
            if (string == null || string.isEmpty() || (c13278fM50743b = C13278f.m50743b(string)) == null || m50707f().m50715k(c13278fM50743b)) {
                return;
            }
            C9721q.m38948h("rbx.locale", "Receive new locale value from LUA " + c13278fM50743b.m50745d() + " " + c13278fM50743b.m50744c());
            m50719o(c13278fM50743b, context);
            m50722r(c13278fM50743b);
            m50724t(context, string);
            m50718n(c13278fM50743b, context);
        } catch (JSONException unused) {
            C9721q.m38945e("MessageBus", "Failed to get QR code image userId");
        }
    }

    /* JADX INFO: renamed from: m */
    public void m50717m(final Context context) {
        this.f48572h = MessageBus.getInstance().subscribe("Locale.RobloxLocaleIdChanged", new Callback() { // from class: yi.a
            @Override // com.roblox.universalapp.messagebus.Callback
            public final void run(JSONObject jSONObject) {
                this.f48563a.m50716l(context, jSONObject);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public boolean m50718n(C13278f c13278f, Context context) {
        if (c13278f == null) {
            return false;
        }
        boolean zM50715k = m50715k(c13278f);
        boolean z10 = !zM50715k;
        if (!zM50715k && context != null) {
            m50712h(context).mo50736f(c13278f);
            m50727w(context, c13278f);
        }
        return z10;
    }

    /* JADX INFO: renamed from: o */
    public void m50719o(C13278f c13278f, Context context) {
        m50720p(c13278f);
        m50712h(context).mo50733c(this.f48566b);
    }

    /* JADX INFO: renamed from: p */
    public void m50720p(C13278f c13278f) {
        this.f48566b = c13278f;
    }

    /* JADX INFO: renamed from: q */
    public void m50721q(Locale locale) {
        this.f48567c = locale;
    }

    /* JADX INFO: renamed from: r */
    public void m50722r(C13278f c13278f) {
        this.f48568d = c13278f;
    }

    /* JADX INFO: renamed from: s */
    public void m50723s(c cVar) {
        this.f48570f = cVar;
    }

    /* JADX INFO: renamed from: t */
    public void m50724t(Context context, String str) {
        this.f48569e = str;
        m50712h(context).mo50731a(this.f48569e);
    }

    /* JADX INFO: renamed from: u */
    public void m50725u(Context context) {
        C13278f c13278fMo50735e = this.f48565a;
        if (c13278fMo50735e == null) {
            C9721q.m38948h("rbx.locale", "mUserLocale is empty");
            c13278fMo50735e = m50712h(context).mo50735e();
            if (c13278fMo50735e == null) {
                C9721q.m38948h("rbx.locale", "No stored value for mUserLocale.");
                c13278fMo50735e = m50708c();
            }
        }
        C9721q.m38948h("rbx.locale", "Updating App configuration based on locale = " + c13278fMo50735e);
        m50727w(context, c13278fMo50735e);
    }

    /* JADX INFO: renamed from: v */
    public final Context m50726v(Context context, String str, Resources resources, Configuration configuration) {
        Locale localeM50706b = m50706b(str);
        Locale.setDefault(localeM50706b);
        configuration.setLocale(localeM50706b);
        configuration.setLayoutDirection(localeM50706b);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return context.createConfigurationContext(configuration);
    }

    /* JADX INFO: renamed from: w */
    public final Context m50727w(Context context, C13278f c13278f) {
        this.f48565a = c13278f;
        String strM50744c = c13278f.m50744c();
        Resources resources = context.getResources();
        return m50726v(context, strM50744c, resources, resources.getConfiguration());
    }
}
