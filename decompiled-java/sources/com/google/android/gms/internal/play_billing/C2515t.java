package com.google.android.gms.internal.play_billing;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t */
/* JADX INFO: loaded from: classes.dex */
public final class C2515t {

    /* JADX INFO: renamed from: a */
    public final String f9554a;

    /* JADX INFO: renamed from: b */
    public final C2504s f9555b;

    /* JADX INFO: renamed from: c */
    public C2504s f9556c;

    public /* synthetic */ C2515t(String str, C2526u c2526u) {
        C2504s c2504s = new C2504s();
        this.f9555b = c2504s;
        this.f9556c = c2504s;
        str.getClass();
        this.f9554a = str;
    }

    /* JADX INFO: renamed from: a */
    public final C2515t m12112a(Object obj) {
        C2504s c2504s = new C2504s();
        this.f9556c.f9388b = c2504s;
        this.f9556c = c2504s;
        c2504s.f9387a = obj;
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f9554a);
        sb2.append('{');
        C2504s c2504s = this.f9555b.f9388b;
        String str = BuildConfig.FLAVOR;
        while (c2504s != null) {
            Object obj = c2504s.f9387a;
            sb2.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            c2504s = c2504s.f9388b;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
