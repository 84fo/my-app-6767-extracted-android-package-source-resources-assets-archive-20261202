package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1862c {

    /* JADX INFO: renamed from: a */
    public C1843b f8386a;

    /* JADX INFO: renamed from: b */
    public C1843b f8387b;

    /* JADX INFO: renamed from: c */
    public final List f8388c;

    public C1862c() {
        this.f8386a = new C1843b(BuildConfig.FLAVOR, 0L, null);
        this.f8387b = new C1843b(BuildConfig.FLAVOR, 0L, null);
        this.f8388c = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final C1843b m10082a() {
        return this.f8386a;
    }

    /* JADX INFO: renamed from: b */
    public final void m10083b(C1843b c1843b) {
        this.f8386a = c1843b;
        this.f8387b = c1843b.clone();
        this.f8388c.clear();
    }

    /* JADX INFO: renamed from: c */
    public final C1843b m10084c() {
        return this.f8387b;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        C1862c c1862c = new C1862c(this.f8386a.clone());
        Iterator it = this.f8388c.iterator();
        while (it.hasNext()) {
            c1862c.f8388c.add(((C1843b) it.next()).clone());
        }
        return c1862c;
    }

    /* JADX INFO: renamed from: d */
    public final void m10085d(C1843b c1843b) {
        this.f8387b = c1843b;
    }

    /* JADX INFO: renamed from: e */
    public final void m10086e(String str, long j10, Map map) {
        HashMap map2 = new HashMap();
        for (String str2 : map.keySet()) {
            map2.put(str2, C1843b.m10040h(str2, this.f8386a.m10045e(str2), map.get(str2)));
        }
        this.f8388c.add(new C1843b(str, j10, map2));
    }

    /* JADX INFO: renamed from: f */
    public final List m10087f() {
        return this.f8388c;
    }

    public C1862c(C1843b c1843b) {
        this.f8386a = c1843b;
        this.f8387b = c1843b.clone();
        this.f8388c = new ArrayList();
    }
}
