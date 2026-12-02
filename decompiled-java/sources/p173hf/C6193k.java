package p173hf;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import p329o9.C9171q;
import p329o9.C9177s;
import p329o9.C9186v;
import p501v9.C12009o;

/* JADX INFO: renamed from: hf.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C6193k {

    /* JADX INFO: renamed from: a */
    public final String f23588a;

    /* JADX INFO: renamed from: b */
    public final String f23589b;

    /* JADX INFO: renamed from: c */
    public final String f23590c;

    /* JADX INFO: renamed from: d */
    public final String f23591d;

    /* JADX INFO: renamed from: e */
    public final String f23592e;

    /* JADX INFO: renamed from: f */
    public final String f23593f;

    /* JADX INFO: renamed from: g */
    public final String f23594g;

    public C6193k(@NonNull String str, @NonNull String str2, String str3, String str4, String str5, String str6, String str7) {
        C9177s.m37512q(!C12009o.m46567a(str), "ApplicationId must be set.");
        this.f23589b = str;
        this.f23588a = str2;
        this.f23590c = str3;
        this.f23591d = str4;
        this.f23592e = str5;
        this.f23593f = str6;
        this.f23594g = str7;
    }

    /* JADX INFO: renamed from: a */
    public static C6193k m26838a(@NonNull Context context) {
        C9186v c9186v = new C9186v(context);
        String strM37532a = c9186v.m37532a("google_app_id");
        if (TextUtils.isEmpty(strM37532a)) {
            return null;
        }
        return new C6193k(strM37532a, c9186v.m37532a("google_api_key"), c9186v.m37532a("firebase_database_url"), c9186v.m37532a("ga_trackingId"), c9186v.m37532a("gcm_defaultSenderId"), c9186v.m37532a("google_storage_bucket"), c9186v.m37532a("project_id"));
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public String m26839b() {
        return this.f23588a;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public String m26840c() {
        return this.f23589b;
    }

    /* JADX INFO: renamed from: d */
    public String m26841d() {
        return this.f23592e;
    }

    /* JADX INFO: renamed from: e */
    public String m26842e() {
        return this.f23594g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C6193k)) {
            return false;
        }
        C6193k c6193k = (C6193k) obj;
        return C9171q.m37480b(this.f23589b, c6193k.f23589b) && C9171q.m37480b(this.f23588a, c6193k.f23588a) && C9171q.m37480b(this.f23590c, c6193k.f23590c) && C9171q.m37480b(this.f23591d, c6193k.f23591d) && C9171q.m37480b(this.f23592e, c6193k.f23592e) && C9171q.m37480b(this.f23593f, c6193k.f23593f) && C9171q.m37480b(this.f23594g, c6193k.f23594g);
    }

    public int hashCode() {
        return C9171q.m37481c(this.f23589b, this.f23588a, this.f23590c, this.f23591d, this.f23592e, this.f23593f, this.f23594g);
    }

    public String toString() {
        return C9171q.m37482d(this).m37483a("applicationId", this.f23589b).m37483a("apiKey", this.f23588a).m37483a("databaseUrl", this.f23590c).m37483a("gcmSenderId", this.f23592e).m37483a("storageBucket", this.f23593f).m37483a("projectId", this.f23594g).toString();
    }
}
