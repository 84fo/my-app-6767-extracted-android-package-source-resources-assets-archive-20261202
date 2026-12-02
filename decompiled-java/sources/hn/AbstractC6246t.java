package hn;

import com.github.luben.zstd.BuildConfig;
import java.io.Closeable;
import java.io.Flushable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4726g;

/* JADX INFO: renamed from: hn.t */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6246t implements Closeable, Flushable {

    /* JADX INFO: renamed from: e */
    public String f23819e;

    /* JADX INFO: renamed from: f */
    public boolean f23820f;

    /* JADX INFO: renamed from: g */
    public boolean f23821g;

    /* JADX INFO: renamed from: h */
    public boolean f23822h;

    /* JADX INFO: renamed from: a */
    public int f23815a = 0;

    /* JADX INFO: renamed from: b */
    public int[] f23816b = new int[32];

    /* JADX INFO: renamed from: c */
    public String[] f23817c = new String[32];

    /* JADX INFO: renamed from: d */
    public int[] f23818d = new int[32];

    /* JADX INFO: renamed from: i */
    public int f23823i = -1;

    /* JADX INFO: renamed from: r */
    public static AbstractC6246t m27027r(InterfaceC4724f interfaceC4724f) {
        return new C6242p(interfaceC4724f);
    }

    /* JADX INFO: renamed from: A */
    public final void m27028A(boolean z10) {
        this.f23820f = z10;
    }

    /* JADX INFO: renamed from: E */
    public final void m27029E(boolean z10) {
        this.f23821g = z10;
    }

    /* JADX INFO: renamed from: I */
    public abstract AbstractC6246t mo26997I(double d10);

    /* JADX INFO: renamed from: K */
    public abstract AbstractC6246t mo26998K(long j10);

    /* JADX INFO: renamed from: L */
    public final AbstractC6246t m27030L(InterfaceC4726g interfaceC4726g) {
        if (this.f23822h) {
            throw new IllegalStateException("BufferedSource cannot be used as a map key in JSON at path " + m27041x());
        }
        InterfaceC4724f interfaceC4724fMo27003Y = mo27003Y();
        try {
            interfaceC4726g.mo22385a0(interfaceC4724fMo27003Y);
            if (interfaceC4724fMo27003Y != null) {
                interfaceC4724fMo27003Y.close();
            }
            return this;
        } catch (Throwable th2) {
            if (interfaceC4724fMo27003Y != null) {
                try {
                    interfaceC4724fMo27003Y.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: N */
    public abstract AbstractC6246t mo26999N(Boolean bool);

    /* JADX INFO: renamed from: O */
    public abstract AbstractC6246t mo27000O(Number number);

    /* JADX INFO: renamed from: Q */
    public abstract AbstractC6246t mo27001Q(String str);

    /* JADX INFO: renamed from: T */
    public abstract AbstractC6246t mo27002T(boolean z10);

    /* JADX INFO: renamed from: Y */
    public abstract InterfaceC4724f mo27003Y();

    /* JADX INFO: renamed from: a */
    public abstract AbstractC6246t mo27004a();

    /* JADX INFO: renamed from: b */
    public final int m27031b() {
        int iM27038s = m27038s();
        if (iM27038s != 5 && iM27038s != 3 && iM27038s != 2 && iM27038s != 1) {
            throw new IllegalStateException("Nesting problem.");
        }
        int i10 = this.f23823i;
        this.f23823i = this.f23815a;
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public abstract AbstractC6246t mo27005c();

    /* JADX INFO: renamed from: d */
    public final boolean m27032d() {
        int i10 = this.f23815a;
        int[] iArr = this.f23816b;
        if (i10 != iArr.length) {
            return false;
        }
        if (i10 == 256) {
            throw new C6236j("Nesting too deep at " + m27041x() + ": circular reference?");
        }
        this.f23816b = Arrays.copyOf(iArr, iArr.length * 2);
        String[] strArr = this.f23817c;
        this.f23817c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        int[] iArr2 = this.f23818d;
        this.f23818d = Arrays.copyOf(iArr2, iArr2.length * 2);
        if (!(this instanceof C6245s)) {
            return true;
        }
        C6245s c6245s = (C6245s) this;
        Object[] objArr = c6245s.f23811j;
        c6245s.f23811j = Arrays.copyOf(objArr, objArr.length * 2);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public abstract AbstractC6246t mo27008e();

    /* JADX INFO: renamed from: f */
    public final void m27033f(int i10) {
        this.f23823i = i10;
    }

    /* JADX INFO: renamed from: g */
    public abstract AbstractC6246t mo27011g();

    /* JADX INFO: renamed from: h */
    public final String m27034h() {
        String str = this.f23819e;
        return str != null ? str : BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m27035k() {
        return this.f23821g;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m27036m() {
        return this.f23820f;
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC6246t m27037n(Object obj) {
        if (obj instanceof Map) {
            mo27005c();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                if (!(key instanceof String)) {
                    throw new IllegalArgumentException(key == null ? "Map keys must be non-null" : "Map keys must be of type String: " + key.getClass().getName());
                }
                mo27014o((String) key);
                m27037n(entry.getValue());
            }
            mo27011g();
            return this;
        }
        if (obj instanceof List) {
            mo27004a();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m27037n(it.next());
            }
            mo27008e();
            return this;
        }
        if (obj instanceof String) {
            mo27001Q((String) obj);
            return this;
        }
        if (obj instanceof Boolean) {
            mo27002T(((Boolean) obj).booleanValue());
            return this;
        }
        if (obj instanceof Double) {
            mo26997I(((Double) obj).doubleValue());
            return this;
        }
        if (obj instanceof Long) {
            mo26998K(((Long) obj).longValue());
            return this;
        }
        if (obj instanceof Number) {
            mo27000O((Number) obj);
            return this;
        }
        if (obj == null) {
            mo27015p();
            return this;
        }
        throw new IllegalArgumentException("Unsupported type: " + obj.getClass().getName());
    }

    /* JADX INFO: renamed from: o */
    public abstract AbstractC6246t mo27014o(String str);

    /* JADX INFO: renamed from: p */
    public abstract AbstractC6246t mo27015p();

    /* JADX INFO: renamed from: s */
    public final int m27038s() {
        int i10 = this.f23815a;
        if (i10 != 0) {
            return this.f23816b[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX INFO: renamed from: u */
    public final void m27039u() {
        int iM27038s = m27038s();
        if (iM27038s != 5 && iM27038s != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.f23822h = true;
    }

    /* JADX INFO: renamed from: w */
    public final void m27040w(int i10) {
        int[] iArr = this.f23816b;
        int i11 = this.f23815a;
        this.f23815a = i11 + 1;
        iArr[i11] = i10;
    }

    /* JADX INFO: renamed from: x */
    public final String m27041x() {
        return C6240n.m26979a(this.f23815a, this.f23816b, this.f23817c, this.f23818d);
    }

    /* JADX INFO: renamed from: y */
    public final void m27042y(int i10) {
        this.f23816b[this.f23815a - 1] = i10;
    }

    /* JADX INFO: renamed from: z */
    public void mo27016z(String str) {
        if (str.isEmpty()) {
            str = null;
        }
        this.f23819e = str;
    }
}
