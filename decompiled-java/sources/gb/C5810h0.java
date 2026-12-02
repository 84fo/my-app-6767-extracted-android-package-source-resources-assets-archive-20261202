package gb;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import p329o9.C9171q;
import p329o9.C9177s;

/* JADX INFO: renamed from: gb.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5810h0 {

    /* JADX INFO: renamed from: a */
    public final String f22866a;

    /* JADX INFO: renamed from: b */
    public final Status f22867b;

    public C5810h0(Status status, String str) {
        this.f22867b = status;
        this.f22866a = str;
    }

    /* JADX INFO: renamed from: a */
    public static C5810h0 m26008a(String str) {
        return new C5810h0(Status.f7975k, str);
    }

    /* JADX INFO: renamed from: b */
    public static C5810h0 m26009b(Status status) {
        C9177s.m37496a(!status.m9749F3());
        return new C5810h0(status, null);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m26010c() {
        return this.f22867b.m9749F3();
    }

    /* JADX INFO: renamed from: d */
    public final String m26011d() {
        return this.f22866a;
    }

    /* JADX INFO: renamed from: e */
    public final PendingIntent m26012e() {
        return this.f22867b.m9745B3();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5810h0)) {
            return false;
        }
        C5810h0 c5810h0 = (C5810h0) obj;
        return C9171q.m37480b(this.f22867b, c5810h0.f22867b) && C9171q.m37480b(this.f22866a, c5810h0.f22866a);
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f22867b, this.f22866a);
    }

    public final String toString() {
        return C9171q.m37482d(this).m37483a("status", this.f22867b).m37483a("gameRunToken", this.f22866a).toString();
    }
}
