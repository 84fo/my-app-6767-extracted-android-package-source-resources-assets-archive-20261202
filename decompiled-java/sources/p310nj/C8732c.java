package p310nj;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: nj.c */
/* JADX INFO: loaded from: classes2.dex */
public class C8732c {

    /* JADX INFO: renamed from: a */
    public String f33293a;

    /* JADX INFO: renamed from: b */
    public String f33294b;

    /* JADX INFO: renamed from: c */
    public String f33295c;

    /* JADX INFO: renamed from: d */
    public List<String> f33296d;

    /* JADX INFO: renamed from: e */
    public boolean f33297e;

    public C8732c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f33293a = jSONObject.getString("providerProductId");
            this.f33294b = jSONObject.getString("providerProductType");
            this.f33295c = jSONObject.getString("chargeRequestId");
            this.f33296d = m35851e(jSONObject.optString("offerId", null));
            this.f33297e = !this.f33293a.isEmpty() && (this.f33294b.equalsIgnoreCase("subs") || this.f33294b.equalsIgnoreCase("inapp")) && !this.f33295c.isEmpty();
        } catch (Exception unused) {
            this.f33297e = false;
            this.f33296d = Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m35847a() {
        return this.f33295c;
    }

    /* JADX INFO: renamed from: b */
    public boolean m35848b() {
        return this.f33297e;
    }

    /* JADX INFO: renamed from: c */
    public boolean m35849c() {
        return this.f33294b.equals("subs");
    }

    /* JADX INFO: renamed from: d */
    public List<String> m35850d() {
        return this.f33296d;
    }

    /* JADX INFO: renamed from: e */
    public final List<String> m35851e(String str) {
        if (str == null || str.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        String[] strArrSplit = str.split(",");
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            String strTrim = str2.trim();
            if (!strTrim.isEmpty()) {
                arrayList.add(strTrim);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: f */
    public String m35852f() {
        return this.f33293a;
    }

    /* JADX INFO: renamed from: g */
    public String m35853g() {
        return this.f33294b;
    }

    @NonNull
    public String toString() {
        return "{ providerProductId: " + this.f33293a + ", providerProductType: " + this.f33294b + ", chargeRequestId: " + this.f33295c + ", offerIds: " + this.f33296d + " }";
    }
}
