package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C2824u.b;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C2824u<T extends b<T>> {

    /* JADX INFO: renamed from: d */
    public static final C2824u<?> f11103d = new C2824u<>(true);

    /* JADX INFO: renamed from: a */
    public final C2793j1<T, Object> f11104a;

    /* JADX INFO: renamed from: b */
    public boolean f11105b;

    /* JADX INFO: renamed from: c */
    public boolean f11106c;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11107a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f11108b;

        static {
            int[] iArr = new int[C2820s1.b.values().length];
            f11108b = iArr;
            try {
                iArr[C2820s1.b.f11068c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11108b[C2820s1.b.f11069d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11108b[C2820s1.b.f11070e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11108b[C2820s1.b.f11071f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11108b[C2820s1.b.f11072g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11108b[C2820s1.b.f11073h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11108b[C2820s1.b.f11074i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11108b[C2820s1.b.f11075j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11108b[C2820s1.b.f11077l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11108b[C2820s1.b.f11078m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11108b[C2820s1.b.f11076k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11108b[C2820s1.b.f11079n.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11108b[C2820s1.b.f11080o.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11108b[C2820s1.b.f11082q.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11108b[C2820s1.b.f11083r.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f11108b[C2820s1.b.f11084s.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f11108b[C2820s1.b.f11085t.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f11108b[C2820s1.b.f11081p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[C2820s1.c.values().length];
            f11107a = iArr2;
            try {
                iArr2[C2820s1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f11107a[C2820s1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f11107a[C2820s1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f11107a[C2820s1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f11107a[C2820s1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f11107a[C2820s1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f11107a[C2820s1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f11107a[C2820s1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f11107a[C2820s1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u$b */
    public interface b<T extends b<T>> extends Comparable<T> {
        /* JADX INFO: renamed from: f */
        boolean mo14565f();

        /* JADX INFO: renamed from: g */
        C2820s1.b mo14566g();

        int getNumber();

        /* JADX INFO: renamed from: i */
        InterfaceC2819s0.a mo14567i(InterfaceC2819s0.a aVar, InterfaceC2819s0 interfaceC2819s0);

        /* JADX INFO: renamed from: j */
        C2820s1.c mo14568j();

        /* JADX INFO: renamed from: l */
        boolean mo14569l();
    }

    public C2824u() {
        this.f11104a = C2793j1.m14090r();
    }

    /* JADX INFO: renamed from: c */
    public static Object m14540c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    public static int m14541d(C2820s1.b bVar, int i10, Object obj) {
        int iM14132U = AbstractC2794k.m14132U(i10);
        if (bVar == C2820s1.b.f11077l) {
            iM14132U *= 2;
        }
        return iM14132U + m14542e(bVar, obj);
    }

    /* JADX INFO: renamed from: e */
    public static int m14542e(C2820s1.b bVar, Object obj) {
        switch (a.f11108b[bVar.ordinal()]) {
            case 1:
                return AbstractC2794k.m14149j(((Double) obj).doubleValue());
            case 2:
                return AbstractC2794k.m14157r(((Float) obj).floatValue());
            case 3:
                return AbstractC2794k.m14164y(((Long) obj).longValue());
            case 4:
                return AbstractC2794k.m14136Y(((Long) obj).longValue());
            case 5:
                return AbstractC2794k.m14162w(((Integer) obj).intValue());
            case 6:
                return AbstractC2794k.m14155p(((Long) obj).longValue());
            case 7:
                return AbstractC2794k.m14153n(((Integer) obj).intValue());
            case 8:
                return AbstractC2794k.m14141e(((Boolean) obj).booleanValue());
            case 9:
                return AbstractC2794k.m14159t((InterfaceC2819s0) obj);
            case 10:
                return obj instanceof C2774d0 ? AbstractC2794k.m14113B((C2774d0) obj) : AbstractC2794k.m14118G((InterfaceC2819s0) obj);
            case 11:
                return obj instanceof AbstractC2785h ? AbstractC2794k.m14147h((AbstractC2785h) obj) : AbstractC2794k.m14131T((String) obj);
            case 12:
                return obj instanceof AbstractC2785h ? AbstractC2794k.m14147h((AbstractC2785h) obj) : AbstractC2794k.m14143f((byte[]) obj);
            case 13:
                return AbstractC2794k.m14134W(((Integer) obj).intValue());
            case 14:
                return AbstractC2794k.m14123L(((Integer) obj).intValue());
            case 15:
                return AbstractC2794k.m14125N(((Long) obj).longValue());
            case 16:
                return AbstractC2794k.m14127P(((Integer) obj).intValue());
            case 17:
                return AbstractC2794k.m14129R(((Long) obj).longValue());
            case MlKitException.UNSUPPORTED /* 18 */:
                return obj instanceof C2765a0.c ? AbstractC2794k.m14151l(((C2765a0.c) obj).getNumber()) : AbstractC2794k.m14151l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m14543f(b<?> bVar, Object obj) {
        C2820s1.b bVarMo14566g = bVar.mo14566g();
        int number = bVar.getNumber();
        if (!bVar.mo14565f()) {
            return m14541d(bVarMo14566g, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!bVar.mo14569l()) {
            int iM14541d = 0;
            while (i10 < size) {
                iM14541d += m14541d(bVarMo14566g, number, list.get(i10));
                i10++;
            }
            return iM14541d;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iM14542e = 0;
        while (i10 < size) {
            iM14542e += m14542e(bVarMo14566g, list.get(i10));
            i10++;
        }
        return AbstractC2794k.m14132U(number) + iM14542e + AbstractC2794k.m14134W(iM14542e);
    }

    /* JADX INFO: renamed from: h */
    public static <T extends b<T>> C2824u<T> m14544h() {
        return (C2824u<T>) f11103d;
    }

    /* JADX INFO: renamed from: p */
    public static <T extends b<T>> boolean m14545p(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.mo14568j() != C2820s1.c.MESSAGE) {
            return true;
        }
        if (!key.mo14565f()) {
            return m14546q(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!m14546q(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m14546q(Object obj) {
        if (obj instanceof InterfaceC2822t0) {
            return ((InterfaceC2822t0) obj).isInitialized();
        }
        if (obj instanceof C2774d0) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: renamed from: r */
    public static boolean m14547r(C2820s1.b bVar, Object obj) {
        C2765a0.m13736a(obj);
        switch (a.f11107a[bVar.m14539a().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof AbstractC2785h) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof C2765a0.c);
            case 9:
                return (obj instanceof InterfaceC2819s0) || (obj instanceof C2774d0);
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: w */
    public static <T extends b<T>> C2824u<T> m14548w() {
        return new C2824u<>();
    }

    /* JADX INFO: renamed from: a */
    public void m14549a(T t8, Object obj) {
        List arrayList;
        if (!t8.mo14565f()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m14564y(t8, obj);
        Object objM14552i = m14552i(t8);
        if (objM14552i == null) {
            arrayList = new ArrayList();
            this.f11104a.m14102s(t8, arrayList);
        } else {
            arrayList = (List) objM14552i;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2824u<T> clone() {
        C2824u<T> c2824uM14548w = m14548w();
        int iM14096k = this.f11104a.m14096k();
        for (int i10 = 0; i10 < iM14096k; i10++) {
            Map.Entry<K, Object> entryM14095j = this.f11104a.m14095j(i10);
            c2824uM14548w.m14563x((b) entryM14095j.getKey(), entryM14095j.getValue());
        }
        Iterator it = this.f11104a.m14098m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c2824uM14548w.m14563x((b) entry.getKey(), entry.getValue());
        }
        c2824uM14548w.f11106c = this.f11106c;
        return c2824uM14548w;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2824u) {
            return this.f11104a.equals(((C2824u) obj).f11104a);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public Iterator<Map.Entry<T, Object>> m14551g() {
        if (m14556m()) {
            return Collections.emptyIterator();
        }
        return this.f11106c ? new C2774d0.c(this.f11104a.m14093h().iterator()) : this.f11104a.m14093h().iterator();
    }

    public int hashCode() {
        return this.f11104a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Object m14552i(T t8) {
        Object obj = this.f11104a.get(t8);
        return obj instanceof C2774d0 ? ((C2774d0) obj).m13776f() : obj;
    }

    /* JADX INFO: renamed from: j */
    public int m14553j() {
        int iM14096k = this.f11104a.m14096k();
        int iM14554k = 0;
        for (int i10 = 0; i10 < iM14096k; i10++) {
            iM14554k += m14554k(this.f11104a.m14095j(i10));
        }
        Iterator it = this.f11104a.m14098m().iterator();
        while (it.hasNext()) {
            iM14554k += m14554k((Map.Entry) it.next());
        }
        return iM14554k;
    }

    /* JADX INFO: renamed from: k */
    public final int m14554k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.mo14568j() != C2820s1.c.MESSAGE || key.mo14565f() || key.mo14569l()) {
            return m14543f(key, value);
        }
        return value instanceof C2774d0 ? AbstractC2794k.m14165z(entry.getKey().getNumber(), (C2774d0) value) : AbstractC2794k.m14115D(entry.getKey().getNumber(), (InterfaceC2819s0) value);
    }

    /* JADX INFO: renamed from: l */
    public int m14555l() {
        int iM14096k = this.f11104a.m14096k();
        int iM14543f = 0;
        for (int i10 = 0; i10 < iM14096k; i10++) {
            Map.Entry<K, Object> entryM14095j = this.f11104a.m14095j(i10);
            iM14543f += m14543f((b) entryM14095j.getKey(), entryM14095j.getValue());
        }
        Iterator it = this.f11104a.m14098m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM14543f += m14543f((b) entry.getKey(), entry.getValue());
        }
        return iM14543f;
    }

    /* JADX INFO: renamed from: m */
    public boolean m14556m() {
        return this.f11104a.isEmpty();
    }

    /* JADX INFO: renamed from: n */
    public boolean m14557n() {
        return this.f11105b;
    }

    /* JADX INFO: renamed from: o */
    public boolean m14558o() {
        int iM14096k = this.f11104a.m14096k();
        for (int i10 = 0; i10 < iM14096k; i10++) {
            if (!m14545p(this.f11104a.m14095j(i10))) {
                return false;
            }
        }
        Iterator it = this.f11104a.m14098m().iterator();
        while (it.hasNext()) {
            if (!m14545p((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public Iterator<Map.Entry<T, Object>> m14559s() {
        if (m14556m()) {
            return Collections.emptyIterator();
        }
        return this.f11106c ? new C2774d0.c(this.f11104a.entrySet().iterator()) : this.f11104a.entrySet().iterator();
    }

    /* JADX INFO: renamed from: t */
    public void m14560t() {
        if (this.f11105b) {
            return;
        }
        int iM14096k = this.f11104a.m14096k();
        for (int i10 = 0; i10 < iM14096k; i10++) {
            Map.Entry<K, Object> entryM14095j = this.f11104a.m14095j(i10);
            if (entryM14095j.getValue() instanceof AbstractC2832y) {
                ((AbstractC2832y) entryM14095j.getValue()).m14682I();
            }
        }
        this.f11104a.mo14101p();
        this.f11105b = true;
    }

    /* JADX INFO: renamed from: u */
    public void m14561u(C2824u<T> c2824u) {
        int iM14096k = c2824u.f11104a.m14096k();
        for (int i10 = 0; i10 < iM14096k; i10++) {
            m14562v(c2824u.f11104a.m14095j(i10));
        }
        Iterator it = c2824u.f11104a.m14098m().iterator();
        while (it.hasNext()) {
            m14562v((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m14562v(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z10 = value instanceof C2774d0;
        if (key.mo14565f()) {
            if (z10) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object objM14552i = m14552i(key);
            if (objM14552i == null) {
                objM14552i = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM14552i).add(m14540c(it.next()));
            }
            this.f11104a.m14102s(key, objM14552i);
            return;
        }
        if (key.mo14568j() != C2820s1.c.MESSAGE) {
            if (z10) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.f11104a.m14102s(key, m14540c(value));
            return;
        }
        Object objM14552i2 = m14552i(key);
        if (objM14552i2 == null) {
            this.f11104a.m14102s(key, m14540c(value));
            if (z10) {
                this.f11106c = true;
                return;
            }
            return;
        }
        if (z10) {
            value = ((C2774d0) value).m13776f();
        }
        this.f11104a.m14102s(key, key.mo14567i(((InterfaceC2819s0) objM14552i2).mo8351a(), (InterfaceC2819s0) value).build());
    }

    /* JADX INFO: renamed from: x */
    public void m14563x(T t8, Object obj) {
        if (!t8.mo14565f()) {
            m14564y(t8, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                m14564y(t8, obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof C2774d0) {
            this.f11106c = true;
        }
        this.f11104a.m14102s(t8, obj);
    }

    /* JADX INFO: renamed from: y */
    public final void m14564y(T t8, Object obj) {
        if (!m14547r(t8.mo14566g(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t8.getNumber()), t8.mo14566g().m14539a(), obj.getClass().getName()));
        }
    }

    public C2824u(boolean z10) {
        this(C2793j1.m14090r());
        m14560t();
    }

    public C2824u(C2793j1<T, Object> c2793j1) {
        this.f11104a = c2793j1;
        m14560t();
    }
}
