package p297n0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p144g0.C5555r1;

/* JADX INFO: renamed from: n0.h4 */
/* JADX INFO: loaded from: classes.dex */
public final class C8486h4 {

    /* JADX INFO: renamed from: a */
    public final String f32434a;

    /* JADX INFO: renamed from: b */
    public final Map<String, b> f32435b = new LinkedHashMap();

    /* JADX INFO: renamed from: n0.h4$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo34778a(b bVar);
    }

    /* JADX INFO: renamed from: n0.h4$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C8523o3 f32436a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC8492i4<?> f32437b;

        /* JADX INFO: renamed from: c */
        public final AbstractC8548t3 f32438c;

        /* JADX INFO: renamed from: d */
        public final List<InterfaceC8498j4.b> f32439d;

        /* JADX INFO: renamed from: e */
        public boolean f32440e = false;

        /* JADX INFO: renamed from: f */
        public boolean f32441f = false;

        public b(C8523o3 c8523o3, InterfaceC8492i4<?> interfaceC8492i4, AbstractC8548t3 abstractC8548t3, List<InterfaceC8498j4.b> list) {
            this.f32436a = c8523o3;
            this.f32437b = interfaceC8492i4;
            this.f32438c = abstractC8548t3;
            this.f32439d = list;
        }

        /* JADX INFO: renamed from: a */
        public boolean m34887a() {
            return this.f32441f;
        }

        /* JADX INFO: renamed from: b */
        public boolean m34888b() {
            return this.f32440e;
        }

        /* JADX INFO: renamed from: c */
        public List<InterfaceC8498j4.b> m34889c() {
            return this.f32439d;
        }

        /* JADX INFO: renamed from: d */
        public C8523o3 m34890d() {
            return this.f32436a;
        }

        /* JADX INFO: renamed from: e */
        public AbstractC8548t3 m34891e() {
            return this.f32438c;
        }

        /* JADX INFO: renamed from: f */
        public InterfaceC8492i4<?> m34892f() {
            return this.f32437b;
        }

        /* JADX INFO: renamed from: g */
        public void m34893g(boolean z10) {
            this.f32441f = z10;
        }

        /* JADX INFO: renamed from: h */
        public void m34894h(boolean z10) {
            this.f32440e = z10;
        }

