package p118f1;

import android.util.Size;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p144g0.C5555r1;
import p160h1.AbstractC6082i;
import p297n0.InterfaceC8442a2;
import p297n0.InterfaceC8576z1;
import p353p0.C9823e;
import p518w0.C12393d;
import p549x2.C12778g;

/* JADX INFO: renamed from: f1.o */
/* JADX INFO: loaded from: classes.dex */
public class C4815o {

    /* JADX INFO: renamed from: a */
    public final Map<C4842x, AbstractC6082i> f19247a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public final TreeMap<Size, C4842x> f19248b = new TreeMap<>(new C9823e());

    /* JADX INFO: renamed from: c */
    public final AbstractC6082i f19249c;

    /* JADX INFO: renamed from: d */
    public final AbstractC6082i f19250d;

    public C4815o(InterfaceC8576z1 interfaceC8576z1, int i10) {
        for (C4842x c4842x : C4842x.m22992b()) {
            InterfaceC8442a2 interfaceC8442a2M22738e = m22738e(c4842x, interfaceC8576z1, i10);
            if (interfaceC8442a2M22738e != null) {
                C5555r1.m25289a("CapabilitiesByQuality", "profiles = " + interfaceC8442a2M22738e);
                AbstractC6082i abstractC6082iM22741h = m22741h(interfaceC8442a2M22738e);
                if (abstractC6082iM22741h == null) {
                    C5555r1.m25300l("CapabilitiesByQuality", "EncoderProfiles of quality " + c4842x + " has no video validated profiles.");
                } else {
                    this.f19248b.put(abstractC6082iM22741h.mo26574k().m34711k(), c4842x);
                    this.f19247a.put(c4842x, abstractC6082iM22741h);
                }
            }
        }
        if (this.f19247a.isEmpty()) {
            C5555r1.m25291c("CapabilitiesByQuality", "No supported EncoderProfiles");
            this.f19250d = null;
            this.f19249c = null;
        } else {
            ArrayDeque arrayDeque = new ArrayDeque(this.f19247a.values());
            this.f19249c = (AbstractC6082i) arrayDeque.peekFirst();
            this.f19250d = (AbstractC6082i) arrayDeque.peekLast();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m22734a(C4842x c4842x) {
        C12778g.m48582b(C4842x.m22991a(c4842x), "Unknown quality: " + c4842x);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m22735b(InterfaceC8576z1 interfaceC8576z1, int i10) {
        return !new C4815o(interfaceC8576z1, i10).m22740g().isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public AbstractC6082i m22736c(Size size) {
        C4842x c4842xM22737d = m22737d(size);
        C5555r1.m25289a("CapabilitiesByQuality", "Using supported quality of " + c4842xM22737d + " for size " + size);
        if (c4842xM22737d == C4842x.f19465g) {
            return null;
        }
        AbstractC6082i abstractC6082iM22739f = m22739f(c4842xM22737d);
        if (abstractC6082iM22739f != null) {
            return abstractC6082iM22739f;
        }
        throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles for advertised quality.");
    }

    /* JADX INFO: renamed from: d */
    public C4842x m22737d(Size size) {
        C4842x c4842x = (C4842x) C12393d.m47849a(size, this.f19248b);
        return c4842x != null ? c4842x : C4842x.f19465g;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC8442a2 m22738e(C4842x c4842x, InterfaceC8576z1 interfaceC8576z1, int i10) {
        C12778g.m48590j(c4842x instanceof C4842x.b, "Currently only support ConstantQuality");
        return interfaceC8576z1.mo26584b(((C4842x.b) c4842x).m22994e(i10));
    }

    /* JADX INFO: renamed from: f */
    public AbstractC6082i m22739f(C4842x c4842x) {
        m22734a(c4842x);
        if (c4842x == C4842x.f19464f) {
            return this.f19249c;
        }
        return c4842x == C4842x.f19463e ? this.f19250d : this.f19247a.get(c4842x);
    }

    /* JADX INFO: renamed from: g */
    public List<C4842x> m22740g() {
        return new ArrayList(this.f19247a.keySet());
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC6082i m22741h(InterfaceC8442a2 interfaceC8442a2) {
        if (interfaceC8442a2.mo26570b().isEmpty()) {
            return null;
        }
        return AbstractC6082i.m26606i(interfaceC8442a2);
    }
}
