package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p */
/* JADX INFO: loaded from: classes2.dex */
public class C2809p {

    /* JADX INFO: renamed from: b */
    public static volatile C2809p f11029b;

    /* JADX INFO: renamed from: c */
    public static final C2809p f11030c = new C2809p(true);

    /* JADX INFO: renamed from: a */
    public final Map<a, AbstractC2832y.e<?, ?>> f11031a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Object f11032a;

        /* JADX INFO: renamed from: b */
        public final int f11033b;

        public a(Object obj, int i10) {
            this.f11032a = obj;
            this.f11033b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11032a == aVar.f11032a && this.f11033b == aVar.f11033b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f11032a) * 65535) + this.f11033b;
        }
    }

    public C2809p() {
        this.f11031a = new HashMap();
    }

    /* JADX INFO: renamed from: b */
    public static C2809p m14392b() {
        C2809p c2809pM14369a;
        if (C2772c1.f10895d) {
            return f11030c;
        }
        C2809p c2809p = f11029b;
        if (c2809p != null) {
            return c2809p;
        }
        synchronized (C2809p.class) {
            try {
                c2809pM14369a = f11029b;
                if (c2809pM14369a == null) {
                    c2809pM14369a = C2806o.m14369a();
                    f11029b = c2809pM14369a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2809pM14369a;
    }

    /* JADX INFO: renamed from: a */
    public <ContainingType extends InterfaceC2819s0> AbstractC2832y.e<ContainingType, ?> m14393a(ContainingType containingtype, int i10) {
        return (AbstractC2832y.e) this.f11031a.get(new a(containingtype, i10));
    }

    public C2809p(boolean z10) {
        this.f11031a = Collections.EMPTY_MAP;
    }
}
