package p291m9;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import p268l9.C7481b;
import p457tb.C11292k;

/* JADX INFO: renamed from: m9.z */
/* JADX INFO: loaded from: classes.dex */
public final class C7981z {

    /* JADX INFO: renamed from: a */
    public final Map f30047a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b */
    public final Map f30048b = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: c */
    public final void m32610c(BasePendingResult basePendingResult, boolean z10) {
        this.f30047a.put(basePendingResult, Boolean.valueOf(z10));
        basePendingResult.mo9753c(new C7975x(this, basePendingResult));
    }

    /* JADX INFO: renamed from: d */
    public final void m32611d(C11292k c11292k, boolean z10) {
        this.f30048b.put(c11292k, Boolean.valueOf(z10));
        c11292k.m44262a().addOnCompleteListener(new C7978y(this, c11292k));
    }

    /* JADX INFO: renamed from: e */
    public final void m32612e(int i10, String str) {
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i10 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i10 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (str != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(str);
        }
        m32615h(true, new Status(20, sb2.toString()));
    }

    /* JADX INFO: renamed from: f */
    public final void m32613f() {
        m32615h(false, C7921f.f29907u);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m32614g() {
        return (this.f30047a.isEmpty() && this.f30048b.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public final void m32615h(boolean z10, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.f30047a) {
            map = new HashMap(this.f30047a);
        }
        synchronized (this.f30048b) {
            map2 = new HashMap(this.f30048b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z10 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).m9756f(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z10 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C11292k) entry2.getKey()).m44265d(new C7481b(status));
            }
        }
    }
}
