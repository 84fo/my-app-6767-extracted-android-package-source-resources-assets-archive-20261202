package p099e9;

import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import p268l9.AbstractC7490k;
import p268l9.C7491l;
import p291m9.C7963t;
import p329o9.C9177s;
import p413r9.C10638a;

/* JADX INFO: renamed from: e9.f */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC4105f implements Runnable {

    /* JADX INFO: renamed from: c */
    public static final C10638a f17112c = new C10638a("RevokeAccessOperation", new String[0]);

    /* JADX INFO: renamed from: a */
    public final String f17113a;

    /* JADX INFO: renamed from: b */
    public final C7963t f17114b = new C7963t(null);

    public RunnableC4105f(String str) {
        this.f17113a = C9177s.m37501f(str);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC7490k m20481a(String str) {
        if (str == null) {
            return C7491l.m31231a(new Status(4), null);
        }
        RunnableC4105f runnableC4105f = new RunnableC4105f(str);
        new Thread(runnableC4105f).start();
        return runnableC4105f.f17114b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Status status = Status.f7977m;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f17113a).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f7975k;
            } else {
                f17112c.m42020b("Unable to revoke access!", new Object[0]);
            }
            f17112c.m42019a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e10) {
            f17112c.m42020b("IOException when revoking access: ".concat(String.valueOf(e10.toString())), new Object[0]);
        } catch (Exception e11) {
            f17112c.m42020b("Exception when revoking access: ".concat(String.valueOf(e11.toString())), new Object[0]);
        }
        this.f17114b.m9758h(status);
    }
}
