package p272lg;

import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import ng.C8712w;
import p336og.C9673c;
import p336og.C9684n;
import p336og.C9686p;
import p419rg.C10720d;
import sg.C10991a;

/* JADX INFO: renamed from: lg.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C7549g {

    /* JADX INFO: renamed from: a */
    public C8712w f28839a = C8712w.f33181g;

    /* JADX INFO: renamed from: b */
    public EnumC7564v f28840b = EnumC7564v.f28863a;

    /* JADX INFO: renamed from: c */
    public InterfaceC7546d f28841c = EnumC7545c.f28790a;

    /* JADX INFO: renamed from: d */
    public final Map<Type, InterfaceC7550h<?>> f28842d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC7544b0> f28843e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final List<InterfaceC7544b0> f28844f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public boolean f28845g = false;

    /* JADX INFO: renamed from: h */
    public String f28846h = C7548f.f28804B;

    /* JADX INFO: renamed from: i */
    public int f28847i = 2;

    /* JADX INFO: renamed from: j */
    public int f28848j = 2;

    /* JADX INFO: renamed from: k */
    public boolean f28849k = false;

    /* JADX INFO: renamed from: l */
    public boolean f28850l = false;

    /* JADX INFO: renamed from: m */
    public boolean f28851m = true;

    /* JADX INFO: renamed from: n */
    public C7547e f28852n = C7548f.f28803A;

    /* JADX INFO: renamed from: o */
    public boolean f28853o = false;

    /* JADX INFO: renamed from: p */
    public EnumC7566x f28854p = C7548f.f28808z;

    /* JADX INFO: renamed from: q */
    public boolean f28855q = true;

    /* JADX INFO: renamed from: r */
    public InterfaceC7568z f28856r = C7548f.f28806D;

    /* JADX INFO: renamed from: s */
    public InterfaceC7568z f28857s = C7548f.f28807E;

    /* JADX INFO: renamed from: t */
    public final ArrayDeque<InterfaceC7565w> f28858t = new ArrayDeque<>();

    /* JADX INFO: renamed from: a */
    public static void m31324a(String str, int i10, int i11, List<InterfaceC7544b0> list) {
        InterfaceC7544b0 interfaceC7544b0M38722b;
        InterfaceC7544b0 interfaceC7544b0M38722b2;
        boolean z10 = C10720d.f39741a;
        InterfaceC7544b0 interfaceC7544b0M38721a = null;
        if (str != null && !str.trim().isEmpty()) {
            interfaceC7544b0M38722b = C9673c.b.f36346b.m38722b(str);
            if (z10) {
                interfaceC7544b0M38721a = C10720d.f39743c.m38722b(str);
                interfaceC7544b0M38722b2 = C10720d.f39742b.m38722b(str);
            } else {
                interfaceC7544b0M38722b2 = null;
            }
        } else {
            if (i10 == 2 && i11 == 2) {
                return;
            }
            InterfaceC7544b0 interfaceC7544b0M38721a2 = C9673c.b.f36346b.m38721a(i10, i11);
            if (z10) {
                interfaceC7544b0M38721a = C10720d.f39743c.m38721a(i10, i11);
                InterfaceC7544b0 interfaceC7544b0M38721a3 = C10720d.f39742b.m38721a(i10, i11);
                interfaceC7544b0M38722b = interfaceC7544b0M38721a2;
                interfaceC7544b0M38722b2 = interfaceC7544b0M38721a3;
            } else {
                interfaceC7544b0M38722b = interfaceC7544b0M38721a2;
                interfaceC7544b0M38722b2 = null;
            }
        }
        list.add(interfaceC7544b0M38722b);
        if (z10) {
            list.add(interfaceC7544b0M38721a);
            list.add(interfaceC7544b0M38722b2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m31325c(Type type) {
        return type == Object.class;
    }

    /* JADX INFO: renamed from: b */
    public C7548f m31326b() {
        ArrayList arrayList = new ArrayList(this.f28843e.size() + this.f28844f.size() + 3);
        arrayList.addAll(this.f28843e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f28844f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        m31324a(this.f28846h, this.f28847i, this.f28848j, arrayList);
        return new C7548f(this.f28839a, this.f28841c, new HashMap(this.f28842d), this.f28845g, this.f28849k, this.f28853o, this.f28851m, this.f28852n, this.f28854p, this.f28850l, this.f28855q, this.f28840b, this.f28846h, this.f28847i, this.f28848j, new ArrayList(this.f28843e), new ArrayList(this.f28844f), arrayList, this.f28856r, this.f28857s, new ArrayList(this.f28858t));
    }

    /* JADX INFO: renamed from: d */
    public C7549g m31327d(Type type, Object obj) {
        Objects.requireNonNull(type);
        Objects.requireNonNull(obj);
        boolean z10 = obj instanceof InterfaceC7562t;
        if (!z10 && !(obj instanceof InterfaceC7553k) && !(obj instanceof InterfaceC7550h) && !(obj instanceof AbstractC7542a0)) {
            throw new IllegalArgumentException("Class " + obj.getClass().getName() + " does not implement any supported type adapter class or interface");
        }
        if (m31325c(type)) {
            throw new IllegalArgumentException("Cannot override built-in adapter for " + type);
        }
        if (obj instanceof InterfaceC7550h) {
            this.f28842d.put(type, (InterfaceC7550h) obj);
        }
        if (z10 || (obj instanceof InterfaceC7553k)) {
            this.f28843e.add(C9684n.m38806c(C10991a.m43299b(type), obj));
        }
        if (obj instanceof AbstractC7542a0) {
            this.f28843e.add(C9686p.m38811c(C10991a.m43299b(type), (AbstractC7542a0) obj));
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C7549g m31328e(InterfaceC7544b0 interfaceC7544b0) {
        Objects.requireNonNull(interfaceC7544b0);
        this.f28843e.add(interfaceC7544b0);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C7549g m31329f() {
        this.f28845g = true;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C7549g m31330g(EnumC7545c enumC7545c) {
        return m31331h(enumC7545c);
    }

    /* JADX INFO: renamed from: h */
    public C7549g m31331h(InterfaceC7546d interfaceC7546d) {
        Objects.requireNonNull(interfaceC7546d);
        this.f28841c = interfaceC7546d;
        return this;
    }
}
