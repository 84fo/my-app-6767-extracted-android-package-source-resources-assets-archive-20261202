package wf;

import androidx.annotation.NonNull;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import tf.C11369c;
import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;
import tf.InterfaceC11373g;

/* JADX INFO: renamed from: wf.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C12578f implements InterfaceC11372f {

    /* JADX INFO: renamed from: f */
    public static final Charset f45932f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g */
    public static final C11370d f45933g = C11370d.m44445a("key").m44450b(C12573a.m48127b().m48129c(1).m48128a()).m44449a();

    /* JADX INFO: renamed from: h */
    public static final C11370d f45934h = C11370d.m44445a("value").m44450b(C12573a.m48127b().m48129c(2).m48128a()).m44449a();

    /* JADX INFO: renamed from: i */
    public static final InterfaceC11371e<Map.Entry<Object, Object>> f45935i = new InterfaceC11371e() { // from class: wf.e
        @Override // tf.InterfaceC11368b
        public final void encode(Object obj, InterfaceC11372f interfaceC11372f) {
            C12578f.m48131a((Map.Entry) obj, interfaceC11372f);
        }
    };

    /* JADX INFO: renamed from: a */
    public OutputStream f45936a;

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, InterfaceC11371e<?>> f45937b;

    /* JADX INFO: renamed from: c */
    public final Map<Class<?>, InterfaceC11373g<?>> f45938c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC11371e<Object> f45939d;

    /* JADX INFO: renamed from: e */
    public final C12581i f45940e = new C12581i(this);

    /* JADX INFO: renamed from: wf.f$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f45941a;

        static {
            int[] iArr = new int[InterfaceC12576d.a.values().length];
            f45941a = iArr;
            try {
                iArr[InterfaceC12576d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45941a[InterfaceC12576d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45941a[InterfaceC12576d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C12578f(OutputStream outputStream, Map<Class<?>, InterfaceC11371e<?>> map, Map<Class<?>, InterfaceC11373g<?>> map2, InterfaceC11371e<Object> interfaceC11371e) {
        this.f45936a = outputStream;
        this.f45937b = map;
        this.f45938c = map2;
        this.f45939d = interfaceC11371e;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m48131a(Map.Entry entry, InterfaceC11372f interfaceC11372f) {
        interfaceC11372f.add(f45933g, entry.getKey());
        interfaceC11372f.add(f45934h, entry.getValue());
    }

    /* JADX INFO: renamed from: j */
    public static ByteBuffer m48132j(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: o */
    public static InterfaceC12576d m48133o(C11370d c11370d) {
        InterfaceC12576d interfaceC12576d = (InterfaceC12576d) c11370d.m44448c(InterfaceC12576d.class);
        if (interfaceC12576d != null) {
            return interfaceC12576d;
        }
        throw new C11369c("Field has no @Protobuf config");
    }

    /* JADX INFO: renamed from: p */
    public static int m48134p(C11370d c11370d) {
        InterfaceC12576d interfaceC12576d = (InterfaceC12576d) c11370d.m44448c(InterfaceC12576d.class);
        if (interfaceC12576d != null) {
            return interfaceC12576d.tag();
        }
        throw new C11369c("Field has no @Protobuf config");
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC11372f m48135b(@NonNull C11370d c11370d, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        m48147q((m48134p(c11370d) << 3) | 1);
        this.f45936a.write(m48132j(8).putDouble(d10).array());
        return this;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC11372f m48136c(@NonNull C11370d c11370d, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        m48147q((m48134p(c11370d) << 3) | 5);
        this.f45936a.write(m48132j(4).putFloat(f10).array());
        return this;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC11372f m48137d(@NonNull C11370d c11370d, Object obj, boolean z10) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z10 || charSequence.length() != 0) {
                    m48147q((m48134p(c11370d) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f45932f);
                    m48147q(bytes.length);
                    this.f45936a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m48137d(c11370d, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    m48144l(f45935i, c11370d, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return m48135b(c11370d, ((Double) obj).doubleValue(), z10);
                }
                if (obj instanceof Float) {
                    return m48136c(c11370d, ((Float) obj).floatValue(), z10);
                }
                if (obj instanceof Number) {
                    return m48141h(c11370d, ((Number) obj).longValue(), z10);
                }
                if (obj instanceof Boolean) {
                    return m48142i(c11370d, ((Boolean) obj).booleanValue(), z10);
                }
                if (!(obj instanceof byte[])) {
                    InterfaceC11371e<?> interfaceC11371e = this.f45937b.get(obj.getClass());
                    if (interfaceC11371e != null) {
                        return m48144l(interfaceC11371e, c11370d, obj, z10);
                    }
                    InterfaceC11373g<?> interfaceC11373g = this.f45938c.get(obj.getClass());
                    if (interfaceC11373g != null) {
                        return m48145m(interfaceC11373g, c11370d, obj, z10);
                    }
                    if (obj instanceof InterfaceC12575c) {
                        return add(c11370d, ((InterfaceC12575c) obj).getNumber());
                    }
                    return obj instanceof Enum ? add(c11370d, ((Enum) obj).ordinal()) : m48144l(this.f45939d, c11370d, obj, z10);
                }
                byte[] bArr = (byte[]) obj;
                if (!z10 || bArr.length != 0) {
                    m48147q((m48134p(c11370d) << 3) | 2);
                    m48147q(bArr.length);
                    this.f45936a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @Override // tf.InterfaceC11372f
    @NonNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C12578f add(@NonNull C11370d c11370d, int i10) {
        return m48139f(c11370d, i10, true);
    }

    /* JADX INFO: renamed from: f */
    public C12578f m48139f(@NonNull C11370d c11370d, int i10, boolean z10) throws IOException {
        if (!z10 || i10 != 0) {
            InterfaceC12576d interfaceC12576dM48133o = m48133o(c11370d);
            int i11 = a.f45941a[interfaceC12576dM48133o.intEncoding().ordinal()];
            if (i11 == 1) {
                m48147q(interfaceC12576dM48133o.tag() << 3);
                m48147q(i10);
                return this;
            }
            if (i11 == 2) {
                m48147q(interfaceC12576dM48133o.tag() << 3);
                m48147q((i10 << 1) ^ (i10 >> 31));
                return this;
            }
            if (i11 == 3) {
                m48147q((interfaceC12576dM48133o.tag() << 3) | 5);
                this.f45936a.write(m48132j(4).putInt(i10).array());
                return this;
            }
        }
        return this;
    }

    @Override // tf.InterfaceC11372f
    @NonNull
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C12578f add(@NonNull C11370d c11370d, long j10) {
        return m48141h(c11370d, j10, true);
    }

    /* JADX INFO: renamed from: h */
    public C12578f m48141h(@NonNull C11370d c11370d, long j10, boolean z10) throws IOException {
        if (!z10 || j10 != 0) {
            InterfaceC12576d interfaceC12576dM48133o = m48133o(c11370d);
            int i10 = a.f45941a[interfaceC12576dM48133o.intEncoding().ordinal()];
            if (i10 == 1) {
                m48147q(interfaceC12576dM48133o.tag() << 3);
                m48148r(j10);
                return this;
            }
            if (i10 == 2) {
                m48147q(interfaceC12576dM48133o.tag() << 3);
                m48148r((j10 >> 63) ^ (j10 << 1));
                return this;
            }
            if (i10 == 3) {
                m48147q((interfaceC12576dM48133o.tag() << 3) | 1);
                this.f45936a.write(m48132j(8).putLong(j10).array());
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C12578f m48142i(@NonNull C11370d c11370d, boolean z10, boolean z11) {
        return m48139f(c11370d, z10 ? 1 : 0, z11);
    }

    /* JADX INFO: renamed from: k */
    public final <T> long m48143k(InterfaceC11371e<T> interfaceC11371e, T t8) throws IOException {
        C12574b c12574b = new C12574b();
        try {
            OutputStream outputStream = this.f45936a;
            this.f45936a = c12574b;
            try {
                interfaceC11371e.encode(t8, this);
                this.f45936a = outputStream;
                long jM48130a = c12574b.m48130a();
                c12574b.close();
                return jM48130a;
            } catch (Throwable th2) {
                this.f45936a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c12574b.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: l */
    public final <T> C12578f m48144l(InterfaceC11371e<T> interfaceC11371e, C11370d c11370d, T t8, boolean z10) throws IOException {
        long jM48143k = m48143k(interfaceC11371e, t8);
        if (z10 && jM48143k == 0) {
            return this;
        }
        m48147q((m48134p(c11370d) << 3) | 2);
        m48148r(jM48143k);
        interfaceC11371e.encode(t8, this);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final <T> C12578f m48145m(InterfaceC11373g<T> interfaceC11373g, C11370d c11370d, T t8, boolean z10) {
        this.f45940e.m48157b(c11370d, z10);
        interfaceC11373g.encode(t8, this.f45940e);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public C12578f m48146n(Object obj) {
        if (obj == null) {
            return this;
        }
        InterfaceC11371e<?> interfaceC11371e = this.f45937b.get(obj.getClass());
        if (interfaceC11371e != null) {
            interfaceC11371e.encode(obj, this);
            return this;
        }
        throw new C11369c("No encoder for " + obj.getClass());
    }

    /* JADX INFO: renamed from: q */
    public final void m48147q(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.f45936a.write((i10 & 127) | Barcode.FORMAT_ITF);
            i10 >>>= 7;
        }
        this.f45936a.write(i10 & 127);
    }

    /* JADX INFO: renamed from: r */
    public final void m48148r(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.f45936a.write((((int) j10) & 127) | Barcode.FORMAT_ITF);
            j10 >>>= 7;
        }
        this.f45936a.write(((int) j10) & 127);
    }

    @Override // tf.InterfaceC11372f
    @NonNull
    public InterfaceC11372f add(@NonNull C11370d c11370d, Object obj) {
        return m48137d(c11370d, obj, true);
    }
}