        public String toString() {
            return "UseCaseAttachInfo{mSessionConfig=" + this.f32436a + ", mUseCaseConfig=" + this.f32437b + ", mStreamSpec=" + this.f32438c + ", mCaptureTypes=" + this.f32439d + ", mAttached=" + this.f32440e + ", mActive=" + this.f32441f + '}';
        }
    }

    public C8486h4(String str) {
        this.f32434a = str;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m34866a(b bVar) {
        return bVar.m34887a() && bVar.m34888b();
    }

    /* JADX INFO: renamed from: e */
    public C8523o3.h m34870e() {
        C8523o3.h hVar = new C8523o3.h();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f32435b.entrySet()) {
            b value = entry.getValue();
            if (value.m34887a() && value.m34888b()) {
                String key = entry.getKey();
                hVar.m35072b(value.m34890d());
                arrayList.add(key);
            }
        }
        C5555r1.m25289a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.f32434a);
        return hVar;
    }

    /* JADX INFO: renamed from: f */
    public Collection<C8523o3> m34871f() {
        return Collections.unmodifiableCollection(m34877l(new a() { // from class: n0.d4
            @Override // p297n0.C8486h4.a
            /* JADX INFO: renamed from: a */
            public final boolean mo34778a(C8486h4.b bVar) {
                return C8486h4.m34866a(bVar);
            }
        }));
    }

    /* JADX INFO: renamed from: g */
    public C8523o3.h m34872g() {
        C8523o3.h hVar = new C8523o3.h();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f32435b.entrySet()) {
            b value = entry.getValue();
            if (value.m34888b()) {
                hVar.m35072b(value.m34890d());
                arrayList.add(entry.getKey());
            }
        }
        C5555r1.m25289a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.f32434a);
        return hVar;
    }

    /* JADX INFO: renamed from: h */
    public Collection<C8523o3> m34873h() {
        return Collections.unmodifiableCollection(m34877l(new a() { // from class: n0.f4
            @Override // p297n0.C8486h4.a
            /* JADX INFO: renamed from: a */
            public final boolean mo34778a(C8486h4.b bVar) {
                return bVar.m34888b();
            }
        }));
    }

    /* JADX INFO: renamed from: i */
    public Collection<InterfaceC8492i4<?>> m34874i() {
        return Collections.unmodifiableCollection(m34878m(new a() { // from class: n0.g4
            @Override // p297n0.C8486h4.a
            /* JADX INFO: renamed from: a */
            public final boolean mo34778a(C8486h4.b bVar) {
                return bVar.m34888b();
            }
        }));
    }

    /* JADX INFO: renamed from: j */
    public Collection<b> m34875j() {
        return Collections.unmodifiableCollection(m34879n(new a() { // from class: n0.e4
            @Override // p297n0.C8486h4.a
            /* JADX INFO: renamed from: a */
            public final boolean mo34778a(C8486h4.b bVar) {
                return bVar.m34888b();
            }
        }));
    }

    /* JADX INFO: renamed from: k */
    public final b m34876k(String str, C8523o3 c8523o3, InterfaceC8492i4<?> interfaceC8492i4, AbstractC8548t3 abstractC8548t3, List<InterfaceC8498j4.b> list) {
        b bVar = this.f32435b.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(c8523o3, interfaceC8492i4, abstractC8548t3, list);
        this.f32435b.put(str, bVar2);
        return bVar2;
    }

    /* JADX INFO: renamed from: l */
    public final Collection<C8523o3> m34877l(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f32435b.entrySet()) {
            if (aVar == null || aVar.mo34778a(entry.getValue())) {
                arrayList.add(entry.getValue().m34890d());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public final Collection<InterfaceC8492i4<?>> m34878m(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f32435b.entrySet()) {
            if (aVar == null || aVar.mo34778a(entry.getValue())) {
                arrayList.add(entry.getValue().m34892f());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public final Collection<b> m34879n(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f32435b.entrySet()) {
            if (aVar == null || aVar.mo34778a(entry.getValue())) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public boolean m34880o(String str) {
        if (this.f32435b.containsKey(str)) {
            return this.f32435b.get(str).m34888b();
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public void m34881p(String str) {
        this.f32435b.remove(str);
    }

    /* JADX INFO: renamed from: q */
    public void m34882q(String str, C8523o3 c8523o3, InterfaceC8492i4<?> interfaceC8492i4, AbstractC8548t3 abstractC8548t3, List<InterfaceC8498j4.b> list) {
        m34876k(str, c8523o3, interfaceC8492i4, abstractC8548t3, list).m34893g(true);
    }

    /* JADX INFO: renamed from: r */
    public void m34883r(String str, C8523o3 c8523o3, InterfaceC8492i4<?> interfaceC8492i4, AbstractC8548t3 abstractC8548t3, List<InterfaceC8498j4.b> list) {
        m34876k(str, c8523o3, interfaceC8492i4, abstractC8548t3, list).m34894h(true);
        m34886u(str, c8523o3, interfaceC8492i4, abstractC8548t3, list);
    }

    /* JADX INFO: renamed from: s */
    public void m34884s(String str) {
        if (this.f32435b.containsKey(str)) {
            b bVar = this.f32435b.get(str);
            bVar.m34894h(false);
            if (bVar.m34887a()) {
                return;
            }
            this.f32435b.remove(str);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m34885t(String str) {
        if (this.f32435b.containsKey(str)) {
            b bVar = this.f32435b.get(str);
            bVar.m34893g(false);
            if (bVar.m34888b()) {
                return;
            }
            this.f32435b.remove(str);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m34886u(String str, C8523o3 c8523o3, InterfaceC8492i4<?> interfaceC8492i4, AbstractC8548t3 abstractC8548t3, List<InterfaceC8498j4.b> list) {
        if (this.f32435b.containsKey(str)) {
            b bVar = new b(c8523o3, interfaceC8492i4, abstractC8548t3, list);
            b bVar2 = this.f32435b.get(str);
            bVar.m34894h(bVar2.m34888b());
            bVar.m34893g(bVar2.m34887a());
            this.f32435b.put(str, bVar);
        }
    }
}
