package gh;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import bh.C1248b;
import bh.C1303r0;
import bh.C1312u0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.client.shortcuts.PinShortcutHandler;
import com.roblox.universalapp.appratingprompt.AppRatingPromptHandler;
import dj.C3861g;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p121f4.AbstractC4908k0;
import p204j.ActivityC6690b;
import p331ob.C9550ua;
import p340ok.C9721q;
import p340ok.C9730z;

/* JADX INFO: renamed from: gh.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5931a implements ViewOnClickListenerC5932b.a {

    /* JADX INFO: renamed from: j */
    public static final Map<String, String> f23018j = C1248b.m6718a(new Map.Entry[]{C9550ua.m38213a("en", "EN"), C9550ua.m38213a("ar", "AR"), C9550ua.m38213a("id", "ID"), C9550ua.m38213a("fr", "FR"), C9550ua.m38213a("de", "DE"), C9550ua.m38213a("hi", "HI"), C9550ua.m38213a("it", "IT"), C9550ua.m38213a("ja", "JA"), C9550ua.m38213a("ko", "KO"), C9550ua.m38213a("pl", "PL"), C9550ua.m38213a("pt", "PT"), C9550ua.m38213a("th", "TH"), C9550ua.m38213a("tr", "TR"), C9550ua.m38213a("vi", "VI"), C9550ua.m38213a("zh", "ZH-S"), C9550ua.m38213a("es", "ES-ES")});

    /* JADX INFO: renamed from: k */
    public static C5931a f23019k;

    /* JADX INFO: renamed from: a */
    public SharedPreferences f23020a;

    /* JADX INFO: renamed from: b */
    public int f23021b = 0;

    /* JADX INFO: renamed from: c */
    public int f23022c = 0;

    /* JADX INFO: renamed from: d */
    public int f23023d = 0;

    /* JADX INFO: renamed from: e */
    public int f23024e = 0;

    /* JADX INFO: renamed from: f */
    public long f23025f = 0;

    /* JADX INFO: renamed from: g */
    public int f23026g = 0;

    /* JADX INFO: renamed from: h */
    public Boolean f23027h = Boolean.TRUE;

    /* JADX INFO: renamed from: i */
    public List<NameValuePair> f23028i;

    /* JADX INFO: renamed from: e */
    public static C5931a m26166e() {
        C5931a c5931a = f23019k;
        if (c5931a != null) {
            return c5931a;
        }
        synchronized (C5931a.class) {
            try {
                if (f23019k == null) {
                    f23019k = new C5931a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f23019k;
    }

    /* JADX INFO: renamed from: h */
    public static void m26167h(Context context) {
        C9730z.m38990a(context, "rate_me_maybe").edit().clear().apply();
        C9721q.m38942b("RateMeMaybe", "Cleared RateMeMaybe shared preferences.");
    }

    @Override // gh.ViewOnClickListenerC5932b.a
    /* JADX INFO: renamed from: a */
    public void mo26168a(Activity activity) {
        if (C1336h.m7066a().mo7314i5()) {
            Uri.Builder builderBuildUpon = Uri.parse(C1336h.m7066a().mo7075B0()).buildUpon();
            String str = f23018j.get(Locale.getDefault().getLanguage());
            if (str != null) {
                builderBuildUpon.appendQueryParameter("Q_lang", str);
            }
            C5933c.m26183a(activity, builderBuildUpon.build().toString());
        }
        SharedPreferences.Editor editorEdit = this.f23020a.edit();
        editorEdit.putBoolean("PREF_DONT_SHOW_AGAIN_FOR_THIS_VERSION", true);
        editorEdit.apply();
        if (C1336h.m7066a().mo7344n0()) {
            m26175j("not_now");
        } else {
            m26172f().m19717q("Mobile-Ratings-NotNow-Tapped-Android");
        }
    }

    @Override // gh.ViewOnClickListenerC5932b.a
    /* JADX INFO: renamed from: b */
    public void mo26169b(Context context) {
        SharedPreferences.Editor editorEdit = this.f23020a.edit();
        editorEdit.putBoolean("PREF_DONT_SHOW_AGAIN_FOR_THIS_VERSION", true);
        editorEdit.apply();
        AppRatingPromptHandler.m16499k((ActivityC6690b) context, context.getString(C1303r0.f5443c));
        if (C1336h.m7066a().mo7344n0()) {
            m26175j("yes");
        } else {
            m26172f().m19717q("Mobile-Ratings-Yes-Tapped-Android");
        }
    }

    @Override // gh.ViewOnClickListenerC5932b.a
    /* JADX INFO: renamed from: c */
    public void mo26170c(Activity activity) {
        if (C1336h.m7066a().mo7344n0()) {
            m26175j("close");
        }
        if (this.f23027h.booleanValue()) {
            mo26171d(true);
        } else {
            mo26168a(activity);
        }
    }

    @Override // gh.ViewOnClickListenerC5932b.a
    /* JADX INFO: renamed from: d */
    public void mo26171d(boolean z10) {
        if (z10 || !C1336h.m7066a().mo7344n0()) {
            m26172f().m19717q("Mobile-Ratings-RemindMe-Tapped-Android");
        } else {
            m26175j("remind");
        }
    }

    /* JADX INFO: renamed from: f */
    public final C3861g m26172f() {
        return C3861g.m19667b();
    }

    /* JADX INFO: renamed from: g */
    public void m26173g(Context context) {
        ArrayList arrayList = new ArrayList();
        this.f23028i = arrayList;
        arrayList.add(new NameValuePair("target", "mobile"));
        this.f23028i.add(new NameValuePair(PinShortcutHandler.EXTRA_PLACE_ID, BuildConfig.FLAVOR));
        this.f23028i.add(new NameValuePair("gameId", BuildConfig.FLAVOR));
        this.f23028i.add(new NameValuePair("btn", BuildConfig.FLAVOR));
        SharedPreferences sharedPreferencesM38990a = C9730z.m38990a(context, "rate_me_maybe");
        this.f23020a = sharedPreferencesM38990a;
        SharedPreferences.Editor editorEdit = sharedPreferencesM38990a.edit();
        if (!"2.748.1527".equals(this.f23020a.getString("CURRENT_APP_VERSION", BuildConfig.FLAVOR))) {
            m26167h(context);
            editorEdit.putString("CURRENT_APP_VERSION", "2.748.1527");
        }
        if (this.f23020a.getLong("PREF_TIME_OF_ABSOLUTE_FIRST_LAUNCH", 0L) == 0) {
            editorEdit.putLong("PREF_TIME_OF_ABSOLUTE_FIRST_LAUNCH", System.currentTimeMillis());
        }
        editorEdit.putInt("PREF_TOTAL_LAUNCH_COUNT", this.f23020a.getInt("PREF_TOTAL_LAUNCH_COUNT", 0) + 1);
        editorEdit.putInt("PREF_LAUNCHES_SINCE_LAST_PROMPT", this.f23020a.getInt("PREF_LAUNCHES_SINCE_LAST_PROMPT", 0) + 1);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: i */
    public void m26174i(Activity activity, long j10, String str) {
        if (this.f23020a.getBoolean("PREF_DONT_SHOW_AGAIN_FOR_THIS_VERSION", false)) {
            return;
        }
        if (this.f23026g > this.f23020a.getInt("PREF_GAMES_PLAYED", 0)) {
            C9721q.m38942b("RateMeMaybe", "Hasn't played a number games higher than the minimum requested.");
            return;
        }
        if (this.f23025f > this.f23020a.getLong("PREF_LONGEST_GAME_DURATION", 0L)) {
            C9721q.m38942b("RateMeMaybe", "Hasn't played a game for more than the minimum time requested.");
            return;
        }
        SharedPreferences.Editor editorEdit = this.f23020a.edit();
        int i10 = this.f23020a.getInt("PREF_TOTAL_LAUNCH_COUNT", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f23020a.getLong("PREF_TIME_OF_ABSOLUTE_FIRST_LAUNCH", 0L);
        long j12 = this.f23020a.getLong("PREF_TIME_OF_LAST_PROMPT", 0L);
        int i11 = this.f23020a.getInt("PREF_LAUNCHES_SINCE_LAST_PROMPT", 0);
        if (i10 < this.f23021b || jCurrentTimeMillis - j11 < ((long) this.f23022c) * 86400000) {
            C9721q.m38942b("RateMeMaybe", "Not enough time until initial prompt.");
            editorEdit.apply();
            return;
        }
        C9721q.m38942b("RateMeMaybe", "Enough time until initial prompt.");
        if (j12 != 0 && (i11 < this.f23023d || jCurrentTimeMillis - j12 < ((long) this.f23024e) * 86400000)) {
            C9721q.m38942b("RateMeMaybe", "User has seen a prompt recently || (Not enough launches since last prompt || Not enough time since last prompt)");
            editorEdit.apply();
            return;
        }
        C9721q.m38942b("RateMeMaybe", "User has not seen a prompt || (Enough launches since last prompt && Enough time since last prompt)");
        if (C1336h.m7066a().mo7344n0()) {
            this.f23028i.set(1, new NameValuePair(PinShortcutHandler.EXTRA_PLACE_ID, Long.toString(j10)));
            this.f23028i.set(2, new NameValuePair("gameId", str));
        }
        editorEdit.putLong("PREF_TIME_OF_LAST_PROMPT", jCurrentTimeMillis);
        editorEdit.putInt("PREF_LAUNCHES_SINCE_LAST_PROMPT", 0);
        editorEdit.apply();
        m26177l(activity);
    }

    /* JADX INFO: renamed from: j */
    public final void m26175j(String str) {
        this.f23028i.set(3, new NameValuePair("btn", str));
        C1312u0.m6896i("appRatingPrompt", "tap", this.f23028i);
    }

    /* JADX INFO: renamed from: k */
    public void m26176k(int i10, int i11, int i12, int i13, long j10, int i14) {
        this.f23021b = i10;
        this.f23022c = i11;
        this.f23023d = i12;
        this.f23024e = i13;
        this.f23025f = j10;
        this.f23026g = i14;
    }

    /* JADX INFO: renamed from: l */
    public final void m26177l(Activity activity) {
        AbstractC4908k0 abstractC4908k0M23624l1 = ((ActivityC6690b) activity).m23624l1();
        if (abstractC4908k0M23624l1.m23340n0("rmmFragment") != null) {
            return;
        }
        ViewOnClickListenerC5932b viewOnClickListenerC5932b = new ViewOnClickListenerC5932b();
        viewOnClickListenerC5932b.m26182x2(this);
        try {
            viewOnClickListenerC5932b.mo23426t2(abstractC4908k0M23624l1, "rmmFragment");
            if (!C1336h.m7066a().mo7344n0()) {
                m26172f().m19717q("Mobile-Ratings-Shown-Android");
            } else {
                this.f23028i.set(3, new NameValuePair("btn", BuildConfig.FLAVOR));
                C1312u0.m6896i("appRatingPrompt", "impression", this.f23028i);
            }
        } catch (IllegalStateException e10) {
            C9721q.m38945e("RateMeMaybe", "Exception: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: m */
    public void m26178m(long j10) {
        SharedPreferences.Editor editorEdit = this.f23020a.edit();
        if (j10 > this.f23020a.getLong("PREF_LONGEST_GAME_DURATION", 0L)) {
            editorEdit.putLong("PREF_LONGEST_GAME_DURATION", j10);
        }
        editorEdit.putInt("PREF_GAMES_PLAYED", this.f23020a.getInt("PREF_GAMES_PLAYED", 0) + 1);
        editorEdit.apply();
    }
}
