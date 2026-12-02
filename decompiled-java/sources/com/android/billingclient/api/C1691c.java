package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.play_billing.AbstractC2450n0;
import com.google.android.gms.internal.play_billing.C2559x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p524w7.C12448g;
import p524w7.C12450g1;

/* JADX INFO: renamed from: com.android.billingclient.api.c */
/* JADX INFO: loaded from: classes.dex */
public class C1691c {

    /* JADX INFO: renamed from: a */
    public boolean f7373a;

    /* JADX INFO: renamed from: b */
    public String f7374b;

    /* JADX INFO: renamed from: c */
    public String f7375c;

    /* JADX INFO: renamed from: d */
    public c f7376d;

    /* JADX INFO: renamed from: e */
    public AbstractC2450n0 f7377e;

    /* JADX INFO: renamed from: f */
    public ArrayList f7378f;

    /* JADX INFO: renamed from: g */
    public boolean f7379g;

    /* JADX INFO: renamed from: com.android.billingclient.api.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f7380a;

        /* JADX INFO: renamed from: b */
        public String f7381b;

        /* JADX INFO: renamed from: c */
        public List f7382c;

        /* JADX INFO: renamed from: d */
        public boolean f7383d;

        /* JADX INFO: renamed from: e */
        public c.a f7384e;

