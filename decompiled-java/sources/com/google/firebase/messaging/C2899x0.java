package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.regex.Pattern;
import p329o9.C9171q;

/* JADX INFO: renamed from: com.google.firebase.messaging.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2899x0 {

    /* JADX INFO: renamed from: d */
    public static final Pattern f11420d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a */
    public final String f11421a;

    /* JADX INFO: renamed from: b */
    public final String f11422b;

    /* JADX INFO: renamed from: c */
    public final String f11423c;

    public C2899x0(String str, String str2) {
        this.f11421a = m15040d(str2, str);
        this.f11422b = str;
        this.f11423c = str + "!" + str2;
    }

    /* JADX INFO: renamed from: a */
    public static C2899x0 m15039a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new C2899x0(strArrSplit[0], strArrSplit[1]);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static String m15040d(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !f11420d.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public String m15041b() {
        return this.f11422b;
    }

    /* JADX INFO: renamed from: c */
    public String m15042c() {
        return this.f11421a;
    }

    /* JADX INFO: renamed from: e */
    public String m15043e() {
        return this.f11423c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2899x0)) {
            return false;
        }
        C2899x0 c2899x0 = (C2899x0) obj;
        return this.f11421a.equals(c2899x0.f11421a) && this.f11422b.equals(c2899x0.f11422b);
    }

    public int hashCode() {
        return C9171q.m37481c(this.f11422b, this.f11421a);
    }
}
