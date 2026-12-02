package p336og;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;
import ng.C8681a0;
import p272lg.AbstractC7542a0;
import p272lg.AbstractC7554l;
import p272lg.C7551i;
import p272lg.C7556n;
import p272lg.C7557o;
import p272lg.C7560r;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: renamed from: og.f */
/* JADX INFO: loaded from: classes2.dex */
public class C9676f extends AbstractC7542a0<AbstractC7554l> {

    /* JADX INFO: renamed from: a */
    public static final C9676f f36356a = new C9676f();

    /* JADX INFO: renamed from: og.f$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36357a;

        static {
            int[] iArr = new int[EnumC11376b.values().length];
            f36357a = iArr;
            try {
                iArr[EnumC11376b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36357a[EnumC11376b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36357a[EnumC11376b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36357a[EnumC11376b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36357a[EnumC11376b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36357a[EnumC11376b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private C9676f() {
    }

    /* JADX INFO: renamed from: b */
    private AbstractC7554l m38732b(C11375a c11375a, EnumC11376b enumC11376b) throws IOException {
        int i10 = a.f36357a[enumC11376b.ordinal()];
        if (i10 == 3) {
            return new C7560r(c11375a.mo38745N());
        }
        if (i10 == 4) {
            return new C7560r(new C8681a0(c11375a.mo38745N()));
        }
        if (i10 == 5) {
            return new C7560r(Boolean.valueOf(c11375a.mo38755w()));
        }
        if (i10 == 6) {
            c11375a.mo38744K();
            return C7556n.f28860a;
        }
        throw new IllegalStateException("Unexpected token: " + enumC11376b);
    }

    /* JADX INFO: renamed from: c */
    private AbstractC7554l m38733c(C11375a c11375a, EnumC11376b enumC11376b) throws IOException {
        int i10 = a.f36357a[enumC11376b.ordinal()];
        if (i10 == 1) {
            c11375a.mo38747b();
            return new C7551i();
        }
        if (i10 != 2) {
            return null;
        }
        c11375a.mo38748c();
        return new C7557o();
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC7554l read(C11375a c11375a) throws IOException {
        if (c11375a instanceof C9677g) {
            return ((C9677g) c11375a).m38760z0();
        }
        EnumC11376b enumC11376bMo38746Q = c11375a.mo38746Q();
        AbstractC7554l abstractC7554lM38733c = m38733c(c11375a, enumC11376bMo38746Q);
        if (abstractC7554lM38733c == null) {
            return m38732b(c11375a, enumC11376bMo38746Q);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c11375a.mo38754p()) {
                String strMo38739E = abstractC7554lM38733c instanceof C7557o ? c11375a.mo38739E() : null;
                EnumC11376b enumC11376bMo38746Q2 = c11375a.mo38746Q();
                AbstractC7554l abstractC7554lM38733c2 = m38733c(c11375a, enumC11376bMo38746Q2);
                boolean z10 = abstractC7554lM38733c2 != null;
                if (abstractC7554lM38733c2 == null) {
                    abstractC7554lM38733c2 = m38732b(c11375a, enumC11376bMo38746Q2);
                }
                if (abstractC7554lM38733c instanceof C7551i) {
                    ((C7551i) abstractC7554lM38733c).m31344w(abstractC7554lM38733c2);
                } else {
                    ((C7557o) abstractC7554lM38733c).m31365v(strMo38739E, abstractC7554lM38733c2);
                }
                if (z10) {
                    arrayDeque.addLast(abstractC7554lM38733c);
                    abstractC7554lM38733c = abstractC7554lM38733c2;
                }
            } else {
                if (abstractC7554lM38733c instanceof C7551i) {
                    c11375a.mo38749g();
                } else {
                    c11375a.mo38750h();
                }
                if (arrayDeque.isEmpty()) {
                    return abstractC7554lM38733c;
                }
                abstractC7554lM38733c = (AbstractC7554l) arrayDeque.removeLast();
            }
        }
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void write(C11377c c11377c, AbstractC7554l abstractC7554l) throws IOException {
        if (abstractC7554l == null || abstractC7554l.m31351n()) {
            c11377c.mo38775s();
            return;
        }
        if (abstractC7554l.m31353t()) {
            C7560r c7560rM31349h = abstractC7554l.m31349h();
            if (c7560rM31349h.m31373C()) {
                c11377c.mo38764T(c7560rM31349h.mo31341j());
                return;
            } else if (c7560rM31349h.m31372A()) {
                c11377c.mo38766b0(c7560rM31349h.mo31336b());
                return;
            } else {
                c11377c.mo38765Y(c7560rM31349h.mo31342l());
                return;
            }
        }
        if (abstractC7554l.m31350m()) {
            c11377c.mo38767d();
            Iterator<AbstractC7554l> it = abstractC7554l.m31347f().iterator();
            while (it.hasNext()) {
                write(c11377c, it.next());
            }
            c11377c.mo38772g();
            return;
        }
        if (!abstractC7554l.m31352q()) {
            throw new IllegalArgumentException("Couldn't write " + abstractC7554l.getClass());
        }
        c11377c.mo38769e();
        for (Map.Entry<String, AbstractC7554l> entry : abstractC7554l.m31348g().m31358D()) {
            c11377c.mo38774p(entry.getKey());
            write(c11377c, entry.getValue());
        }
        c11377c.mo38773h();
    }
}