        public /* synthetic */ a(C12450g1 c12450g1) {
            c.a aVarM9315a = c.m9315a();
            c.a.m9322b(aVarM9315a);
            this.f7384e = aVarM9315a;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C1691c m9301a() {
            List list = this.f7382c;
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            }
            List list2 = this.f7382c;
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (((b) it.next()) == null) {
                        throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                    }
                }
            }
            C1691c c1691c = new C1691c(null);
            c1691c.f7373a = !((b) this.f7382c.get(0)).m9307c().m9341g().isEmpty();
            c1691c.f7374b = this.f7380a;
            c1691c.f7375c = this.f7381b;
            c1691c.f7376d = this.f7384e.m9323a();
            c1691c.f7378f = new ArrayList();
            c1691c.f7379g = this.f7383d;
            List list3 = this.f7382c;
            c1691c.f7377e = list3 != null ? AbstractC2450n0.m11977i(list3) : AbstractC2450n0.m11978j();
            c1691c.getClass();
            return c1691c;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m9302b(@NonNull String str) {
            this.f7380a = str;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a m9303c(@NonNull String str) {
            this.f7381b = str;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public a m9304d(@NonNull List<b> list) {
            this.f7382c = new ArrayList(list);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.c$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C1693e f7385a;

        /* JADX INFO: renamed from: b */
        public final String f7386b;

        /* JADX INFO: renamed from: com.android.billingclient.api.c$b$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public C1693e f7387a;

            /* JADX INFO: renamed from: b */
            public String f7388b;

            public /* synthetic */ a(C12450g1 c12450g1) {
            }

            /* JADX INFO: renamed from: d */
            public static /* bridge */ /* synthetic */ C14006b m9309d(a aVar) {
                aVar.getClass();
                return null;
            }

            @NonNull
            /* JADX INFO: renamed from: a */
            public b m9312a() {
                C2559x.m12196c(this.f7387a, "ProductDetails is required for constructing ProductDetailsParams.");
                return new b(this, null);
            }

            @NonNull
            /* JADX INFO: renamed from: b */
            public a m9313b(@NonNull String str) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("offerToken can not be empty");
                }
                this.f7388b = str;
                return this;
            }

            @NonNull
            /* JADX INFO: renamed from: c */
            public a m9314c(@NonNull C1693e c1693e) {
                this.f7387a = c1693e;
                if (c1693e.m9336b() != null) {
                    c1693e.m9336b().getClass();
                    C1693e.b bVarM9336b = c1693e.m9336b();
                    if (bVarM9336b.m9345b() != null) {
                        this.f7388b = bVarM9336b.m9345b();
                    }
                }
                return this;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.c$b$b, reason: collision with other inner class name */
        public static class C14006b {
        }

        public /* synthetic */ b(a aVar, C12450g1 c12450g1) {
            this.f7385a = aVar.f7387a;
            this.f7386b = aVar.f7388b;
            a.m9309d(aVar);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public static a m9305b() {
            return new a(null);
        }

        /* JADX INFO: renamed from: a */
        public C14006b m9306a() {
            return null;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public final C1693e m9307c() {
            return this.f7385a;
        }

        /* JADX INFO: renamed from: d */
        public final String m9308d() {
            return this.f7386b;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.c$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public String f7389a;

        /* JADX INFO: renamed from: b */
        public String f7390b;

        /* JADX INFO: renamed from: c */
        public int f7391c = 0;

        /* JADX INFO: renamed from: com.android.billingclient.api.c$c$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public String f7392a;

            /* JADX INFO: renamed from: b */
            public String f7393b;

            /* JADX INFO: renamed from: c */
            public boolean f7394c;

            /* JADX INFO: renamed from: d */
            public int f7395d = 0;

            public /* synthetic */ a(C12450g1 c12450g1) {
            }

            /* JADX INFO: renamed from: b */
            public static /* synthetic */ a m9322b(a aVar) {
                aVar.f7394c = true;
                return aVar;
            }

            @NonNull
            /* JADX INFO: renamed from: a */
            public c m9323a() {
                boolean z10 = true;
                C12450g1 c12450g1 = null;
                if (TextUtils.isEmpty(this.f7392a) && TextUtils.isEmpty(null)) {
                    z10 = false;
                }
                boolean zIsEmpty = TextUtils.isEmpty(this.f7393b);
                if (z10 && !zIsEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (!this.f7394c && !z10 && zIsEmpty) {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
                c cVar = new c(c12450g1);
                cVar.f7389a = this.f7392a;
                cVar.f7391c = this.f7395d;
                cVar.f7390b = this.f7393b;
                return cVar;
            }
        }

        public /* synthetic */ c(C12450g1 c12450g1) {
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public static a m9315a() {
            return new a(null);
        }

        /* JADX INFO: renamed from: b */
        public final int m9319b() {
            return this.f7391c;
        }

        /* JADX INFO: renamed from: c */
        public final String m9320c() {
            return this.f7389a;
        }

        /* JADX INFO: renamed from: d */
        public final String m9321d() {
            return this.f7390b;
        }
    }

    public /* synthetic */ C1691c(C12450g1 c12450g1) {
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static a m9278b() {
        return new a(null);
    }

    /* JADX INFO: renamed from: a */
    public C12448g m9287a() {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public int m9288c() {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m9289d() {
        return this.f7376d.m9319b();
    }

    /* JADX INFO: renamed from: e */
    public long m9290e() {
        return 0L;
    }

    /* JADX INFO: renamed from: f */
    public final C1692d m9291f() {
        C1693e.b next;
        if (this.f7377e.isEmpty()) {
            return C1696h.f7486i;
        }
        b bVar = (b) this.f7377e.get(0);
        for (int i10 = 1; i10 < this.f7377e.size(); i10++) {
            b bVar2 = (b) this.f7377e.get(i10);
            if (!bVar2.m9307c().m9339e().equals(bVar.m9307c().m9339e()) && !bVar2.m9307c().m9339e().equals("play_pass_subs")) {
                return C1696h.m9395a(5, "All products should have same ProductType.");
            }
        }
        String strM9341g = bVar.m9307c().m9341g();
        HashMap map = new HashMap();
        HashSet<String> hashSet = new HashSet();
        AbstractC2450n0 abstractC2450n0 = this.f7377e;
        int size = abstractC2450n0.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar3 = (b) abstractC2450n0.get(i11);
            bVar3.m9306a();
            if (bVar3.m9307c().m9340f() != null && bVar3.m9308d() == null) {
                return C1696h.m9395a(5, String.format("offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: %s", bVar3.m9307c().m9338d()));
            }
            if (map.containsKey(bVar3.m9307c().m9338d())) {
                return C1696h.m9395a(5, String.format("ProductId can not be duplicated. Invalid product id: %s.", bVar3.m9307c().m9338d()));
            }
            map.put(bVar3.m9307c().m9338d(), bVar3);
            if (!bVar.m9307c().m9339e().equals("play_pass_subs") && !bVar3.m9307c().m9339e().equals("play_pass_subs") && !strM9341g.equals(bVar3.m9307c().m9341g())) {
                return C1696h.m9395a(5, "All products must have the same package name.");
            }
        }
        for (String str : hashSet) {
            if (map.containsKey(str)) {
                ((b) map.get(str)).m9306a();
                return C1696h.m9395a(5, String.format("OldProductId must not be one of the products to be purchased. Invalid old product id: %s.", str));
            }
        }
        List<C1693e.b> listM9337c = bVar.m9307c().m9337c();
        String strM9308d = bVar.m9308d();
        if (strM9308d != null && listM9337c != null) {
            Iterator<C1693e.b> it = listM9337c.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!strM9308d.equals(next.m9345b()));
            if (next != null && next.m9348e() != null) {
                return C1696h.m9395a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
            }
        }
        return C1696h.f7486i;
    }

    /* JADX INFO: renamed from: g */
    public final String m9292g() {
        return this.f7374b;
    }

    /* JADX INFO: renamed from: h */
    public final String m9293h() {
        return this.f7375c;
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public String m9294i() {
        return null;
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public final String m9295j() {
        return this.f7376d.m9320c();
    }

    /* JADX INFO: renamed from: k */
    public final String m9296k() {
        return this.f7376d.m9321d();
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public final ArrayList m9297l() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f7378f);
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public final List m9298m() {
        return this.f7377e;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m9299v() {
        return this.f7379g;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m9300w() {
        if (this.f7374b != null || this.f7375c != null || this.f7376d.m9321d() != null || this.f7376d.m9319b() != 0 || this.f7373a || this.f7379g) {
            return true;
        }
        AbstractC2450n0 abstractC2450n0 = this.f7377e;
        if (abstractC2450n0 != null) {
            int size = abstractC2450n0.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b) abstractC2450n0.get(i10)).m9306a();
            }
        }
        return false;
    }
}
