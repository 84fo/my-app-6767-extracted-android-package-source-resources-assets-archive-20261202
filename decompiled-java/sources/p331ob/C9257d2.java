package p331ob;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;
import p329o9.C9177s;
import p519w1.C12396a;

/* JADX INFO: renamed from: ob.d2 */
/* JADX INFO: loaded from: classes.dex */
public final class C9257d2 extends C9293f4 {

    /* JADX INFO: renamed from: b */
    public final Map f35111b;

    /* JADX INFO: renamed from: c */
    public final Map f35112c;

    /* JADX INFO: renamed from: d */
    public long f35113d;

    public C9257d2(C9397l7 c9397l7) {
        super(c9397l7);
        this.f35112c = new C12396a();
        this.f35111b = new C12396a();
    }

    /* JADX INFO: renamed from: i */
    public final void m37689i(String str, long j10) {
        if (str == null || str.length() == 0) {
            this.f35744a.mo38001a().m37621o().m38561a("Ad unit id must be a non-empty string");
        } else {
            this.f35744a.mo38002b().m37951t(new RunnableC9203a(this, str, j10));
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m37690j(String str, long j10) {
        if (str == null || str.length() == 0) {
            this.f35744a.mo38001a().m37621o().m38561a("Ad unit id must be a non-empty string");
        } else {
            this.f35744a.mo38002b().m37951t(new RunnableC9221b0(this, str, j10));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m37691k(long j10) {
        C9317gb c9317gbM38099q = this.f35744a.m37994I().m38099q(false);
        Map map = this.f35111b;
        for (String str : map.keySet()) {
            m37696p(str, j10 - ((Long) map.get(str)).longValue(), c9317gbM38099q);
        }
        if (!map.isEmpty()) {
            m37695o(j10 - this.f35113d, c9317gbM38099q);
        }
        m37694n(j10);
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m37692l(String str, long j10) {
        mo37719h();
        C9177s.m37501f(str);
        Map map = this.f35112c;
        if (map.isEmpty()) {
            this.f35113d = j10;
        }
        Integer num = (Integer) map.get(str);
        if (num != null) {
            map.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (map.size() >= 100) {
            this.f35744a.mo38001a().m37624r().m38561a("Too many ads visible");
        } else {
            map.put(str, 1);
            this.f35111b.put(str, Long.valueOf(j10));
        }
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ void m37693m(String str, long j10) {
        mo37719h();
        C9177s.m37501f(str);
        Map map = this.f35112c;
        Integer num = (Integer) map.get(str);
        if (num == null) {
            this.f35744a.mo38001a().m37621o().m38562b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        C9317gb c9317gbM38099q = this.f35744a.m37994I().m38099q(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            map.put(str, Integer.valueOf(iIntValue));
            return;
        }
        map.remove(str);
        Map map2 = this.f35111b;
        Long l10 = (Long) map2.get(str);
        if (l10 == null) {
            this.f35744a.mo38001a().m37621o().m38561a("First ad unit exposure time was never set");
        } else {
            long jLongValue = j10 - l10.longValue();
            map2.remove(str);
            m37696p(str, jLongValue, c9317gbM38099q);
        }
        if (map.isEmpty()) {
            long j11 = this.f35113d;
            if (j11 == 0) {
                this.f35744a.mo38001a().m37621o().m38561a("First ad exposure time was never set");
            } else {
                m37695o(j10 - j11, c9317gbM38099q);
                this.f35113d = 0L;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m37695o(long j10, C9317gb c9317gb) {
        if (c9317gb == null) {
            this.f35744a.mo38001a().m37629w().m38561a("Not logging ad exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            this.f35744a.mo38001a().m37629w().m38562b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j10));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j10);
        C9304ff.m37753k0(c9317gb, bundle, true);
        this.f35744a.m37987B().m38288t("am", "_xa", bundle);
    }

    /* JADX INFO: renamed from: p */
    public final void m37696p(String str, long j10, C9317gb c9317gb) {
        if (c9317gb == null) {
            this.f35744a.mo38001a().m37629w().m38561a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j10 < 1000) {
            this.f35744a.mo38001a().m37629w().m38562b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j10));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j10);
        C9304ff.m37753k0(c9317gb, bundle, true);
        this.f35744a.m37987B().m38288t("am", "_xu", bundle);
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void m37694n(long j10) {
        Map map = this.f35111b;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            map.put((String) it.next(), Long.valueOf(j10));
        }
        if (map.isEmpty()) {
            return;
        }
        this.f35113d = j10;
    }
}
