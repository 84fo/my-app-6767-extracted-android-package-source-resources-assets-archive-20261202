package p331ob;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.u5 */
/* JADX INFO: loaded from: classes.dex */
public final class C9545u5 {

    /* JADX INFO: renamed from: b */
    public static final AtomicReference f35978b = new AtomicReference();

    /* JADX INFO: renamed from: c */
    public static final AtomicReference f35979c = new AtomicReference();

    /* JADX INFO: renamed from: d */
    public static final AtomicReference f35980d = new AtomicReference();

    /* JADX INFO: renamed from: a */
    public final InterfaceC9529t5 f35981a;

    public C9545u5(InterfaceC9529t5 interfaceC9529t5) {
        this.f35981a = interfaceC9529t5;
    }

    /* JADX INFO: renamed from: g */
    public static final String m38205g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        C9177s.m37507l(strArr);
        C9177s.m37507l(strArr2);
        C9177s.m37507l(atomicReference);
        C9177s.m37496a(strArr.length == strArr2.length);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (Objects.equals(str, strArr[i10])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i10];
                        if (str2 == null) {
                            str2 = strArr2[i10] + "(" + strArr[i10] + ")";
                            strArr3[i10] = str2;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public final String m38206a(String str) {
        if (str == null) {
            return null;
        }
        return !this.f35981a.zza() ? str : m38205g(str, C9580w8.f36119c, C9580w8.f36117a, f35978b);
    }

    /* JADX INFO: renamed from: b */
    public final String m38207b(String str) {
        if (str == null) {
            return null;
        }
        return !this.f35981a.zza() ? str : m38205g(str, C9596x8.f36143b, C9596x8.f36142a, f35979c);
    }

    /* JADX INFO: renamed from: c */
    public final String m38208c(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f35981a.zza()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return m38205g(str, C9612y8.f36178b, C9612y8.f36177a, f35980d);
        }
        return "experiment_id(" + str + ")";
    }

    /* JADX INFO: renamed from: d */
    public final String m38209d(C9340i0 c9340i0) {
        String string;
        InterfaceC9529t5 interfaceC9529t5 = this.f35981a;
        if (!interfaceC9529t5.zza()) {
            return c9340i0.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("origin=");
        sb2.append(c9340i0.f35509h);
        sb2.append(",name=");
        sb2.append(m38206a(c9340i0.f35507f));
        sb2.append(",params=");
        C9306g0 c9306g0 = c9340i0.f35508g;
        if (c9306g0 == null) {
            string = null;
        } else {
            string = !interfaceC9529t5.zza() ? c9306g0.toString() : m38210e(c9306g0.m37816D3());
        }
        sb2.append(string);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e */
    public final String m38210e(Bundle bundle) {
        String strM38211f;
        if (bundle == null) {
            return null;
        }
        if (!this.f35981a.zza()) {
            return bundle.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb2.length() != 8) {
                sb2.append(", ");
            }
            sb2.append(m38207b(str));
            sb2.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strM38211f = m38211f(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strM38211f = m38211f((Object[]) obj);
            } else {
                strM38211f = obj instanceof ArrayList ? m38211f(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sb2.append(strM38211f);
        }
        sb2.append("}]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public final String m38211f(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        for (Object obj : objArr) {
            String strM38210e = obj instanceof Bundle ? m38210e((Bundle) obj) : String.valueOf(obj);
            if (strM38210e != null) {
                if (sb2.length() != 1) {
                    sb2.append(", ");
                }
                sb2.append(strM38210e);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
