package p128fb;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: fb.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5054j0 {

    /* JADX INFO: renamed from: a */
    public final String f20272a;

    /* JADX INFO: renamed from: b */
    public final C5042h0 f20273b;

    /* JADX INFO: renamed from: c */
    public C5042h0 f20274c;

    public /* synthetic */ C5054j0(String str, C5048i0 c5048i0) {
        C5042h0 c5042h0 = new C5042h0();
        this.f20273b = c5042h0;
        this.f20274c = c5042h0;
        str.getClass();
        this.f20272a = str;
    }

    /* JADX INFO: renamed from: a */
    public final C5054j0 m23962a(String str, int i10) {
        String strValueOf = String.valueOf(i10);
        C5036g0 c5036g0 = new C5036g0(null);
        this.f20274c.f20258c = c5036g0;
        this.f20274c = c5036g0;
        c5036g0.f20257b = strValueOf;
        c5036g0.f20256a = "errorCode";
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final C5054j0 m23963b(String str, Object obj) {
        C5042h0 c5042h0 = new C5042h0();
        this.f20274c.f20258c = c5042h0;
        this.f20274c = c5042h0;
        c5042h0.f20257b = obj;
        c5042h0.f20256a = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f20272a);
        sb2.append('{');
        C5042h0 c5042h0 = this.f20273b.f20258c;
        String str = BuildConfig.FLAVOR;
        while (c5042h0 != null) {
            Object obj = c5042h0.f20257b;
            sb2.append(str);
            String str2 = c5042h0.f20256a;
            if (str2 != null) {
                sb2.append(str2);
                sb2.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            c5042h0 = c5042h0.f20258c;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
