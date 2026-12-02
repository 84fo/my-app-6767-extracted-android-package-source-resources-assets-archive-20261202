package ph;

import android.content.ContentValues;
import android.net.Uri;

/* JADX INFO: renamed from: ph.a */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC10048a {
    GetPing("ping.get", 1),
    GetConfig("config.get", 2),
    PostConfig("config.post", 3),
    GetUserAgent("ua.get", 4),
    GetDevRpcIpAndPort("devrpc.get", 5),
    GetDevBranchAndCommit("devbranchcommit.get", 6),
    GetCookie("cookie.get", 7);


    /* JADX INFO: renamed from: a */
    public final String f37797a;

    /* JADX INFO: renamed from: b */
    public final int f37798b;

    EnumC10048a(String str, int i10) {
        this.f37797a = str;
        this.f37798b = i10;
    }

    /* JADX INFO: renamed from: b */
    public Uri m40115b(String str) {
        return m40116c(str, null);
    }

    /* JADX INFO: renamed from: c */
    public Uri m40116c(String str, ContentValues contentValues) {
        Uri uriBuild = Uri.parse("content://" + str + "/" + this.f37797a);
        if (contentValues != null) {
            for (String str2 : contentValues.keySet()) {
                uriBuild = uriBuild.buildUpon().appendQueryParameter(str2, contentValues.getAsString(str2)).build();
            }
        }
        return uriBuild;
    }
}
