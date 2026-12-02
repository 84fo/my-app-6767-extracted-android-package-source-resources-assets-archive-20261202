package p503vf;

import android.util.Base64;
import android.util.JsonWriter;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import tf.C11369c;
import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;
import tf.InterfaceC11373g;
import tf.InterfaceC11374h;

/* JADX INFO: renamed from: vf.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C12102e implements InterfaceC11372f, InterfaceC11374h {

    /* JADX INFO: renamed from: a */
    public C12102e f44154a = null;

    /* JADX INFO: renamed from: b */
    public boolean f44155b = true;

    /* JADX INFO: renamed from: c */
    public final JsonWriter f44156c;

    /* JADX INFO: renamed from: d */
    public final Map<Class<?>, InterfaceC11371e<?>> f44157d;

    /* JADX INFO: renamed from: e */
    public final Map<Class<?>, InterfaceC11373g<?>> f44158e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC11371e<Object> f44159f;

    /* JADX INFO: renamed from: g */
    public final boolean f44160g;

    public C12102e(@NonNull Writer writer, @NonNull Map<Class<?>, InterfaceC11371e<?>> map, @NonNull Map<Class<?>, InterfaceC11373g<?>> map2, InterfaceC11371e<Object> interfaceC11371e, boolean z10) {
        this.f44156c = new JsonWriter(writer);
        this.f44157d = map;
        this.f44158e = map2;
        this.f44159f = interfaceC11371e;
        this.f44160g = z10;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C12102e m46664a(int i10) throws IOException {
        m46678o();
        this.f44156c.value(i10);
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C12102e m46665b(long j10) throws IOException {
        m46678o();
        this.f44156c.value(j10);
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C12102e m46666c(Object obj, boolean z10) {
        if (z10 && m46673j(obj)) {
            throw new C11369c(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f44156c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f44156c.value((Number) obj);
            return this;
        }
        int i10 = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f44156c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m46666c(it.next(), false);
                }
                this.f44156c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f44156c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m46670g((String) key, entry.getValue());
                    } catch (ClassCastException e10) {
                        throw new C11369c(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e10);
                    }
                }
                this.f44156c.endObject();
                return this;
            }
            InterfaceC11371e<?> interfaceC11371e = this.f44157d.get(obj.getClass());
            if (interfaceC11371e != null) {
                return m46675l(interfaceC11371e, obj, z10);
            }
            InterfaceC11373g<?> interfaceC11373g = this.f44158e.get(obj.getClass());
            if (interfaceC11373g != null) {
                interfaceC11373g.encode(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return m46675l(this.f44159f, obj, z10);
            }
            add(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return m46672i((byte[]) obj);
        }
        this.f44156c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i10 < length) {
                this.f44156c.value(iArr[i10]);
                i10++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i10 < length2) {
                m46665b(jArr[i10]);
                i10++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i10 < length3) {
                this.f44156c.value(dArr[i10]);
                i10++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i10 < length4) {
                this.f44156c.value(zArr[i10]);
                i10++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                m46666c(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                m46666c(obj2, false);
            }
        }
        this.f44156c.endArray();
        return this;
    }

    @Override // tf.InterfaceC11374h
    @NonNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C12102e add(String str) throws IOException {
        m46678o();
        this.f44156c.value(str);
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public C12102e m46668e(@NonNull String str, int i10) throws IOException {
        m46678o();
        this.f44156c.name(str);
        return m46664a(i10);
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public C12102e m46669f(@NonNull String str, long j10) throws IOException {
        m46678o();
        this.f44156c.name(str);
        return m46665b(j10);
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public C12102e m46670g(@NonNull String str, Object obj) {
        return this.f44160g ? m46677n(str, obj) : m46676m(str, obj);
    }

    @Override // tf.InterfaceC11374h
    @NonNull
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C12102e add(boolean z10) throws IOException {
        m46678o();
        this.f44156c.value(z10);
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public C12102e m46672i(byte[] bArr) throws IOException {
        m46678o();
        if (bArr == null) {
            this.f44156c.nullValue();
            return this;
        }
        this.f44156c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m46673j(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    /* JADX INFO: renamed from: k */
    public void m46674k() {
        m46678o();
        this.f44156c.flush();
    }

    /* JADX INFO: renamed from: l */
    public C12102e m46675l(InterfaceC11371e<Object> interfaceC11371e, Object obj, boolean z10) throws IOException {
        if (!z10) {
            this.f44156c.beginObject();
        }
        interfaceC11371e.encode(obj, this);
        if (!z10) {
            this.f44156c.endObject();
        }
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final C12102e m46676m(@NonNull String str, Object obj) throws IOException {
        m46678o();
        this.f44156c.name(str);
        if (obj != null) {
            return m46666c(obj, false);
        }
        this.f44156c.nullValue();
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final C12102e m46677n(@NonNull String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        m46678o();
        this.f44156c.name(str);
        return m46666c(obj, false);
    }

    /* JADX INFO: renamed from: o */
    public final void m46678o() throws IOException {
        if (!this.f44155b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        C12102e c12102e = this.f44154a;
        if (c12102e != null) {
            c12102e.m46678o();
            this.f44154a.f44155b = false;
            this.f44154a = null;
            this.f44156c.endObject();
        }
    }

    @Override // tf.InterfaceC11372f
    @NonNull
    public InterfaceC11372f add(@NonNull C11370d c11370d, Object obj) {
        return m46670g(c11370d.m44447b(), obj);
    }

    @Override // tf.InterfaceC11372f
    @NonNull
    public InterfaceC11372f add(@NonNull C11370d c11370d, int i10) {
        return m46668e(c11370d.m44447b(), i10);
    }

    @Override // tf.InterfaceC11372f
    @NonNull
    public InterfaceC11372f add(@NonNull C11370d c11370d, long j10) {
        return m46669f(c11370d.m44447b(), j10);
    }
}
