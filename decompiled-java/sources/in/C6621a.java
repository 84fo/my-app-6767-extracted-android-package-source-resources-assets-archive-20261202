package in;

import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6236j;
import java.lang.Enum;
import java.util.Arrays;
import p225jn.C6898c;

/* JADX INFO: renamed from: in.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6621a<T extends Enum<T>> extends AbstractC6234h<T> {

    /* JADX INFO: renamed from: a */
    public final Class<T> f25441a;

    /* JADX INFO: renamed from: b */
    public final String[] f25442b;

    /* JADX INFO: renamed from: c */
    public final T[] f25443c;

    /* JADX INFO: renamed from: d */
    public final AbstractC6239m.b f25444d;

    /* JADX INFO: renamed from: e */
    public final boolean f25445e;

    /* JADX INFO: renamed from: f */
    public final T f25446f;

    public C6621a(Class<T> cls, T t8, boolean z10) {
        this.f25441a = cls;
        this.f25446f = t8;
        this.f25445e = z10;
        try {
            T[] enumConstants = cls.getEnumConstants();
            this.f25443c = enumConstants;
            this.f25442b = new String[enumConstants.length];
            int i10 = 0;
            while (true) {
                T[] tArr = this.f25443c;
                if (i10 >= tArr.length) {
                    this.f25444d = AbstractC6239m.b.m26977a(this.f25442b);
                    return;
                } else {
                    String strName = tArr[i10].name();
                    this.f25442b[i10] = C6898c.m28984n(strName, cls.getField(strName));
                    i10++;
                }
            }
        } catch (NoSuchFieldException e10) {
            throw new AssertionError("Missing field in " + cls.getName(), e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T extends Enum<T>> C6621a<T> m28027a(Class<T> cls) {
        return new C6621a<>(cls, null, false);
    }

    @Override // hn.AbstractC6234h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T fromJson(AbstractC6239m abstractC6239m) {
        int iMo26951K = abstractC6239m.mo26951K(this.f25444d);
        if (iMo26951K != -1) {
            return this.f25443c[iMo26951K];
        }
        String strM26974x = abstractC6239m.m26974x();
        if (this.f25445e) {
            if (abstractC6239m.mo26973w() == AbstractC6239m.c.STRING) {
                abstractC6239m.mo26955Q();
                return this.f25446f;
            }
            throw new C6236j("Expected a string but was " + abstractC6239m.mo26973w() + " at path " + strM26974x);
        }
        throw new C6236j("Expected one of " + Arrays.asList(this.f25442b) + " but was " + abstractC6239m.mo26972s() + " at path " + strM26974x);
    }

    @Override // hn.AbstractC6234h
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void toJson(AbstractC6246t abstractC6246t, T t8) {
        if (t8 == null) {
            throw new NullPointerException("value was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27001Q(this.f25442b[t8.ordinal()]);
    }

    /* JADX INFO: renamed from: d */
    public C6621a<T> m28030d(T t8) {
        return new C6621a<>(this.f25441a, t8, true);
    }

    public String toString() {
        return "EnumJsonAdapter(" + this.f25441a.getName() + ")";
    }
}
