package re;

import cf.C1588a0;
import cf.C1602f0;
import cf.C1610j0;
import cf.C1612k0;
import cf.EnumC1604g0;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.C2768b0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ye.AbstractC13217j;
import ye.C13206d0;
import ye.C13218j0;
import ye.C13222l0;
import ye.C13233r;
import ye.C13236s0;
import ye.C13240w;

/* JADX INFO: renamed from: re.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C10701p {

    /* JADX INFO: renamed from: a */
    public final C1610j0 f39713a;

    /* JADX INFO: renamed from: b */
    public final List<c> f39714b;

    /* JADX INFO: renamed from: c */
    public final C13233r f39715c;

    /* JADX INFO: renamed from: re.p$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39716a;

        static {
            int[] iArr = new int[EnumC1604g0.values().length];
            f39716a = iArr;
            try {
                iArr[EnumC1604g0.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39716a[EnumC1604g0.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39716a[EnumC1604g0.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: re.p$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<a> f39717a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public GeneralSecurityException f39718b = null;

        /* JADX INFO: renamed from: c */
        public C13233r f39719c = C13233r.f48492b;

        /* JADX INFO: renamed from: d */
        public boolean f39720d = false;

        /* JADX INFO: renamed from: re.p$b$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public boolean f39721a;

            /* JADX INFO: renamed from: b */
            public C10699n f39722b;

            /* JADX INFO: renamed from: c */
            public final AbstractC10697l f39723c;

            /* JADX INFO: renamed from: d */
            public final AbstractC10709x f39724d;

            /* JADX INFO: renamed from: e */
            public C14210b f39725e;

            /* JADX INFO: renamed from: f */
            public b f39726f;

            public /* synthetic */ a(AbstractC10709x abstractC10709x, a aVar) {
                this(abstractC10709x);
            }

            /* JADX INFO: renamed from: i */
            public a m42179i() {
                b bVar = this.f39726f;
                if (bVar != null) {
                    bVar.m42170e();
                }
                this.f39721a = true;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public a m42180j() {
                this.f39725e = C14210b.m42184e();
                return this;
            }

            public a(AbstractC10709x abstractC10709x) {
                this.f39722b = C10699n.f39707b;
                this.f39725e = null;
                this.f39726f = null;
                this.f39723c = null;
                this.f39724d = abstractC10709x;
            }
        }

        /* JADX INFO: renamed from: re.p$b$b, reason: collision with other inner class name */
        public static class C14210b {

            /* JADX INFO: renamed from: b */
            public static final C14210b f39727b = new C14210b();

            /* JADX INFO: renamed from: a */
            public final int f39728a = 0;

            /* JADX INFO: renamed from: e */
            public static C14210b m42184e() {
                return f39727b;
            }

            /* JADX INFO: renamed from: d */
            public final int m42185d() {
                return this.f39728a;
            }
        }

        /* JADX INFO: renamed from: d */
        public static void m42165d(List<a> list) throws GeneralSecurityException {
            for (int i10 = 0; i10 < list.size() - 1; i10++) {
                if (list.get(i10).f39725e == C14210b.f39727b && list.get(i10 + 1).f39725e != C14210b.f39727b) {
                    throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public static int m42166f(a aVar, Set<Integer> set) throws GeneralSecurityException {
            if (aVar.f39725e != null) {
                return aVar.f39725e == C14210b.f39727b ? m42167g(set) : aVar.f39725e.m42185d();
            }
            throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
        }

        /* JADX INFO: renamed from: g */
        public static int m42167g(Set<Integer> set) {
            int iM50631f = 0;
            while (true) {
                if (iM50631f != 0 && !set.contains(Integer.valueOf(iM50631f))) {
                    return iM50631f;
                }
                iM50631f = C13236s0.m50631f();
            }
        }

        /* JADX INFO: renamed from: b */
        public b m42168b(a aVar) {
            if (aVar.f39726f != null) {
                throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
            }
            if (aVar.f39721a) {
                m42170e();
            }
            aVar.f39726f = this;
            this.f39717a.add(aVar);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C10701p m42169c() throws GeneralSecurityException {
            c cVar;
            C1610j0.c cVarM42142f;
            if (this.f39718b != null) {
                throw new GeneralSecurityException("Cannot build keyset due to error in original", this.f39718b);
            }
            if (this.f39720d) {
                throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
            }
            this.f39720d = true;
            C1610j0.b bVarM8584i0 = C1610j0.m8584i0();
            ArrayList arrayList = new ArrayList(this.f39717a.size());
            m42165d(this.f39717a);
            HashSet hashSet = new HashSet();
            a aVar = null;
            Integer numValueOf = null;
            for (a aVar2 : this.f39717a) {
                if (aVar2.f39722b == null) {
                    throw new GeneralSecurityException("Key Status not set.");
                }
                int iM42166f = m42166f(aVar2, hashSet);
                if (hashSet.contains(Integer.valueOf(iM42166f))) {
                    throw new GeneralSecurityException("Id " + iM42166f + " is used twice in the keyset");
                }
                hashSet.add(Integer.valueOf(iM42166f));
                if (aVar2.f39723c != null) {
                    cVar = new c(aVar2.f39723c, aVar2.f39722b, iM42166f, aVar2.f39721a, null);
                    cVarM42142f = C10701p.m42142f(aVar2.f39723c, aVar2.f39722b, iM42166f);
                } else {
                    AbstractC10697l abstractC10697lM50649c = C13240w.m50646f().m50649c(aVar2.f39724d, aVar2.f39724d.mo19389a() ? Integer.valueOf(iM42166f) : null);
                    cVar = new c(abstractC10697lM50649c, aVar2.f39722b, iM42166f, aVar2.f39721a, null);
                    cVarM42142f = C10701p.m42142f(abstractC10697lM50649c, aVar2.f39722b, iM42166f);
                }
                bVarM8584i0.m8594D(cVarM42142f);
                if (aVar2.f39721a) {
                    if (numValueOf != null) {
                        throw new GeneralSecurityException("Two primaries were set");
                    }
                    numValueOf = Integer.valueOf(iM42166f);
                    if (aVar2.f39722b != C10699n.f39707b) {
                        throw new GeneralSecurityException("Primary key is not enabled");
                    }
                }
                arrayList.add(cVar);
            }
            if (numValueOf == null) {
                throw new GeneralSecurityException("No primary was set");
            }
            bVarM8584i0.m8595F(numValueOf.intValue());
            C1610j0 c1610j0Build = bVarM8584i0.build();
            C10701p.m42140d(c1610j0Build);
            return new C10701p(c1610j0Build, arrayList, this.f39719c, aVar);
        }

        /* JADX INFO: renamed from: e */
        public final void m42170e() {
            Iterator<a> it = this.f39717a.iterator();
            while (it.hasNext()) {
                it.next().f39721a = false;
            }
        }
    }

    /* JADX INFO: renamed from: re.p$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final AbstractC10697l f39729a;

        /* JADX INFO: renamed from: b */
        public final C10699n f39730b;

        /* JADX INFO: renamed from: c */
        public final int f39731c;

        /* JADX INFO: renamed from: d */
        public final boolean f39732d;

        public /* synthetic */ c(AbstractC10697l abstractC10697l, C10699n c10699n, int i10, boolean z10, a aVar) {
            this(abstractC10697l, c10699n, i10, z10);
        }

        /* JADX INFO: renamed from: a */
        public AbstractC10697l m42186a() {
            return this.f39729a;
        }

        public c(AbstractC10697l abstractC10697l, C10699n c10699n, int i10, boolean z10) {
            this.f39729a = abstractC10697l;
            this.f39730b = c10699n;
            this.f39731c = i10;
            this.f39732d = z10;
        }
    }

    public /* synthetic */ C10701p(C1610j0 c1610j0, List list, C13233r c13233r, a aVar) {
        this(c1610j0, list, c13233r);
    }

    /* JADX INFO: renamed from: A */
    public static C1610j0.c m42135A(int i10, EnumC1604g0 enumC1604g0, C13222l0 c13222l0) {
        return C1610j0.c.m8601j0().m8611D(C1602f0.m8507h0().m8515F(c13222l0.m50574f()).m8516G(c13222l0.m50575g()).m8514D(c13222l0.m50572d())).m8615J(enumC1604g0).m8613G(i10).m8614H(c13222l0.m50573e()).build();
    }

    /* JADX INFO: renamed from: B */
    public static C13222l0 m42136B(C1610j0.c cVar) {
        return C13222l0.m50569b(cVar.m8603e0().m8509f0(), cVar.m8603e0().m8510g0(), cVar.m8603e0().m8508e0(), cVar.m8605g0(), cVar.m8605g0() == EnumC1622p0.RAW ? null : Integer.valueOf(cVar.m8604f0()));
    }

    /* JADX INFO: renamed from: c */
    public static void m42139c(C1588a0 c1588a0) throws GeneralSecurityException {
        if (c1588a0 == null || c1588a0.m8373e0().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m42140d(C1610j0 c1610j0) throws GeneralSecurityException {
        if (c1610j0 == null || c1610j0.m8590f0() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m42141e(C1610j0 c1610j0) throws GeneralSecurityException {
        for (C1610j0.c cVar : c1610j0.m8591g0()) {
            if (cVar.m8603e0().m8508e0() == C1602f0.c.UNKNOWN_KEYMATERIAL || cVar.m8603e0().m8508e0() == C1602f0.c.SYMMETRIC || cVar.m8603e0().m8508e0() == C1602f0.c.ASYMMETRIC_PRIVATE) {
                throw new GeneralSecurityException(String.format("keyset contains key material of type %s for type url %s", cVar.m8603e0().m8508e0().name(), cVar.m8603e0().m8509f0()));
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static C1610j0.c m42142f(AbstractC10697l abstractC10697l, C10699n c10699n, int i10) throws GeneralSecurityException {
        C13222l0 c13222l0 = (C13222l0) C13206d0.m50412c().m50423n(abstractC10697l, C13222l0.class, C10695j.m42114a());
        Integer numM50571c = c13222l0.m50571c();
        if (numM50571c == null || numM50571c.intValue() == i10) {
            return m42135A(i10, m42155x(c10699n), c13222l0);
        }
        throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
    }

    /* JADX INFO: renamed from: g */
    public static C1610j0 m42143g(C1588a0 c1588a0, InterfaceC10677a interfaceC10677a, byte[] bArr) throws GeneralSecurityException {
        try {
            C1610j0 c1610j0M8586k0 = C1610j0.m8586k0(interfaceC10677a.mo24132b(c1588a0.m8373e0().m13926v(), bArr), C2809p.m14392b());
            m42140d(c1610j0M8586k0);
            return c1610j0M8586k0;
        } catch (C2768b0 unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    /* JADX INFO: renamed from: h */
    public static C1588a0 m42144h(C1610j0 c1610j0, InterfaceC10677a interfaceC10677a, byte[] bArr) {
        return C1588a0.m8370f0().m8377F(AbstractC2785h.m13912e(interfaceC10677a.mo24131a(c1610j0.m13732n(), bArr))).m8378G(C10694i0.m42110b(c1610j0)).build();
    }

    /* JADX INFO: renamed from: i */
    public static final C10701p m42145i(C1610j0 c1610j0) throws GeneralSecurityException {
        m42140d(c1610j0);
        return new C10701p(c1610j0, m42149m(c1610j0));
    }

    /* JADX INFO: renamed from: j */
    public static b.a m42146j(AbstractC10709x abstractC10709x) {
        return new b.a(abstractC10709x, null);
    }

    /* JADX INFO: renamed from: k */
    public static final C10701p m42147k(C10700o c10700o) {
        return m42148l(c10700o.m42134d());
    }

    /* JADX INFO: renamed from: l */
    public static final C10701p m42148l(AbstractC10709x abstractC10709x) {
        return m42150s().m42168b(m42146j(abstractC10709x).m42180j().m42179i()).m42169c();
    }

    /* JADX INFO: renamed from: m */
    public static List<c> m42149m(C1610j0 c1610j0) {
        ArrayList arrayList = new ArrayList(c1610j0.m8590f0());
        for (C1610j0.c cVar : c1610j0.m8591g0()) {
            int iM8604f0 = cVar.m8604f0();
            try {
                arrayList.add(new c(m42156z(cVar), m42151t(cVar.m8606h0()), iM8604f0, iM8604f0 == c1610j0.m8592h0(), null));
            } catch (GeneralSecurityException unused) {
                arrayList.add(null);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: s */
    public static b m42150s() {
        return new b();
    }

    /* JADX INFO: renamed from: t */
    public static C10699n m42151t(EnumC1604g0 enumC1604g0) throws GeneralSecurityException {
        int i10 = a.f39716a[enumC1604g0.ordinal()];
        if (i10 == 1) {
            return C10699n.f39707b;
        }
        if (i10 == 2) {
            return C10699n.f39708c;
        }
        if (i10 == 3) {
            return C10699n.f39709d;
        }
        throw new GeneralSecurityException("Unknown key status");
    }

    @Deprecated
    /* JADX INFO: renamed from: u */
    public static final C10701p m42152u(InterfaceC10703r interfaceC10703r) throws GeneralSecurityException {
        try {
            return m42153v(interfaceC10703r.read().m13732n());
        } catch (C2768b0 unused) {
            throw new GeneralSecurityException("invalid keyset");
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: v */
    public static final C10701p m42153v(byte[] bArr) throws GeneralSecurityException {
        try {
            C1610j0 c1610j0M8586k0 = C1610j0.m8586k0(bArr, C2809p.m14392b());
            m42141e(c1610j0M8586k0);
            return m42145i(c1610j0M8586k0);
        } catch (C2768b0 unused) {
            throw new GeneralSecurityException("invalid keyset");
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: w */
    public static final C10701p m42154w(InterfaceC10703r interfaceC10703r, InterfaceC10677a interfaceC10677a, byte[] bArr) throws GeneralSecurityException {
        C1588a0 c1588a0Mo42089a = interfaceC10703r.mo42089a();
        m42139c(c1588a0Mo42089a);
        return m42145i(m42143g(c1588a0Mo42089a, interfaceC10677a, bArr));
    }

    /* JADX INFO: renamed from: x */
    public static EnumC1604g0 m42155x(C10699n c10699n) {
        if (C10699n.f39707b.equals(c10699n)) {
            return EnumC1604g0.ENABLED;
        }
        if (C10699n.f39708c.equals(c10699n)) {
            return EnumC1604g0.DISABLED;
        }
        if (C10699n.f39709d.equals(c10699n)) {
            return EnumC1604g0.DESTROYED;
        }
        throw new IllegalStateException("Unknown key status");
    }

    /* JADX INFO: renamed from: z */
    public static AbstractC10697l m42156z(C1610j0.c cVar) {
        return C13206d0.m50412c().m50416g(m42136B(cVar), C10695j.m42114a());
    }

    @Deprecated
    /* JADX INFO: renamed from: C */
    public void m42157C(InterfaceC10704s interfaceC10704s, InterfaceC10677a interfaceC10677a, byte[] bArr) {
        interfaceC10704s.mo42097b(m42144h(this.f39713a, interfaceC10677a, bArr));
    }

    /* JADX INFO: renamed from: n */
    public C1610j0 m42158n() {
        return this.f39713a;
    }

    @Deprecated
    /* JADX INFO: renamed from: o */
    public C1612k0 m42159o() {
        return C10694i0.m42110b(this.f39713a);
    }

    @Deprecated
    /* JADX INFO: renamed from: p */
    public <P> P m42160p(Class<P> cls) {
        return (P) m42161q(C10682c0.m42098a(), cls);
    }

    /* JADX INFO: renamed from: q */
    public <P> P m42161q(AbstractC10685e abstractC10685e, Class<P> cls) throws GeneralSecurityException {
        if (!(abstractC10685e instanceof AbstractC13217j)) {
            throw new GeneralSecurityException("Currently only subclasses of InternalConfiguration are accepted");
        }
        AbstractC13217j abstractC13217j = (AbstractC13217j) abstractC10685e;
        Class<?> clsMo50529a = abstractC13217j.mo50529a(cls);
        if (clsMo50529a != null) {
            return (P) m42162r(abstractC13217j, cls, clsMo50529a);
        }
        throw new GeneralSecurityException("No wrapper found for " + cls.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final <B, P> P m42162r(AbstractC13217j abstractC13217j, Class<P> cls, Class<B> cls2) throws GeneralSecurityException {
        C10694i0.m42113e(this.f39713a);
        C13218j0.b bVarM50533i = C13218j0.m50533i(cls2);
        bVarM50533i.m50546e(this.f39715c);
        for (int i10 = 0; i10 < m42163y(); i10++) {
            C1610j0.c cVarM8589e0 = this.f39713a.m8589e0(i10);
            if (cVarM8589e0.m8606h0().equals(EnumC1604g0.ENABLED)) {
                c cVar = this.f39714b.get(i10);
                if (cVar == null) {
                    throw new GeneralSecurityException("Key parsing of key with index " + i10 + " and type_url " + cVarM8589e0.m8603e0().m8509f0() + " failed, unable to get primitive");
                }
                AbstractC10697l abstractC10697lM42186a = cVar.m42186a();
                try {
                    Object objMo50530b = abstractC13217j.mo50530b(abstractC10697lM42186a, cls2);
                    if (cVarM8589e0.m8604f0() == this.f39713a.m8592h0()) {
                        bVarM50533i.m50544c(objMo50530b, abstractC10697lM42186a, cVarM8589e0);
                    } else {
                        bVarM50533i.m50543b(objMo50530b, abstractC10697lM42186a, cVarM8589e0);
                    }
                } catch (GeneralSecurityException e10) {
                    throw new GeneralSecurityException("Unable to get primitive " + cls2 + " for key of type " + cVarM8589e0.m8603e0().m8509f0() + ", see https://developers.google.com/tink/faq/registration_errors", e10);
                }
            }
        }
        return (P) abstractC13217j.mo50531c(bVarM50533i.m50545d(), cls);
    }

    public String toString() {
        return m42159o().toString();
    }

    /* JADX INFO: renamed from: y */
    public int m42163y() {
        return this.f39714b.size();
    }

    public C10701p(C1610j0 c1610j0, List<c> list) {
        this.f39713a = c1610j0;
        this.f39714b = list;
        this.f39715c = C13233r.f48492b;
    }

    public C10701p(C1610j0 c1610j0, List<c> list, C13233r c13233r) {
        this.f39713a = c1610j0;
        this.f39714b = list;
        this.f39715c = c13233r;
    }
}
