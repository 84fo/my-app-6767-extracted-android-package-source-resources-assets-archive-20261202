package p331ob;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9255d0 {

    /* JADX INFO: renamed from: a */
    public final String f35104a;

    /* JADX INFO: renamed from: b */
    public final String f35105b;

    /* JADX INFO: renamed from: c */
    public final String f35106c;

    /* JADX INFO: renamed from: d */
    public final long f35107d;

    /* JADX INFO: renamed from: e */
    public final long f35108e;

    /* JADX INFO: renamed from: f */
    public final C9306g0 f35109f;

    public C9255d0(C9397l7 c9397l7, String str, String str2, String str3, long j10, long j11, Bundle bundle) {
        C9306g0 c9306g0;
        C9177s.m37501f(str2);
        C9177s.m37501f(str3);
        this.f35104a = str2;
        this.f35105b = str3;
        this.f35106c = true == TextUtils.isEmpty(str) ? null : str;
        this.f35107d = j10;
        this.f35108e = j11;
        if (j11 != 0 && j11 > j10) {
            c9397l7.mo38001a().m37624r().m38562b("Event created with reverse previous/current timestamps. appId", C9227b6.m37616x(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            c9306g0 = new C9306g0(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    c9397l7.mo38001a().m37621o().m38561a("Param name can't be null");
                    it.remove();
                } else {
                    Object objM37797s = c9397l7.m37988C().m37797s(next, bundle2.get(next));
                    if (objM37797s == null) {
                        c9397l7.mo38001a().m37624r().m38562b("Param value can't be null", c9397l7.m37989D().m38207b(next));
                        it.remove();
                    } else {
                        c9397l7.m37988C().m37756A(bundle2, next, objM37797s);
                    }
                }
            }
            c9306g0 = new C9306g0(bundle2);
        }
        this.f35109f = c9306g0;
    }

    /* JADX INFO: renamed from: a */
    public final C9255d0 m37688a(C9397l7 c9397l7, long j10) {
        return new C9255d0(c9397l7, this.f35106c, this.f35104a, this.f35105b, this.f35107d, j10, this.f35109f);
    }

    public final String toString() {
        String string = this.f35109f.toString();
        String str = this.f35104a;
        int length = String.valueOf(str).length();
        String str2 = this.f35105b;
        StringBuilder sb2 = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + string.length() + 1);
        sb2.append("Event{appId='");
        sb2.append(str);
        sb2.append("', name='");
        sb2.append(str2);
        sb2.append("', params=");
        sb2.append(string);
        sb2.append("}");
        return sb2.toString();
    }

    public C9255d0(C9397l7 c9397l7, String str, String str2, String str3, long j10, long j11, C9306g0 c9306g0) {
        C9177s.m37501f(str2);
        C9177s.m37501f(str3);
        C9177s.m37507l(c9306g0);
        this.f35104a = str2;
        this.f35105b = str3;
        this.f35106c = true == TextUtils.isEmpty(str) ? null : str;
        this.f35107d = j10;
        this.f35108e = j11;
        if (j11 != 0 && j11 > j10) {
            c9397l7.mo38001a().m37624r().m38563c("Event created with reverse previous/current timestamps. appId, name", C9227b6.m37616x(str2), C9227b6.m37616x(str3));
        }
        this.f35109f = c9306g0;
    }
}
