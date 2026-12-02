package p076dg;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;
import p173hf.C6187e;

/* JADX INFO: renamed from: dg.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3838b {

    /* JADX INFO: renamed from: c */
    public static final String[] f16096c = {"*", "FCM", "GCM", BuildConfig.FLAVOR};

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f16097a;

    /* JADX INFO: renamed from: b */
    public final String f16098b;

    public C3838b(@NonNull C6187e c6187e) {
        this.f16097a = c6187e.m26823j().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f16098b = m19569b(c6187e);
    }

    /* JADX INFO: renamed from: b */
    public static String m19569b(C6187e c6187e) {
        String strM26841d = c6187e.m26825n().m26841d();
        if (strM26841d != null) {
            return strM26841d;
        }
        String strM26840c = c6187e.m26825n().m26840c();
        if (!strM26840c.startsWith("1:") && !strM26840c.startsWith("2:")) {
            return strM26840c;
        }
        String[] strArrSplit = strM26840c.split(":");
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    public static String m19570c(@NonNull PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m19571a(@NonNull String str, @NonNull String str2) {
        return "|T|" + str + "|" + str2;
    }

    /* JADX INFO: renamed from: d */
    public final String m19572d(String str) {
        try {
            return new JSONObject(str).getString("token");
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final PublicKey m19573e(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e10) {
            Log.w("ContentValues", "Invalid key stored " + e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public String m19574f() {
        synchronized (this.f16097a) {
            try {
                String strM19575g = m19575g();
                if (strM19575g != null) {
                    return strM19575g;
                }
                return m19576h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m19575g() {
        String string;
        synchronized (this.f16097a) {
            string = this.f16097a.getString("|S|id", null);
        }
        return string;
    }

    /* JADX INFO: renamed from: h */
    public final String m19576h() {
        synchronized (this.f16097a) {
            try {
                String string = this.f16097a.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                PublicKey publicKeyM19573e = m19573e(string);
                if (publicKeyM19573e == null) {
                    return null;
                }
                return m19570c(publicKeyM19573e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public String m19577i() {
        synchronized (this.f16097a) {
            try {
                for (String str : f16096c) {
                    String string = this.f16097a.getString(m19571a(this.f16098b, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = m19572d(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
