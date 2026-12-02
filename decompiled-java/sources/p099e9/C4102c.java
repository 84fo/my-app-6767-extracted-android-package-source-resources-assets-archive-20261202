package p099e9;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import p329o9.C9177s;

/* JADX INFO: renamed from: e9.c */
/* JADX INFO: loaded from: classes.dex */
public class C4102c {

    /* JADX INFO: renamed from: c */
    public static final Lock f17108c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public static C4102c f17109d;

    /* JADX INFO: renamed from: a */
    public final Lock f17110a = new ReentrantLock();

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f17111b;

    public C4102c(Context context) {
        this.f17111b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C4102c m20469b(@NonNull Context context) {
        C9177s.m37507l(context);
        f17108c.lock();
        try {
            if (f17109d == null) {
                f17109d = new C4102c(context.getApplicationContext());
            }
            return f17109d;
        } finally {
            f17108c.unlock();
        }
    }

    /* JADX INFO: renamed from: i */
    public static final String m20470i(String str, String str2) {
        return str + ":" + str2;
    }

    /* JADX INFO: renamed from: a */
    public void m20471a() {
        this.f17110a.lock();
        try {
            this.f17111b.edit().clear().apply();
        } finally {
            this.f17110a.unlock();
        }
    }

    /* JADX INFO: renamed from: c */
    public GoogleSignInAccount m20472c() {
        String strM20476g;
        String strM20476g2 = m20476g("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strM20476g2) && (strM20476g = m20476g(m20470i("googleSignInAccount", strM20476g2))) != null) {
            try {
                return GoogleSignInAccount.m9694J3(strM20476g);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public GoogleSignInOptions m20473d() {
        String strM20476g;
        String strM20476g2 = m20476g("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strM20476g2) && (strM20476g = m20476g(m20470i("googleSignInOptions", strM20476g2))) != null) {
            try {
                return GoogleSignInOptions.m9708I3(strM20476g);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public String m20474e() {
        return m20476g("refreshToken");
    }

    /* JADX INFO: renamed from: f */
    public void m20475f(@NonNull GoogleSignInAccount googleSignInAccount, @NonNull GoogleSignInOptions googleSignInOptions) {
        C9177s.m37507l(googleSignInAccount);
        C9177s.m37507l(googleSignInOptions);
        m20477h("defaultGoogleSignInAccount", googleSignInAccount.m9704K3());
        C9177s.m37507l(googleSignInAccount);
        C9177s.m37507l(googleSignInOptions);
        String strM9704K3 = googleSignInAccount.m9704K3();
        m20477h(m20470i("googleSignInAccount", strM9704K3), googleSignInAccount.m9705L3());
        m20477h(m20470i("googleSignInOptions", strM9704K3), googleSignInOptions.m9727M3());
    }

    /* JADX INFO: renamed from: g */
    public final String m20476g(@NonNull String str) {
        this.f17110a.lock();
        try {
            return this.f17111b.getString(str, null);
        } finally {
            this.f17110a.unlock();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m20477h(@NonNull String str, @NonNull String str2) {
        this.f17110a.lock();
        try {
            this.f17111b.edit().putString(str, str2).apply();
        } finally {
            this.f17110a.unlock();
        }
    }
}
